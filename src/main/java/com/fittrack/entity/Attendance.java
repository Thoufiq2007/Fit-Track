package com.fittrack.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
@Entity @Table(name="attendance")
public class Attendance {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
  public Long memberId;
  public LocalDate date;
  public LocalDateTime checkIn, checkOut;
}
