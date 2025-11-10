package com.medicalclinicsystem.clinic_api.api.dto.patient;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto.AddressData;
import jakarta.validation.constraints.*;

public record PatientUpdateData(
        @NotNull
        Long id,
        String email,
        String phoneNumber,
        AddressData address
) { }
