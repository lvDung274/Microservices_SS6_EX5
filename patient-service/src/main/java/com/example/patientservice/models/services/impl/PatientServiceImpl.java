package com.example.patientservice.models.services.impl;

import com.example.patientservice.models.dto.req.PatientRequest;
import com.example.patientservice.models.dto.response.PatientResponse;
import com.example.patientservice.models.entities.Patient;
import com.example.patientservice.models.mappers.PatientMapper;
import com.example.patientservice.models.repositories.PatientRepository;
import com.example.patientservice.models.services.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    @Override
    public PatientResponse createPatient(PatientRequest req) {
        Patient patient = patientMapper.toEntity(req);
        Patient saved = patientRepository.save(patient);
        return patientMapper.toResponse(saved);
    }
}
