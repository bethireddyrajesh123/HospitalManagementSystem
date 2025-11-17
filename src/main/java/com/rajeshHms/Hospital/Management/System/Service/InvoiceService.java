package com.rajeshHms.Hospital.Management.System.Service;

import com.rajeshHms.Hospital.Management.System.Model.Invoice;
import com.rajeshHms.Hospital.Management.System.dto.request.InvoiceCreateRequest;
import com.rajeshHms.Hospital.Management.System.dto.request.InvoiceFromPrescriptionRequest;
import com.rajeshHms.Hospital.Management.System.dto.response.InvoiceResponse;

public interface InvoiceService {
    InvoiceResponse create(InvoiceCreateRequest req);
    InvoiceResponse createFromPrescription(InvoiceFromPrescriptionRequest req);

    InvoiceResponse getById(Long id);
}
