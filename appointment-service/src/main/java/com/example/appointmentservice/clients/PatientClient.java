package com.example.appointmentservice.clients;

import com.example.appointmentservice.models.dto.response.DoctorResponse;
import com.example.appointmentservice.models.dto.response.PatientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        //Tên của dịch vụ gọi đến
        name = "patient-service",
        path = "/api/v1/patients"
)
public interface PatientClient {
    @GetMapping("/{id}")
    PatientResponse findById(@PathVariable Long id);
}
