package com.rajeshHms.Hospital.Management.System.dto.request;

import jakarta.validation.constraints.NotNull;

public record VisitNoteRequest(  @NotNull Long appointmentId,
        String subjective,
        String objective,
        String assessment,
        String plan) {

}
