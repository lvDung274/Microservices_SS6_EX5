package com.example.appointmentservice.models.services;

import com.example.appointmentservice.models.dto.req.AppointmentRequest;
import com.example.appointmentservice.models.dto.response.AppointmentResponse;
import com.example.appointmentservice.models.entities.Appointment;

import java.util.List;

public interface AppointmentService {

    AppointmentResponse createAppointment(AppointmentRequest req);

    List<AppointmentResponse> findAll();


}
