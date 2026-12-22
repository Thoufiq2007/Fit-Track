package com.fittrack.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="membership_plans")
public class Plan {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
  @NotBlank public String name;
  @NotNull @Positive public Integer durationDays;
  @NotNull @Positive public Double price;
}
