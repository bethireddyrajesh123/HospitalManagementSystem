package com.rajeshHms.Hospital.Management.System.Controller;

import com.rajeshHms.Hospital.Management.System.Dao.MedicineRepo;
import com.rajeshHms.Hospital.Management.System.Model.Medicine;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/medicine")
public class MedicineController {

    private final  MedicineRepo medicineRepo;

    @PostMapping("/insert")
    public Medicine insertMedicine(@RequestBody Medicine medicine){
        return medicineRepo.save(medicine);
    }
    @GetMapping("/get")
    public List<Medicine> getMedicine(){
        return  medicineRepo.findAll();
    }
    @GetMapping("/{id}")
    public Medicine getMedicine(@PathVariable Long id){
        return medicineRepo.findById(id).orElseThrow();
    }
    @PutMapping("/{id}")
    public Medicine updateMedicine(@PathVariable Long id, @RequestBody Medicine medicine){
                Medicine exist=medicineRepo.findById(id).orElseThrow();
        exist.setName(medicine.getName());
        exist.setBrand(medicine.getBrand());
        exist.setFormulation(medicine.getFormulation());
        exist.setStrength(medicine.getStrength());
        exist.setSku(medicine.getSku());
        exist.setUnitPrice(medicine.getUnitPrice());
        exist.setNotes(medicine.getNotes());
        return medicineRepo.save(exist);
}



    @DeleteMapping("delete/{id}")
    public void deleteMedicine(@PathVariable Long id){
        medicineRepo.deleteById(id);
    }
}
