package com.medicalclinicsystem.clinic_api.domain.model.valueobjects;

import com.medicalclinicsystem.clinic_api.application.validator.ValidatorFactory;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@NoArgsConstructor(force = true)
@AllArgsConstructor
@Embeddable
public class Cpf {

    @Column(name = "cpf")
    private final Long number;


    public Cpf(String cpfNumber, ValidatorFactory factory){
        var cpf = cpfNumber.trim();

        var normalized = new ArrayList<String>(List.of(cpfNumber));
        var validator = factory.getValidator(Cpf.class);

        validator.validate(normalized);

        this.number = Long.parseLong(cpf);
    }

    @Override
    public String toString(){
        return this.number.toString()
                .replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
    }
}