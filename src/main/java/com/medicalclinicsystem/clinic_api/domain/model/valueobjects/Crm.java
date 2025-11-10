package com.medicalclinicsystem.clinic_api.domain.model.valueobjects;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.enums.RegistrationState;
import com.medicalclinicsystem.clinic_api.application.validator.ValidatorFactory;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Getter
@NoArgsConstructor(force = true)
@AllArgsConstructor
@Embeddable
public class Crm {

    @Column(name = "crm_number")
    private final Integer crmNumber;

    @Column(name = "registration_state")
    @Enumerated(EnumType.STRING)
    private final RegistrationState registrationState;


    public Crm(String numberContent, String contentOfRegistrationState){
//        var number = numberContent.trim();
//        var state = contentOfRegistrationState.trim();
//
//        var normalized = new ArrayList<>(List.of(numberContent, contentOfRegistrationState));
//        var validator = factory.getValidator(Crm.class);
//
//        validator.validate(normalized);

        this.crmNumber = Integer.parseInt(numberContent);
        this.registrationState = RegistrationState.valueOf(contentOfRegistrationState.toUpperCase());
    }

    @Override
    public String toString(){
        return crmNumber + "/" +registrationState.name();
    }
}
