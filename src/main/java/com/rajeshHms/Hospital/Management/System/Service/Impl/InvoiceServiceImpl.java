package com.rajeshHms.Hospital.Management.System.Service.Impl;

import com.rajeshHms.Hospital.Management.System.Dao.InvoiceRepo;
import com.rajeshHms.Hospital.Management.System.Dao.MedicineRepo;
import com.rajeshHms.Hospital.Management.System.Dao.PatientRepo;
import com.rajeshHms.Hospital.Management.System.Dao.PrescriptionRepo;
import com.rajeshHms.Hospital.Management.System.Model.*;
import com.rajeshHms.Hospital.Management.System.Service.InvoiceService;
import com.rajeshHms.Hospital.Management.System.dto.request.InvoiceCreateRequest;
import com.rajeshHms.Hospital.Management.System.dto.request.InvoiceFromPrescriptionRequest;
import com.rajeshHms.Hospital.Management.System.dto.response.InvoiceLineResponse;
import com.rajeshHms.Hospital.Management.System.dto.response.InvoiceResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {
    private final InvoiceRepo invoiceRepo;
    private final PrescriptionRepo prescriptionRepo;
    private final MedicineRepo medicineRepo;
    private final PatientRepo patientRepo;
    private static final int SCALE = 2;

    @Override
    @Transactional
    public InvoiceResponse create(InvoiceCreateRequest req) {
        // 1) fetch patient (throws if not found)
        Patient patient = patientRepo.findById(req.patientId()).orElseThrow();

        // 2) Prefetch all referenced medicines (unique ids, non-null)
        List<Long> medIds = Optional.ofNullable(req.lines()).orElse(List.of()).stream()
                .map(InvoiceCreateRequest.Line::medicineId)
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        // 3) Load Medicine entities for those IDs into a map: id -> Medicine
        Map<Long, Medicine> medsById = medIds.isEmpty()
                ? Map.of()
                : medicineRepo.findAllById(medIds).stream()
                .collect(Collectors.toMap(Medicine::getId, m -> m));

        // 4) Build Invoice and set core fields
        Invoice inv = new Invoice();
        inv.setPatient(patient);
        inv.setNotes(req.notes());
        // If Invoice entity doesn't yet have issuedAt, set it now
        if (inv.getIssuedAt() == null) inv.setIssuedAt(LocalDateTime.now());

        // 5) Convert request lines -> InvoiceLine entities using helper
        List<InvoiceLine> lines = Optional.ofNullable(req.lines()).orElse(List.of()).stream()
                .map(l -> buildManualLine(l, medsById))
                .collect(Collectors.toList());

        // 6) compute totals and attach to invoice
        computeTotalsAndAttach(inv, lines, req.taxPercent(), req.discount());

        // 7) save and return response DTO
        Invoice saved = invoiceRepo.save(inv);
        return toResponse(saved);
    }

    @Override
    @Transactional
    public InvoiceResponse createFromPrescription(InvoiceFromPrescriptionRequest req) {
        // Fetch prescription and patient
        Prescription pres = prescriptionRepo.findById(req.prescriptionId()).orElseThrow();
        Patient patient = pres.getVisitNote().getAppointment().getPatient();

        Invoice inv = new Invoice();
        inv.setPatient(patient);
        inv.setNotes(req.notes());
        if (inv.getIssuedAt() == null) inv.setIssuedAt(LocalDateTime.now());

        // Build lines from prescription items
        List<PrescriptionItem> pis = Optional.ofNullable(pres.getItems()).orElse(List.of());
        List<Long> medIds = pis.stream()
                .map(pi -> pi.getMedicine() == null ? null : pi.getMedicine().getId())
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        Map<Long, Medicine> medsById = medIds.isEmpty()
                ? Map.of()
                : medicineRepo.findAllById(medIds).stream().collect(Collectors.toMap(Medicine::getId, m -> m));

        List<InvoiceLine> lines = pis.stream().map(pi -> {
            InvoiceLine line = new InvoiceLine();
            Long mid = pi.getMedicine() == null ? null : pi.getMedicine().getId();
            Medicine med = medsById.get(mid);
            if (med == null) throw new IllegalArgumentException("Medicine missing: " + mid);
            BigDecimal unitPrice = med.getUnitPrice() == null ? BigDecimal.ZERO : med.getUnitPrice().setScale(SCALE, RoundingMode.HALF_UP);
            int qty = pi.getQuantity() == null ? 1 : pi.getQuantity().intValue();

            line.setMedicine(med);
            line.setMedicineName(med.getName());
            line.setSku(med.getSku());
            line.setQty(qty);
            line.setUnitPrice(unitPrice);
            line.setLineTotal(unitPrice.multiply(BigDecimal.valueOf(qty)).setScale(SCALE, RoundingMode.HALF_UP));
            line.setDescription(med.getName());
            return line;
        }).collect(Collectors.toList());

        // compute totals and attach
        computeTotalsAndAttach(inv, lines, req.taxPercent(), req.discountAmount());

        Invoice saved = invoiceRepo.save(inv);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public InvoiceResponse getById(Long id) {
        Invoice inv = invoiceRepo.findById(id).orElseThrow();
        return toResponse(inv);
    }

    /* ---------------- Helper methods ---------------- */

    private InvoiceLine buildManualLine(InvoiceCreateRequest.Line lineReq, Map<Long, Medicine> medsById) {
        InvoiceLine line = new InvoiceLine();

        if (lineReq.medicineId() != null) {
            Medicine med = medsById.get(lineReq.medicineId());
            if (med == null) throw new IllegalArgumentException("Invalid medicineId: " + lineReq.medicineId());
            BigDecimal unitPrice = med.getUnitPrice() == null ? BigDecimal.ZERO : med.getUnitPrice().setScale(SCALE, RoundingMode.HALF_UP);
            line.setMedicine(med);
            line.setMedicineName(med.getName());
            line.setSku(med.getSku());
            line.setUnitPrice(unitPrice);
            line.setDescription(med.getName());
        } else {
            BigDecimal up = BigDecimal.valueOf(lineReq.unitPrice() == null ? 0.0 : lineReq.unitPrice())
                    .setScale(SCALE, RoundingMode.HALF_UP);
            line.setUnitPrice(up);
            line.setDescription(lineReq.description());
        }

        int qty = lineReq.qty() == null ? 1 : lineReq.qty();
        line.setQty(qty);

        BigDecimal lineTotal = line.getUnitPrice().multiply(BigDecimal.valueOf(qty)).setScale(SCALE, RoundingMode.HALF_UP);
        line.setLineTotal(lineTotal);

        return line;
    }

    private void computeTotalsAndAttach(Invoice inv, List<InvoiceLine> lines, Double taxPercent, Double discountFlat) {
        BigDecimal subTotal = lines.stream()
                .map(InvoiceLine::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(SCALE, RoundingMode.HALF_UP);

        BigDecimal tax = (taxPercent == null)
                ? BigDecimal.ZERO
                : subTotal.multiply(BigDecimal.valueOf(taxPercent)).divide(BigDecimal.valueOf(100), SCALE, RoundingMode.HALF_UP);

        BigDecimal discount = discountFlat == null
                ? BigDecimal.ZERO
                : BigDecimal.valueOf(discountFlat).setScale(SCALE, RoundingMode.HALF_UP);

        BigDecimal total = subTotal.add(tax).subtract(discount).setScale(SCALE, RoundingMode.HALF_UP);

        inv.setLines(lines);
        inv.setSubTotal(subTotal);
        inv.setTax(tax);
        inv.setDiscount(discount);
        inv.setTotal(total);
    }

    private InvoiceResponse toResponse(Invoice inv) {
        List<InvoiceLineResponse> lines = Optional.ofNullable(inv.getLines()).orElse(List.of()).stream().map(l ->
                new InvoiceLineResponse(
                        l.getId(),
                        l.getDescription(),
                        l.getQty(),
                        l.getUnitPrice(),
                        l.getLineTotal(),
                        l.getMedicine() == null ? null : l.getMedicine().getId(),
                        l.getMedicine() == null ? null : l.getMedicine().getName(),
                        l.getSku()
                )).collect(Collectors.toList());

        // Patient has fields `name` and `surname` in your model, so use those
        String patientName = inv.getPatient() == null ? null :
                (inv.getPatient().getName() == null ? "" : inv.getPatient().getName())
                        + " "
                        + (inv.getPatient().getSurname() == null ? "" : inv.getPatient().getSurname());

        return new InvoiceResponse(
                inv.getId() == null ? null : Long.valueOf(inv.getId()), // convert if your entity id is int
                inv.getPatient() == null ? null : inv.getPatient().getId(),
                patientName == null ? null : patientName.trim(),
                inv.getIssuedAt(),
                lines,
                inv.getSubTotal(),
                inv.getTax(),
                inv.getDiscount(),
                inv.getTotal(),
                inv.getNotes()
        );
    }
}
