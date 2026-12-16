package com.example.appointmentservice.models.mappers;

import com.example.appointmentservice.models.dto.req.AppointmentRequest;
import com.example.appointmentservice.models.dto.response.AppointmentResponse;
import com.example.appointmentservice.models.entities.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "reason", expression = "java(req.reason() != null ? req.reason().trim() : null)")
    @Mapping(target = "status", expression = "java(req.status() != null ? req.status().trim().toUpperCase() : \"PENDING\")")
    Appointment toEntity(AppointmentRequest req);

    AppointmentResponse toResponse(Appointment appointment);
}
