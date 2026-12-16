package ec.edu.espe.JEQualityFootwear.controller;

import ec.edu.espe.JEQualityFootwear.model.PromotionCalendar;
import ec.edu.espe.JEQualityFootwear.utils.ValidationUtils;

public class PromotionController {

    private final SystemController systemController;

    public PromotionController(SystemController systemController) {
        this.systemController = systemController;
    }

    public void savePromotion(Integer editIndex, String startDateStr, String endDateStr,
                              String description, String applicableModels, String actor) {
        if (!ValidationUtils.isNotBlank(description)) {
            throw new IllegalArgumentException("La descripcion de la promocion es obligatoria.");
        }
        if (!ValidationUtils.isNotBlank(applicableModels)) {
            throw new IllegalArgumentException("Seleccione o ingrese al menos un codigo de producto.");
        }

        PromotionCalendar calendar = systemController.getPromotionCalendar();
        if (editIndex != null && editIndex >= 0 && editIndex < calendar.getScheduledPromotions().size()) {
            calendar.updatePromotion(editIndex, startDateStr, endDateStr, description.trim(), applicableModels.trim());
            systemController.registerAuditEvent("EDICION_PROMOCION", "Promociones", actor,
                    "Promocion actualizada: " + description.trim());
        } else {
            calendar.addPromotion(startDateStr, endDateStr, description.trim(), applicableModels.trim());
            systemController.registerAuditEvent("NUEVA_PROMOCION", "Promociones", actor,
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
        systemController.registerAuditEvent("ELIMINACION_PROMOCION", "Promociones", actor,
                "Promocion eliminada: " + removed);
        systemController.saveAll();
    }
}