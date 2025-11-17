package com.rajeshHms.Hospital.Management.System.dto.request;

import jakarta.validation.constraints.*;
import java.util.List;

/**
 * Manual invoice creation request.
 * A line can be either:
 *  - medicine-based: provide medicineId (system uses medicine master pricing), or
 *  - custom: provide description + unitPrice
 * qty defaults to 1 in service if null.
 */
public record InvoiceCreateRequest(
        @NotNull Long patientId,
        @NotNull @Size(min = 1, message = "At least one line is required")
        List<Line> lines,
        @DecimalMin(value = "0.0", message = "taxPercent cannot be negative")
        Double taxPercent,
        @DecimalMin(value = "0.0", message = "discount cannot be negative")
        Double discount,
        String notes
) {
    public record Line(
            // If medicineId is provided, description and unitPrice may be null (they’ll be ignored)
            Long medicineId,

            // For custom charges (non-medicine): provide description + unitPrice
            String description,

            @Min(value = 1, message = "qty must be >= 1")
            Integer qty,

            // Only used for custom lines (ignored for medicineId lines)
            @DecimalMin(value = "0.0", message = "unitPrice cannot be negative")
            Double unitPrice
    ) {}
}
