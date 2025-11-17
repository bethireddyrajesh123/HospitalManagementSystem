package com.rajeshHms.Hospital.Management.System.dto.response;

import java.math.BigDecimal;

public record InvoiceLineResponse(
        Long id ,
        String description,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal lineTotal,
        Long medicineId,
        String medicineName,
        String sku
) {
}
