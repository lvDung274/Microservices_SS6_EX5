package com.example.doctorservice.controllers;

import com.example.doctorservice.models.dto.req.DoctorRequest;
import com.example.doctorservice.models.dto.response.DoctorResponse;
import com.example.doctorservice.models.services.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;

    @GetMapping
    public List<DoctorResponse> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @PostMapping
    public ResponseEntity<DoctorResponse> createDoctor(@Valid @RequestBody DoctorRequest req) {
        return  ResponseEntity.ok().body(doctorService.createDoctor(req));
    }
}
