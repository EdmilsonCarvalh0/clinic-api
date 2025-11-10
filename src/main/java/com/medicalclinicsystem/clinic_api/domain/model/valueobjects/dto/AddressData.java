package com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Address;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record AddressData(
        @NotBlank(message = "{street.required}")
        String street,

        @NotBlank(message = "{neighborhood.required}")
        String neighborhood,

        @NotBlank(message = "{cep.required}")
        @Pattern(regexp = "\\d{8}", message = "{cep.invalid}")
        String cep,

        @NotBlank(message = "{city.required}")
        String city,

        @NotBlank(message = "{uf.required}")
        String uf,

        String number,
        String complement
) {
        public AddressData(Address address){
                this(address.getStreet(),
                        address.getNeighborhood(),
                        address.getCep(),
                        address.getCity(),
                        address.getUf(),
                        address.getNumber(),
                        address.getComplement());
        }
}