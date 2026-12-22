package com.fittrack.controller;
import com.fittrack.entity.*;
import com.fittrack.service.GymService;
import java.util.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api")
public class GymController {
  private final GymService s;
  public GymController(GymService s) { this.s = s; }
  @GetMapping("/dashboard") public Map<String,Object> dashboard() { return s.dashboard(); }
  @GetMapping("/memberships") public List<Membership> memberships() { return s.memberships.findAll(); }
  @PostMapping("/memberships") public Membership subscribe(@RequestBody Membership m) { return s.subscribe(m); }
  @GetMapping("/attendance") public List<Attendance> attendance() { return s.attendance.findAll(); }
  @PostMapping("/attendance/check-in") public Attendance in(@RequestBody Attendance a) { return s.checkIn(a.memberId); }
  @PutMapping("/attendance/{id}/check-out") public Attendance out(@PathVariable Long id) { return s.checkOut(id); }
  @GetMapping("/payments") public List<Payment> payments() { return s.payments.findAll(); }
  @GetMapping("/payments/member/{id}") public List<Payment> history(@PathVariable Long id) {
    return s.payments.findAll().stream().filter(p -> p.memberId.equals(id)).toList();
  }
  @PostMapping("/payments") public Payment pay(@RequestBody Payment p) { return s.pay(p); }
  @GetMapping("/assignments") public List<TrainerAssignment> assignments() { return s.assignments.findAll(); }
  @PostMapping("/assignments") public TrainerAssignment assign(@RequestBody TrainerAssignment a) { return s.assign(a); }
  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<Map<String,String>> duplicate() {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Duplicate or invalid value"));
  }
}
