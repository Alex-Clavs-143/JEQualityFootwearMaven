package ec.edu.espe.JEQualityFootwear.utils;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import ec.edu.espe.JEQualityFootwear.model.Admin;
import ec.edu.espe.JEQualityFootwear.model.Customer;
import ec.edu.espe.JEQualityFootwear.model.Inventory;
import ec.edu.espe.JEQualityFootwear.model.Invoice;
import ec.edu.espe.JEQualityFootwear.model.Product;
import ec.edu.espe.JEQualityFootwear.model.PromotionCalendar;
import ec.edu.espe.JEQualityFootwear.model.SalesManagement;
import ec.edu.espe.JEQualityFootwear.model.Seller;
import ec.edu.espe.JEQualityFootwear.model.StaffMember;
import java.awt.Color;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class PdfReportManager {

    private static final Color WINE_COLOR  = new Color(109, 25, 36);
    private static final Color GOLD_COLOR  = new Color(196, 152, 59);
    private static final Color CREAM_COLOR = new Color(248, 245, 242);
    private static final Color DARK_TEXT   = new Color(58, 42, 40);

    private static Document createStyledDocument(String fileName, String reportTitle, String subtitle) throws Exception {
        Document document = new Document(PageSize.A4.rotate(), 28, 28, 28, 28);
        PdfWriter.getInstance(document, new FileOutputStream(fileName));
        document.open();

        PdfPTable headerBanner = new PdfPTable(1);
        headerBanner.setWidthPercentage(100);
        PdfPCell bannerCell = new PdfPCell();
        bannerCell.setBackgroundColor(WINE_COLOR);
        bannerCell.setBorderColor(GOLD_COLOR);
        bannerCell.setBorderWidth(2f);
        bannerCell.setPadding(12f);

        Font brandFont = new Font(Font.HELVETICA, 16, Font.BOLD, Color.WHITE);
        Font titleFont = new Font(Font.HELVETICA, 12, Font.BOLD, GOLD_COLOR);
        Font metaFont  = new Font(Font.HELVETICA, 9, Font.NORMAL, Color.WHITE);

        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        Paragraph pBrand = new Paragraph("CALZADO JORGE ENRIQUEZ - SISTEMA DE GESTION", brandFont);
        Paragraph pTitle = new Paragraph(reportTitle.toUpperCase(), titleFont);
        Paragraph pMeta  = new Paragraph(subtitle + "   |   Generado: " + now, metaFont);

        bannerCell.addElement(pBrand);
        bannerCell.addElement(pTitle);
        bannerCell.addElement(pMeta);
        headerBanner.addCell(bannerCell);
        headerBanner.setSpacingAfter(14f);
        document.add(headerBanner);

        return document;
    }

    private static PdfPTable createStyledTable(String[] headers, float[] widths) throws Exception {
        PdfPTable table = new PdfPTable(headers.length);
        table.setWidthPercentage(100);
        if (widths != null && widths.length == headers.length) {
            table.setWidths(widths);
        }
        Font headerFont = new Font(Font.HELVETICA, 10, Font.BOLD, Color.WHITE);
        for (String h : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(h, headerFont));
            cell.setBackgroundColor(WINE_COLOR);
            cell.setBorderColor(GOLD_COLOR);
            cell.setPadding(7f);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(cell);
        }
        table.setHeaderRows(1);
        return table;
    }

    private static void addRow(PdfPTable table, String[] values, boolean alternate) {
        Font rowFont = new Font(Font.HELVETICA, 9, Font.NORMAL, DARK_TEXT);
        Color bg = alternate ? CREAM_COLOR : Color.WHITE;
        for (String val : values) {
            PdfPCell cell = new PdfPCell(new Phrase(val != null ? val : "", rowFont));
            cell.setBackgroundColor(bg);
            cell.setBorderColor(new Color(220, 210, 205));
            cell.setPadding(6f);
            table.addCell(cell);
        }
    }

    private static void addSummaryFooter(Document document, String summaryText) throws Exception {
        Font footerFont = new Font(Font.HELVETICA, 10, Font.BOLD, WINE_COLOR);
        Paragraph p = new Paragraph("\n" + summaryText, footerFont);
        p.setAlignment(Element.ALIGN_RIGHT);
        document.add(p);
    }

    public static String exportInventoryToPdf(Inventory inventory) {
        String fileName = "reporte_inventario.pdf";
        try {
            Document doc = createStyledDocument(fileName, "Reporte General de Inventario y Stock", "Catalogo oficial de calzado y accesorios");
            String[] headers = {"Codigo", "Modelo", "Seccion", "Talla", "Color", "Precio ($)", "Stock", "Vendidos", "Ingresos ($)"};
            float[] widths = {10f, 22f, 12f, 7f, 11f, 10f, 8f, 9f, 11f};
            PdfPTable table = createStyledTable(headers, widths);

            List<Product> products = inventory.getProducts();
            int totalStock = 0;
            double totalVal = 0;
            for (int i = 0; i < products.size(); i++) {
                Product p = products.get(i);
                String section = p.getCategory() != null ? p.getCategory().getGender() : "Sin Seccion";
                double revenue = p.getUnitsSold() * p.getPrice();
                totalStock += p.getCurrentStock();
                totalVal += p.getPrice() * p.getCurrentStock();
                addRow(table, new String[]{
                    p.getProductId(),
                    p.getName(),
                    section,
                    String.valueOf(p.getSize()),
                    p.getColor(),
                    String.format(Locale.US, "$%.2f", p.getPrice()),
                    String.valueOf(p.getCurrentStock()),
                    String.valueOf(p.getUnitsSold()),
                    String.format(Locale.US, "$%.2f", revenue)
                }, i % 2 == 1);
            }
            doc.add(table);
            addSummaryFooter(doc, String.format(Locale.US, "Total Modelos: %d   |   Unidades en Stock: %d   |   Valorizacion Inventario: $%.2f USD", products.size(), totalStock, totalVal));
            doc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fileName;
    }

    public static String exportAdminsToPdf(SalesManagement sm) {
        String fileName = "reporte_administradores.pdf";
        try {
            Document doc = createStyledDocument(fileName, "Reporte de Administradores del Sistema", "Personal con privilegios de administracion");
            String[] headers = {"Cod. Empleado", "Cedula/RUC", "Nombre Completo", "Telefono", "Correo Electronico", "Usuario", "Sueldo Base ($)"};
            PdfPTable table = createStyledTable(headers, null);

            int count = 0;
            for (StaffMember staff : sm.getStaffList()) {
                if (staff instanceof Admin) {
                    addRow(table, new String[]{
                        "#" + staff.getEmployeeCode(),
                        staff.getId(),
                        staff.getName(),
                        staff.getPhoneNumber(),
                        staff.getEmail(),
                        staff.getUsername(),
                        String.format(Locale.US, "$%.2f", staff.getSalary())
                    }, count % 2 == 1);
                    count++;
                }
            }
            doc.add(table);
            addSummaryFooter(doc, "Total Administradores Registrados: " + count);
            doc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fileName;
    }

    public static String exportSellersToPdf(SalesManagement sm) {
        String fileName = "reporte_vendedores.pdf";
        try {
            Document doc = createStyledDocument(fileName, "Reporte de Vendedores y Comisiones", "Fuerza de ventas y rol de pagos");
            String[] headers = {"Cod. Empleado", "Cedula/RUC", "Nombre Completo", "Telefono", "Usuario", "Ventas", "Sueldo Base", "Comisiones", "Sueldo Total"};
            PdfPTable table = createStyledTable(headers, null);

            int count = 0;
            double totalPayroll = 0;
            for (StaffMember staff : sm.getStaffList()) {
                if (staff instanceof Seller) {
                    Seller seller = (Seller) staff;
                    double totalPay = seller.calculateSalary();
                    totalPayroll += totalPay;
                    addRow(table, new String[]{
                        "#" + seller.getEmployeeCode(),
                        seller.getId(),
                        seller.getName(),
                        seller.getPhoneNumber(),
                        seller.getUsername(),
                        String.valueOf(seller.getCompletedSalesCount()),
                        String.format(Locale.US, "$%.2f", seller.getSalary()),
                        String.format(Locale.US, "$%.2f", seller.getAccumulatedCommission()),
                        String.format(Locale.US, "$%.2f", totalPay)
                    }, count % 2 == 1);
                    count++;
                }
            }
            doc.add(table);
            addSummaryFooter(doc, String.format(Locale.US, "Total Vendedores: %d   |   Nomina Total (Sueldos + Comisiones): $%.2f USD", count, totalPayroll));
            doc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fileName;
    }

    public static String exportCustomersToPdf(SalesManagement sm) {
        String fileName = "reporte_clientes.pdf";
        try {
            Document doc = createStyledDocument(fileName, "Directorio de Clientes Registrados", "Base de clientes activos en tienda y portal web");
            String[] headers = {"Cod. Cliente", "Cedula/RUC", "Nombre Completo", "Telefono", "Correo Electronico", "Usuario", "Compras Realizadas"};
            PdfPTable table = createStyledTable(headers, null);

            List<Customer> customers = sm.getCustomerDirectory();
            for (int i = 0; i < customers.size(); i++) {
                Customer customer = customers.get(i);
                int purchases = customer.getPurchaseHistory() != null ? customer.getPurchaseHistory().size() : 0;
                addRow(table, new String[]{
                    "#" + customer.getCustomerCode(),
                    customer.getId(),
                    customer.getName(),
                    customer.getPhoneNumber(),
                    customer.getEmail(),
                    customer.getUsername(),
                    String.valueOf(purchases)
                }, i % 2 == 1);
            }
            doc.add(table);
            addSummaryFooter(doc, "Total Clientes Registrados: " + customers.size());
            doc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fileName;
    }

    public static String exportInvoicesToPdf(SalesManagement sm) {
        String fileName = "reporte_facturas.pdf";
        try {
            Document doc = createStyledDocument(fileName, "Reporte de Ventas, Facturacion y Caja", "Detalle de comprobantes emitidos e ingresos");
            String[] headers = {"Nro Factura", "Fecha Emision", "Cliente", "Vendedor", "Subtotal ($)", "IVA 15% ($)", "Total ($)", "Canal"};
            PdfPTable table = createStyledTable(headers, null);
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

            List<Invoice> invoices = sm.getSalesRegistry();
            double sumSubtotal = 0;
            double sumIva = 0;
            double sumTotal = 0;
            for (int i = 0; i < invoices.size(); i++) {
                Invoice inv = invoices.get(i);
                sumSubtotal += inv.getSubtotal();
                sumIva += inv.getVatAmount();
                sumTotal += inv.getTotalAmount();
                String dateStr = inv.getDate() != null ? dateFormat.format(inv.getDate()) : "";
                addRow(table, new String[]{
                    inv.getInvoiceNumber(),
                    dateStr,
                    inv.getCustomer() != null ? inv.getCustomer().getName() : "Consumidor Final",
                    inv.getSeller() != null ? inv.getSeller().getName() : "Portal Web",
                    String.format(Locale.US, "$%.2f", inv.getSubtotal()),
                    String.format(Locale.US, "$%.2f", inv.getVatAmount()),
                    String.format(Locale.US, "$%.2f", inv.getTotalAmount()),
                    inv.getIssuanceChannel()
                }, i % 2 == 1);
            }
            doc.add(table);
            addSummaryFooter(doc, String.format(Locale.US, "Facturas: %d  |  Subtotal: $%.2f  |  IVA: $%.2f  |  Total Caja: $%.2f USD", invoices.size(), sumSubtotal, sumIva, sumTotal));
            doc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fileName;
    }

    public static String exportPromotionsToPdf(PromotionCalendar promotionCalendar) {
        String fileName = "reporte_promociones.pdf";
        try {
            Document doc = createStyledDocument(fileName, "Calendario Oficial de Promociones", "Sucursal, horario y campanas programadas");
            String[] headers = {"Nro", "Sucursal", "Direccion", "Telefono", "Horario", "Detalle de Promocion Programada"};
            float[] widths = {6f, 18f, 20f, 12f, 14f, 30f};
            PdfPTable table = createStyledTable(headers, widths);

            String schedule = promotionCalendar.getOpeningHour() + ":00 a " + promotionCalendar.getClosingHour() + ":00";
            List<String> promos = promotionCalendar.getScheduledPromotions();
            if (promos == null || promos.isEmpty()) {
                addRow(table, new String[]{
                    "1",
                    promotionCalendar.getBranchName(),
                    promotionCalendar.getBranchAddress(),
                    promotionCalendar.getContactPhone(),
                    schedule,
                    "Sin promociones activas"
                }, false);
            } else {
                for (int i = 0; i < promos.size(); i++) {
                    addRow(table, new String[]{
                        String.valueOf(i + 1),
                        promotionCalendar.getBranchName(),
                        promotionCalendar.getBranchAddress(),
                        promotionCalendar.getContactPhone(),
                        schedule,
                        promos.get(i)
                    }, i % 2 == 1);
                }
            }
            doc.add(table);
            addSummaryFooter(doc, "Total Promociones Programadas: " + (promos != null ? promos.size() : 0));
            doc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fileName;
    }

    public static void exportAllToPdf(Inventory inventory, SalesManagement sm, PromotionCalendar calendar) {
        exportAdminsToPdf(sm);
        exportSellersToPdf(sm);
        exportCustomersToPdf(sm);
        exportInventoryToPdf(inventory);
        exportInvoicesToPdf(sm);
        exportPromotionsToPdf(calendar);
    }

    public static String exportCategoriesToPdf(java.util.List<ec.edu.espe.JEQualityFootwear.model.Category> categories) {
        String fileName = "reporte_categorias.pdf";
        try {
            com.lowagie.text.Document doc = new com.lowagie.text.Document(com.lowagie.text.PageSize.A4);
            com.lowagie.text.pdf.PdfWriter.getInstance(doc, new java.io.FileOutputStream(fileName));
            doc.open();
            doc.add(new com.lowagie.text.Paragraph("CALZADO JORGE ENRIQUEZ - REPORTE DE CATEGORIAS"));
            doc.add(new com.lowagie.text.Paragraph(" "));
            com.lowagie.text.pdf.PdfPTable table = new com.lowagie.text.pdf.PdfPTable(3);
            table.setWidthPercentage(100);
            table.addCell("Nro"); table.addCell("Seccion / Genero"); table.addCell("Nombre Categoria");
            if (categories != null) {
                for (int i = 0; i < categories.size(); i++) {
                    table.addCell(String.valueOf(i + 1));
                    table.addCell(categories.get(i).getGender());
                    table.addCell(categories.get(i).getCategoryName());
                }
            }
            doc.add(table);
            doc.close();
        } catch (Exception e) {
            System.out.println("[ERROR PDF] " + e.getMessage());
        }
        return fileName;
    }

    public static String exportStockMovementsToPdf() {
        String fileName = "reporte_kardex_stock.pdf";
        try {
            com.lowagie.text.Document doc = new com.lowagie.text.Document(com.lowagie.text.PageSize.A4.rotate());
            com.lowagie.text.pdf.PdfWriter.getInstance(doc, new java.io.FileOutputStream(fileName));
            doc.open();
            doc.add(new com.lowagie.text.Paragraph("CALZADO JORGE ENRIQUEZ - KARDEX / MOVIMIENTOS DE INVENTARIO"));
            doc.add(new com.lowagie.text.Paragraph(" "));
            com.lowagie.text.pdf.PdfPTable table = new com.lowagie.text.pdf.PdfPTable(7);
            table.setWidthPercentage(100);
            table.addCell("ID"); table.addCell("Producto"); table.addCell("Tipo");
            table.addCell("Cant."); table.addCell("Stock Ant."); table.addCell("Stock Nuevo"); table.addCell("Referencia");
            for (org.bson.Document d : ec.edu.espe.JEQualityFootwear.model.MongoDataManager.fetchRawDocuments("stock_movements")) {
                table.addCell(String.valueOf(d.getOrDefault("movementId", "")));
                table.addCell(String.valueOf(d.getOrDefault("productName", "")));
                table.addCell(String.valueOf(d.getOrDefault("type", "")));
                table.addCell(String.valueOf(d.getOrDefault("quantity", 0)));
                table.addCell(String.valueOf(d.getOrDefault("previousStock", 0)));
                table.addCell(String.valueOf(d.getOrDefault("newStock", 0)));
                table.addCell(String.valueOf(d.getOrDefault("reference", "")));
            }
            doc.add(table);
            doc.close();
        } catch (Exception e) {
            System.out.println("[ERROR PDF] " + e.getMessage());
        }
        return fileName;
    }

    public static String exportPayrollToPdf() {
        String fileName = "reporte_rol_pagos.pdf";
        try {
            com.lowagie.text.Document doc = new com.lowagie.text.Document(com.lowagie.text.PageSize.A4.rotate());
            com.lowagie.text.pdf.PdfWriter.getInstance(doc, new java.io.FileOutputStream(fileName));
            doc.open();
            doc.add(new com.lowagie.text.Paragraph("CALZADO JORGE ENRIQUEZ - HISTORIAL DE ROL DE PAGOS"));
            doc.add(new com.lowagie.text.Paragraph(" "));
            com.lowagie.text.pdf.PdfPTable table = new com.lowagie.text.pdf.PdfPTable(6);
            table.setWidthPercentage(100);
            table.addCell("ID Pago"); table.addCell("Empleado"); table.addCell("Rol");
            table.addCell("Sueldo Base ($)"); table.addCell("Comision ($)"); table.addCell("Total Pagado ($)");
            for (org.bson.Document d : ec.edu.espe.JEQualityFootwear.model.MongoDataManager.fetchRawDocuments("payroll_history")) {
                table.addCell(String.valueOf(d.getOrDefault("payrollId", "")));
                table.addCell(String.valueOf(d.getOrDefault("employeeName", "")));
                table.addCell(String.valueOf(d.getOrDefault("role", "")));
                table.addCell(String.valueOf(d.getOrDefault("baseSalary", 0)));
                table.addCell(String.valueOf(d.getOrDefault("commissionPaid", 0)));
                table.addCell(String.valueOf(d.getOrDefault("totalPaid", 0)));
            }
            doc.add(table);
            doc.close();
        } catch (Exception e) {
            System.out.println("[ERROR PDF] " + e.getMessage());
        }
        return fileName;
    }

    public static String exportCashMovementsToPdf() {
        String fileName = "reporte_movimientos_caja.pdf";
        try {
            com.lowagie.text.Document doc = new com.lowagie.text.Document(com.lowagie.text.PageSize.A4.rotate());
            com.lowagie.text.pdf.PdfWriter.getInstance(doc, new java.io.FileOutputStream(fileName));
            doc.open();
            doc.add(new com.lowagie.text.Paragraph("CALZADO JORGE ENRIQUEZ - MOVIMIENTOS DE CAJA REGISTRADORA"));
            doc.add(new com.lowagie.text.Paragraph(" "));
            com.lowagie.text.pdf.PdfPTable table = new com.lowagie.text.pdf.PdfPTable(6);
            table.setWidthPercentage(100);
            table.addCell("ID"); table.addCell("Tipo"); table.addCell("Monto ($)");
            table.addCell("Saldo Ant. ($)"); table.addCell("Nuevo Saldo ($)"); table.addCell("Concepto");
            for (org.bson.Document d : ec.edu.espe.JEQualityFootwear.model.MongoDataManager.fetchRawDocuments("cash_movements")) {
                table.addCell(String.valueOf(d.getOrDefault("movementId", "")));
                table.addCell(String.valueOf(d.getOrDefault("type", "")));
                table.addCell(String.valueOf(d.getOrDefault("amount", 0)));
                table.addCell(String.valueOf(d.getOrDefault("previousBalance", 0)));
                table.addCell(String.valueOf(d.getOrDefault("newBalance", 0)));
                table.addCell(String.valueOf(d.getOrDefault("concept", "")));
            }
            doc.add(table);
            doc.close();
        } catch (Exception e) {
            System.out.println("[ERROR PDF] " + e.getMessage());
        }
        return fileName;
    }

    public static String exportAuditLogsToPdf() {
        String fileName = "reporte_auditoria.pdf";
        try {
            com.lowagie.text.Document doc = new com.lowagie.text.Document(com.lowagie.text.PageSize.A4.rotate());
            com.lowagie.text.pdf.PdfWriter.getInstance(doc, new java.io.FileOutputStream(fileName));
            doc.open();
            doc.add(new com.lowagie.text.Paragraph("CALZADO JORGE ENRIQUEZ - REGISTRO DE AUDITORIA"));
            doc.add(new com.lowagie.text.Paragraph(" "));
            com.lowagie.text.pdf.PdfPTable table = new com.lowagie.text.pdf.PdfPTable(6);
            table.setWidthPercentage(100);
            table.addCell("ID Log");
            table.addCell("Accion");
            table.addCell("Modulo");
            table.addCell("Usuario");
            table.addCell("Detalles");
            table.addCell("Fecha Hora");
            for (org.bson.Document d : ec.edu.espe.JEQualityFootwear.model.MongoDataManager.fetchRawDocuments("audit_logs")) {
                table.addCell(String.valueOf(d.getOrDefault("logId", "")));
                table.addCell(String.valueOf(d.getOrDefault("actionType", "")));
                table.addCell(String.valueOf(d.getOrDefault("module", "")));
                table.addCell(String.valueOf(d.getOrDefault("performedBy", "")));
                table.addCell(String.valueOf(d.getOrDefault("details", "")));
                table.addCell(String.valueOf(d.getOrDefault("timestamp", "")));
            }
            doc.add(table);
            doc.close();
        } catch (Exception e) {
            System.out.println("[ERROR PDF] " + e.getMessage());
        }
        return fileName;
    }

    public static String exportCustomerReviewsToPdf() {
        String fileName = "reporte_resenas_clientes.pdf";
        try {
            com.lowagie.text.Document doc = new com.lowagie.text.Document(com.lowagie.text.PageSize.A4.rotate());
            com.lowagie.text.pdf.PdfWriter.getInstance(doc, new java.io.FileOutputStream(fileName));
            doc.open();
            doc.add(new com.lowagie.text.Paragraph("CALZADO JORGE ENRIQUEZ - RESENAS DE CLIENTES"));
            doc.add(new com.lowagie.text.Paragraph(" "));
            com.lowagie.text.pdf.PdfPTable table = new com.lowagie.text.pdf.PdfPTable(7);
            table.setWidthPercentage(100);
            table.addCell("ID");
            table.addCell("Producto");
            table.addCell("Cliente");
            table.addCell("Calificacion");
            table.addCell("Comentario");
            table.addCell("Fecha");
            table.addCell("Cod. Prod.");
            for (org.bson.Document d : ec.edu.espe.JEQualityFootwear.model.MongoDataManager.fetchRawDocuments("customer_reviews")) {
                table.addCell(String.valueOf(d.getOrDefault("reviewId", "")));
                table.addCell(String.valueOf(d.getOrDefault("productName", "")));
                table.addCell(String.valueOf(d.getOrDefault("customerName", "")));
                table.addCell(String.valueOf(d.getOrDefault("rating", 0)));
                table.addCell(String.valueOf(d.getOrDefault("comment", "")));
                table.addCell(String.valueOf(d.getOrDefault("reviewDate", "")));
                table.addCell(String.valueOf(d.getOrDefault("productId", "")));
            }
            doc.add(table);
            doc.close();
        } catch (Exception e) {
            System.out.println("[ERROR PDF] " + e.getMessage());
        }
        return fileName;
    }
}