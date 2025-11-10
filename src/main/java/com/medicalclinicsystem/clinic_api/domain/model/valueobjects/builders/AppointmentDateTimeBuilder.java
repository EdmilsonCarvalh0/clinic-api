package com.medicalclinicsystem.clinic_api.domain.model.valueobjects.builders;

import com.medicalclinicsystem.clinic_api.application.validator.AppointmentDateTimeValidator;
import com.medicalclinicsystem.clinic_api.application.validator.Validator;
import com.medicalclinicsystem.clinic_api.application.validator.ValidatorFactory;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.AppointmentDateTime;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto.AppointmentDateTimeData;

public class AppointmentDateTimeBuilder {

    public static AppointmentDateTime build(AppointmentDateTimeData data, ValidatorFactory factory){
        Validator<AppointmentDateTimeData> validator = (Validator<AppointmentDateTimeData>) factory.getValidator(AppointmentDateTime.class);
        validator.validate(data);
        return new AppointmentDateTime(data.date(), data.time());
    }
}
