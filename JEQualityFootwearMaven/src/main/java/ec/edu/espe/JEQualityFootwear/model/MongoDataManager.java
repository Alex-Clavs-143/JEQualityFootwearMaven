package ec.edu.espe.JEQualityFootwear.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Date;
import java.util.List;
<<<<<<< HEAD:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/MongoDataManager.java
import java.util.Map;
import org.bson.Document;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Filters.ne;
    
public class MongoDataManager {
=======

public class JsonDataManager {
>>>>>>> 20d22cb1429344c6e6073adbbbfaed986f756695:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/JsonDataManager.java

    private static final String ADMINS_FILE = "admins.json";
    private static final String SELLERS_FILE = "sellers.json";
    private static final String CUSTOMERS_FILE = "customers.json";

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

    private static final String DATABASE_NAME = "JEQualityFootwear";
    private static MongoClient mongoClient;

    private static String configurationValue(String key) {
        String value = System.getenv(key);
        if (value != null && !value.isBlank()) return value.trim();
        Path envFile = Path.of(".env");
        if (!Files.isRegularFile(envFile)) return null;
        try {
            for (String line : Files.readAllLines(envFile, StandardCharsets.UTF_8)) {
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) continue;
                int separator = trimmed.indexOf('=');
                if (separator < 0 || !trimmed.substring(0, separator).trim().equals(key)) continue;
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

    private static String readPayload(MongoCollection<Document> collection, String legacyFile) {
        Document saved = collection.find(eq("_id", "current")).first();
        if (saved != null && saved.getString("payload") != null) {
            return saved.getString("payload");
        }
        List<Document> existingDocuments = collection.find(ne("_id", "current")).into(new ArrayList<>());
        if (existingDocuments.isEmpty() && saved != null) {
            Document nativeCurrent = new Document(saved);
            nativeCurrent.remove("_id");
            if (!nativeCurrent.isEmpty()) existingDocuments.add(nativeCurrent);
        }
        if (!existingDocuments.isEmpty()) {
            boolean isList = legacyFile.equals(ADMINS_FILE)
                    || legacyFile.equals(SELLERS_FILE)
                    || legacyFile.equals(CUSTOMERS_FILE);
            for (Document document : existingDocuments) {
                document.remove("_id");
            }
            return gson.toJson(isList ? existingDocuments : existingDocuments.get(0));
        }
        File file = new File(legacyFile);
        if (!file.exists()) {
            return null;
        }
        try (FileReader reader = new FileReader(file, StandardCharsets.UTF_8)) {
            return gson.toJson(gson.fromJson(reader, Object.class));
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo importar " + legacyFile, e);
        }
    }

    private static <T> T loadCollection(MongoDatabase db, String name, Class<T> type) {
        String payload = readPayload(db.getCollection(name), name + ".json");
        return payload == null ? null : gson.fromJson(payload, type);
    }

    private static <T> T loadCollection(MongoDatabase db, String name, Type type) {
        String payload = readPayload(db.getCollection(name), name + ".json");
        return payload == null ? null : gson.fromJson(payload, type);
    }

    private static void saveCollection(MongoDatabase db, String name, Object data) {
        MongoCollection<Document> collection = db.getCollection(name);
        if (name.equals("admins") || name.equals("sellers") || name.equals("customers")) {
            saveDocumentList(collection, name, (List<?>) data);
        } else {
            saveSingletonDocument(collection, data);
        }
    }

    private static void saveDocumentList(MongoCollection<Document> collection, String collectionName, List<?> records) {
        String keyField = collectionName.equals("customers") ? "customerCode" : "employeeCode";
        Map<String, List<Document>> existingByKey = new HashMap<>();
        for (Document existing : collection.find(ne("_id", "current"))) {
            Object key = existing.get(keyField);
            if (key != null) existingByKey.computeIfAbsent(String.valueOf(key), ignored -> new ArrayList<>()).add(existing);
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
            for (Document stale : leftovers) collection.deleteOne(eq("_id", stale.get("_id")));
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
        List<Admin> adminList = new ArrayList<>();
        List<Seller> sellerList = new ArrayList<>();
        
        for (StaffMember staffMember : salesManagement.getStaffList()) {
            if (staffMember instanceof Admin) {
                adminList.add((Admin) staffMember);
            } else if (staffMember instanceof Seller) {
                sellerList.add((Seller) staffMember);
            }
        }

<<<<<<< HEAD:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/MongoDataManager.java
=======
        saveToFile(ADMINS_FILE, adminList);
        saveToFile(SELLERS_FILE, sellerList);
        saveToFile(CUSTOMERS_FILE, salesManagement.getCustomerDirectory());
        saveToFile(INVENTORY_FILE, inventory);
        saveToFile(PROMOS_FILE, promotionCalendar);

>>>>>>> 20d22cb1429344c6e6073adbbbfaed986f756695:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/JsonDataManager.java
        InvoicesData invoicesData = new InvoicesData();
        invoicesData.systemId = salesManagement.getSystemId();
        invoicesData.commission = salesManagement.getCommission();
        invoicesData.cashRegisterBalance = salesManagement.getCashRegisterBalance();
        invoicesData.salesRegistry = salesManagement.getSalesRegistry();

<<<<<<< HEAD:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/MongoDataManager.java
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
=======
        saveToFile(INVOICES_FILE, invoicesData);
    }

    private static void saveToFile(String filePath, Object dataToSerialize) {
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(dataToSerialize, writer);
        } catch (IOException ioException) {
            System.out.println("[ERROR JSON] No se pudo guardar en " + filePath + ": " + ioException.getMessage());
>>>>>>> 20d22cb1429344c6e6073adbbbfaed986f756695:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/JsonDataManager.java
        }
    }

    public static boolean loadData(Inventory inventory, SalesManagement salesManagement, PromotionCalendar promotionCalendar) {
<<<<<<< HEAD:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/MongoDataManager.java
        boolean loadedAny = false;
=======
        boolean loadedAnyFile = false;

>>>>>>> 20d22cb1429344c6e6073adbbbfaed986f756695:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/JsonDataManager.java
        salesManagement.getStaffList().clear();
        try {
            MongoDatabase db = database();
            Type adminsType = new TypeToken<ArrayList<Admin>>(){}.getType();
            List<Admin> admins = loadCollection(db, "admins", adminsType);
            if (admins != null) { salesManagement.getStaffList().addAll(admins); loadedAny = true; }

<<<<<<< HEAD:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/MongoDataManager.java
            Type sellersType = new TypeToken<ArrayList<Seller>>(){}.getType();
            List<Seller> sellers = loadCollection(db, "sellers", sellersType);
            if (sellers != null) { salesManagement.getStaffList().addAll(sellers); loadedAny = true; }

            Type customersType = new TypeToken<ArrayList<Customer>>(){}.getType();
            List<Customer> customers = loadCollection(db, "customers", customersType);
            salesManagement.getCustomerDirectory().clear();
            if (customers != null) {
                for (Customer customer : customers) {
                    if (customer.getPurchaseHistory() == null) customer.setPurchaseHistory(new ArrayList<>());
                    salesManagement.getCustomerDirectory().add(customer);
                }
                loadedAny = true;
=======
        File adminsFile = new File(ADMINS_FILE);
        if (adminsFile.exists()) {
            try (FileReader reader = new FileReader(adminsFile)) {
                Type adminListType = new TypeToken<ArrayList<Admin>>(){}.getType();
                List<Admin> loadedAdmins = gson.fromJson(reader, adminListType);
                if (loadedAdmins != null) {
                    salesManagement.getStaffList().addAll(loadedAdmins);
                    loadedAnyFile = true;
                }
            } catch (IOException ioException) {
                System.out.println("[ERROR JSON] Fallo al leer " + ADMINS_FILE);
>>>>>>> 20d22cb1429344c6e6073adbbbfaed986f756695:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/JsonDataManager.java
            }

<<<<<<< HEAD:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/MongoDataManager.java
            Inventory loadedInventory = loadCollection(db, "inventory", Inventory.class);
            if (loadedInventory != null) {
                inventory.setProducts(loadedInventory.getProducts() != null ? loadedInventory.getProducts() : new ArrayList<>());
                inventory.setLastAuditDate(loadedInventory.getLastAuditDate() != null ? loadedInventory.getLastAuditDate() : new Date());
                loadedAny = true;
=======
        File sellersFile = new File(SELLERS_FILE);
        if (sellersFile.exists()) {
            try (FileReader reader = new FileReader(sellersFile)) {
                Type sellerListType = new TypeToken<ArrayList<Seller>>(){}.getType();
                List<Seller> loadedSellers = gson.fromJson(reader, sellerListType);
                if (loadedSellers != null) {
                    salesManagement.getStaffList().addAll(loadedSellers);
                    loadedAnyFile = true;
                }
            } catch (IOException ioException) {
                System.out.println("[ERROR JSON] Fallo al leer " + SELLERS_FILE);
>>>>>>> 20d22cb1429344c6e6073adbbbfaed986f756695:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/JsonDataManager.java
            }

<<<<<<< HEAD:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/MongoDataManager.java
            InvoicesData invoiceData = loadCollection(db, "invoices", InvoicesData.class);
            if (invoiceData != null) {
                salesManagement.setSystemId(invoiceData.systemId);
                if (invoiceData.commission >= 0) salesManagement.setCommission(invoiceData.commission);
                if (invoiceData.cashRegisterBalance >= 0) salesManagement.setCashRegisterBalance(invoiceData.cashRegisterBalance);
                salesManagement.getSalesRegistry().clear();
                if (invoiceData.salesRegistry != null) {
                    for (Invoice invoice : invoiceData.salesRegistry) {
                        salesManagement.getSalesRegistry().add(invoice);
                        if (invoice.getCustomer() != null && invoice.getCustomer().getId() != null) {
                            Customer registered = salesManagement.findCustomerById(invoice.getCustomer().getId());
                            if (registered != null) registered.getInvoice(invoice);
                        }
                    }
                }
                loadedAny = true;
=======
        File customersFile = new File(CUSTOMERS_FILE);
        if (customersFile.exists()) {
            try (FileReader reader = new FileReader(customersFile)) {
                Type customerListType = new TypeToken<ArrayList<Customer>>(){}.getType();
                List<Customer> loadedCustomers = gson.fromJson(reader, customerListType);
                salesManagement.getCustomerDirectory().clear();
                if (loadedCustomers != null) {
                    for (Customer loadedCustomer : loadedCustomers) {
                        if (loadedCustomer.getPurchaseHistory() == null) {
                            loadedCustomer.setPurchaseHistory(new ArrayList<>());
                        }
                        salesManagement.getCustomerDirectory().add(loadedCustomer);
                    }
                    loadedAnyFile = true;
                }
            } catch (IOException ioException) {
                System.out.println("[ERROR JSON] Fallo al leer " + CUSTOMERS_FILE);
            }
        }

        File inventoryFile = new File(INVENTORY_FILE);
        if (inventoryFile.exists()) {
            try (FileReader reader = new FileReader(inventoryFile)) {
                Inventory loadedInventory = gson.fromJson(reader, Inventory.class);
                if (loadedInventory != null) {
                    inventory.setProducts(loadedInventory.getProducts() != null ? loadedInventory.getProducts() : new ArrayList<>());
                    if (loadedInventory.getLastAuditDate() != null) {
                        inventory.setLastAuditDate(loadedInventory.getLastAuditDate());
                    } else {
                        inventory.setLastAuditDate(new Date());
                    }
                    loadedAnyFile = true;
                }
            } catch (IOException ioException) {
                System.out.println("[ERROR JSON] Fallo al leer " + INVENTORY_FILE);
            }
        }

        File invoicesFile = new File(INVOICES_FILE);
        if (invoicesFile.exists()) {
            try (FileReader reader = new FileReader(invoicesFile)) {
                InvoicesData loadedInvoicesData = gson.fromJson(reader, InvoicesData.class);
                if (loadedInvoicesData != null) {
                    salesManagement.setSystemId(loadedInvoicesData.systemId);
                    if (loadedInvoicesData.commission >= 0) {
                        salesManagement.setCommission(loadedInvoicesData.commission);
                    }
                    if (loadedInvoicesData.cashRegisterBalance >= 0) {
                        salesManagement.setCashRegisterBalance(loadedInvoicesData.cashRegisterBalance);
                    }
                    salesManagement.getSalesRegistry().clear();
                    if (loadedInvoicesData.salesRegistry != null) {
                        for (Invoice registeredInvoice : loadedInvoicesData.salesRegistry) {
                            salesManagement.getSalesRegistry().add(registeredInvoice);
                            if (registeredInvoice.getCustomer() != null && registeredInvoice.getCustomer().getId() != null) {
                                Customer registeredCustomer = salesManagement.findCustomerById(registeredInvoice.getCustomer().getId());
                                if (registeredCustomer != null) {
                                    registeredCustomer.addBillToHistory(registeredInvoice);
                                }
                            }
                        }
                    }
                    loadedAnyFile = true;
                }
            } catch (IOException ioException) {
                System.out.println("[ERROR JSON] Fallo al leer " + INVOICES_FILE);
>>>>>>> 20d22cb1429344c6e6073adbbbfaed986f756695:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/JsonDataManager.java
            }

<<<<<<< HEAD:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/MongoDataManager.java
            PromotionCalendar loadedPromotions = loadCollection(db, "promotions", PromotionCalendar.class);
            if (loadedPromotions != null) {
                if (loadedPromotions.getBranchName() != null && !loadedPromotions.getBranchName().trim().isEmpty()) promotionCalendar.setBranchName(loadedPromotions.getBranchName());
                promotionCalendar.setBranchAddress(loadedPromotions.getBranchAddress());
                if (loadedPromotions.getContactPhone() != null && loadedPromotions.getContactPhone().trim().matches("\\d+")) promotionCalendar.setContactPhone(loadedPromotions.getContactPhone());
                if (loadedPromotions.getOpeningHour() >= 0 && loadedPromotions.getOpeningHour() <= 24) promotionCalendar.setOpeningHour(loadedPromotions.getOpeningHour());
                if (loadedPromotions.getClosingHour() >= 0 && loadedPromotions.getClosingHour() <= 24) promotionCalendar.setClosingHour(loadedPromotions.getClosingHour());
                promotionCalendar.setScheduledPromotions(loadedPromotions.getScheduledPromotions() != null ? loadedPromotions.getScheduledPromotions() : new ArrayList<>());
                loadedAny = true;
=======
        File promotionsFile = new File(PROMOS_FILE);
        if (promotionsFile.exists()) {
            try (FileReader reader = new FileReader(promotionsFile)) {
                PromotionCalendar loadedPromotionCalendar = gson.fromJson(reader, PromotionCalendar.class);
                if (loadedPromotionCalendar != null) {
                    if (loadedPromotionCalendar.getBranchName() != null && !loadedPromotionCalendar.getBranchName().trim().isEmpty()) {
                        promotionCalendar.setBranchName(loadedPromotionCalendar.getBranchName());
                    }
                    promotionCalendar.setBranchAddress(loadedPromotionCalendar.getBranchAddress());
                    if (loadedPromotionCalendar.getContactPhone() != null && loadedPromotionCalendar.getContactPhone().trim().matches("\\d+")) {
                        promotionCalendar.setContactPhone(loadedPromotionCalendar.getContactPhone());
                    }
                    if (loadedPromotionCalendar.getOpeningHour() >= 0 && loadedPromotionCalendar.getOpeningHour() <= 24) {
                        promotionCalendar.setOpeningHour(loadedPromotionCalendar.getOpeningHour());
                    }
                    if (loadedPromotionCalendar.getClosingHour() >= 0 && loadedPromotionCalendar.getClosingHour() <= 24) {
                        promotionCalendar.setClosingHour(loadedPromotionCalendar.getClosingHour());
                    }
                    promotionCalendar.setScheduledPromotions(
                            loadedPromotionCalendar.getScheduledPromotions() != null ? loadedPromotionCalendar.getScheduledPromotions() : new ArrayList<>()
                    );
                    loadedAnyFile = true;
                }
            } catch (IOException ioException) {
                System.out.println("[ERROR JSON] Fallo al leer " + PROMOS_FILE);
>>>>>>> 20d22cb1429344c6e6073adbbbfaed986f756695:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/JsonDataManager.java
            }
        } catch (RuntimeException e) {
            throw new IllegalStateException("No fue posible leer los datos de MongoDB Atlas: " + e.getMessage(), e);
        }
        if (loadedAny) {
            saveData(inventory, salesManagement, promotionCalendar);
        }
<<<<<<< HEAD:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/MongoDataManager.java
        return loadedAny;
=======

        return loadedAnyFile;
>>>>>>> 20d22cb1429344c6e6073adbbbfaed986f756695:JEQualityFootwearMaven/src/main/java/ec/edu/espe/JEQualityFootwear/model/JsonDataManager.java
    }

    private static PrintWriter createCsvWriter(String fileName) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(fileName);
        fileOutputStream.write(0xEF);
        fileOutputStream.write(0xBB);
        fileOutputStream.write(0xBF);
        return new PrintWriter(new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8));
    }

    private static String escapeCsv(String rawValue) {
        if (rawValue == null) {
            return "";
        }
        String cleanedValue = rawValue.replace("\"", "\"\"");
        if (cleanedValue.contains(";") || cleanedValue.contains("\"") || cleanedValue.contains("\n")) {
            return "\"" + cleanedValue + "\"";
        }
        return cleanedValue;
    }

    public static boolean exportAdminsToCsv(SalesManagement salesManagement) {
        String fileName = "reporte_admins.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Codigo Empleado;Cedula/RUC;Nombre Completo;Telefono;Correo Electronico;Usuario;Sueldo Base ($ USD)");
            for (StaffMember staffMember : salesManagement.getStaffList()) {
                if (staffMember instanceof Admin) {
                    writer.println(staffMember.getEmployeeCode() + ";"
                            + escapeCsv(staffMember.getId()) + ";"
                            + escapeCsv(staffMember.getName()) + ";"
                            + escapeCsv(staffMember.getPhoneNumber()) + ";"
                            + escapeCsv(staffMember.getEmail()) + ";"
                            + escapeCsv(staffMember.getUsername()) + ";"
                            + String.format("%.2f", staffMember.getSalary()));
                }
            }
            System.out.println("[OK] Reporte generado: " + fileName);
            return true;
        } catch (IOException ioException) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + ioException.getMessage());
            return false;
        }
    }

    public static boolean exportSellersToCsv(SalesManagement salesManagement) {
        String fileName = "reporte_sellers.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Codigo Empleado;Cedula/RUC;Nombre Completo;Telefono;Correo Electronico;Usuario;Ventas Cerradas;Sueldo Base ($ USD);Comisiones ($ USD);Sueldo Total ($ USD)");
            for (StaffMember staffMember : salesManagement.getStaffList()) {
                if (staffMember instanceof Seller) {
                    Seller seller = (Seller) staffMember;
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
        } catch (IOException ioException) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + ioException.getMessage());
            return false;
        }
    }

    public static boolean exportCustomersToCsv(SalesManagement salesManagement) {
        String fileName = "reporte_customers.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Codigo Cliente;Cedula/RUC;Nombre Completo;Telefono;Correo Electronico;Usuario;Compras Realizadas");
            for (Customer customer : salesManagement.getCustomerDirectory()) {
                int completedPurchases = customer.getPurchaseHistory() != null ? customer.getPurchaseHistory().size() : 0;
                writer.println(customer.getCustomerCode() + ";"
                        + escapeCsv(customer.getId()) + ";"
                        + escapeCsv(customer.getName()) + ";"
                        + escapeCsv(customer.getPhoneNumber()) + ";"
                        + escapeCsv(customer.getEmail()) + ";"
                        + escapeCsv(customer.getUsername()) + ";"
                        + completedPurchases);
            }
            System.out.println("[OK] Reporte generado: " + fileName);
            return true;
        } catch (IOException ioException) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + ioException.getMessage());
            return false;
        }
    }

    public static boolean exportInventoryToCsv(Inventory inventory) {
        String fileName = "reporte_inventory.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Codigo Producto;Modelo / Nombre;Seccion;Subcategoria;Talla;Color;Precio Unitario ($ USD);Stock Actual;Unidades Vendidas;Ingresos Generados ($ USD)");
            for (Product product : inventory.getProducts()) {
                String genderSection = product.getCategory() != null ? product.getCategory().getGender() : "Sin Seccion";
                String subCategoryName = product.getCategory() != null ? product.getCategory().getCategoryName() : "Sin Categoria";
                float generatedRevenue = product.getUnitsSold() * product.getPrice();
                writer.println(escapeCsv(product.getProductId()) + ";"
                        + escapeCsv(product.getName()) + ";"
                        + escapeCsv(genderSection) + ";"
                        + escapeCsv(subCategoryName) + ";"
                        + product.getSize() + ";"
                        + escapeCsv(product.getColor()) + ";"
                        + String.format("%.2f", product.getPrice()) + ";"
                        + product.getCurrentStock() + ";"
                        + product.getUnitsSold() + ";"
                        + String.format("%.2f", generatedRevenue));
            }
            System.out.println("[OK] Reporte generado: " + fileName);
            return true;
        } catch (IOException ioException) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + ioException.getMessage());
            return false;
        }
    }

    public static boolean exportInvoicesToCsv(SalesManagement salesManagement) {
        String fileName = "reporte_invoices.csv";
        SimpleDateFormat invoiceDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Nro Factura;Fecha Emision;Cedula/RUC Cliente;Nombre Cliente;Cod Vendedor;Nombre Vendedor;Detalle Productos;Subtotal ($ USD);IVA 15% ($ USD);Total Factura ($ USD);Efectivo Recibido ($ USD);Vuelto ($ USD);Canal de Entrega");
            for (Invoice registeredInvoice : salesManagement.getSalesRegistry()) {
                StringBuilder purchasedItemsSummary = new StringBuilder();
                if (registeredInvoice.getPurchasedItems() != null && registeredInvoice.getPurchasedItemQuantities() != null) {
                    for (int index = 0; index < registeredInvoice.getPurchasedItems().size(); index++) {
                        Product purchasedProduct = registeredInvoice.getPurchasedItems().get(index);
                        int itemQuantity = registeredInvoice.getPurchasedItemQuantities().get(index);
                        if (index > 0) {
                            purchasedItemsSummary.append(" | ");
                        }
                        purchasedItemsSummary.append(itemQuantity).append("x ").append(purchasedProduct.getName()).append(" (").append(purchasedProduct.getProductId()).append(")");
                    }
                }
                String formattedDate = registeredInvoice.getDate() != null ? invoiceDateFormat.format(registeredInvoice.getDate()) : "";
                String customerId = registeredInvoice.getCustomer() != null ? registeredInvoice.getCustomer().getId() : "";
                String customerName = registeredInvoice.getCustomer() != null ? registeredInvoice.getCustomer().getName() : "";
                int sellerEmployeeCode = registeredInvoice.getSeller() != null ? registeredInvoice.getSeller().getEmployeeCode() : 0;
                String sellerName = registeredInvoice.getSeller() != null ? registeredInvoice.getSeller().getName() : "";

                writer.println(escapeCsv(registeredInvoice.getInvoiceNumber()) + ";"
                        + escapeCsv(formattedDate) + ";"
                        + escapeCsv(customerId) + ";"
                        + escapeCsv(customerName) + ";"
                        + sellerEmployeeCode + ";"
                        + escapeCsv(sellerName) + ";"
                        + escapeCsv(purchasedItemsSummary.toString()) + ";"
                        + String.format("%.2f", registeredInvoice.getSubtotal()) + ";"
                        + String.format("%.2f", registeredInvoice.getVatAmount()) + ";"
                        + String.format("%.2f", registeredInvoice.getTotalAmount()) + ";"
                        + String.format("%.2f", registeredInvoice.getCashTendered()) + ";"
                        + String.format("%.2f", registeredInvoice.getChangeDue()) + ";"
                        + escapeCsv(registeredInvoice.getIssuanceChannel()));
            }
            System.out.println("[OK] Reporte generado: " + fileName);
            return true;
        } catch (IOException ioException) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + ioException.getMessage());
            return false;
        }
    }

    public static boolean exportPromotionsToCsv(PromotionCalendar promotionCalendar) {
        String fileName = "reporte_promotions.csv";
        try (PrintWriter writer = createCsvWriter(fileName)) {
            writer.println("Nro;Sucursal;Direccion;Telefono;Horario;Detalle de Promocion Programada");
            String storeSchedule = promotionCalendar.getOpeningHour() + ":00 a " + promotionCalendar.getClosingHour() + ":00";
            List<String> scheduledPromotionsList = promotionCalendar.getScheduledPromotions();
            if (scheduledPromotionsList == null || scheduledPromotionsList.isEmpty()) {
                writer.println("1;"
                        + escapeCsv(promotionCalendar.getBranchName()) + ";"
                        + escapeCsv(promotionCalendar.getBranchAddress()) + ";"
                        + escapeCsv(promotionCalendar.getContactPhone()) + ";"
                        + escapeCsv(storeSchedule) + ";"
                        + "Sin promociones activas");
            } else {
                for (int index = 0; index < scheduledPromotionsList.size(); index++) {
                    writer.println((index + 1) + ";"
                            + escapeCsv(promotionCalendar.getBranchName()) + ";"
                            + escapeCsv(promotionCalendar.getBranchAddress()) + ";"
                            + escapeCsv(promotionCalendar.getContactPhone()) + ";"
                            + escapeCsv(storeSchedule) + ";"
                            + escapeCsv(scheduledPromotionsList.get(index)));
                }
            }
            System.out.println("[OK] Reporte generado: " + fileName);
            return true;
        } catch (IOException ioException) {
            System.out.println("[ERROR CSV] No se pudo generar " + fileName + ": " + ioException.getMessage());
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
}
