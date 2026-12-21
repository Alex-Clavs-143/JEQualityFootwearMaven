package ec.edu.espe.JEQualityFootwear.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Filters.ne;
import ec.edu.espe.JEQualityFootwear.utils.ReportPathUtils;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bson.Document;

public class MongoDataManager {

    private static final String DATABASE_NAME = "JEQualityFootwear";
    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .setDateFormat("dd/MM/yyyy HH:mm:ss")
            .create();
    private static MongoClient mongoClient;

    private static class InvoicesData {
        int systemId;
        float commission;
        float cashRegisterBalance;
        List<Invoice> salesRegistry = new ArrayList<>();
    }

    private static String configurationValue(String key) {
        String value = System.getenv(key);
        if (value != null && !value.isBlank()) {
            return value.trim();
        }

        Path envFile = resolveEnvFile();
        if (envFile == null) {
            return null;
        }

        try {
            for (String line : Files.readAllLines(envFile, StandardCharsets.UTF_8)) {
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                int separator = trimmed.indexOf('=');
                if (separator < 0 || !trimmed.substring(0, separator).trim().equals(key)) {
                    continue;
                }
                value = trimmed.substring(separator + 1).trim();
                if (value.length() >= 2 && ((value.startsWith("\"") && value.endsWith("\""))
                        || (value.startsWith("'") && value.endsWith("'")))) {
                    value = value.substring(1, value.length() - 1);
                }
                return value;
            }
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer la configuración local .env", e);
        }
        return null;
    }

    private static Path resolveEnvFile() {
        List<Path> candidates = new ArrayList<>();
        candidates.add(Path.of(".env"));
        candidates.add(Path.of("app", ".env"));
        candidates.add(Path.of("lib", "app", ".env"));
        candidates.add(Path.of("..", ".env"));

        String appPath = System.getProperty("jpackage.app-path");
        if (appPath != null && !appPath.isBlank()) {
            Path exeDir = Path.of(appPath).toAbsolutePath().getParent();
            if (exeDir != null) {
                candidates.add(exeDir.resolve(".env"));
                candidates.add(exeDir.resolve("app").resolve(".env"));
                Path parent = exeDir.getParent();
                if (parent != null) {
                    candidates.add(parent.resolve("app").resolve(".env"));
                }
            }
        }

        try {
            var codeSource = MongoDataManager.class.getProtectionDomain().getCodeSource();
            if (codeSource != null && codeSource.getLocation() != null) {
                Path location = Path.of(codeSource.getLocation().toURI()).toAbsolutePath();
                Path baseDir = Files.isDirectory(location) ? location : location.getParent();
                if (baseDir != null) {
                    candidates.add(baseDir.resolve(".env"));
                    candidates.add(baseDir.resolve("app").resolve(".env"));
                    Path parent = baseDir.getParent();
                    if (parent != null) {
                        candidates.add(parent.resolve(".env"));
                        candidates.add(parent.resolve("app").resolve(".env"));
                    }
                }
            }
        } catch (Exception ignored) {
        }

        for (Path candidate : candidates) {
            if (candidate != null && Files.isRegularFile(candidate)) {
                return candidate;
            }
        }
        return null;
    }

    private static MongoDatabase database() {
        String uri = configurationValue("MONGODB_URI");
        if (uri == null || uri.isBlank()) {
            throw new IllegalStateException("Falta configurar MONGODB_URI en el entorno o en el archivo local .env.");
        }
        if (mongoClient == null) {
            mongoClient = MongoClients.create(uri);
        }
        String databaseName = configurationValue("MONGODB_DATABASE");
        return mongoClient.getDatabase(databaseName == null || databaseName.isBlank() ? DATABASE_NAME : databaseName);
    }

    private static String readPayload(MongoCollection<Document> collection, String collectionName) {
        Document saved = collection.find(eq("_id", "current")).first();
        if (saved != null && saved.getString("payload") != null) {
            return saved.getString("payload");
        }

        List<Document> existingDocuments = collection.find(ne("_id", "current")).into(new ArrayList<>());
        if (existingDocuments.isEmpty() && saved != null) {
            Document nativeCurrent = new Document(saved);
            nativeCurrent.remove("_id");
            if (!nativeCurrent.isEmpty()) {
                existingDocuments.add(nativeCurrent);
            }
        }

        if (!existingDocuments.isEmpty()) {
            boolean isList = collectionName.equals("admins")
                    || collectionName.equals("sellers")
                    || collectionName.equals("customers")
                    || collectionName.equals("categories");
            for (Document document : existingDocuments) {
                document.remove("_id");
            }
            return gson.toJson(isList ? existingDocuments : existingDocuments.get(0));
        }

        return null;
    }

    private static <T> T loadCollection(MongoDatabase db, String name, Class<T> type) {
        String payload = readPayload(db.getCollection(name), name);
        return payload == null ? null : gson.fromJson(payload, type);
    }

    private static <T> T loadCollection(MongoDatabase db, String name, Type type) {
        String payload = readPayload(db.getCollection(name), name);
        return payload == null ? null : gson.fromJson(payload, type);
    }

    private static void saveCollection(MongoDatabase db, String name, Object data) {
        MongoCollection<Document> collection = db.getCollection(name);
        if (name.equals("admins") || name.equals("sellers") || name.equals("customers") || name.equals("categories")) {
            saveDocumentList(collection, name, (List<?>) data);
        } else {
            saveSingletonDocument(collection, data);
        }
    }

    private static void saveDocumentList(MongoCollection<Document> collection, String collectionName, List<?> records) {
        String keyField = collectionName.equals("customers") ? "customerCode" : (collectionName.equals("categories") ? "gender" : "employeeCode");
        Map<String, List<Document>> existingByKey = new HashMap<>();

        for (Document existing : collection.find(ne("_id", "current"))) {
            Object key = existing.get(keyField);
            if (key != null) {
                existingByKey.computeIfAbsent(String.valueOf(key), ignored -> new ArrayList<>()).add(existing);
            }
        }

        for (Object record : records) {
            Document replacement = Document.parse(gson.toJson(record));
            Object key = replacement.get(keyField);
            List<Document> matches = key == null ? null : existingByKey.get(String.valueOf(key));
            if (matches != null && !matches.isEmpty()) {
                Document existing = matches.remove(0);
                replacement.put("_id", existing.get("_id"));
                collection.replaceOne(eq("_id", existing.get("_id")), replacement);
            } else {
                replacement.remove("_id");
                collection.insertOne(replacement);
            }
        }

        for (List<Document> leftovers : existingByKey.values()) {
            for (Document stale : leftovers) {
                collection.deleteOne(eq("_id", stale.get("_id")));
            }
        }
        collection.deleteOne(eq("_id", "current"));
    }

    private static void saveSingletonDocument(MongoCollection<Document> collection, Object data) {
        List<Document> existingDocuments = collection.find(ne("_id", "current")).into(new ArrayList<>());
        Document current = existingDocuments.isEmpty()
                ? collection.find(eq("_id", "current")).first()
                : existingDocuments.get(0);
        Document replacement = Document.parse(gson.toJson(data));

        if (current == null || "current".equals(current.get("_id"))) {
            replacement.remove("_id");
            collection.insertOne(replacement);
        } else {
            Object documentId = current.get("_id");
            replacement.put("_id", documentId);
            collection.replaceOne(eq("_id", documentId), replacement);
        }

        for (int i = 1; i < existingDocuments.size(); i++) {
            collection.deleteOne(eq("_id", existingDocuments.get(i).get("_id")));
        }
        collection.deleteOne(eq("_id", "current"));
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

        try {
            MongoDatabase db = database();
            saveCollection(db, "admins", admins);
            saveCollection(db, "sellers", sellers);
            saveCollection(db, "customers", salesManagement.getCustomerDirectory());
            saveCollection(db, "inventory", inventory);
            saveCollection(db, "promotions", promotionCalendar);
            saveCollection(db, "invoices", invoicesData);
        } catch (RuntimeException e) {
            throw new IllegalStateException("No fue posible guardar los datos en MongoDB Atlas: " + e.getMessage(), e);
        }
    }

    public static boolean loadData(Inventory inventory, SalesManagement salesManagement, PromotionCalendar promotionCalendar) {
        boolean loadedAny = false;
        salesManagement.getStaffList().clear();

        try {
            MongoDatabase db = database();

            Type adminsType = new TypeToken<ArrayList<Admin>>() {}.getType();
            List<Admin> admins = loadCollection(db, "admins", adminsType);
            if (admins != null) {
                salesManagement.getStaffList().addAll(admins);
                loadedAny = true;
            }

            Type sellersType = new TypeToken<ArrayList<Seller>>() {}.getType();
            List<Seller> sellers = loadCollection(db, "sellers", sellersType);
            if (sellers != null) {
                salesManagement.getStaffList().addAll(sellers);
                loadedAny = true;
            }

            Type customersType = new TypeToken<ArrayList<Customer>>() {}.getType();
            List<Customer> customers = loadCollection(db, "customers", customersType);
            salesManagement.getCustomerDirectory().clear();
            if (customers != null) {
                for (Customer customer : customers) {
                    if (customer.getPurchaseHistory() == null) {
                        customer.setPurchaseHistory(new ArrayList<>());
                    }
                    salesManagement.getCustomerDirectory().add(customer);
                }
                loadedAny = true;
            }

            Inventory loadedInventory = loadCollection(db, "inventory", Inventory.class);
            if (loadedInventory != null) {
                inventory.setProducts(loadedInventory.getProducts() != null ? loadedInventory.getProducts() : new ArrayList<>());
                inventory.setLastAuditDate(loadedInventory.getLastAuditDate() != null ? loadedInventory.getLastAuditDate() : new Date());
                loadedAny = true;
            }

            InvoicesData invoiceData = loadCollection(db, "invoices", InvoicesData.class);
            if (invoiceData != null) {
                salesManagement.setSystemId(invoiceData.systemId);
                if (invoiceData.commission >= 0) {
                    salesManagement.setCommission(invoiceData.commission);
                }
                if (invoiceData.cashRegisterBalance >= 0) {
                    salesManagement.setCashRegisterBalance(invoiceData.cashRegisterBalance);
                }
                salesManagement.getSalesRegistry().clear();
                if (invoiceData.salesRegistry != null) {
                    for (Invoice invoice : invoiceData.salesRegistry) {
                        salesManagement.getSalesRegistry().add(invoice);
                        if (invoice.getCustomer() != null && invoice.getCustomer().getId() != null) {
                            Customer registered = salesManagement.findCustomerById(invoice.getCustomer().getId());
                            if (registered != null) {
                                registered.getInvoice(invoice);
                            }
                        }
                    }
                }
                loadedAny = true;
            }

            PromotionCalendar loadedPromotions = loadCollection(db, "promotions", PromotionCalendar.class);
            if (loadedPromotions != null) {
                if (loadedPromotions.getBranchName() != null && !loadedPromotions.getBranchName().trim().isEmpty()) {
                    promotionCalendar.setBranchName(loadedPromotions.getBranchName());
                }
                promotionCalendar.setBranchAddress(loadedPromotions.getBranchAddress());
                if (loadedPromotions.getContactPhone() != null && loadedPromotions.getContactPhone().trim().matches("\\d+")) {
                    promotionCalendar.setContactPhone(loadedPromotions.getContactPhone());
                }
                if (loadedPromotions.getOpeningHour() >= 0 && loadedPromotions.getOpeningHour() <= 24) {
                    promotionCalendar.setOpeningHour(loadedPromotions.getOpeningHour());
                }
                if (loadedPromotions.getClosingHour() >= 0 && loadedPromotions.getClosingHour() <= 24) {
                    promotionCalendar.setClosingHour(loadedPromotions.getClosingHour());
                }
                promotionCalendar.setScheduledPromotions(loadedPromotions.getScheduledPromotions() != null ? loadedPromotions.getScheduledPromotions() : new ArrayList<>());
                loadedAny = true;
            }
        } catch (RuntimeException e) {
            throw new IllegalStateException("No fue posible leer los datos de MongoDB Atlas: " + e.getMessage(), e);
        }

        if (loadedAny) {
            saveData(inventory, salesManagement, promotionCalendar);
        }
        return loadedAny;
    }

    private static PrintWriter createCsvWriter(String fileName) throws IOException {
        Path outputPath = ReportPathUtils.getCsvReportPath(fileName);
        FileOutputStream fos = new FileOutputStream(outputPath.toFile());
        fos.write(0xEF);
        fos.write(0xBB);
        fos.write(0xBF);
        return new PrintWriter(new OutputStreamWriter(fos, StandardCharsets.UTF_8));
    }

    private static String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        String cleaned = value.replace("\"", "\"\"");
        if (cleaned.contains(";") || cleaned.contains("\"") || cleaned.contains("\n")) {
            return "\"" + cleaned + "\"";
        }
        return cleaned;
    }

    public static boolean exportAdminsToCsv(SalesManagement salesManagement) {
        String fileName = "reporte_admins.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Codigo Empleado;Cedula/RUC;Nombre Completo;Telefono;Correo Electronico;Usuario;Sueldo Base ($ USD)");
            for (StaffMember staff : salesManagement.getStaffList()) {
                if (staff instanceof Admin) {
                    writer.println(staff.getEmployeeCode() + ";"
                            + escapeCsv(staff.getId()) + ";"
                            + escapeCsv(staff.getName()) + ";"
                            + escapeCsv(staff.getPhoneNumber()) + ";"
                            + escapeCsv(staff.getEmail()) + ";"
                            + escapeCsv(staff.getUsername()) + ";"
                            + String.format("%.2f", staff.getSalary()));
                }
            }
            System.out.println("[OK] Reporte generado: " + fileName);
            return true;
        } catch (IOException e) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + e.getMessage());
            return false;
        }
    }

    public static boolean exportSellersToCsv(SalesManagement salesManagement) {
        String fileName = "reporte_sellers.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Codigo Empleado;Cedula/RUC;Nombre Completo;Telefono;Correo Electronico;Usuario;Ventas Cerradas;Sueldo Base ($ USD);Comisiones ($ USD);Sueldo Total ($ USD)");
            for (StaffMember staff : salesManagement.getStaffList()) {
                if (staff instanceof Seller) {
                    Seller seller = (Seller) staff;
                    writer.println(seller.getEmployeeCode() + ";"
                            + escapeCsv(seller.getId()) + ";"
                            + escapeCsv(seller.getName()) + ";"
                            + escapeCsv(seller.getPhoneNumber()) + ";"
                            + escapeCsv(seller.getEmail()) + ";"
                            + escapeCsv(seller.getUsername()) + ";"
                            + seller.getCompletedSalesCount() + ";"
                            + String.format("%.2f", seller.getSalary()) + ";"
                            + String.format("%.2f", seller.getAccumulatedCommission()) + ";"
                            + String.format("%.2f", seller.calculateSalary()));
                }
            }
            System.out.println("[OK] Reporte generado: " + fileName);
            return true;
        } catch (IOException e) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + e.getMessage());
            return false;
        }
    }

    public static boolean exportCustomersToCsv(SalesManagement salesManagement) {
        String fileName = "reporte_customers.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Codigo Cliente;Cedula/RUC;Nombre Completo;Telefono;Correo Electronico;Usuario;Compras Realizadas");
            for (Customer customer : salesManagement.getCustomerDirectory()) {
                int purchases = customer.getPurchaseHistory() != null ? customer.getPurchaseHistory().size() : 0;
                writer.println(customer.getCustomerCode() + ";"
                        + escapeCsv(customer.getId()) + ";"
                        + escapeCsv(customer.getName()) + ";"
                        + escapeCsv(customer.getPhoneNumber()) + ";"
                        + escapeCsv(customer.getEmail()) + ";"
                        + escapeCsv(customer.getUsername()) + ";"
                        + purchases);
            }
            System.out.println("[OK] Reporte generado: " + fileName);
            return true;
        } catch (IOException e) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + e.getMessage());
            return false;
        }
    }

    public static boolean exportInventoryToCsv(Inventory inventory) {
        String fileName = "reporte_inventory.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Codigo Producto;Modelo / Nombre;Seccion;Talla;Color;Precio Unitario ($ USD);Stock Actual;Unidades Vendidas;Ingresos Generados ($ USD)");
            for (Product product : inventory.getProducts()) {
                String section = product.getCategory() != null ? product.getCategory().getGender() : "Sin Seccion";
                float revenue = product.getUnitsSold() * product.getPrice();
                writer.println(escapeCsv(product.getProductId()) + ";"
                        + escapeCsv(product.getName()) + ";"
                        + escapeCsv(section) + ";"
                        + product.getSize() + ";"
                        + escapeCsv(product.getColor()) + ";"
                        + String.format("%.2f", product.getPrice()) + ";"
                        + product.getCurrentStock() + ";"
                        + product.getUnitsSold() + ";"
                        + String.format("%.2f", revenue));
            }
            System.out.println("[OK] Reporte generado: " + fileName);
            return true;
        } catch (IOException e) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + e.getMessage());
            return false;
        }
    }

    public static boolean exportInvoicesToCsv(SalesManagement salesManagement) {
        String fileName = "reporte_invoices.csv";
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Nro Factura;Fecha Emision;Cedula/RUC Cliente;Nombre Cliente;Cod Vendedor;Nombre Vendedor;Detalle Productos;Subtotal ($ USD);IVA 15% ($ USD);Total Factura ($ USD);Efectivo Recibido ($ USD);Vuelto ($ USD);Canal de Entrega");
            for (Invoice inv : salesManagement.getSalesRegistry()) {
                StringBuilder itemsSummary = new StringBuilder();
                if (inv.getPurchasedItems() != null && inv.getQuantities() != null) {
                    for (int i = 0; i < inv.getPurchasedItems().size(); i++) {
                        Product p = inv.getPurchasedItems().get(i);
                        int q = inv.getQuantities().get(i);
                        if (i > 0) {
                            itemsSummary.append(" | ");
                        }
                        itemsSummary.append(q).append("x ").append(p.getName()).append(" (").append(p.getProductId()).append(")");
                    }
                }
                String dateStr = inv.getDate() != null ? dateFormat.format(inv.getDate()) : "";
                String custId = inv.getCustomer() != null ? inv.getCustomer().getId() : "";
                String custName = inv.getCustomer() != null ? inv.getCustomer().getName() : "";
                int sellerCode = inv.getSeller() != null ? inv.getSeller().getEmployeeCode() : 0;
                String sellerName = inv.getSeller() != null ? inv.getSeller().getName() : "";
                writer.println(escapeCsv(inv.getInvoiceNumber()) + ";"
                        + escapeCsv(dateStr) + ";"
                        + escapeCsv(custId) + ";"
                        + escapeCsv(custName) + ";"
                        + sellerCode + ";"
                        + escapeCsv(sellerName) + ";"
                        + escapeCsv(itemsSummary.toString()) + ";"
                        + String.format("%.2f", inv.getSubtotal()) + ";"
                        + String.format("%.2f", inv.getVatAmount()) + ";"
                        + String.format("%.2f", inv.getTotalAmount()) + ";"
                        + String.format("%.2f", inv.getCashTendered()) + ";"
                        + String.format("%.2f", inv.getChangeDue()) + ";"
                        + escapeCsv(inv.getIssuanceChannel()));
            }
            System.out.println("[OK] Reporte generado: " + fileName);
            return true;
        } catch (IOException e) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + e.getMessage());
            return false;
        }
    }

    public static boolean exportPromotionsToCsv(PromotionCalendar promotionCalendar) {
        String fileName = "reporte_promotions.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Nro;Sucursal;Direccion;Telefono;Horario;Detalle de Promocion Programada");
            String schedule = promotionCalendar.getOpeningHour() + ":00 a " + promotionCalendar.getClosingHour() + ":00";
            List<String> promos = promotionCalendar.getScheduledPromotions();
            if (promos == null || promos.isEmpty()) {
                writer.println("1;"
                        + escapeCsv(promotionCalendar.getBranchName()) + ";"
                        + escapeCsv(promotionCalendar.getBranchAddress()) + ";"
                        + escapeCsv(promotionCalendar.getContactPhone()) + ";"
                        + escapeCsv(schedule) + ";"
                        + "Sin promociones activas");
            } else {
                for (int i = 0; i < promos.size(); i++) {
                    writer.println((i + 1) + ";"
                            + escapeCsv(promotionCalendar.getBranchName()) + ";"
                            + escapeCsv(promotionCalendar.getBranchAddress()) + ";"
                            + escapeCsv(promotionCalendar.getContactPhone()) + ";"
                            + escapeCsv(schedule) + ";"
                            + escapeCsv(promos.get(i)));
                }
            }
            System.out.println("[OK] Reporte generado: " + fileName);
            return true;
        } catch (IOException e) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + e.getMessage());
            return false;
        }
    }

    public static void exportAllToCsv(Inventory inventory, SalesManagement salesManagement, PromotionCalendar promotionCalendar) {
        exportAdminsToCsv(salesManagement);
        exportSellersToCsv(salesManagement);
        exportCustomersToCsv(salesManagement);
        exportInventoryToCsv(inventory);
        exportInvoicesToCsv(salesManagement);
        exportPromotionsToCsv(promotionCalendar);
    }

    public static List<Category> loadCategories() {
        List<Category> result = new ArrayList<>();
        try {
            MongoDatabase db = database();
            Type catType = new TypeToken<ArrayList<Category>>() {}.getType();
            List<Category> loaded = loadCollection(db, "categories", catType);
            if (loaded != null && !loaded.isEmpty()) {
                result.addAll(loaded);
            } else {
                result.add(new Category("Calzado Formal y Casual", "Hombres"));
                result.add(new Category("Calzado Dama y Tacones", "Mujeres"));
                result.add(new Category("Calzado Escolar y Juvenil", "Ninos"));
                result.add(new Category("Cinturones y Cuidado del Calzado", "Accesorios"));
                saveCategories(result);
            }
        } catch (RuntimeException e) {
            System.out.println("[AVISO MONGO] No se pudo cargar categories: " + e.getMessage());
        }
        return result;
    }

    public static void saveCategories(List<Category> categories) {
        if (categories == null) return;
        try {
            MongoDatabase db = database();
            saveCollection(db, "categories", categories);
        } catch (RuntimeException e) {
            System.out.println("[AVISO MONGO] No se pudo guardar categories: " + e.getMessage());
        }
    }

    public static void recordStockMovement(StockMovement movement) {
        if (movement == null) return;
        if (!"AJUSTE_AUDITORIA".equals(movement.getType())) {
            return;
        }
        try {
            MongoDatabase db = database();
            MongoCollection<Document> collection = db.getCollection("stock_movements");
            Document doc = Document.parse(gson.toJson(movement));
            doc.remove("_id");
            collection.insertOne(doc);
        } catch (RuntimeException e) {
            System.out.println("[AVISO MONGO] No se pudo registrar stock_movement: " + e.getMessage());
        }
    }

    public static void recordPayroll(PayrollRecord record) {
        if (record == null) return;
        try {
            MongoDatabase db = database();
            MongoCollection<Document> collection = db.getCollection("payroll_history");
            Document doc = Document.parse(gson.toJson(record));
            doc.remove("_id");
            collection.insertOne(doc);
        } catch (RuntimeException e) {
            System.out.println("[AVISO MONGO] No se pudo registrar payroll_history: " + e.getMessage());
        }
    }

    public static void recordCashMovement(CashMovement movement) {
        if (movement == null) return;
        try {
            MongoDatabase db = database();
            MongoCollection<Document> collection = db.getCollection("cash_movements");
            Document doc = Document.parse(gson.toJson(movement));
            doc.remove("_id");
            collection.insertOne(doc);
        } catch (RuntimeException e) {
            System.out.println("[AVISO MONGO] No se pudo registrar cash_movements: " + e.getMessage());
        }
    }

    public static List<Document> fetchRawDocuments(String collectionName) {
        List<Document> docs = new ArrayList<>();
        try {
            MongoDatabase db = database();
            db.getCollection(collectionName).find().into(docs);
        } catch (RuntimeException e) {
            System.out.println("[AVISO MONGO] No se pudo leer " + collectionName + ": " + e.getMessage());
        }
        return docs;
    }

    public static String exportCategoriesToCsv(List<Category> categories) {
        String fileName = "reporte_categories.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Nro;Seccion / Genero;Nombre de Categoria");
            if (categories != null) {
                for (int i = 0; i < categories.size(); i++) {
                    Category c = categories.get(i);
                    writer.println((i + 1) + ";" + escapeCsv(c.getGender()) + ";" + escapeCsv(c.getCategoryName()));
                }
            }
        } catch (IOException e) {
            System.out.println("[ERROR CSV] " + e.getMessage());
        }
        return fileName;
    }

    public static String exportStockMovementsToCsv() {
        String fileName = "reporte_stock_movements.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("ID Movimiento;Codigo Producto;Producto;Tipo Movimiento;Cantidad;Stock Anterior;Stock Nuevo;Referencia;Fecha");
            for (Document d : fetchRawDocuments("stock_movements")) {
                writer.println(escapeCsv(String.valueOf(d.getOrDefault("movementId", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("productId", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("productName", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("type", ""))) + ";"
                        + d.getOrDefault("quantity", 0) + ";"
                        + d.getOrDefault("previousStock", 0) + ";"
                        + d.getOrDefault("newStock", 0) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("reference", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("date", ""))));
            }
        } catch (IOException e) {
            System.out.println("[ERROR CSV] " + e.getMessage());
        }
        return fileName;
    }

    public static String exportPayrollToCsv() {
        String fileName = "reporte_payroll_history.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("ID Pago;Codigo Empleado;Nombre;Rol;Sueldo Base ($);Comision Pagada ($);Total Pagado ($);Ventas;Fecha Pago");
            for (Document d : fetchRawDocuments("payroll_history")) {
                writer.println(escapeCsv(String.valueOf(d.getOrDefault("payrollId", ""))) + ";"
                        + d.getOrDefault("employeeCode", 0) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("employeeName", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("role", ""))) + ";"
                        + d.getOrDefault("baseSalary", 0) + ";"
                        + d.getOrDefault("commissionPaid", 0) + ";"
                        + d.getOrDefault("totalPaid", 0) + ";"
                        + d.getOrDefault("salesCount", 0) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("paymentDate", ""))));
            }
        } catch (IOException e) {
            System.out.println("[ERROR CSV] " + e.getMessage());
        }
        return fileName;
    }

    public static String exportCashMovementsToCsv() {
        String fileName = "reporte_cash_movements.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("ID Movimiento;Tipo;Monto ($);Saldo Anterior ($);Nuevo Saldo ($);Concepto;Fecha");
            for (Document d : fetchRawDocuments("cash_movements")) {
                writer.println(escapeCsv(String.valueOf(d.getOrDefault("movementId", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("type", ""))) + ";"
                        + d.getOrDefault("amount", 0) + ";"
                        + d.getOrDefault("previousBalance", 0) + ";"
                        + d.getOrDefault("newBalance", 0) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("concept", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("date", ""))));
            }
        } catch (IOException e) {
            System.out.println("[ERROR CSV] " + e.getMessage());
        }
        return fileName;
    }

        public static String exportAuditLogsToCsv() {
        String fileName = "reporte_audit_logs.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("ID Log;Tipo Accion;Modulo;Realizado Por;Detalles;Fecha Hora");
            for (Document d : fetchRawDocuments("audit_logs")) {
                writer.println(escapeCsv(String.valueOf(d.getOrDefault("logId", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("actionType", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("module", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("performedBy", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("details", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("timestamp", ""))));
            }
        } catch (IOException e) {
            System.out.println("[ERROR CSV] " + e.getMessage());
        }
        return fileName;
    }

    public static String exportCustomerReviewsToCsv() {
        String fileName = "reporte_customer_reviews.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("ID Resena;Codigo Producto;Producto;Codigo Cliente;Cliente;Calificacion;Comentario;Fecha");
            for (Document d : fetchRawDocuments("customer_reviews")) {
                writer.println(escapeCsv(String.valueOf(d.getOrDefault("reviewId", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("productId", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("productName", ""))) + ";"
                        + d.getOrDefault("customerCode", 0) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("customerName", ""))) + ";"
                        + d.getOrDefault("rating", 0) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("comment", ""))) + ";"
                        + escapeCsv(String.valueOf(d.getOrDefault("reviewDate", ""))));
            }
        } catch (IOException e) {
            System.out.println("[ERROR CSV] " + e.getMessage());
        }
        return fileName;
    }
    public static List<AuditLog> loadAuditLogs() {
        List<AuditLog> list = new ArrayList<>();
        try {
            MongoDatabase db = database();
            if (db != null) {
                MongoCollection<Document> col = db.getCollection("audit_logs");
                for (Document d : col.find()) {
                    list.add(new AuditLog(
                            d.getString("logId"),
                            d.getString("actionType"),
                            d.getString("module"),
                            d.getString("performedBy"),
                            d.getString("details"),
                            d.getString("timestamp")
                    ));
                }
            }
        } catch (Exception e) {
            System.out.println("[MONGO audit_logs] " + e.getMessage());
        }
        return list;
    }

    public static void saveAuditLog(AuditLog log) {
        try {
            MongoDatabase db = database();
            if (db != null && log != null) {
                MongoCollection<Document> col = db.getCollection("audit_logs");
                Document doc = new Document("logId", log.getLogId())
                        .append("actionType", log.getActionType())
                        .append("module", log.getModule())
                        .append("performedBy", log.getPerformedBy())
                        .append("details", log.getDetails())
                        .append("timestamp", log.getTimestamp());
                col.insertOne(doc);
            }
        } catch (Exception e) {
            System.out.println("[MONGO SAVE audit_logs] " + e.getMessage());
        }
    }

    public static List<CustomerFeedback> loadCustomerFeedback() {
        List<CustomerFeedback> list = new ArrayList<>();
        try {
            MongoDatabase db = database();
            if (db != null) {
                MongoCollection<Document> col = db.getCollection("customer_reviews");
                if (col.countDocuments() == 0) {
                    saveCustomerFeedback(new CustomerFeedback("REV-1001", "P001", "Zapato Oxford Clasico", 1001, "Cliente Frecuente", 5, "Excelente calidad de cuero y muy comodos desde el primer uso.", "10/12/2026 18:30"));
                }
                for (Document d : col.find()) {
                    int custCode = d.get("customerCode") instanceof Number ? ((Number) d.get("customerCode")).intValue() : 0;
                    int ratingVal = d.get("rating") instanceof Number ? ((Number) d.get("rating")).intValue() : 5;
                    list.add(new CustomerFeedback(
                            d.getString("reviewId"),
                            d.getString("productId"),
                            d.getString("productName"),
                            custCode,
                            d.getString("customerName"),
                            ratingVal,
                            d.getString("comment"),
                            d.getString("reviewDate")
                    ));
                }
            }
        } catch (Exception e) {
            System.out.println("[MONGO customer_reviews] " + e.getMessage());
        }
        return list;
    }

    public static void saveCustomerFeedback(CustomerFeedback fb) {
        try {
            MongoDatabase db = database();
            if (db != null && fb != null) {
                MongoCollection<Document> col = db.getCollection("customer_reviews");
                Document doc = new Document("reviewId", fb.getReviewId())
                        .append("productId", fb.getProductId())
                        .append("productName", fb.getProductName())
                        .append("customerCode", fb.getCustomerCode())
                        .append("customerName", fb.getCustomerName())
                        .append("rating", fb.getRating())
                        .append("comment", fb.getComment())
                        .append("reviewDate", fb.getReviewDate());
                col.insertOne(doc);
            }
        } catch (Exception e) {
            System.out.println("[MONGO SAVE customer_reviews] " + e.getMessage());
        }
    }
}