package com.example.patientservice.models.services;

import com.example.patientservice.models.dto.req.PatientRequest;
import com.example.patientservice.models.dto.response.PatientResponse;
import com.example.patientservice.models.entities.Patient;

public interface PatientService {
    PatientResponse createPatient(PatientRequest req);
}
