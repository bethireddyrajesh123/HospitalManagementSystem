package com.rajeshHms.Hospital.Management.System.dto.response;

import java.math.BigDecimal;

public record PrescriptionItemResponse(
        Long id,
        Long medicineId,
        String medicineName,
        String dosage,
        String frequency,
        Integer durationDays,
        BigDecimal quantity,
        String note
) {
}
