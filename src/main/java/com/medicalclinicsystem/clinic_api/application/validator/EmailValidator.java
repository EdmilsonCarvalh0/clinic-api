package com.medicalclinicsystem.clinic_api.application.validator;

import com.medicalclinicsystem.clinic_api.shared.constants.ErrorMessages;
import com.medicalclinicsystem.clinic_api.shared.exceptions.InvalidInputException;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Email;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.regex.Pattern;

@NoArgsConstructor
@Component
class EmailValidator implements Validator<String> {

    // Revisar regex
    private static final String EMAIL_REGEX = "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX, Pattern.CASE_INSENSITIVE);

    @Override
    public void validate(ArrayList<String> email){
        // String regex = "^[a-zA-Z0-9._-]+@[a-z0-9]+\\.[a-z]+(\\.[a-z]+)?$";
        if (EMAIL_PATTERN.matcher(email.get(0)).matches()){
            throw new InvalidInputException(Email.class.getSimpleName().toUpperCase(), ErrorMessages.INVALID_EMAIL);
        }
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return Email.class.equals(clazz);
    }
}
