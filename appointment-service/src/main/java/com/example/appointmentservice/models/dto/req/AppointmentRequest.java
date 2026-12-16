package com.example.appointmentservice.models.dto.req;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotNull(message = "patientId không được để trống")
        Long patientId,

        @NotNull(message = "doctorId không được để trống")
        Long doctorId,

        @NotNull(message = "Ngày giờ hẹn khám không được để trống")
        LocalDateTime appointmentDate,

        @NotBlank(message = "Lý do khám bệnh không được để trống")
        String reason,

        @NotBlank(message = "Trạng thái không được để trống")
        @Pattern(regexp = "PENDING|CONFIRMED|CANCELLED", message = "Trạng thái phải là PENDING, CONFIRMED hoặc CANCELLED")
        String status
) {
}
