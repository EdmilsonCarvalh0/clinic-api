package com.medicalclinicsystem.clinic_api.domain.model.valueobjects.builders;

import com.medicalclinicsystem.clinic_api.application.validator.Validator;
import com.medicalclinicsystem.clinic_api.application.validator.ValidatorFactory;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Crm;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto.CrmData;

public class CrmBuilder {

    public static Crm build(CrmData data, ValidatorFactory factory){
        Validator<CrmData> validator = (Validator<CrmData>) factory.getValidator(Crm.class);
        validator.validate(data);
        return new Crm(data.number(), data.registrationState());
    }
}
