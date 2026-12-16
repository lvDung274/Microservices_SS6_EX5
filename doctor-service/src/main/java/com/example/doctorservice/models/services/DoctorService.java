package com.example.doctorservice.models.services;

import com.example.doctorservice.models.dto.req.DoctorRequest;
import com.example.doctorservice.models.dto.response.DoctorResponse;
import com.example.doctorservice.models.entities.Doctor;

import java.util.List;

public interface DoctorService {
    List<DoctorResponse> getAllDoctors();

    DoctorResponse createDoctor(DoctorRequest req);
}
