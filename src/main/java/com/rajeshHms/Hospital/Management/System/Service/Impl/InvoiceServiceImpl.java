package com.rajeshHms.Hospital.Management.System.Service.Impl;

import com.rajeshHms.Hospital.Management.System.Dao.InvoiceRepo;
import com.rajeshHms.Hospital.Management.System.Dao.MedicineRepo;
import com.rajeshHms.Hospital.Management.System.Dao.PatientRepo;
import com.rajeshHms.Hospital.Management.System.Dao.PrescriptionRepo;
import com.rajeshHms.Hospital.Management.System.Model.Invoice;
import com.rajeshHms.Hospital.Management.System.Service.InvoiceService;
import com.rajeshHms.Hospital.Management.System.dto.request.InvoiceCreateRequest;
import com.rajeshHms.Hospital.Management.System.dto.request.InvoiceFromPrescriptionRequest;
import com.rajeshHms.Hospital.Management.System.dto.response.InvoiceResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {
    private final InvoiceRepo invoiceRepo;
    private final PrescriptionRepo prescriptionRepo;
    private final MedicineRepo medicineRepo;
    private final PatientRepo patientRepo;
    private static final int SCALE=2;
    public InvoiceResponse create(InvoiceCreateRequest req) {
        var patient = patientRepo.findById(req.patientId()).orElseThrow(() ->
                new NoSuchElementException("Patient not found: " + req.patientId()));

    }
    public InvoiceResponse  createFromPrescription(InvoiceFromPrescriptionRequest req) {}
    public InvoiceResponse getById(){}

}
