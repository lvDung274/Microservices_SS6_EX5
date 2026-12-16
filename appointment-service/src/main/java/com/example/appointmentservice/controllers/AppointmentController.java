package com.example.appointmentservice.controllers;

import com.example.appointmentservice.models.dto.req.AppointmentRequest;
import com.example.appointmentservice.models.dto.response.AppointmentResponse;
import com.example.appointmentservice.models.services.AppointmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;

    @GetMapping
    public List<AppointmentResponse> findAll() {
        return appointmentService.findAll();
    }

    @PostMapping
    public ResponseEntity<AppointmentResponse> createAppointment(@Valid @RequestBody AppointmentRequest req) {
        return ResponseEntity.ok(appointmentService.createAppointment(req));

    }
}
