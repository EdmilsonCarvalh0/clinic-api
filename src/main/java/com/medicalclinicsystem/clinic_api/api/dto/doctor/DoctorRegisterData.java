package com.medicalclinicsystem.clinic_api.api.dto.doctor;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto.AddressData;
import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto.CrmData;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record DoctorRegisterData(
        @NotBlank(message = "{name.required}")
        String name,

        @NotBlank(message = "{email.required}")
        @Email
        String email,

        @Valid
        CrmData crm,

        @NotBlank(message = "{phone.number.required}")
        @Pattern(regexp = "\\d{10,11}", message = "{phone.number.invalid}")
        String phoneNumber,

        @NotBlank(message = "{specialty.required}")
        String specialty,

        @NotNull
        @Valid
        AddressData address
) {
}
