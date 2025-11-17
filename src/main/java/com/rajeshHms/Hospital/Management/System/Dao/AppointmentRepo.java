package com.rajeshHms.Hospital.Management.System.Dao;

import com.rajeshHms.Hospital.Management.System.Model.Appointment;
import com.rajeshHms.Hospital.Management.System.Model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepo extends JpaRepository<Appointment,Long> {
    boolean existsByDoctorIdAndStartTime(Long doctorId,LocalDateTime startTime);
    List<Appointment> findByDoctorIdAndStartTimeBetween(Long doctorId, LocalDateTime from, LocalDateTime to);
    Boolean exitsByDoctorIdAndStartTime(Long DoctorId, LocalDateTime startTime);

}
