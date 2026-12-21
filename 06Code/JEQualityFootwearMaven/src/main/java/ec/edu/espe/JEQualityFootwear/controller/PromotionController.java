package ec.edu.espe.JEQualityFootwear.controller;

import ec.edu.espe.JEQualityFootwear.model.PromotionCalendar;
import ec.edu.espe.JEQualityFootwear.utils.ValidationUtils;

public class PromotionController {

    private final SystemController systemController;

    public PromotionController(SystemController systemController) {
        this.systemController = systemController;
    }

    public void savePromotion(Integer editIndex, String startDateStr, String endDateStr,
                              String description, int discountPercent, String applicableModels, String actor) {
        if (!ValidationUtils.isNotBlank(description)) {
            throw new IllegalArgumentException("Ingrese una descripcion para la promocion.");
        }
        if (discountPercent < 1 || discountPercent > 90) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 1% y 90%.");
        }
        String cleanDesc = description.trim().replace("|", "-").replaceFirst("^\\d{1,2}\\s*%\\s*-\\s*", "").trim();
        if (!ValidationUtils.isNotBlank(cleanDesc)) {
            throw new IllegalArgumentException("Ingrese un texto descriptivo valido para la promocion.");
        }
        String formattedDesc = discountPercent + "% - " + cleanDesc;
        savePromotion(editIndex, startDateStr, endDateStr, formattedDesc, applicableModels, actor);
    }

    public void savePromotion(Integer editIndex, String startDateStr, String endDateStr,
                              String description, String applicableModels, String actor) {
        if (!ValidationUtils.isNotBlank(description)) {
            throw new IllegalArgumentException("La descripcion de la promocion es obligatoria.");
        }
        if (!ValidationUtils.isNotBlank(applicableModels)) {
            throw new IllegalArgumentException("Seleccione o ingrese al menos un codigo de producto.");
        }
        // Strict calendar validation (28/29 Feb leap years, 30/31-day months, start <= end)
        ValidationUtils.validateDateRange(startDateStr, endDateStr);

        PromotionCalendar calendar = systemController.getPromotionCalendar();
        String safeActor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        if (editIndex != null && editIndex >= 0 && editIndex < calendar.getScheduledPromotions().size()) {
            calendar.updatePromotion(editIndex, startDateStr, endDateStr, description.trim(), applicableModels.trim());
            systemController.registerAuditEvent("EDICION_PROMOCION", "Promociones", safeActor,
                    "Promocion actualizada: " + description.trim());
        } else {
            calendar.addPromotion(startDateStr, endDateStr, description.trim(), applicableModels.trim());
            systemController.registerAuditEvent("NUEVA_PROMOCION", "Promociones", safeActor,
                    "Promocion creada: " + description.trim());
        }
        systemController.saveAll();
    }

    public void removePromotion(int index, String actor) {
        PromotionCalendar calendar = systemController.getPromotionCalendar();
        if (index < 0 || index >= calendar.getScheduledPromotions().size()) {
            throw new IllegalArgumentException("Seleccione una promocion valida.");
        }
        String removed = calendar.getScheduledPromotions().get(index);
        calendar.removePromotion(index);
        String safeActor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        systemController.registerAuditEvent("ELIMINACION_PROMOCION", "Promociones", safeActor,
                "Promocion eliminada: " + removed);
        systemController.saveAll();
    }
}