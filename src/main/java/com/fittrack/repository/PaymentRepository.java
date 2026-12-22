package com.fittrack.repository;
import com.fittrack.entity.Payment;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentRepository extends JpaRepository<Payment, Long> {
  List<Payment> findByMembershipId(Long membershipId);
}
