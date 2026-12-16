package com.example.patientservice.models.dto.req;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record PatientRequest(
        @NotBlank(message = "Họ và tên không được để trống")
        String fullName,
        String address,
        String medicalHistory,
        String gender,
        LocalDate dateOfBirth


) {
}
