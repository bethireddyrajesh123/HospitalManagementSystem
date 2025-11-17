package com.rajeshHms.Hospital.Management.System.Controller;

import com.rajeshHms.Hospital.Management.System.Service.InvoiceService;
import com.rajeshHms.Hospital.Management.System.dto.request.InvoiceCreateRequest;
import com.rajeshHms.Hospital.Management.System.dto.request.InvoiceFromPrescriptionRequest;
import com.rajeshHms.Hospital.Management.System.dto.response.InvoiceResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/invoices")
public class InvoiceController {
    private final InvoiceService service;
    @PostMapping
    public ResponseEntity<InvoiceResponse> create(@Valid @RequestBody InvoiceCreateRequest req) {
       InvoiceResponse resp =service.create(req);
      return ResponseEntity.created(URI.create("/invoices"+resp.id())).body(resp);
    }
    @PostMapping("/from-prescriptions")
    public ResponseEntity<InvoiceResponse> create(@Valid @RequestBody InvoiceFromPrescriptionRequest req) {
        InvoiceResponse resp =service.createFromPrescription(req);
        return ResponseEntity.created(URI.create("/invoices"+resp.id())).body(resp);
    }
    @GetMapping("/id")
    public InvoiceResponse get(@PathVariable Long id) {
        return service.getById(id);
    }
}
