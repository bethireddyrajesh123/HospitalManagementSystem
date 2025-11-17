package com.rajeshHms.Hospital.Management.System.Service;

import com.rajeshHms.Hospital.Management.System.Model.Appointment;
import com.rajeshHms.Hospital.Management.System.dto.request.AppointmentRequest;

public interface AppointmentService {
   Appointment request(AppointmentRequest req);
    Appointment  accept(Long appointmentId);
    Appointment  decline(Long appointmentId, String reason);
}
