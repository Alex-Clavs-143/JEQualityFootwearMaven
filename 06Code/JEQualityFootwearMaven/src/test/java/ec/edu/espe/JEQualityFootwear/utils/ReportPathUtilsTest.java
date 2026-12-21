package ec.edu.espe.JEQualityFootwear.utils;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReportPathUtilsTest {

    @Test
    public void testReportDirectoriesStructure() throws Exception {
        Path base = ReportPathUtils.getBaseReportsDirectory();
        Path pdfDir = ReportPathUtils.getPdfDirectory();
        Path csvDir = ReportPathUtils.getCsvDirectory();

        assertTrue(Files.isDirectory(base));
        assertTrue(Files.isDirectory(pdfDir));
        assertTrue(Files.isDirectory(csvDir));
        assertEquals("Reportes_JEQualityFootwear", base.getFileName().toString());
        assertEquals("PDF", pdfDir.getFileName().toString());
        assertEquals("CSV", csvDir.getFileName().toString());
        assertEquals(base, pdfDir.getParent());
        assertEquals(base, csvDir.getParent());

        Path pdfFile = ReportPathUtils.getPdfReportPath("reporte_test.pdf");
        Path csvFile = ReportPathUtils.getCsvReportPath("reporte_test.csv");
        assertEquals(pdfDir, pdfFile.getParent());
        assertEquals(csvDir, csvFile.getParent());
    }
}
