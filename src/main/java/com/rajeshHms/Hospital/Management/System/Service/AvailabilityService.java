package com.rajeshHms.Hospital.Management.System.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface AvailabilityService {
    public List<LocalDateTime> getDoctorSlots(Long doctorId, LocalDate date);
}
