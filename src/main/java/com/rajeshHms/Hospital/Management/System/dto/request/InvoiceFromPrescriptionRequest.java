package com.rajeshHms.Hospital.Management.System.dto.request;

import jakarta.validation.constraints.NotNull;

public record InvoiceFromPrescriptionRequest(
        @NotNull Long prescriptionId,
        boolean includeConsultationFee,
        Double taxPercent,
        Double discountAmount,
        String notes
) {
}
