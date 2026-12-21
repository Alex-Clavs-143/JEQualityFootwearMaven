package ec.edu.espe.JEQualityFootwear.utils;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidationUtilsTest {

    @Test
    public void testFebruaryNonLeapYear() {
        assertEquals(LocalDate.of(2026, 2, 28), ValidationUtils.parseStrictDate("28/02/2026"));

        IllegalArgumentException ex29 = assertThrows(IllegalArgumentException.class,
                () -> ValidationUtils.parseStrictDate("29/02/2026", "Fecha de inicio"));
        assertTrue(ex29.getMessage().toLowerCase().contains("bisiesto"));
        assertTrue(ex29.getMessage().contains("28"));

        assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parseStrictDate("30/02/2026"));
        assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parseStrictDate("31/02/2026"));
    }

    @Test
    public void testFebruaryLeapYear() {
        assertEquals(LocalDate.of(2024, 2, 29), ValidationUtils.parseStrictDate("29/02/2024"));
        assertEquals(LocalDate.of(2028, 2, 29), ValidationUtils.parseStrictDate("29/02/2028"));

        IllegalArgumentException ex30 = assertThrows(IllegalArgumentException.class,
                () -> ValidationUtils.parseStrictDate("30/02/2024", "Fecha de fin"));
        assertTrue(ex30.getMessage().contains("29"));
    }

    @Test
    public void testThirtyDayMonths() {
        assertEquals(LocalDate.of(2026, 4, 30), ValidationUtils.parseStrictDate("30/04/2026"));
        assertEquals(LocalDate.of(2026, 6, 30), ValidationUtils.parseStrictDate("30/06/2026"));
        assertEquals(LocalDate.of(2026, 9, 30), ValidationUtils.parseStrictDate("30/09/2026"));
        assertEquals(LocalDate.of(2026, 11, 30), ValidationUtils.parseStrictDate("30/11/2026"));

        IllegalArgumentException exApr = assertThrows(IllegalArgumentException.class,
                () -> ValidationUtils.parseStrictDate("31/04/2026", "Fecha de inicio"));
        assertTrue(exApr.getMessage().contains("30"));
        assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parseStrictDate("31/06/2026"));
        assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parseStrictDate("31/09/2026"));
        assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parseStrictDate("31/11/2026"));
    }

    @Test
    public void testThirtyOneDayMonths() {
        assertEquals(LocalDate.of(2026, 1, 31), ValidationUtils.parseStrictDate("31/01/2026"));
        assertEquals(LocalDate.of(2026, 3, 31), ValidationUtils.parseStrictDate("31/03/2026"));
        assertEquals(LocalDate.of(2026, 5, 31), ValidationUtils.parseStrictDate("31/05/2026"));
        assertEquals(LocalDate.of(2026, 7, 31), ValidationUtils.parseStrictDate("31/07/2026"));
        assertEquals(LocalDate.of(2026, 8, 31), ValidationUtils.parseStrictDate("31/08/2026"));
        assertEquals(LocalDate.of(2026, 10, 31), ValidationUtils.parseStrictDate("31/10/2026"));
        assertEquals(LocalDate.of(2026, 12, 31), ValidationUtils.parseStrictDate("31/12/2026"));
        assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parseStrictDate("32/01/2026"));
    }

    @Test
    public void testInvalidMonthFormatAndRange() {
        assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parseStrictDate("10/13/2026"));
        assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parseStrictDate("10/00/2026"));
        assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parseStrictDate("1/2/2026"));
        assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parseStrictDate("   "));

        assertEquals("01/02/2026 - 28/02/2026", ValidationUtils.validateDateRange("01/02/2026", "28/02/2026"));
        assertThrows(IllegalArgumentException.class, () -> ValidationUtils.validateDateRange("28/02/2026", "01/02/2026"));
    }
}
