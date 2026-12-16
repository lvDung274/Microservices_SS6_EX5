package com.example.doctorservice.models.mappers;

import com.example.doctorservice.models.dto.req.DoctorRequest;
import com.example.doctorservice.models.dto.response.DoctorResponse;
import com.example.doctorservice.models.entities.Doctor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DoctorMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "name", expression = "java(req.name() != null ? req.name().trim() : null)")
    @Mapping(target = "specialization", expression = "java(req.specialization() != null ? req.specialization().trim() : null)")
    @Mapping(target = "email", expression = "java(req.email() != null ? req.email().trim().toLowerCase() : null)")
    Doctor toEntity(DoctorRequest req);

    DoctorResponse toResponse(Doctor doctor);
}
