package com.example.appointmentservice.models.services.impl;

import com.example.appointmentservice.clients.DoctorClients;
import com.example.appointmentservice.clients.PatientClient;
import com.example.appointmentservice.models.dto.req.AppointmentRequest;
import com.example.appointmentservice.models.dto.response.AppointmentResponse;
import com.example.appointmentservice.models.dto.response.DoctorResponse;
import com.example.appointmentservice.models.dto.response.PatientResponse;
import com.example.appointmentservice.models.entities.Appointment;
import com.example.appointmentservice.models.mappers.AppointmentMapper;
import com.example.appointmentservice.models.repositories.AppointmentRepository;
import com.example.appointmentservice.models.services.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;
    private final DoctorClients doctorClients;
    private final PatientClient patientClients;

    @Override
    public AppointmentResponse createAppointment(AppointmentRequest req) {
        DoctorResponse doctor= doctorClients.findById(req.doctorId());
        PatientResponse patient= patientClients.findById(req.patientId());

        Appointment appointment = Appointment.builder()
                .appointmentDate(req.appointmentDate())
                .status(req.status())
                .reason(req.reason())
                .doctorId(req.doctorId())
                .patientId(req.patientId())
                .build();

        appointment =  appointmentRepository.save(appointment);
        return new AppointmentResponse(
                appointment.getId(),
                patient,
                doctor,
                appointment.getAppointmentDate(),
                appointment.getStatus(),
                appointment.getReason()
        );
    }

    @Override
    public List<AppointmentResponse> findAll() {
        return appointmentRepository.findAll().stream().map(
                apoi -> new AppointmentResponse(
                    apoi.getId(),
                    patientClients.findById(apoi.getPatientId()),
                        doctorClients.findById(apoi.getDoctorId()),
                        apoi.getAppointmentDate(),
                        apoi.getReason(),
                        apoi.getStatus()
                )
        ).toList();
    }
}
