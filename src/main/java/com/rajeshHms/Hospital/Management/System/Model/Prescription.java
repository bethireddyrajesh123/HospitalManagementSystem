package com.rajeshHms.Hospital.Management.System.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Table
@Entity
@Data
public class Prescription {


@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
@ManyToOne(optional=false, fetch=FetchType.LAZY)
@JoinColumn(name="visit_note_id")
    private VisitNote visitNote;
@Column(columnDefinition = "TEXT")
private String instructions;
@Column(name="issued_at", nullable=false)
private LocalDateTime issuedAt = LocalDateTime.now();
@Version
private Integer Version;
@OneToMany(mappedBy = "prescription" ,cascade= CascadeType.ALL, orphanRemoval=true, fetch=FetchType.LAZY)

    private List<PrescriptionItem> items = new ArrayList<>();
}
