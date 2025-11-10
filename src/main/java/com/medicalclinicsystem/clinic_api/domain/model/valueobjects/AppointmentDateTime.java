package com.medicalclinicsystem.clinic_api.domain.model.valueobjects;

import com.medicalclinicsystem.clinic_api.shared.datetime.DateTimeUtils;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Getter
@Embeddable
@AllArgsConstructor
@NoArgsConstructor(force = true)
public class AppointmentDateTime {

    @Column(name = "date_time")
    private LocalDateTime localDateTime;

    public AppointmentDateTime(String dateContent, String timeContent){
//        var date = dateContent.trim();
//        var time = timeContent.trim();
//
//        var normalized = new ArrayList<String>(List.of(date, time));
////        var factory = validatorFactory.getValidator(AppointmentDateTime.class);
////
////        factory.validate(normalized);

        var localDate = DateTimeUtils.parseDate(dateContent);
        var localTime = DateTimeUtils.parseTime(timeContent);

        this.localDateTime = LocalDateTime.of(localDate, localTime);
    }
}
