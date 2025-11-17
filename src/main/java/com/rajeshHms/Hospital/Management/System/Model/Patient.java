package com.rajeshHms.Hospital.Management.System.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String surname;
    @Column(nullable = true)
    private String email;
    @Column(unique = true, nullable = false)
    private String phone;
    private String address;
    @Column(nullable = false)
    private String Gender;
    private LocalDate DOB;
}
