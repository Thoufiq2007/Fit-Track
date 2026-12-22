package com.fittrack.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="members")
public class Member {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
  @NotBlank public String name;
  @NotBlank @Email @Column(unique=true) public String email;
  @NotBlank @Pattern(regexp="[6-9][0-9]{9}", message="Enter a 10-digit mobile number") public String phone;
  public String gender, address, emergencyContact;
  public LocalDate dateOfBirth, joiningDate;
  public Double height, weight;
  public String status = "ACTIVE";
}
