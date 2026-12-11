package ec.edu.espe.JEQualityFootwear.utils;

public final class ValidationUtils {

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
}