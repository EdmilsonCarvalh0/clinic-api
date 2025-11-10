package com.medicalclinicsystem.clinic_api.application.validator;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto.CrmData;
import com.medicalclinicsystem.clinic_api.shared.constants.ErrorMessages;
import com.medicalclinicsystem.clinic_api.shared.exceptions.InvalidInputException;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.RegistrationState;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Crm;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.regex.Pattern;

@NoArgsConstructor
@Component
public class CrmValidator implements Validator<CrmData>{

    private static final String CRM_NUMBER_REGEX = "^\\d{4,6}$";
    private static final Pattern CRM_NUMBER_PATTERN = Pattern.compile(CRM_NUMBER_REGEX, Pattern.CASE_INSENSITIVE);

    @Override
    public void validate(CrmData data) {

        checkPatternNumber(data.number());
        checkRegistrationState(data.registrationState());
    }

    @Override
    public boolean supports(Class<?> clazz){
        return Crm.class.equals(clazz);
    }

    private void checkPatternNumber(String number){
        if (!CRM_NUMBER_PATTERN.matcher(number).matches()){
            throw new InvalidInputException(Crm.class.getSimpleName().toUpperCase(), ErrorMessages.INVALID_CRM_NUMBER);
        }
    }

    private void checkRegistrationState(String registrationState){
        var isValid = Arrays.stream(RegistrationState.values())
                .anyMatch(s -> s.name().equalsIgnoreCase(registrationState));

        if (!isValid){
            throw new InvalidInputException("Estado de Registro", ErrorMessages.INVALID_REGISTRATION_STATE);
        }
    }
}
