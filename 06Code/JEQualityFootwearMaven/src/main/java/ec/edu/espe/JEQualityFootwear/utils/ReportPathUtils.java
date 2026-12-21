package ec.edu.espe.JEQualityFootwear.utils;

import java.awt.Component;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileSystemView;

public final class ReportPathUtils {

    private static final String ROOT_FOLDER_NAME = "Reportes_JEQualityFootwear";
    private static final String PDF_FOLDER_NAME = "PDF";
    private static final String CSV_FOLDER_NAME = "CSV";

    private ReportPathUtils() {
    }

    public static Path resolveDesktopDirectory() {
        String os = System.getProperty("os.name", "").toLowerCase();
        String userHome = System.getProperty("user.home", ".");
        Path homePath = Path.of(userHome);

        // On Windows, FileSystemView resolves the real Desktop even if redirected (e.g. OneDrive / Escritorio)
        if (os.contains("win")) {
            try {
                File winDesktop = FileSystemView.getFileSystemView().getHomeDirectory();
                if (winDesktop != null && winDesktop.isDirectory()) {
                    return winDesktop.toPath();
                }
            } catch (Exception ignored) {
            }
        }

        Path desktop = homePath.resolve("Desktop");
        if (Files.isDirectory(desktop)) {
            return desktop;
        }
        Path escritorio = homePath.resolve("Escritorio");
        if (Files.isDirectory(escritorio)) {
            return escritorio;
        }
        return homePath;
    }

    public static Path getBaseReportsDirectory() throws IOException {
        Path base = resolveDesktopDirectory().resolve(ROOT_FOLDER_NAME);
        Files.createDirectories(base);
        return base;
    }

    public static Path getPdfDirectory() throws IOException {
        Path dir = getBaseReportsDirectory().resolve(PDF_FOLDER_NAME);
        Files.createDirectories(dir);
        return dir;
    }

    public static Path getCsvDirectory() throws IOException {
        Path dir = getBaseReportsDirectory().resolve(CSV_FOLDER_NAME);
        Files.createDirectories(dir);
        return dir;
    }

    public static Path getPdfReportPath(String fileName) throws IOException {
        return getPdfDirectory().resolve(fileName);
    }

    public static Path getCsvReportPath(String fileName) throws IOException {
        return getCsvDirectory().resolve(fileName);
    }

    public static void notifyAndOfferOpenFolder(Component parent, String message, String title, Path folderToOpen) {
        UiThemeUtils.applyWineOptionPaneTheme();
        Object[] options = {"Abrir carpeta", "Aceptar"};
        int choice = JOptionPane.showOptionDialog(
                parent,
                message + "\n\nUbicacion:\n" + folderToOpen.toAbsolutePath(),
                title,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[1]
        );
        if (choice == JOptionPane.YES_OPTION && Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().open(folderToOpen.toFile());
            } catch (IOException ex) {
                UiThemeUtils.showStyledDialog(parent,
                        "El archivo se guardo correctamente, pero no se pudo abrir la carpeta automaticamente:\n"
                                + folderToOpen.toAbsolutePath(),
                        "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}
