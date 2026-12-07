package ec.edu.espe.JEQualityFootwear.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.List;

public class PromotionCalendar {

    private String branchName;
    private String branchAddress;
    private String contactPhone;
    private int openingHour;
    private int closingHour;
    private List<String> scheduledPromotions;

    private static final DateTimeFormatter DATE_FMT =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    public PromotionCalendar() {
        this("Matriz Calzado Jorge Enriquez",
             "Av. General Enriquez y Abdon Calderon, Sangolqui - Ecuador",
             "0998765432",
             8,
             20);
    }

    public PromotionCalendar(String branchName, String branchAddress, String contactPhone, int openingHour, int closingHour) {
        this.branchName = branchName;
        this.branchAddress = branchAddress;
        this.contactPhone = contactPhone;
        this.openingHour = openingHour;
        this.closingHour = closingHour;
        this.scheduledPromotions = new ArrayList<>();
    }

    public static LocalDate parseStrictDate(String dateStr) {
        if (dateStr == null || dateStr.isBlank()) {
            throw new IllegalArgumentException("La fecha no puede estar vacia.");
        }
        try {
            return LocalDate.parse(dateStr.trim(), DATE_FMT);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Formato invalido: '" + dateStr + "'. Use exactamente dia/mes/anio (ej. 01/12/2026).");
        }
    }

    public static String formatRange(String startDateStr, String endDateStr) {
        LocalDate start = parseStrictDate(startDateStr);
        LocalDate end = parseStrictDate(endDateStr);
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("La fecha de fin (" + endDateStr + ") no puede ser anterior a la fecha de inicio (" + startDateStr + ").");
        }
        return start.format(DATE_FMT) + " - " + end.format(DATE_FMT);
    }


    public void addPromotion(String dateRange, String description, String applicableModels) {
        String entry = "Fechas: [" + dateRange.trim() + "] | Promo: " + description.trim() + " | Modelos: " + applicableModels.trim();
        scheduledPromotions.add(entry);
    }


    public void addPromotion(String startDateStr, String endDateStr, String description, String applicableModels) {
        String range = formatRange(startDateStr, endDateStr);
        String entry = "Fechas: [" + range + "] | Promo: " + description.trim() + " | Modelos: " + applicableModels.trim();
        scheduledPromotions.add(entry);
    }

    public void updatePromotion(int index, String startDateStr, String endDateStr, String description, String applicableModels) {
        if (index < 0 || index >= scheduledPromotions.size()) {
            throw new IndexOutOfBoundsException("Indice de promocion invalido.");
        }
        String range = formatRange(startDateStr, endDateStr);
        String entry = "Fechas: [" + range + "] | Promo: " + description.trim() + " | Modelos: " + applicableModels.trim();
        scheduledPromotions.set(index, entry);
    }

    public void removePromotion(int index) {
        if (index >= 0 && index < scheduledPromotions.size()) {
            scheduledPromotions.remove(index);
        }
    }

    public static String[] parsePromotionEntry(String entry) {
        String startDate = "";
        String endDate = "";
        String promoDesc = entry;
        String models = "";

        try {
            int startBracket = entry.indexOf('[');
            int endBracket = entry.indexOf(']');
            if (startBracket >= 0 && endBracket > startBracket) {
                String range = entry.substring(startBracket + 1, endBracket).trim();
                String[] parts = range.split("-");
                if (parts.length == 2) {
                    startDate = parts[0].trim();
                    endDate = parts[1].trim();
                } else {
                    startDate = range;
                    endDate = range;
                }
            }
            int promoIdx = entry.indexOf("| Promo:");
            int modIdx = entry.indexOf("| Modelos:");
            if (promoIdx >= 0 && modIdx > promoIdx) {
                promoDesc = entry.substring(promoIdx + 8, modIdx).trim();
                models = entry.substring(modIdx + 10).trim();
            }
        } catch (Exception ignored) {}

        return new String[]{startDate, endDate, promoDesc, models};
    }

    public boolean isStoreOpen() {
        int currentHour = LocalTime.now().getHour();
        return currentHour >= openingHour && currentHour < closingHour;
    }

    public String getStoreStatusReport() {
        String status = isStoreOpen() ? "ABIERTA EN ESTE MOMENTO" : "CERRADA (Fuera de horario de atencion)";
        StringBuilder sb = new StringBuilder();
        sb.append("==================================================================\n");
        sb.append("   INFORMACION DE TIENDA Y CALENDARIO DE PROMOCIONES\n");
        sb.append("==================================================================\n");
        sb.append("Sucursal : ").append(branchName).append("\n");
        sb.append("Direccion: ").append(branchAddress).append("\n");
        sb.append("Telefono : ").append(contactPhone).append("\n");
        sb.append(String.format("Horario  : Lunes a Domingo de %02d:00 a %02d:00\n", openingHour, closingHour));
        sb.append("Estado   : ").append(status).append("\n");
        sb.append("------------------------------------------------------------------\n");
        sb.append("PROMOCIONES PROGRAMADAS:\n");
        if (scheduledPromotions == null || scheduledPromotions.isEmpty()) {
            sb.append("  No hay promociones programadas actualmente.\n");
        } else {
            for (int i = 0; i < scheduledPromotions.size(); i++) {
                sb.append("  ").append(i + 1).append(". ").append(scheduledPromotions.get(i)).append("\n");
            }
        }
        sb.append("==================================================================");
        return sb.toString();
    }

    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) {
    if (branchName == null || branchName.trim().isEmpty()) {
        throw new IllegalArgumentException("El nombre de la sucursal no puede estar vacio.");
    }
    this.branchName = branchName;
}
    public String getBranchAddress() { return branchAddress; }
    public void setBranchAddress(String branchAddress) { this.branchAddress = branchAddress; }
    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) {
    if (contactPhone == null || !contactPhone.matches("\\d+")) {
        throw new IllegalArgumentException("El telefono debe contener solo numeros.");
    }
    this.contactPhone = contactPhone;
}
    public int getOpeningHour() { return openingHour; }
    public void setOpeningHour(int openingHour) {
    if (openingHour < 0 || openingHour > 23) {
        throw new IllegalArgumentException("Hora de apertura invalida.");
    }
    this.openingHour = openingHour;
}
    public int getClosingHour() { return closingHour; }
    public void setClosingHour(int closingHour) {
    if (closingHour < 0 || closingHour > 24) {
        throw new IllegalArgumentException("Hora de cierre invalida.");
    }
    this.closingHour = closingHour;
}
    public List<String> getScheduledPromotions() { return scheduledPromotions; }
    public void setScheduledPromotions(List<String> scheduledPromotions) { this.scheduledPromotions = scheduledPromotions; }
@Override
public String toString() {
    return "PromotionCalendar{branchName='" + branchName + "', openingHour=" + openingHour + ", closingHour=" + closingHour + ", contactPhone='" + contactPhone + "'}";
}
}