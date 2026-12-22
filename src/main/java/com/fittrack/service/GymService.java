package com.fittrack.service;
import com.fittrack.entity.*;
import com.fittrack.repository.*;
import java.time.*;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service @Transactional
public class GymService {
  public final MemberRepository members;
  public final TrainerRepository trainers;
  public final PlanRepository plans;
  public final MembershipRepository memberships;
  public final AttendanceRepository attendance;
  public final PaymentRepository payments;
  public final TrainerAssignmentRepository assignments;
  public GymService(MemberRepository m, TrainerRepository t, PlanRepository p, MembershipRepository ms,
      AttendanceRepository a, PaymentRepository pay, TrainerAssignmentRepository ta) {
    members=m; trainers=t; plans=p; memberships=ms; attendance=a; payments=pay; assignments=ta;
  }
  private static ResponseStatusException bad(String msg) { return new ResponseStatusException(HttpStatus.BAD_REQUEST, msg); }
  private void requireActive(Long id) {
    Member m = members.findById(id).orElseThrow(() -> bad("Member not found"));
    if (!"ACTIVE".equals(m.status)) throw bad("Member is inactive");
  }
  // Each purchase or renewal creates a new row, so history is kept
  public Membership subscribe(Membership in) {
    requireActive(in.memberId);
    Plan plan = plans.findById(in.planId).orElseThrow(() -> bad("Plan not found"));
    in.id = null;
    if (in.startDate == null) in.startDate = LocalDate.now();
    in.expiryDate = in.startDate.plusDays(plan.durationDays);
    in.price = plan.price;
    return memberships.save(in);
  }
  public Attendance checkIn(Long memberId) {
    requireActive(memberId);
    if (memberships.findByMemberId(memberId).stream().noneMatch(x -> x.getState().equals("ACTIVE")))
      throw bad("No active membership");
    if (attendance.existsByMemberIdAndCheckOutIsNull(memberId)) throw bad("Already checked in");
    Attendance a = new Attendance();
    a.memberId = memberId; a.date = LocalDate.now(); a.checkIn = LocalDateTime.now();
    return attendance.save(a);
  }
  public Attendance checkOut(Long id) {
    Attendance a = attendance.findById(id).orElseThrow(() -> bad("Record not found"));
    if (a.checkOut != null) throw bad("Already checked out");
    a.checkOut = LocalDateTime.now();
    return attendance.save(a);
  }
  private double balance(Membership m) {
    return m.price - payments.findByMembershipId(m.id).stream().mapToDouble(p -> p.amount).sum();
  }
  public Payment pay(Payment p) {
    Membership m = memberships.findById(p.membershipId).orElseThrow(() -> bad("Membership not found"));
    if (p.amount == null || p.amount <= 0 || p.amount > balance(m)) throw bad("Amount must be above 0 and at most " + balance(m));
    p.id = null; p.memberId = m.memberId; p.paymentDate = LocalDate.now();
    if (p.reference != null && p.reference.isBlank()) p.reference = null;
    return payments.save(p);
  }
  public TrainerAssignment assign(TrainerAssignment in) {
    requireActive(in.memberId);
    Trainer t = trainers.findById(in.trainerId).orElseThrow(() -> bad("Trainer not found"));
    if (!"ACTIVE".equals(t.status)) throw bad("Trainer is inactive");
    assignments.findByMemberIdAndEndDateIsNull(in.memberId).forEach(old -> old.endDate = LocalDate.now());
    in.id = null; in.startDate = LocalDate.now(); in.endDate = null;
    return assignments.save(in);
  }
  public Map<String, Object> dashboard() {
    LocalDate today = LocalDate.now();
    var all = memberships.findAll();
    var current = all.stream().filter(x -> x.getState().equals("ACTIVE")).map(x -> x.memberId).distinct().toList();
    long lapsed = all.stream().filter(x -> x.getState().equals("EXPIRED")).map(x -> x.memberId)
        .filter(id -> !current.contains(id)).distinct().count();
    Map<String, Object> d = new LinkedHashMap<>();
    d.put("Total members", members.count());
    d.put("Active members", current.size());
    d.put("Expired members", lapsed);
    d.put("Total trainers", trainers.count());
    d.put("Today's attendance", attendance.findAll().stream().filter(a -> a.date.equals(today)).count());
    d.put("Revenue this month", payments.findAll().stream()
        .filter(p -> YearMonth.from(p.paymentDate).equals(YearMonth.now())).mapToDouble(p -> p.amount).sum());
    d.put("Pending payments", all.stream().mapToDouble(this::balance).sum());
    return d;
  }
}
