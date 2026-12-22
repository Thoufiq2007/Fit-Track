package com.fittrack.repository;
import com.fittrack.entity.Trainer;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TrainerRepository extends JpaRepository<Trainer, Long> {
  
}
