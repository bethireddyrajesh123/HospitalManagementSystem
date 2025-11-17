package com.rajeshHms.Hospital.Management.System.Service.Impl;

import com.rajeshHms.Hospital.Management.System.Dao.AppointmentRepo;
import com.rajeshHms.Hospital.Management.System.Dao.DoctorRepo;
import com.rajeshHms.Hospital.Management.System.Model.Appointment;
import com.rajeshHms.Hospital.Management.System.Model.Doctor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class AvailabilityServiceImpl {
    private final DoctorRepo doctorRepo;
    private final AppointmentRepo appointmentRepo;
    public List<LocalDateTime> getDoctorSlots(Long doctorId, LocalDate date) {

        Doctor d =doctorRepo.findById(doctorId).orElseThrow();
        LocalDateTime startTime = date.atTime(d.getWorkStart());
        LocalDateTime endTime = date.atTime(d.getWorkEnd());

        int min = d.getSlotMinutes();
        LocalDateTime initialTime= startTime;
        List<LocalDateTime> all = new ArrayList<>();
        while(!initialTime.plusMinutes(min).isAfter(endTime))
        {
            all.add(initialTime);
            initialTime=initialTime.plusMinutes(min);
        }

        List<Appointment> BookedAppointments = appointmentRepo.findByDoctorIdAndStartTimeBetween(doctorId, startTime, endTime);

        Set<LocalDateTime> BookedSlots = BookedAppointments.stream()
                .map(Appointment::getStartTime)
                .collect(Collectors.toSet());

       return all.stream()
                //all-BookedAppointments
                .filter(slot -> !BookedSlots.contains(slot))
                .collect(Collectors.toList());
    }
}

