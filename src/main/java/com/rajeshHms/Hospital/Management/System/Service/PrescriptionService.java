package com.rajeshHms.Hospital.Management.System.Service;

import com.rajeshHms.Hospital.Management.System.Model.Prescription;
import com.rajeshHms.Hospital.Management.System.dto.request.PrescriptionCreateRequest;
import com.rajeshHms.Hospital.Management.System.dto.response.PrescriptionResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PrescriptionService {
    PrescriptionResponse create(PrescriptionCreateRequest request);
    PrescriptionResponse get(Long id);
    List<PrescriptionResponse> listAll();
    PrescriptionResponse update(Long id,PrescriptionCreateRequest request);
    void delete(Long id);
    Page<PrescriptionResponse> listPaged(Pageable pageable);

}
