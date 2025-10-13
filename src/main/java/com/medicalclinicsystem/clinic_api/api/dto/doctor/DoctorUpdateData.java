package com.medicalclinicsystem.clinic_api.api.dto.doctor;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.DataAddress;
import jakarta.validation.constraints.NotNull;

public record DoctorUpdateData(
        @NotNull
        Long id,
        String email,
        String phoneNumber,
        DataAddress address
) {
}
