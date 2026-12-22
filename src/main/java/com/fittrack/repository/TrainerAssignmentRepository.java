package com.fittrack.repository;
import com.fittrack.entity.TrainerAssignment;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TrainerAssignmentRepository extends JpaRepository<TrainerAssignment, Long> {
  List<TrainerAssignment> findByMemberIdAndEndDateIsNull(Long memberId);
}
