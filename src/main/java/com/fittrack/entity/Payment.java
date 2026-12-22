package com.fittrack.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="payments")
public class Payment {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
  public Long membershipId, memberId;
  public Double amount;
  public LocalDate paymentDate;
  public String method;
  @Column(unique=true) public String reference;
}
