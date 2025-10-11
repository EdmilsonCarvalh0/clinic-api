package com.medicalclinicsystem.clinic_api.domain.model.valueobjects;

import com.medicalclinicsystem.clinic_api.application.validator.ValidatorFactory;
import com.medicalclinicsystem.clinic_api.shared.datetime.DateTimePatterns;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Embeddable
@AllArgsConstructor
@NoArgsConstructor(force = true)
public class AppointmentDateTime {

    @Column(name = "date_time")
    private LocalDateTime localDateTime;

    public AppointmentDateTime(String dateContent, String timeContent, ValidatorFactory validatorFactory){
        var date = dateContent.trim();
        var time = timeContent.trim();

        var normalized = new ArrayList<String>(List.of(date, time));
        var factory = validatorFactory.getValidator(AppointmentDateTime.class);

        factory.validate(normalized);

        var localDate = LocalDate.parse(date, DateTimePatterns.DATE_FORMATTER);
        var localTime = LocalTime.parse(time, DateTimePatterns.TIME_FORMATTER);

        this.localDateTime = LocalDateTime.of(localDate, localTime);
    }
}
