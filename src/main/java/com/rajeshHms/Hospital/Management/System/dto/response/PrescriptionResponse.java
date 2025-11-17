package com.rajeshHms.Hospital.Management.System.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PrescriptionResponse(Long prescriptionId,
                                   Integer visitNoteId,
                                   LocalDateTime issuedAt,
                                   String instructions,
                                   List<PrescriptionItemResponse> items) {


    public record Item(
            Long prescriptionId,
            Long medicineId,
            String medicineName,
            String dose,
            Long frequency,
            Long durationDays,
            BigDecimal quantity,
            String note

    ){}
}

