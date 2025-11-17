package com.rajeshHms.Hospital.Management.System.Model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Table
@Entity
@Data

public class Medicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private String brand;
    private String formulation;
    private String strength;
    @Column(nullable = false)
    private BigDecimal unitPrice= BigDecimal.ZERO;
    private String sku;
    private String notes;


    }

