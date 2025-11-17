package com.rajeshHms.Hospital.Management.System.Dao;

import com.rajeshHms.Hospital.Management.System.Model.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface MedicineRepo extends JpaRepository<Medicine, Long> {
   Optional <Medicine> findByNameIgnoreCase(String name);
}
