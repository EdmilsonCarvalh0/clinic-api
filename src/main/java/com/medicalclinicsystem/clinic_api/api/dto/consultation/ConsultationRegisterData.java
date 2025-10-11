package com.medicalclinicsystem.clinic_api.api.dto.consultation;

import jakarta.validation.constraints.NotBlank;

public record ConsultationRegisterData(
        Integer patientId,
        Integer doctorId,

        @NotBlank(message = "{appointment.date.required}")
        String date,

        @NotBlank(message = "{appointment.hour.required)}")
        String hour
) {
}