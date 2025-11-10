package com.medicalclinicsystem.clinic_api.domain.model.valueobjects;


import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto.AddressData;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    private String street;
    private String neighborhood;
    private String cep;
    private String city;
    private String uf;
    private String number;
    private String complement;

    public Address(AddressData dto) {
        this.street = dto.street();
        this.neighborhood = dto.neighborhood();
        this.cep = dto.cep();
        this.city = dto.city();
        this.uf = dto.uf();
        this.number = dto.number();
        this.complement = dto.complement();
    }

    public Address updateInfo(AddressData dto){
        if (dto.street() != null){
            street = dto.street();
        }
        if (dto.neighborhood() != null){
            neighborhood = dto.neighborhood();
        }
        if (dto.cep() != null) {
            cep = dto.cep();
        }
        if (dto.city() != null) {
            city = dto.city();
        }
        if (dto.uf() != null) {
            uf = dto.uf();
        }
        if (dto.number() != null) {
            number = dto.number();
        }
        if (dto.complement() != null) {
            complement = dto.complement();
        }
        return this;
    }
}
