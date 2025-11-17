package com.rajeshHms.Hospital.Management.System.Model;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;

@Entity
@Table(name="prescription_items")
@Data
public class PrescriptionItem {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false, fetch=FetchType.EAGER)
    @JoinColumn(name="medicine_id")
    private Medicine medicine;
    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    @JoinColumn(name="prescription_id", nullable = false)
    private Prescription prescription;

    private String dosage;
    private String frequency;
    private Integer durationDays = 0;
    @Column(precision =  19, scale = 4)
    private BigDecimal quantity;
    @Column(columnDefinition = "TEXT")
    private String note;

}
