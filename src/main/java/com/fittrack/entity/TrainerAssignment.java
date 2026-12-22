package com.fittrack.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="trainer_assignments")
public class TrainerAssignment {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
  public Long memberId, trainerId;
  public LocalDate startDate, endDate;
}
