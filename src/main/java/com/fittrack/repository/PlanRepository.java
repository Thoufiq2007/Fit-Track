package com.fittrack.repository;
import com.fittrack.entity.Plan;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PlanRepository extends JpaRepository<Plan, Long> {
  
}
