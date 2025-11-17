package com.rajeshHms.Hospital.Management.System.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name="patient_id" , nullable=false)
    private Patient patient;
    @ManyToOne(optional = false)
    @JoinColumn(name="doctor_id", nullable=false)
    private Doctor doctor;
    @Column(nullable = false)
    private LocalDateTime startTime;
    @Column(nullable = false)
    private LocalDateTime endTime;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private AppointmentStatus status= AppointmentStatus.REQUESTED;
    private String reason;
    private String declineReason;


}
