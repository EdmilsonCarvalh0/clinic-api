package com.medicalclinicsystem.clinic_api.domain.model.valueobjects;


import com.medicalclinicsystem.clinic_api.application.validator.ValidatorFactory;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class Email {

    @Column(name = "email")
    private String content;

    public Email(String emailContent, ValidatorFactory factory){
        var email = emailContent.trim();

        var normalized = new ArrayList<>(List.of(email));
        var validator = factory.getValidator(Email.class);

        validator.validate(normalized);

        this.content = email;
    }

    @Override
    public String toString(){
        return this.content;
    }
}
