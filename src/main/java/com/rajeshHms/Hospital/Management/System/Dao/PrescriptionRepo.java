package com.rajeshHms.Hospital.Management.System.Dao;

import com.rajeshHms.Hospital.Management.System.Model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PrescriptionRepo extends JpaRepository<Prescription,Long> {

    @Query("SELECT DISTINCT p FROM Prescription p LEFT JOIN FETCH p.items")
    List<Prescription> findAllWithItems();
}
