package com.rajeshHms.Hospital.Management.System.dto.request;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PrescriptionCreateRequest(
        @NotNull Long visitNoteId,
        LocalDateTime issuedAt,
        String instructions,
        List<Item> items



) {


    public record Item(
        @NotNull Long medicineId,
            String dosage,
    String frequency,
    Integer durationDays,
    BigDecimal quantity,
      String note  ){ }
}
