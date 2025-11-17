package com.rajeshHms.Hospital.Management.System.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Table
@Entity
public class InvoiceLine {
    @OneToMany @JoinColumn(name="medicine_id")
    private Medicine medicine;
    private String description;
    private Integer Quantity;
    private BigDecimal  unitPrice;
    private BigDecimal linePrice;
}
