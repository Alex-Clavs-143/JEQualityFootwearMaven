package ec.edu.espe.JEQualityFootwear.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class JsonDataManager {

    private static final String ADMINS_FILE = "admins.json";
    private static final String SELLERS_FILE = "sellers.json";
    private static final String CUSTOMERS_FILE = "customers.json";
    private static final String INVENTORY_FILE = "inventory.json";
    private static final String INVOICES_FILE = "invoices.json";
    private static final String PROMOTIONS_FILE = "promotions.json";

    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .setDateFormat("dd/MM/yyyy HH:mm:ss")
            .create();

    private static class InvoicesData {
        int systemId;
        float commission;
        float cashRegisterBalance;
        List<Invoice> salesRegistry = new ArrayList<>();
    }

    public static void saveData(Inventory inventory, SalesManagement salesManagement, PromotionCalendar promotionCalendar) {
        List<Admin> admins = new ArrayList<>();
        List<Seller> sellers = new ArrayList<>();

        for (StaffMember staff : salesManagement.getStaffList()) {
            if (staff instanceof Admin) {
                admins.add((Admin) staff);
            } else if (staff instanceof Seller) {
                sellers.add((Seller) staff);
            }
        }

        InvoicesData invoicesData = new InvoicesData();
        invoicesData.systemId = salesManagement.getSystemId();
        invoicesData.commission = salesManagement.getCommission();
        invoicesData.cashRegisterBalance = salesManagement.getCashRegisterBalance();
        invoicesData.salesRegistry = salesManagement.getSalesRegistry();

        writeJson(ADMINS_FILE, admins);
        writeJson(SELLERS_FILE, sellers);
        writeJson(CUSTOMERS_FILE, salesManagement.getCustomerDirectory());
        writeJson(INVENTORY_FILE, inventory);
        writeJson(PROMOTIONS_FILE, promotionCalendar);
        writeJson(INVOICES_FILE, invoicesData);
    }

    private static void writeJson(String fileName, Object data) {
        try (FileWriter writer = new FileWriter(fileName, StandardCharsets.UTF_8)) {
            gson.toJson(data, writer);
        } catch (IOException e) {
            throw new IllegalStateException("Error guardando " + fileName + ": " + e.getMessage(), e);
        }
    }

    private static <T> T readJson(String fileName, Type type) {
        File file = new File(fileName);
        if (!file.exists() || file.length() == 0) {
            return null;
        }
        try (FileReader reader = new FileReader(file, StandardCharsets.UTF_8)) {
            return gson.fromJson(reader, type);
        } catch (Exception e) {
            System.err.println("[WARN] No se pudo leer " + fileName + ": " + e.getMessage());
            return null;
        }
    }

    public static boolean loadData(Inventory inventory, SalesManagement salesManagement, PromotionCalendar promotionCalendar) {
        boolean loadedAny = false;
        salesManagement.getStaffList().clear();

        Type adminsType = new TypeToken<ArrayList<Admin>>() {}.getType();
        List<Admin> admins = readJson(ADMINS_FILE, adminsType);
        if (admins != null) {
            salesManagement.getStaffList().addAll(admins);
            loadedAny = true;
        }

        Type sellersType = new TypeToken<ArrayList<Seller>>() {}.getType();
        List<Seller> sellers = readJson(SELLERS_FILE, sellersType);
        if (sellers != null) {
            salesManagement.getStaffList().addAll(sellers);
            loadedAny = true;
        }

        // Si no hay ningun admin cargado, crear uno por defecto para permitir acceso inicial
        if (salesManagement.getStaffList().isEmpty()) {
            salesManagement.getStaffList().add(new Admin(100, 850.0f, "1700000001", "Administrador Principal", "0999999999", "admin@jefootwear.com", "admin", "admin123"));
        }

        Type customersType = new TypeToken<ArrayList<Customer>>() {}.getType();
        List<Customer> customers = readJson(CUSTOMERS_FILE, customersType);
        salesManagement.getCustomerDirectory().clear();
        if (customers != null) {
            for (Customer c : customers) {
                if (c.getPurchaseHistory() == null) {
                    c.setPurchaseHistory(new ArrayList<>());
                }
                salesManagement.getCustomerDirectory().add(c);
            }
            loadedAny = true;
        }

        Inventory loadedInv = readJson(INVENTORY_FILE, Inventory.class);
        if (loadedInv != null) {
            inventory.setProducts(loadedInv.getProducts() != null ? loadedInv.getProducts() : new ArrayList<>());
            inventory.setLastAuditDate(loadedInv.getLastAuditDate() != null ? loadedInv.getLastAuditDate() : new Date());
            loadedAny = true;
        }

        InvoicesData invData = readJson(INVOICES_FILE, InvoicesData.class);
        if (invData != null) {
            salesManagement.setSystemId(invData.systemId);
            if (invData.commission >= 0) salesManagement.setCommission(invData.commission);
            if (invData.cashRegisterBalance >= 0) salesManagement.setCashRegisterBalance(invData.cashRegisterBalance);
            salesManagement.getSalesRegistry().clear();
            if (invData.salesRegistry != null) {
                for (Invoice invoice : invData.salesRegistry) {
                    salesManagement.getSalesRegistry().add(invoice);
                    if (invoice.getCustomer() != null && invoice.getCustomer().getId() != null) {
                        Customer reg = salesManagement.findCustomerById(invoice.getCustomer().getId());
                        if (reg != null) reg.getInvoice(invoice);
                    }
                }
            }
            loadedAny = true;
        }

        PromotionCalendar loadedPromos = readJson(PROMOTIONS_FILE, PromotionCalendar.class);
        if (loadedPromos != null) {
            if (loadedPromos.getBranchName() != null && !loadedPromos.getBranchName().isBlank()) {
                promotionCalendar.setBranchName(loadedPromos.getBranchName());
            }
            promotionCalendar.setBranchAddress(loadedPromos.getBranchAddress());
            if (loadedPromos.getContactPhone() != null && loadedPromos.getContactPhone().matches("\\d+")) {
                promotionCalendar.setContactPhone(loadedPromos.getContactPhone());
            }
            if (loadedPromos.getOpeningHour() >= 0 && loadedPromos.getOpeningHour() <= 24) {
                promotionCalendar.setOpeningHour(loadedPromos.getOpeningHour());
            }
            if (loadedPromos.getClosingHour() >= 0 && loadedPromos.getClosingHour() <= 24) {
                promotionCalendar.setClosingHour(loadedPromos.getClosingHour());
            }
            promotionCalendar.setScheduledPromotions(loadedPromos.getScheduledPromotions() != null ? loadedPromos.getScheduledPromotions() : new ArrayList<>());
            loadedAny = true;
        }

        return loadedAny;
    }

    private static PrintWriter createCsvWriter(String fileName) throws IOException {
        FileOutputStream fos = new FileOutputStream(fileName);
        fos.write(0xEF);
        fos.write(0xBB);
        fos.write(0xBF);
        return new PrintWriter(new OutputStreamWriter(fos, StandardCharsets.UTF_8));
    }

    private static String escapeCsv(String value) {
        if (value == null) return "";
        String cleaned = value.replace("\"", "\"\"");
        if (cleaned.contains(";") || cleaned.contains("\"") || cleaned.contains("\n")) {
            return "\"" + cleaned + "\"";
        }
        return cleaned;
    }

    public static void exportAllToCsv(Inventory inventory, SalesManagement salesManagement, PromotionCalendar promotionCalendar) {
        exportAdminsToCsv(salesManagement);
        exportSellersToCsv(salesManagement);
        exportCustomersToCsv(salesManagement);
        exportInventoryToCsv(inventory);
        exportInvoicesToCsv(salesManagement);
        exportPromotionsToCsv(promotionCalendar);
    }

    public static void exportAdminsToCsv(SalesManagement salesManagement) {
        try (PrintWriter writer = createCsvWriter("reporte_admins.csv")) {
            writer.println("Codigo Empleado;Cedula/RUC;Nombre Completo;Telefono;Correo Electronico;Usuario;Sueldo Base ($ USD)");
            for (StaffMember staff : salesManagement.getStaffList()) {
                if (staff instanceof Admin) {
                    writer.println(staff.getEmployeeCode() + ";" + escapeCsv(staff.getId()) + ";" + escapeCsv(staff.getName()) + ";" + escapeCsv(staff.getPhoneNumber()) + ";" + escapeCsv(staff.getEmail()) + ";" + escapeCsv(staff.getUsername()) + ";" + String.format("%.2f", staff.getSalary()));
                }
            }
        } catch (IOException ignored) {}
    }

    public static void exportSellersToCsv(SalesManagement salesManagement) {
        try (PrintWriter writer = createCsvWriter("reporte_sellers.csv")) {
            writer.println("Codigo Empleado;Cedula/RUC;Nombre Completo;Telefono;Correo Electronico;Usuario;Ventas Cerradas;Sueldo Base ($ USD);Comisiones ($ USD);Sueldo Total ($ USD)");
            for (StaffMember staff : salesManagement.getStaffList()) {
                if (staff instanceof Seller s) {
                    writer.println(s.getEmployeeCode() + ";" + escapeCsv(s.getId()) + ";" + escapeCsv(s.getName()) + ";" + escapeCsv(s.getPhoneNumber()) + ";" + escapeCsv(s.getEmail()) + ";" + escapeCsv(s.getUsername()) + ";" + s.getCompletedSalesCount() + ";" + String.format("%.2f", s.getSalary()) + ";" + String.format("%.2f", s.getAccumulatedCommission()) + ";" + String.format("%.2f", s.calculateSalary()));
                }
            }
        } catch (IOException ignored) {}
    }

    public static void exportCustomersToCsv(SalesManagement salesManagement) {
        try (PrintWriter writer = createCsvWriter("reporte_customers.csv")) {
            writer.println("Codigo Cliente;Cedula/RUC;Nombre Completo;Telefono;Correo Electronico;Usuario;Compras Realizadas");
            for (Customer c : salesManagement.getCustomerDirectory()) {
                int purchases = c.getPurchaseHistory() != null ? c.getPurchaseHistory().size() : 0;
                writer.println(c.getCustomerCode() + ";" + escapeCsv(c.getId()) + ";" + escapeCsv(c.getName()) + ";" + escapeCsv(c.getPhoneNumber()) + ";" + escapeCsv(c.getEmail()) + ";" + escapeCsv(c.getUsername()) + ";" + purchases);
            }
        } catch (IOException ignored) {}
    }

    public static void exportInventoryToCsv(Inventory inventory) {
        try (PrintWriter writer = createCsvWriter("reporte_inventory.csv")) {
            writer.println("Codigo Producto;Modelo / Nombre;Seccion;Subcategoria;Talla;Color;Precio Unitario ($ USD);Stock Actual;Unidades Vendidas;Ingresos Generados ($ USD)");
            for (Product p : inventory.getProducts()) {
                String section = p.getCategory() != null ? p.getCategory().getGender() : "Sin Seccion";
                String subCat = p.getCategory() != null ? p.getCategory().getCategoryName() : "Sin Categoria";
                writer.println(escapeCsv(p.getProductId()) + ";" + escapeCsv(p.getName()) + ";" + escapeCsv(section) + ";" + escapeCsv(subCat) + ";" + p.getSize() + ";" + escapeCsv(p.getColor()) + ";" + String.format("%.2f", p.getPrice()) + ";" + p.getCurrentStock() + ";" + p.getUnitsSold() + ";" + String.format("%.2f", p.getUnitsSold() * p.getPrice()));
            }
        } catch (IOException ignored) {}
    }

    public static void exportInvoicesToCsv(SalesManagement salesManagement) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        try (PrintWriter writer = createCsvWriter("reporte_invoices.csv")) {
            writer.println("Nro Factura;Fecha Emision;Cedula/RUC Cliente;Nombre Cliente;Cod Vendedor;Nombre Vendedor;Detalle Productos;Subtotal ($ USD);IVA 15% ($ USD);Total Factura ($ USD);Efectivo Recibido ($ USD);Vuelto ($ USD);Canal de Entrega");
            for (Invoice inv : salesManagement.getSalesRegistry()) {
                StringBuilder itemsSummary = new StringBuilder();
                if (inv.getPurchasedItems() != null && inv.getQuantities() != null) {
                    for (int i = 0; i < inv.getPurchasedItems().size(); i++) {
                        Product p = inv.getPurchasedItems().get(i);
                        int q = inv.getQuantities().get(i);
                        if (i > 0) itemsSummary.append(" | ");
                        itemsSummary.append(q).append("x ").append(p.getName()).append(" (").append(p.getProductId()).append(")");
                    }
                }
                String dateStr = inv.getDate() != null ? dateFormat.format(inv.getDate()) : "";
                writer.println(escapeCsv(inv.getInvoiceNumber()) + ";" + escapeCsv(dateStr) + ";" + escapeCsv(inv.getCustomer() != null ? inv.getCustomer().getId() : "") + ";" + escapeCsv(inv.getCustomer() != null ? inv.getCustomer().getName() : "") + ";" + (inv.getSeller() != null ? inv.getSeller().getEmployeeCode() : 0) + ";" + escapeCsv(inv.getSeller() != null ? inv.getSeller().getName() : "") + ";" + escapeCsv(itemsSummary.toString()) + ";" + String.format("%.2f", inv.getSubtotal()) + ";" + String.format("%.2f", inv.getVatAmount()) + ";" + String.format("%.2f", inv.getTotalAmount()) + ";" + String.format("%.2f", inv.getCashTendered()) + ";" + String.format("%.2f", inv.getChangeDue()) + ";" + escapeCsv(inv.getIssuanceChannel()));
            }
        } catch (IOException ignored) {}
    }

    public static void exportPromotionsToCsv(PromotionCalendar promotionCalendar) {
        try (PrintWriter writer = createCsvWriter("reporte_promotions.csv")) {
            writer.println("Nro;Sucursal;Direccion;Telefono;Horario;Detalle de Promocion Programada");
            String schedule = promotionCalendar.getOpeningHour() + ":00 a " + promotionCalendar.getClosingHour() + ":00";
            List<String> promos = promotionCalendar.getScheduledPromotions();
            if (promos == null || promos.isEmpty()) {
                writer.println("1;" + escapeCsv(promotionCalendar.getBranchName()) + ";" + escapeCsv(promotionCalendar.getBranchAddress()) + ";" + escapeCsv(promotionCalendar.getContactPhone()) + ";" + escapeCsv(schedule) + ";Sin promociones activas");
            } else {
                for (int i = 0; i < promos.size(); i++) {
                    writer.println((i + 1) + ";" + escapeCsv(promotionCalendar.getBranchName()) + ";" + escapeCsv(promotionCalendar.getBranchAddress()) + ";" + escapeCsv(promotionCalendar.getContactPhone()) + ";" + escapeCsv(schedule) + ";" + escapeCsv(promos.get(i)));
                }
            }
        } catch (IOException ignored) {}
    }
}