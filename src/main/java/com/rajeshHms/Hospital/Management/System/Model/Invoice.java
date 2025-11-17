package com.rajeshHms.Hospital.Management.System.Model;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table
public class Invoice {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;
@ManyToOne(optional=false)
@JoinColumn(name="patient_id")
private Patient patient;
    private BigDecimal subTotal;
    private BigDecimal tax;
    private BigDecimal discount;
    private BigDecimal total;
@OneToMany(cascade=CascadeType.ALL, orphanRemoval = true)
@JoinColumn(name="invoice_id")
    private List<InvoiceLine> lines;
}
