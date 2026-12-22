package com.fittrack.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="trainers")
public class Trainer {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
  @NotBlank public String name;
  @NotBlank @Email @Column(unique=true) public String email;
  public String phone, specialization;
  public Integer experience;
  public Double salary;
  public LocalDate joiningDate;
  public String status = "ACTIVE";
}
