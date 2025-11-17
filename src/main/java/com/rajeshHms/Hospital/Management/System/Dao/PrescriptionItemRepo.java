package com.rajeshHms.Hospital.Management.System.Dao;

import com.rajeshHms.Hospital.Management.System.Model.PrescriptionItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PrescriptionItemRepo extends JpaRepository<PrescriptionItem,Long> {
    @Query("select i from PrescriptionItem i where i.prescription.id in :ids")
    List<PrescriptionItem> findByPrescriptionIds(@Param("ids") List<Long> ids);

    @Query("select i from PrescriptionItem i join fetch i.medicine where i.prescription.id in :ids")
    List<PrescriptionItem> findByPrescriptionIdsWithMedicine(@Param("ids") List<Long> ids);


}
