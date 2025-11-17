package com.rajeshHms.Hospital.Management.System.dto.request;

import jakarta.validation.constraints.NotBlank;

public record DeclineRequest(
        @NotBlank String reason
) {
}
