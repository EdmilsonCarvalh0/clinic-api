package com.medicalclinicsystem.clinic_api.application.validator;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.AppointmentDateTime;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto.AppointmentDateTimeData;
import com.medicalclinicsystem.clinic_api.shared.datetime.DateTimeUtils;
import org.springframework.stereotype.Component;


@Component
public class AppointmentDateTimeValidator implements Validator<AppointmentDateTimeData> {

    @Override
    public void validate(AppointmentDateTimeData data) {
        // Exceção DateTimeParseException sendo tratada na Infra (GlobalExceptionHandler)

        DateTimeUtils.parseDate(data.date());
        DateTimeUtils.parseTime(data.time());
    }

    @Override
    public boolean supports(Class<?> clazz){
        return AppointmentDateTime.class.equals(clazz);
    }
}
