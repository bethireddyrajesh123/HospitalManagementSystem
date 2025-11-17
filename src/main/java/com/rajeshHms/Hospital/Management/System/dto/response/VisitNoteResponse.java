package com.rajeshHms.Hospital.Management.System.dto.response;

import java.time.LocalDate;

public record VisitNoteResponse(Long id , Long appointmentId,
                                LocalDate createdAt,
                                String subjective,
                                String objective,
                                String assessment,
                                String plan) {
}
