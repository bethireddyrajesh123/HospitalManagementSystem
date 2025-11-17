package com.rajeshHms.Hospital.Management.System.Service.Impl;

import com.rajeshHms.Hospital.Management.System.Dao.AppointmentRepo;
import com.rajeshHms.Hospital.Management.System.Dao.DoctorRepo;
import com.rajeshHms.Hospital.Management.System.Dao.PatientRepo;
import com.rajeshHms.Hospital.Management.System.Model.Appointment;
import com.rajeshHms.Hospital.Management.System.Model.AppointmentStatus;
import com.rajeshHms.Hospital.Management.System.dto.request.AppointmentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl {
    private final PatientRepo patientRepo;
    private final DoctorRepo doctorRepo;
    private final AppointmentRepo appointmentRepo;

    @Transactional
    public Appointment request(AppointmentRequest req) {
        var d = doctorRepo.findById(req.doctorId()).orElseThrow(()->  new IllegalArgumentException("Doctor Id not found!"));
        var p = patientRepo.findById(req.patientId()).orElseThrow(()-> new IllegalArgumentException("Patient Id not found!"));

        int slot = (d.getSlotMinutes() == null) ? 30 : d.getSlotMinutes();
        LocalDateTime start = req.startTime();
        LocalDateTime end = start.plusMinutes(slot);
        if (start.isBefore(LocalDateTime.now() )) {
            throw new IllegalArgumentException("Past cannot be booked");

        }
        if(start.getMinute()%slot!=0){
            throw new IllegalArgumentException("Start not aligned to slot grid");
        }
        if(start.toLocalTime().isBefore(d.getWorkStart())|| end.toLocalTime().isAfter(d.getWorkEnd())) {
            throw new IllegalArgumentException("Outside Doctor Working Hours");
        }
        if(appointmentRepo.existsByDoctorIdAndStartTime(d.getId(), start)){
            throw new IllegalArgumentException("Slot Already Taken");
        }
        Appointment a = new Appointment();
        a.setPatient(p);
        a.setDoctor(d);
        a.setStartTime(start);
        a.setEndTime(end);
        a.setReason(req.reason());
        a.setStatus(AppointmentStatus.REQUESTED);
        return appointmentRepo.save(a);
    }

@Transactional
public Appointment accept(Long id) { Appointment a = appointmentRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Appointment not found"));
        if(a.getStatus()!=AppointmentStatus.REQUESTED){
            throw new IllegalArgumentException("only requested can be accepted");

        }
            a.setStatus(AppointmentStatus.ACCEPTED) ;
        return appointmentRepo.save(a);
        }


@Transactional
public Appointment decline(Long id , String reason) {
        Appointment a = appointmentRepo.findById(id).orElseThrow(()-> new IllegalArgumentException("Id Not Found"));
        if(a.getStatus()!=AppointmentStatus.REQUESTED){
            throw new IllegalArgumentException("only requested can be declined");
        }
            a.setStatus(AppointmentStatus.DECLINED);
            a.setDeclineReason(reason);
            return appointmentRepo.save(a);
        }


    public List<Appointment> getAllAppointments() {
        return appointmentRepo.findAll();
    }

    public Appointment getAppointmentById(Long id) {
        return appointmentRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Appointment not found"));
    }

    public void deleteAppointmentById(Long id) {
         appointmentRepo.deleteById(id);
    }
}
