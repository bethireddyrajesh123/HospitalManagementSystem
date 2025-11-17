package com.rajeshHms.Hospital.Management.System.Model;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Table
@Entity
@Data
public class VisitNote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne(optional = false) @JoinColumn(name="appointment_id")
     private Appointment appointment;
  private LocalDateTime createdAt = LocalDateTime.now();
    private String subjective;
    private String objective;
    private String assessment;
    private String plan;
}
