package com.rajeshHms.Hospital.Management.System.Dao;

import com.rajeshHms.Hospital.Management.System.Model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepo extends JpaRepository<Doctor,Long> {
    List<Doctor> findBySpecializationIgnoreCase(String specialization);
}
