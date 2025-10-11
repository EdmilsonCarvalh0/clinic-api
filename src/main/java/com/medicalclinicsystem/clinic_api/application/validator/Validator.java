package com.medicalclinicsystem.clinic_api.application.validator;

import java.util.ArrayList;

public interface Validator<T> {
    void validate(ArrayList<T> value);
    boolean supports(Class<?> clazz);
}
