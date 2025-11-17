package com.rajeshHms.Hospital.Management.System.Service.Impl;

import com.rajeshHms.Hospital.Management.System.Dao.MedicineRepo;
import com.rajeshHms.Hospital.Management.System.Dao.PrescriptionItemRepo;
import com.rajeshHms.Hospital.Management.System.Dao.PrescriptionRepo;
import com.rajeshHms.Hospital.Management.System.Dao.VisitNoteRepo;
import com.rajeshHms.Hospital.Management.System.Exception.ResourceNotFoundException;
import com.rajeshHms.Hospital.Management.System.Model.Medicine;
import com.rajeshHms.Hospital.Management.System.Model.Prescription;
import com.rajeshHms.Hospital.Management.System.Model.PrescriptionItem;
import com.rajeshHms.Hospital.Management.System.Model.VisitNote;
import com.rajeshHms.Hospital.Management.System.Service.PrescriptionService;
import com.rajeshHms.Hospital.Management.System.dto.request.PrescriptionCreateRequest;
import com.rajeshHms.Hospital.Management.System.dto.response.PrescriptionItemResponse;
import com.rajeshHms.Hospital.Management.System.dto.response.PrescriptionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {
    private final PrescriptionRepo prescriptionRepo;
    private final PrescriptionItemRepo prescriptionItemRepo;
    private final VisitNoteRepo visitNoteRepo;
    private final MedicineRepo medicineRepo;

    @Override
    @Transactional
    public PrescriptionResponse create(PrescriptionCreateRequest request){
        VisitNote vn = visitNoteRepo.findById(request.visitNoteId()).orElseThrow(() -> new ResourceNotFoundException("VisitNote not found: " + request.visitNoteId()));
        Prescription p = new Prescription();
        p.setVisitNote(vn);
        p.setInstructions(null);
        p.setIssuedAt(request.issuedAt()==null ? null : request.issuedAt());
        List<PrescriptionCreateRequest.Item> reqItems = request.items() == null ? Collections.emptyList() : request.items();
        List<Long> medIds = reqItems.stream()
        .map(PrescriptionCreateRequest.Item::medicineId)
        .filter(Objects::nonNull)
        .distinct()
        .collect(Collectors.toList());
        Map<Long, Medicine> meds= medIds.isEmpty() ? Collections.emptyMap()
                : medicineRepo.findAllById(medIds).stream().collect(Collectors.toMap(Medicine::getId,m->m));
        for(PrescriptionCreateRequest.Item it : reqItems){
            Medicine med =meds.get(it.medicineId());
            if(med==null){
                throw new ResourceNotFoundException("Medicine not found"+ it.medicineId());
            }
            PrescriptionItem pi = new PrescriptionItem();
            pi.setMedicine(med);
            pi.setDosage(it.dosage());
            pi.setFrequency(it.frequency());
            pi.setDurationDays(it.durationDays() == null ? 0 : it.durationDays());
            pi.setQuantity(it.quantity());
            pi.setNote(it.note());
            pi.setPrescription(p);
            p.getItems().add(pi);

        }  Prescription saved =prescriptionRepo.save(p);
        return toResponse(saved);

    }
    @Override
    @Transactional
    public PrescriptionResponse get(Long Id){
       Prescription p= prescriptionRepo.findById(Id).orElseThrow();
       List<PrescriptionItem> items = p.getItems();
            return toResponse(p);

    }
    @Override
    @Transactional
    public List<PrescriptionResponse> listAll(){

                    List<Prescription> list =prescriptionRepo.findAll();
                    return list.stream().map(this:: toResponse).collect(Collectors.toList());

    }
    @Override
    @Transactional
    public PrescriptionResponse update(Long id,PrescriptionCreateRequest request){
       Prescription p= prescriptionRepo.findById(id).orElseThrow();
      // p.setVisitNote(p.getVisitNote()==null ? null : p.setVisitNote(request.getvisitNoteId);
       //p.setInstructions(request.items()==null ? null : p.setInstructions(request.getInstructions);
       //p.setIssuedAt(request.issuedAt()==null ? null : p.setIssuedAt(request.getIssuedAt);
        // 1️⃣ if request provides new visitNoteId, attach updated VisitNote
        if (request.visitNoteId() != null) {
            VisitNote vn = visitNoteRepo.findById(request.visitNoteId())
                    .orElseThrow(() -> new ResourceNotFoundException("VisitNote not found: " + request.visitNoteId()));
            p.setVisitNote(vn);
        }

// 2️⃣ update instructions if provided (only if PrescriptionCreateRequest has it)
        if (request.instructions() != null) {
            p.setInstructions(request.instructions());
        }

// 3️⃣ update issuedAt if provided
        if (request.issuedAt() != null) {
            p.setIssuedAt(request.issuedAt());
        }

        if(p.getItems()!=null){
           p.getItems().clear();
       }
        // 4️⃣ Collect medicine IDs from request
        List<PrescriptionCreateRequest.Item> reqItems = request.items() == null ? Collections.emptyList() : request.items();

        List<Long> medIds = reqItems.stream()
                .map(PrescriptionCreateRequest.Item::medicineId)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());

        // 5️⃣ Load medicines once
        Map<Long, Medicine> meds = medIds.isEmpty()
                ? Collections.emptyMap()
                : medicineRepo.findAllById(medIds).stream()
                .collect(Collectors.toMap(Medicine::getId, m -> m));

        // 6️⃣ Rebuild child items list
        for (PrescriptionCreateRequest.Item it : reqItems) {
            Medicine med = meds.get(it.medicineId());
            if (med == null) throw new ResourceNotFoundException("Medicine not found: " + it.medicineId());

            PrescriptionItem pi = new PrescriptionItem();
            pi.setMedicine(med);
            pi.setDosage(it.dosage());
            pi.setFrequency(it.frequency());
            pi.setDurationDays(it.durationDays() == null ? 0 : it.durationDays());
            pi.setQuantity(it.quantity());
            pi.setNote(it.note());

            // 🔸 Connect both sides again
            pi.setPrescription(p);       // child knows its parent
            p.getItems().add(pi);        // parent holds this child
        }

        // 7️⃣ Save parent again (cascade will delete old, insert new)
        Prescription saved = prescriptionRepo.save(p);


        return toResponse(saved);
    }



    @Override
    @Transactional
    public void delete(Long id) {
        if (!prescriptionRepo.existsById(id)) {
            throw new ResourceNotFoundException("Prescription not found: " + id);
        }
        prescriptionRepo.deleteById(id);
    }
        @Override
        @Transactional
        public Page<PrescriptionResponse> listPaged (Pageable pageable){
            Page<Prescription> page = prescriptionRepo.findAll(pageable);
            List<Long> ids = page.getContent().stream()
                    .map(Prescription::getId)
                    .collect(Collectors.toList());
            Map<Long, List<PrescriptionItem>> itemsByPid;
            if (ids.isEmpty()) {
                itemsByPid = Collections.emptyMap();
            } else {
                List<PrescriptionItem> items = prescriptionItemRepo.findByPrescriptionIdsWithMedicine(ids);
                itemsByPid = items.stream()
                        .collect(Collectors.groupingBy(i -> i.getPrescription().getId()));
            }
            List<PrescriptionResponse> dtoList = page.getContent().stream().map(p -> {
                List<PrescriptionItem> its = itemsByPid.getOrDefault(p.getId(), Collections.emptyList());
                List<PrescriptionItemResponse> itemResponses = its.stream().map(it -> new PrescriptionItemResponse(
                        it.getId(),
                        it.getMedicine() != null ? it.getMedicine().getId() : null,
                        it.getMedicine() != null ? it.getMedicine().getName() : null,
                        it.getDosage(),
                        it.getFrequency(),
                        it.getDurationDays(),
                        it.getQuantity(),
                        it.getNote()
                )).collect(Collectors.toList());
                return new PrescriptionResponse(
                        p.getId(),
                        Math.toIntExact(p.getVisitNote() != null ? p.getVisitNote().getId() : null),
                        p.getIssuedAt(),
                        p.getInstructions(),
                        itemResponses
                );
            }).collect(Collectors.toList());


            return new PageImpl<>(dtoList, pageable, page.getTotalElements());

        }

    /* ------ mapper helper: entity -> DTO ------ */
    private PrescriptionResponse toResponse(Prescription p) {
        List<PrescriptionItemResponse> items = Optional.ofNullable(p.getItems())
                .orElse(Collections.emptyList())
                .stream()
                .map(it -> new PrescriptionItemResponse(
                        it.getId(),
                        it.getMedicine() != null ? it.getMedicine().getId() : null,
                        it.getMedicine() != null ? it.getMedicine().getName() : null,
                        it.getDosage(),
                        it.getFrequency(),
                        it.getDurationDays(),
                        it.getQuantity(),
                        it.getNote()
                ))
                .collect(Collectors.toList());

        return new PrescriptionResponse(
                p.getId(),
                Math.toIntExact(p.getVisitNote() != null ? p.getVisitNote().getId() : null),
                p.getIssuedAt(),
                p.getInstructions(),
                items
        );
    }

}