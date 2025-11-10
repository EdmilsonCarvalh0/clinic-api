package com.medicalclinicsystem.clinic_api.domain.model.valueobjects.dto;

import com.medicalclinicsystem.clinic_api.domain.model.valueobjects.Crm;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CrmData(
        @NotBlank(message = "{crm.required}")
        String number,

        @NotBlank(message = "{registration.state.required}")
        @Pattern(regexp = "^[a-zA-Z]{2}+$", message = "{registration.state.invalid}")
        String registrationState
) {
    public CrmData(Crm crm){
        this(crm.getCrmNumber().toString(),
                crm.getRegistrationState().toString());
    }
}
