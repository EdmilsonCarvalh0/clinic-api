package com.medicalclinicsystem.clinic_api.application.validator;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.AppointmentDateTime;
import com.medicalclinicsystem.clinic_api.shared.datetime.DateTimePatterns;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

@Component
public class AppointmentDateTimeValidator implements Validator<String> {

    @Override
    public void validate(ArrayList<String> values) {
        // Exceção DateTimeParseException sendo tratada na Infra (GlobalExceptionHandler)

        LocalDate localDate = LocalDate.parse(values.get(0), DateTimePatterns.DATE_FORMATTER);
        LocalTime localTime = LocalTime.parse(values.get(1), DateTimePatterns.TIME_FORMATTER);
    }

    @Override
    public boolean supports(Class<?> clazz){
        return AppointmentDateTime.class.equals(clazz);
    }
}
