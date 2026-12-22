package com.fittrack.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="memberships")
public class Membership {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
  public Long memberId, planId;
  public LocalDate startDate, expiryDate;
  public Double price;
  @Transient public String getState() {
    return expiryDate.isBefore(LocalDate.now()) ? "EXPIRED" : startDate.isAfter(LocalDate.now()) ? "UPCOMING" : "ACTIVE";
  }
}
