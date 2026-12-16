package com.example.patientservice.models.mappers;

import com.example.patientservice.models.dto.req.PatientRequest;
import com.example.patientservice.models.dto.response.PatientResponse;
import com.example.patientservice.models.entities.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fullName", expression = "java(req.fullName() != null ? req.fullName().trim() : null)")
    Patient toEntity(PatientRequest req);

    PatientResponse toResponse(Patient patient);
}
