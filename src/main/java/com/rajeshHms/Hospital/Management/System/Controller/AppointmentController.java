package com.rajeshHms.Hospital.Management.System.Controller;

import com.rajeshHms.Hospital.Management.System.Model.Appointment;
import com.rajeshHms.Hospital.Management.System.Service.Impl.AppointmentServiceImpl;
import com.rajeshHms.Hospital.Management.System.dto.request.AppointmentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentServiceImpl Service;

    @PostMapping
    public Appointment addAppointment(@RequestBody AppointmentRequest req ){
        return Service.request(req);
    }

    @PutMapping("/{id}/accept")
    public Appointment acceptAppointment(@PathVariable Long id) {
        return Service.accept(id);
    }


    @PutMapping("/{id}/decline")
    public Appointment declineAppointment(@PathVariable Long id , @RequestParam String reason){
        return Service.decline(id,reason);
    }

    @GetMapping
    public List<Appointment> appointments() {
        return Service.getAllAppointments();
    }
    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        return Service.getAppointmentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointmentById(@PathVariable Long id) {
         Service.deleteAppointmentById(id);
    }
}
