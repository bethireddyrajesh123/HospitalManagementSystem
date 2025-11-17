package com.rajeshHms.Hospital.Management.System.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotNull Long patientId,
        @NotNull Long doctorId,
        @Future
        @NotNull LocalDateTime startTime,
        String reason) {

}
