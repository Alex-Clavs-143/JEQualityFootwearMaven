package ec.edu.espe.JEQualityFootwear.controller;

import ec.edu.espe.JEQualityFootwear.model.*;
import ec.edu.espe.JEQualityFootwear.utils.PdfReportManager;
import ec.edu.espe.JEQualityFootwear.utils.ValidationUtils;
import java.util.List;
import java.util.UUID;

public class SystemController {

    private static SystemController instance;
    private final Inventory inventory;
    private final SalesManagement salesManagement;
    private final PromotionCalendar promotionCalendar;
    private final List<Category> categories;
    private final List<AuditLog> auditLogs;
    private final List<CustomerFeedback> customerFeedbacks;

    private final AuthController authController;
    private final InventoryController inventoryController;
    private final SalesController salesController;
    private final StaffAndCustomerController staffAndCustomerController;
    private final PromotionController promotionController;

    private SystemController() {
        this.inventory = new Inventory();
        this.salesManagement = new SalesManagement(101, 0.05f, 460.0f);
        this.promotionCalendar = new PromotionCalendar("Matriz Quito", "Av. Amazonas y Naciones Unidas", "0998765432", 8, 20);
        MongoDataManager.loadData(inventory, salesManagement, promotionCalendar);
        this.categories = MongoDataManager.loadCategories();
        this.auditLogs = MongoDataManager.loadAuditLogs();
        this.customerFeedbacks = MongoDataManager.loadCustomerFeedback();

        this.authController = new AuthController(this);
        this.inventoryController = new InventoryController(this);
        this.salesController = new SalesController(this);
        this.staffAndCustomerController = new StaffAndCustomerController(this);
        this.promotionController = new PromotionController(this);
    }

    public static synchronized SystemController getInstance() {
        if (instance == null) {
            instance = new SystemController();
        }
        return instance;
    }

    public void saveAll() {
        MongoDataManager.saveData(inventory, salesManagement, promotionCalendar);
        MongoDataManager.saveCategories(categories);
    }

    public AuthController getAuthController() { return authController; }
    public InventoryController getInventoryController() { return inventoryController; }
    public SalesController getSalesController() { return salesController; }
    public StaffAndCustomerController getStaffAndCustomerController() { return staffAndCustomerController; }
    public PromotionController getPromotionController() { return promotionController; }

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
        exportCategoriesCsv();
        exportStockMovementsCsv();
        exportPayrollCsv();
        exportCashMovementsCsv();
        exportAuditLogsCsv();
        exportCustomerReviewsCsv();
    }

    public String exportInventoryPdf() { return PdfReportManager.exportInventoryToPdf(inventory); }
    public String exportAdminsPdf() { return PdfReportManager.exportAdminsToPdf(salesManagement); }
    public String exportSellersPdf() { return PdfReportManager.exportSellersToPdf(salesManagement); }
    public String exportCustomersPdf() { return PdfReportManager.exportCustomersToPdf(salesManagement); }
    public String exportInvoicesPdf() { return PdfReportManager.exportInvoicesToPdf(salesManagement); }
    public String exportPromotionsPdf() { return PdfReportManager.exportPromotionsToPdf(promotionCalendar); }

    public void exportAllPdf() {
        PdfReportManager.exportAllToPdf(inventory, salesManagement, promotionCalendar);
        exportCategoriesPdf();
        exportStockMovementsPdf();
        exportPayrollPdf();
        exportCashMovementsPdf();
        exportAuditLogsPdf();
        exportCustomerReviewsPdf();
    }

    public Inventory getInventory() { return inventory; }
    public SalesManagement getSalesManagement() { return salesManagement; }
    public PromotionCalendar getPromotionCalendar() { return promotionCalendar; }
    public List<Category> getCategories() { return categories; }

    public static boolean isValidEcuadorIdOrRuc(String id) {
        return ValidationUtils.isValidEcuadorIdOrRuc(id);
    }

    public static boolean isValidPhone(String phone) {
        return ValidationUtils.isValidPhone(phone);
    }

    public String exportCategoriesCsv() { return MongoDataManager.exportCategoriesToCsv(categories); }
    public String exportStockMovementsCsv() { return MongoDataManager.exportStockMovementsToCsv(); }
    public String exportPayrollCsv() { return MongoDataManager.exportPayrollToCsv(); }
    public String exportCashMovementsCsv() { return MongoDataManager.exportCashMovementsToCsv(); }

    public String exportCategoriesPdf() { return PdfReportManager.exportCategoriesToPdf(categories); }
    public String exportStockMovementsPdf() { return PdfReportManager.exportStockMovementsToPdf(); }
    public String exportPayrollPdf() { return PdfReportManager.exportPayrollToPdf(); }
    public String exportCashMovementsPdf() { return PdfReportManager.exportCashMovementsToPdf(); }

    public String exportAuditLogsCsv() { return MongoDataManager.exportAuditLogsToCsv(); }
    public String exportCustomerReviewsCsv() { return MongoDataManager.exportCustomerReviewsToCsv(); }

    public String exportAuditLogsPdf() { return PdfReportManager.exportAuditLogsToPdf(); }
    public String exportCustomerReviewsPdf() { return PdfReportManager.exportCustomerReviewsToPdf(); }
    public List<AuditLog> getAuditLogs() { return auditLogs; }

    public void registerAuditEvent(String actionType, String module, String performedBy, String details) {
        String id = "LOG-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        AuditLog log = new AuditLog(id, actionType, module, performedBy, details, null);
        auditLogs.add(log);
        MongoDataManager.saveAuditLog(log);
    }

    public List<CustomerFeedback> getCustomerFeedbacks() { return customerFeedbacks; }

    public void addCustomerFeedback(CustomerFeedback fb) {
        customerFeedbacks.add(fb);
        MongoDataManager.saveCustomerFeedback(fb);
    }
}