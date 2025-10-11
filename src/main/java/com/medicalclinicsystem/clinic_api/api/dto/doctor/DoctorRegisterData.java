package com.medicalclinicsystem.clinic_api.api.dto.doctor;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.DataAddress;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record DoctorRegisterData(
        @NotBlank(message = "{name.required}")
        String name,

        @NotBlank(message = "{email.required}")
        @Email
        String email,

        @NotBlank(message = "{phone.number.required}")
        @Pattern(regexp = "\\d{10,11}", message = "{phone.number.invalid}")
        String phoneNumber,

        @NotBlank(message = "{crm.required}")
        @Pattern(regexp = "\\d{4,6}", message = "{crm.invalid}")
        String crmNumber,

        @NotBlank(message = "{registration.state.required}")
        @Pattern(regexp = "^[a-zA-Z]{2}+$", message = "{registration.state.invalid}")
        String registrationState,

        @NotBlank(message = "{specialty.required}")
        String specialty,

        @NotNull
        @Valid
        DataAddress address
) {
}
