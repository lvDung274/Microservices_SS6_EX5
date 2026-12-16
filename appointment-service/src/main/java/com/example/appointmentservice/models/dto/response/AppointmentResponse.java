package com.example.appointmentservice.models.dto.response;

import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id,
        PatientResponse patient,
        DoctorResponse doctor,
        LocalDateTime appointmentDate,
        String reason,
        String status
) {
}
