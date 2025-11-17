package com.rajeshHms.Hospital.Management.System.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "invoice_lines")
@Data
public class InvoiceLine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // optional link to medicine master (nullable for manual lines)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "medicine_id")
    private Medicine medicine;

    private String medicineName;
    private String sku;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer qty;

    @Column(precision = 19, scale = 4)
    private BigDecimal unitPrice;

    @Column(precision = 19, scale = 4)
    private BigDecimal lineTotal;

    // invoice_id column will be created because Invoice uses @OneToMany @JoinColumn("invoice_id")
}
