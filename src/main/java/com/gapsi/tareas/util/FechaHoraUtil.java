package com.gapsi.tareas.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class FechaHoraUtil {

    private static final Locale LOCALE_ES = new Locale("es", "PE");
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd-MMM-yy", LOCALE_ES);
    private static final DateTimeFormatter FORMATO_HORA =
            DateTimeFormatter.ofPattern("HH:mm");

    private FechaHoraUtil() {
    }

    public static String formatearFechaActual() {
        String fecha = LocalDateTime.now().format(FORMATO_FECHA).toLowerCase(LOCALE_ES);
        return fecha.replace(".", "");
    }

    public static String formatearHoraActual() {
        return LocalDateTime.now().format(FORMATO_HORA);
    }
}