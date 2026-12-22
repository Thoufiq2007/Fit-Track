package com.fittrack.repository;
import com.fittrack.entity.Membership;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MembershipRepository extends JpaRepository<Membership, Long> {
  List<Membership> findByMemberId(Long memberId);
}
