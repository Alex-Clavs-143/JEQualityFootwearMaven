package ec.edu.espe.JEQualityFootwear.utils;

import java.time.LocalDate;
import java.time.Year;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public final class ValidationUtils {

    private static final String[] SPANISH_MONTHS = {
        "enero", "febrero", "marzo", "abril", "mayo", "junio",
        "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"
    };

    public static final DateTimeFormatter STRICT_DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private ValidationUtils() {
    }

    public static boolean isNotBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.trim().matches("\\d{10}");
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.trim().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public static boolean isValidEcuadorIdOrRuc(String input) {
        if (input == null) {
            return false;
        }
        String clean = input.trim();
        if (clean.matches("\\d{10}")) {
            return true;
        }
        return clean.matches("\\d{13}") && clean.endsWith("001");
    }

    public static LocalDate parseStrictDate(String dateStr) {
        return parseStrictDate(dateStr, "La fecha");
    }

    public static LocalDate parseStrictDate(String dateStr, String fieldLabel) {
        String label = isNotBlank(fieldLabel) ? fieldLabel.trim() : "La fecha";
        if (!isNotBlank(dateStr)) {
            throw new IllegalArgumentException(label + " no puede estar vacia. Use el formato dd/MM/yyyy (ej. 28/02/2026).");
        }
        String clean = dateStr.trim();
        if (!clean.matches("\\d{2}/\\d{2}/\\d{4}")) {
            throw new IllegalArgumentException(label + " '" + clean
                    + "' tiene formato invalido. Use exactamente dia/mes/anio con 2 digitos para dia y mes (ej. 05/02/2026).");
        }

        String[] parts = clean.split("/");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        if (year < 1900 || year > 2100) {
            throw new IllegalArgumentException(label + " tiene un anio fuera de rango (" + year + "). Ingrese un anio entre 1900 y 2100.");
        }
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException(label + " tiene un mes invalido (" + parts[1] + "). El mes debe estar entre 01 y 12.");
        }

        int maxDays = YearMonth.of(year, month).lengthOfMonth();
        String monthName = SPANISH_MONTHS[month - 1];
        if (day < 1 || day > maxDays) {
            if (month == 2) {
                boolean leap = Year.isLeap(year);
                String leapInfo = leap
                        ? year + " es anio bisiesto, por lo que febrero tiene 29 dias."
                        : year + " no es anio bisiesto, por lo que febrero solo tiene 28 dias.";
                throw new IllegalArgumentException(label + " invalida (" + clean + "): "
                        + capitalize(monthName) + " de " + year + " no tiene dia " + day + ". " + leapInfo);
            }
            throw new IllegalArgumentException(label + " invalida (" + clean + "): "
                    + capitalize(monthName) + " solo tiene " + maxDays + " dias (se ingreso dia " + day + ").");
        }

        try {
            return LocalDate.parse(clean, STRICT_DATE_FORMAT);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException(label + " invalida: '" + clean + "'. Verifique dia, mes y anio (dd/MM/yyyy).");
        }
    }

    public static String validateDateRange(String startDateStr, String endDateStr) {
        LocalDate start = parseStrictDate(startDateStr, "Fecha de inicio");
        LocalDate end = parseStrictDate(endDateStr, "Fecha de fin");
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("La fecha de fin (" + end.format(STRICT_DATE_FORMAT)
                    + ") no puede ser anterior a la fecha de inicio (" + start.format(STRICT_DATE_FORMAT) + ").");
        }
        return start.format(STRICT_DATE_FORMAT) + " - " + end.format(STRICT_DATE_FORMAT);
    }

    private static String capitalize(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }
}