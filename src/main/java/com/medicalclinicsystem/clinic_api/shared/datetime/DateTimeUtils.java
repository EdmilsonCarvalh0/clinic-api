package com.medicalclinicsystem.clinic_api.shared.datetime;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public final class DateTimeUtils {
    private DateTimeUtils() {}

    public static LocalDate parseDate(String date){
        return LocalDate.parse(date, DateTimePatterns.DATE_FORMATTER);
    }

    public static LocalTime parseTime(String time){
        return LocalTime.parse(time, DateTimePatterns.TIME_FORMATTER);
    }

    public static String formatDate(LocalDate date){
        return date.format(DateTimePatterns.DATE_FORMATTER);
    }

    public static LocalDateTime toDateTime(String date, String time){
        return LocalDateTime.of(parseDate(date), parseTime(time));
    }

    public static String formatDate(LocalDateTime dateTime){
        return dateTime.toLocalDate().format(DateTimePatterns.DATE_FORMATTER);
    }

    public static String formatTime(LocalDateTime dateTime){
        return dateTime.toLocalTime().format(DateTimePatterns.TIME_FORMATTER);
    }
}
