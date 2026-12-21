package ec.edu.espe.JEQualityFootwear.model;

import ec.edu.espe.JEQualityFootwear.utils.ValidationUtils;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PromotionCalendar {

    private String branchName;
    private String branchAddress;
    private String contactPhone;
    private int openingHour;
    private int closingHour;
    private List<String> scheduledPromotions;

    public static LocalDate parseStrictDate(String dateStr) {
        return ValidationUtils.parseStrictDate(dateStr);
    }

    public static String formatRange(String startDateStr, String endDateStr) {
        return ValidationUtils.validateDateRange(startDateStr, endDateStr);
    }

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
        String startDate = "-";
        String endDate = "-";
        String promoDesc = entry != null ? entry : "";
        String models = "-";

        if (entry == null) {
            return new String[]{startDate, endDate, promoDesc, models};
        }

        Matcher mDates = Pattern.compile("Fechas:\\s*\\[([^\\]-]+)-([^\\]]+)\\]").matcher(entry);
        if (mDates.find()) {
            startDate = mDates.group(1).trim();
            endDate = mDates.group(2).trim();
        }
        Matcher mPromo = Pattern.compile("Promo:\\s*([^|]+)").matcher(entry);
        if (mPromo.find()) {
            promoDesc = mPromo.group(1).trim();
        }
        int idxM = entry.toUpperCase().indexOf("MODELOS:");
        if (idxM != -1) {
            models = entry.substring(idxM + 8).trim();
        }

        return new String[]{startDate, endDate, promoDesc, models};
    }

        public int getActiveDiscountForProduct(String productId) {
        if (productId == null || productId.trim().isEmpty() || scheduledPromotions == null) {
            return 0;
        }
        String target = productId.trim().toUpperCase();
        LocalDate today = LocalDate.now();
        Pattern pDates = Pattern.compile("Fechas:\\s*\\[(\\d{2}/\\d{2}/\\d{4})\\s*-\\s*(\\d{2}/\\d{2}/\\d{4})\\]");
        Pattern pPct   = Pattern.compile("(\\d{1,2})\\s*%");
        int maxDiscount = 0;

        for (String entry : scheduledPromotions) {
            if (entry == null) continue;
            String upperEntry = entry.toUpperCase();
            int idxModels = upperEntry.indexOf("MODELOS:");
            if (idxModels == -1) continue;
            String modelsPart = upperEntry.substring(idxModels + 8);
            boolean matchesProduct = false;
            for (String token : modelsPart.split("[,;]")) {
                if (token.trim().equals(target)) {
                    matchesProduct = true;
                    break;
                }
            }
            if (!matchesProduct) continue;

            Matcher mDate = pDates.matcher(entry);
            if (mDate.find()) {
                try {
                    LocalDate start = LocalDate.parse(mDate.group(1), ValidationUtils.STRICT_DATE_FORMAT);
                    LocalDate end   = LocalDate.parse(mDate.group(2), ValidationUtils.STRICT_DATE_FORMAT);
                    if (today.isBefore(start) || today.isAfter(end)) {
                        continue;
                    }
                } catch (Exception ignored) {
                    continue;
                }
            }

            Matcher mPct = pPct.matcher(entry);
            if (mPct.find()) {
                int pct = Integer.parseInt(mPct.group(1));
                if (pct > maxDiscount && pct <= 95) {
                    maxDiscount = pct;
                }
            }
        }
        return maxDiscount;
    }

    public String getDiscountStatusLabel(String productId) {
        int pct = getActiveDiscountForProduct(productId);
        return pct > 0 ? (pct + "% ACTIVO") : "Sin descuento";
    }

    public static boolean isPromotionActive(String entry) {
        return isPromotionActiveOn(entry, LocalDate.now());
    }

    public static boolean isPromotionActiveOn(String entry, LocalDate referenceDate) {
        if (entry == null || entry.isBlank() || referenceDate == null) {
            return false;
        }
        String[] parsed = parsePromotionEntry(entry);
        String startStr = parsed[0];
        String endStr = parsed[1];
        if ("-".equals(startStr) || "-".equals(endStr)) {
            return false;
        }
        try {
            LocalDate start = ValidationUtils.parseStrictDate(startStr, "Fecha de inicio");
            LocalDate end = ValidationUtils.parseStrictDate(endStr, "Fecha de fin");
            return !referenceDate.isBefore(start) && !referenceDate.isAfter(end);
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    public List<String> getActivePromotions() {
        return getActivePromotionsOn(LocalDate.now());
    }

    public List<String> getActivePromotionsOn(LocalDate referenceDate) {
        List<String> active = new ArrayList<>();
        if (scheduledPromotions == null) {
            return active;
        }
        for (String entry : scheduledPromotions) {
            if (isPromotionActiveOn(entry, referenceDate)) {
                active.add(entry);
            }
        }
        return active;
    }

    public static int extractDiscountPercent(String entry) {
        if (entry == null) {
            return 0;
        }
        Matcher mPct = Pattern.compile("(\\d{1,2})\\s*%").matcher(entry);
        if (mPct.find()) {
            int pct = Integer.parseInt(mPct.group(1));
            if (pct >= 1 && pct <= 95) {
                return pct;
            }
        }
        return 0;
    }

    public int replaceProductCodeInPromotions(String oldCode, String newCode) {
        if (!ValidationUtils.isNotBlank(oldCode) || !ValidationUtils.isNotBlank(newCode) || scheduledPromotions == null) {
            return 0;
        }
        String oldUpper = oldCode.trim().toUpperCase();
        String newUpper = newCode.trim().toUpperCase();
        if (oldUpper.equals(newUpper)) {
            return 0;
        }
        int updated = 0;
        for (int i = 0; i < scheduledPromotions.size(); i++) {
            String entry = scheduledPromotions.get(i);
            if (entry == null) {
                continue;
            }
            int idxModels = entry.toUpperCase().indexOf("MODELOS:");
            if (idxModels == -1) {
                continue;
            }
            String prefix = entry.substring(0, idxModels + 8);
            String modelsRaw = entry.substring(idxModels + 8);
            String[] tokens = modelsRaw.split("[,;]");
            boolean changed = false;
            List<String> rebuilt = new ArrayList<>();
            for (String token : tokens) {
                String clean = token.trim();
                if (clean.isEmpty()) {
                    continue;
                }
                if (clean.equalsIgnoreCase(oldUpper)) {
                    rebuilt.add(newUpper);
                    changed = true;
                } else {
                    rebuilt.add(clean);
                }
            }
            if (changed) {
                scheduledPromotions.set(i, prefix + " " + String.join(", ", rebuilt));
                updated++;
            }
        }
        return updated;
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