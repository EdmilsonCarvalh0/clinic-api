package com.medicalclinicsystem.clinic_api.api.dto.consultation;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto.AppointmentDateTimeData;
import jakarta.validation.Valid;

public record ConsultationRegisterData(
        Long patientId,
        Long doctorId,

        @Valid
        AppointmentDateTimeData dateTimeData
) {
}