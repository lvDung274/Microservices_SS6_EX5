package com.example.doctorservice.models.dto.response;

public record DoctorResponse(
        Long id,
        String name,
        String specialization,
        Integer experienceYears,
        String email,
        Boolean status
) {
}
