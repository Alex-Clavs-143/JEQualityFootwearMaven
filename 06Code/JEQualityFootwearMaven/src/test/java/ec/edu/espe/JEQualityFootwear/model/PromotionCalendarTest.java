package ec.edu.espe.JEQualityFootwear.model;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PromotionCalendarTest {

    private PromotionCalendar promotionCalendar;

    public PromotionCalendarTest() {
    }

    @BeforeEach
    public void setUp() {
        promotionCalendar = new PromotionCalendar("Matriz Quito", "Av. Amazonas y Naciones Unidas", "0991234567", 8, 20);
    }

    @Test
    public void testAddPromotion() {
        promotionCalendar.addPromotion("01 al 15 de Noviembre", "20% de descuento", "ZAP-001");
        assertEquals(1, promotionCalendar.getScheduledPromotions().size(), "La promocion debe agregarse correctamente a la lista");
    }

    @Test
    public void testIsStoreOpen() {
        promotionCalendar.setOpeningHour(0);
        promotionCalendar.setClosingHour(24);
        boolean expResult = true;
        boolean result = promotionCalendar.isStoreOpen();
        assertEquals(expResult, result, "La tienda debe reportarse abierta dentro del horario establecido");
    }

    @Test
    public void testGetBranchName() {
        String expResult = "Matriz Quito";
        String result = promotionCalendar.getBranchName();
        assertEquals(expResult, result, "El nombre de la sucursal debe coincidir");
    }

    @Test
    public void testSetBranchName() {
        String branchName = "Sucursal Sur";
        promotionCalendar.setBranchName(branchName);
        assertEquals(branchName, promotionCalendar.getBranchName(), "El nombre de la sucursal debe actualizarse");
    }

    @Test
    public void testGetScheduledPromotions() {
        List<String> result = promotionCalendar.getScheduledPromotions();
        assertNotNull(result, "La lista de promociones no debe ser null");
    }

    @Test
    public void testToString() {
        String result = promotionCalendar.toString();
        assertNotNull(result, "La representacion en texto no debe ser null");
        assertTrue(result.contains("Matriz Quito"), "Debe contener el nombre de la sucursal");
    }

    @Test
    public void testSetNegativeOpeningHourThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            promotionCalendar.setOpeningHour(-1);
        }, "No se debe permitir una hora de apertura negativa");
    }

    @Test
    public void testSetInvalidClosingHourThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            promotionCalendar.setClosingHour(25);
        }, "No se debe permitir una hora de cierre mayor a 24");
    }

    @Test
    public void testSetEmptyBranchNameThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            promotionCalendar.setBranchName("");
        }, "No se debe permitir un nombre de sucursal vacio");
    }

    @Test
    public void testSetInvalidContactPhoneThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            promotionCalendar.setContactPhone("ABC");
        }, "No se debe permitir un telefono con caracteres no numericos");
    }

    @Test
    public void testReplaceProductCodeInPromotions() {
        promotionCalendar.addPromotion("01/12/2026", "31/12/2026", "20% - Navidad", "ZAP-001, ZAP-002");
        int changed = promotionCalendar.replaceProductCodeInPromotions("zap-001", "zap-010");
        assertEquals(1, changed);
        String updated = promotionCalendar.getScheduledPromotions().get(0);
        assertTrue(updated.contains("ZAP-010"));
        assertTrue(updated.contains("ZAP-002"));
        assertFalse(updated.contains("ZAP-001"));
    }

    @Test
    public void testAddPromotionRejectsInvalidFebruaryDate() {
        assertThrows(IllegalArgumentException.class, () -> {
            promotionCalendar.addPromotion("29/02/2026", "05/03/2026", "10% - Prueba", "ZAP-001");
        });
    }

    @Test
    public void testActivePromotionsFiltering() {
        promotionCalendar.addPromotion("01/12/2026", "31/12/2026", "20% - Navidad", "ZAP-001");
        promotionCalendar.addPromotion("01/01/2025", "15/01/2025", "15% - Pasada", "ZAP-002");
        promotionCalendar.addPromotion("01/01/2027", "15/01/2027", "10% - Futura", "ZAP-003");

        java.time.LocalDate dec20 = java.time.LocalDate.of(2026, 12, 20);
        List<String> active = promotionCalendar.getActivePromotionsOn(dec20);
        assertEquals(1, active.size());
        assertTrue(active.get(0).contains("Navidad"));
        assertEquals(20, PromotionCalendar.extractDiscountPercent(active.get(0)));
        assertTrue(PromotionCalendar.isPromotionActiveOn(active.get(0), dec20));
        assertFalse(PromotionCalendar.isPromotionActiveOn(promotionCalendar.getScheduledPromotions().get(1), dec20));
        assertFalse(PromotionCalendar.isPromotionActiveOn(promotionCalendar.getScheduledPromotions().get(2), dec20));
    }
}