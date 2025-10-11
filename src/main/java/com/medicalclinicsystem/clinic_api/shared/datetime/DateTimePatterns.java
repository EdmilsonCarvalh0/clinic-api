package com.medicalclinicsystem.clinic_api.shared.datetime;

import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public final class DateTimePatterns {
    private DateTimePatterns() {}

    public static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    public static final DateTimeFormatter TIME_FORMATTER =
            DateTimeFormatter.ofPattern("HH:mm").withResolverStyle(ResolverStyle.STRICT);
}