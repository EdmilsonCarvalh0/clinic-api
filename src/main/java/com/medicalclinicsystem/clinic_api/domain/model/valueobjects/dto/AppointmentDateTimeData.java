package com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.AppointmentDateTime;
import com.medicalclinicsystem.clinic_api.shared.datetime.DateTimeUtils;
import jakarta.validation.constraints.NotBlank;

public record AppointmentDateTimeData(
        @NotBlank(message = "{appointment.date.required}")
        String date,

        @NotBlank(message = "{appointment.hour.required)}")
        String time
) {
    public AppointmentDateTimeData(AppointmentDateTime dateTime){
        this(DateTimeUtils.formatDate(dateTime.getLocalDateTime()),
                DateTimeUtils.formatTime(dateTime.getLocalDateTime()));
    }
}
