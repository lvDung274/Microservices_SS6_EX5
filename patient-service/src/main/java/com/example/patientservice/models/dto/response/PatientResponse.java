package com.example.patientservice.models.dto.response;

import java.time.LocalDate;

public record PatientResponse(
        Long id,
        String fullName,
        String address,
        String medicalHistory,
        LocalDate dateOfBirth,
        String gender
) {
}
