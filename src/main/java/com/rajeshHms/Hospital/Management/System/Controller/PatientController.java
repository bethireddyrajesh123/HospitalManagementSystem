package com.rajeshHms.Hospital.Management.System.Controller;

import com.rajeshHms.Hospital.Management.System.Dao.PatientRepo;
import com.rajeshHms.Hospital.Management.System.Model.Patient;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/patient")
@RequiredArgsConstructor
public class PatientController {

    private final PatientRepo patientRepo;
    @PostMapping("/add")
    public Patient addPatient(@RequestBody Patient patient) {
        patientRepo.save(patient);
        return patient;
    }
    @GetMapping("/get")
    public List<Patient> getAllPatients() {
        return patientRepo.findAll();

    }
    @GetMapping("/get/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientRepo.findById(id).orElseThrow();
    }


    @PutMapping("/update/{id}")
    public Patient updatePatient(@RequestBody Patient patient, @PathVariable Long id ) {
      Patient old = patientRepo.findById(id).orElseThrow();
      old.setName(patient.getName());
      old.setSurname(patient.getSurname());
      old.setPhone(patient.getPhone());
      old.setGender(patient.getGender());
      old.setDOB(patient.getDOB());
      old.setAddress(patient.getAddress());
      old.setEmail(patient.getEmail());
       return patientRepo.save(old);
    }

    @DeleteMapping("/delete")
    public void deletePatientById(@PathVariable Long id){
        patientRepo.deleteById(id);
    }

}
