package com.example.patientservice.controllers;

import com.example.patientservice.models.dto.req.PatientRequest;
import com.example.patientservice.models.entities.Patient;
import com.example.patientservice.models.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<?> cratePatient(@RequestBody PatientRequest req){
        return ResponseEntity.ok().body(patientService.createPatient(req));
    }
}
