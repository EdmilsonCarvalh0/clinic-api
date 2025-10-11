package com.medicalclinicsystem.clinic_api.application.validator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ValidatorFactory {
    private final List<Validator<?>> validators;

    @Autowired
    public ValidatorFactory (List<Validator<?>> validators){
        this.validators = validators;
    }

    public <T> Validator<String> getValidator(Class<T> clazz){
        return (Validator<String>) validators.stream()
                .filter(v -> v.supports(clazz))
                .map(v -> (Validator<String>) v)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(("Validador não encontrado para " + clazz)));
    }
}
