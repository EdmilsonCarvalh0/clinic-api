package com.medicalclinicsystem.clinic_api.application.validator;

import com.medicalclinicsystem.clinic_api.shared.constants.ErrorMessages;
import com.medicalclinicsystem.clinic_api.shared.exceptions.InvalidInputException;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Cpf;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.regex.Pattern;

@NoArgsConstructor
@Component
class CpfValidator implements Validator<String> {

    public static final String CPF_REGEX = "^\\d{11}$";
    public static final Pattern CPF_NUMBER_PATTERN = Pattern.compile(CPF_REGEX);

    @Override
    public void validate(ArrayList<String> cpfNumber){
        var number = cpfNumber.get(0);

        if (!checkPatternNumber(number) || !applyValidationCalculation(number)){
            throw new InvalidInputException(Cpf.class.getSimpleName().toUpperCase(), ErrorMessages.INVALID_CPF);
        }
    }

    @Override
    public boolean supports(Class<?> clazz) { return Cpf.class.equals(clazz); }

    private boolean checkPatternNumber(String cpfNumber){
        return CPF_NUMBER_PATTERN.matcher(cpfNumber).matches();
    }

    private boolean applyValidationCalculation(String cpfNumber){
        /* O cálculo de validação do CPF é bem direto.
        Ele funciona através de pesos associados a cada número e uma divisão pelo
        número primo 11 ao final. */

        int weight = 10;
        int numberOfCheckDigits = 2;

        while (numberOfCheckDigits > 0){
            var powerfulSum = calculatePowerfulSum(cpfNumber, weight);
            int divisionModule = powerfulSum % 11;
            int rest = 11 - divisionModule;

            var isValid = apllyRule(cpfNumber, rest, cpfNumber.length()- numberOfCheckDigits);
            if(!isValid) return false;

            numberOfCheckDigits--;
            weight++;
        }

        return true;
    }

    private int calculatePowerfulSum(String cpf, int weight){
        int sum = 0;
        int limitPosition = weight-2;

        for (int i = 0; i <= limitPosition; i++){
            int digit = cpf.charAt(i) - '0';
            sum += digit * weight;
            weight--;
        }

        return sum;
    }

    private boolean apllyRule(String cpf ,int rest, int checkDigitPosition){
        if (rest >= 10) rest = 0;
        return rest == cpf.charAt(checkDigitPosition) - '0';
    }
}
