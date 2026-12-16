package com.example.doctorservice.models.services.impl;

import com.example.doctorservice.models.dto.req.DoctorRequest;
import com.example.doctorservice.models.dto.response.DoctorResponse;
import com.example.doctorservice.models.entities.Doctor;
import com.example.doctorservice.models.mappers.DoctorMapper;
import com.example.doctorservice.models.repositories.DoctorRepository;
import com.example.doctorservice.models.services.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {
    private final DoctorRepository doctorRepository;
    private final DoctorMapper doctorMapper;

    @Override
    public List<DoctorResponse> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(doctorMapper::toResponse)
                .toList();
    }

    @Override
    public DoctorResponse createDoctor(DoctorRequest req) {
        Doctor doctor = doctorMapper.toEntity(req);
        Doctor savedDoctor = doctorRepository.save(doctor);
        return doctorMapper.toResponse(savedDoctor);
    }
}
