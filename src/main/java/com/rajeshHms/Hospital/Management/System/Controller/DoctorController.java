package com.rajeshHms.Hospital.Management.System.Controller;

import com.rajeshHms.Hospital.Management.System.Dao.DoctorRepo;
import com.rajeshHms.Hospital.Management.System.Model.Doctor;
import com.rajeshHms.Hospital.Management.System.Service.AvailabilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/doctor")
@RequiredArgsConstructor
public class DoctorController {
    @Autowired
    DoctorRepo doctorRepo;

    AvailabilityService availabilityService;
@PostMapping("/add")
public Doctor addDoctor(@RequestBody Doctor doctor){
    return doctorRepo.save(doctor);
}



    @GetMapping("/get")
public List<Doctor> getDoctors(){
    return doctorRepo.findAll();
    }


    @GetMapping("/get/{id}")
public Doctor getDoctorById(@PathVariable Long id){
    return doctorRepo.findById(id).orElseThrow();
    }


    @PutMapping("update/{id}")
public Doctor updateDoctor(@RequestBody Doctor doctor, @PathVariable Long id){
    Doctor db = doctorRepo.findById(id).orElseThrow();
    db.setFirstName(doctor.getFirstName());
    db.setLastName(doctor.getLastName());
    db.setAddress(doctor.getAddress());
    db.setPhone(doctor.getPhone());
    db.setEmail(doctor.getEmail());
    db.setConsultationFee(doctor.getConsultationFee());
    db.setRegistrationNumber(db.getRegistrationNumber());
    db.setGender(doctor.getGender());
    db.setWorkStart(doctor.getWorkStart());
    db.setWorkEnd(doctor.getWorkEnd());
    db.setSlotMinutes(doctor.getSlotMinutes());
    db.setSpecialization(db.getSpecialization());
    return doctorRepo.save(db);
    }


    @DeleteMapping("/delete/{id}")
    public void deleteDoctor(@PathVariable Long id){
    doctorRepo.deleteById(id);
    }
@GetMapping("/{doctorId}")
    public List<LocalDateTime> getAvailableSlots(@PathVariable Long doctorId, @RequestParam LocalDate date){
    return availabilityService.getDoctorSlots(doctorId, date);
    }

}
