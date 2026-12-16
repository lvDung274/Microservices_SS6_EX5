package com.example.doctorservice.models.dto.req;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DoctorRequest(
        @NotBlank(message = "Tên bác sĩ không được để trống")
        String name,

        @NotBlank(message = "Chuyên khoa không được để trống")
        String specialization,

        @NotNull(message = "Số năm kinh nghiệm không được để trống")
        @Min(value = 0, message = "Số năm kinh nghiệm không được nhỏ hơn 0")
        Integer experienceYears,

        @NotBlank(message = "Email công việc không được để trống")
        @Email(message = "Email không đúng định dạng")
        String email,

        @NotNull(message = "Trạng thái không được để trống")
        Boolean status
) {
}
