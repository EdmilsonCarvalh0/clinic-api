package com.medicalclinicsystem.clinic_api.domain.model.valueobjects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class PhoneNumber {

    @Column(name = "phone_number")
    private String number;

    @Override
    public String toString(){
        return number.replaceAll("(\\d{2})(9?\\d{4})(\\d{4})", "($1) $2-$3");
    }
}
