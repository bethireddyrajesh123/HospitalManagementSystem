package com.rajeshHms.Hospital.Management.System.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record InvoiceResponse(
        Long id,
        Long patientId,
        String patientName,
        LocalDateTime issuedAt,
        List<InvoiceLineResponse> lines,
        BigDecimal subTotal,
        BigDecimal tax,
        BigDecimal discount,
        BigDecimal totalAmount,
        String notes

) {
}
