package com.rajeshHms.Hospital.Management.System.Controller;

import com.rajeshHms.Hospital.Management.System.Service.PrescriptionService;
import com.rajeshHms.Hospital.Management.System.dto.request.PrescriptionCreateRequest;
import com.rajeshHms.Hospital.Management.System.dto.response.PrescriptionResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {
    private final PrescriptionService service;
    @PostMapping
    public ResponseEntity<PrescriptionResponse> create(@Valid @RequestBody PrescriptionCreateRequest req){
        PrescriptionResponse resp = service.create(req);
return ResponseEntity.created(URI.create("/prescriptions/"+ resp.prescriptionId())).body(resp);
    }
    @GetMapping("/{id}")
    public PrescriptionResponse get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping
    public List<PrescriptionResponse> listAll() {
        return service.listAll();
    }

    @GetMapping("/paged")
    public Page<PrescriptionResponse> listPaged(Pageable pageable) {
        return service.listPaged(pageable);
    }

    @PutMapping("/{id}")
    public PrescriptionResponse update(@PathVariable Long id, @Valid @RequestBody PrescriptionCreateRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
