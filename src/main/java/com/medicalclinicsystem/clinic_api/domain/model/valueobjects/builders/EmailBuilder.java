package com.medicalclinicsystem.clinic_api.domain.model.valueobjects.builders;

import com.medicalclinicsystem.clinic_api.application.validator.Validator;
import com.medicalclinicsystem.clinic_api.application.validator.ValidatorFactory;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Email;

public class EmailBuilder {

    public static Email build(String email, ValidatorFactory factory){
        Validator<String> validator = (Validator<String>)factory.getValidator(Email.class);
        validator.validate(email);
        return new Email(email);
    }
}
