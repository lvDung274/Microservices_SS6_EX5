package com.example.appointmentservice.clients;

import com.example.appointmentservice.models.dto.response.DoctorResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        //Tên của dịch vụ gọi đến
        name = "doctor-service",
        path = "/api/v1/doctors"
)
public interface DoctorClients {

    @GetMapping("/{id}")
    DoctorResponse findById(@PathVariable Long id);
}
