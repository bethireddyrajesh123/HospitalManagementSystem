package com.rajeshHms.Hospital.Management.System.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Entity
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String firstName;
    @Column(nullable = false)
    private String lastName;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String specialization;
    @Column(nullable = false, unique = true)
    private Long registrationNumber;

    @Column(nullable = false)
    private String address;
    @Column(nullable = false)
    private String gender;
    @Column(nullable = false)
    private String phone;
private LocalTime WorkStart = LocalTime.of(10,0);
    private LocalTime WorkEnd = LocalTime.of(17,0);
    private Integer SlotMinutes = 30;
    private BigDecimal ConsultationFee = new BigDecimal("300.00");



}
