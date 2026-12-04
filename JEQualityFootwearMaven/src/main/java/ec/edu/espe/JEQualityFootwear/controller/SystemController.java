package ec.edu.espe.JEQualityFootwear.controller;

import ec.edu.espe.JEQualityFootwear.model.*;

public class SystemController {

    private static SystemController instance;
    private final Inventory inventory;
    private final SalesManagement salesManagement;
    private final PromotionCalendar promotionCalendar;

    private SystemController() {
        this.inventory = new Inventory();
        this.salesManagement = new SalesManagement(101, 0.05f, 460.0f);
        this.promotionCalendar = new PromotionCalendar("Matriz Quito", "Av. Amazonas y Naciones Unidas", "0998765432", 8, 20);
        MongoDataManager.loadData(inventory, salesManagement, promotionCalendar);
    }

    public static synchronized SystemController getInstance() {
        if (instance == null) {
            instance = new SystemController();
        }
        return instance;
    }

    public void saveAll() {
        MongoDataManager.saveData(inventory, salesManagement, promotionCalendar);
    }

    public String exportInventoryCsv() {
        MongoDataManager.exportInventoryToCsv(inventory);
        return "reporte_inventario.csv";
    }

    public String exportAdminsCsv() {
        MongoDataManager.exportAdminsToCsv(salesManagement);
        return "reporte_administradores.csv";
    }

    public String exportSellersCsv() {
        MongoDataManager.exportSellersToCsv(salesManagement);
        return "reporte_vendedores.csv";
    }

    public String exportCustomersCsv() {
        MongoDataManager.exportCustomersToCsv(salesManagement);
        return "reporte_clientes.csv";
    }

    public String exportInvoicesCsv() {
        MongoDataManager.exportInvoicesToCsv(salesManagement);
        return "reporte_facturas.csv";
    }

    public String exportPromotionsCsv() {
        MongoDataManager.exportPromotionsToCsv(promotionCalendar);
        return "reporte_promociones.csv";
    }

    public void exportAllCsv() {
        MongoDataManager.exportAllToCsv(inventory, salesManagement, promotionCalendar);
    }

    public String exportInventoryPdf() {
        return ec.edu.espe.JEQualityFootwear.utils.PdfReportManager.exportInventoryToPdf(inventory);
    }

    public String exportAdminsPdf() {
        return ec.edu.espe.JEQualityFootwear.utils.PdfReportManager.exportAdminsToPdf(salesManagement);
    }

    public String exportSellersPdf() {
        return ec.edu.espe.JEQualityFootwear.utils.PdfReportManager.exportSellersToPdf(salesManagement);
    }

    public String exportCustomersPdf() {
        return ec.edu.espe.JEQualityFootwear.utils.PdfReportManager.exportCustomersToPdf(salesManagement);
    }

    public String exportInvoicesPdf() {
        return ec.edu.espe.JEQualityFootwear.utils.PdfReportManager.exportInvoicesToPdf(salesManagement);
    }

    public String exportPromotionsPdf() {
        return ec.edu.espe.JEQualityFootwear.utils.PdfReportManager.exportPromotionsToPdf(promotionCalendar);
    }

    public void exportAllPdf() {
        ec.edu.espe.JEQualityFootwear.utils.PdfReportManager.exportAllToPdf(inventory, salesManagement, promotionCalendar);
    }

    public Inventory getInventory() {
        return inventory;
    }

    public SalesManagement getSalesManagement() {
        return salesManagement;
    }

    public PromotionCalendar getPromotionCalendar() {
        return promotionCalendar;
    }

    public static boolean isValidEcuadorIdOrRuc(String id) {
        if (id == null || !id.matches("\\d+")) return false;
        if (id.length() == 10) return true;
        return id.length() == 13 && id.endsWith("001");
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{10}");
    }
}