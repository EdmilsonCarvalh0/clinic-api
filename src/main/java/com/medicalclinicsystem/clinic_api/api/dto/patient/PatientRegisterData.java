package com.medicalclinicsystem.clinic_api.api.dto.patient;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto.AddressData;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record PatientRegisterData (
        @NotBlank(message = "{name.required}")
        String name,

        @Email
        @NotBlank(message = "{email.required}")
        String email,

        @NotBlank(message = "{phone.number.required}")
        @Pattern(regexp = "\\d{10,11}", message = "{phone.number.invalid}")
        String phoneNumber,

        @NotBlank(message = "{cpf.required}")
        @Pattern(regexp = "\\d{11}", message = "{cpf.invalid}")
        String cpf,

        @NotBlank(message = "{date.of.birth.required}")
        @Pattern(regexp = "^\\d{2}/\\d{2}/\\d{4}$", message = "{date.of.birth.invalid}")
        String dateOfBirth,

        @NotNull
        @Valid
        AddressData address
) {
}
