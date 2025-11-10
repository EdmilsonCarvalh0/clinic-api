package com.medicalclinicsystem.clinic_api.domain.model.valueobjects.builders;

import com.medicalclinicsystem.clinic_api.application.validator.Validator;
import com.medicalclinicsystem.clinic_api.application.validator.ValidatorFactory;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Cpf;

public class CpfBuilder {
    private String cpf;

    public CpfBuilder withCpf(String cpf){
        this.cpf = cpf;
        return this;
    }

    public Cpf build(ValidatorFactory factory){
        Validator<String> validator = (Validator<String>)factory.getValidator(Cpf.class);
        validator.validate(this.cpf);
        return new Cpf(this.cpf);
    }
}
