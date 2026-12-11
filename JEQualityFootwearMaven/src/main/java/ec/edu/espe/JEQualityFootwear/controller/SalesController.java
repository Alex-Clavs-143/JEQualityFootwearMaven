package ec.edu.espe.JEQualityFootwear.controller;

import ec.edu.espe.JEQualityFootwear.model.Customer;
import ec.edu.espe.JEQualityFootwear.model.Invoice;
import ec.edu.espe.JEQualityFootwear.model.Payment;
import ec.edu.espe.JEQualityFootwear.model.PayrollRecord;
import ec.edu.espe.JEQualityFootwear.model.Product;
import ec.edu.espe.JEQualityFootwear.model.SalesManagement;
import ec.edu.espe.JEQualityFootwear.model.Seller;
import ec.edu.espe.JEQualityFootwear.model.StaffMember;
import ec.edu.espe.JEQualityFootwear.utils.ValidationUtils;
import java.util.ArrayList;
import java.util.List;

public class SalesController {

    private final SystemController systemController;

    public SalesController(SystemController systemController) {
        this.systemController = systemController;
    }

    public double getEffectiveUnitPrice(Product product) {
        int pct = systemController.getPromotionCalendar().getActiveDiscountForProduct(product.getProductId());
        if (pct > 0) {
            return Math.round(product.getPrice() * (1.0 - pct / 100.0) * 100.0) / 100.0;
        }
        return product.getPrice();
    }

    public float calculateCartSubtotal(List<Product> products, List<Integer> quantities) {
        float subtotal = 0.0f;
        for (int i = 0; i < products.size(); i++) {
            subtotal += (float) (getEffectiveUnitPrice(products.get(i)) * quantities.get(i));
        }
        return subtotal;
    }

    public float calculateCartGrandTotal(List<Product> products, List<Integer> quantities) {
        float subtotal = calculateCartSubtotal(products, quantities);
        return subtotal + (subtotal * Invoice.VAT_RATE);
    }

    public Customer findOrQuickRegisterCustomer(String custId, String name, String phone, String email) {
        SalesManagement sm = systemController.getSalesManagement();
        Customer existing = sm.findCustomerById(custId.trim());
        if (existing != null) {
            return existing;
        }
        if (!ValidationUtils.isNotBlank(name) || !ValidationUtils.isValidPhone(phone) || !ValidationUtils.isValidEmail(email)) {
            throw new IllegalArgumentException("Datos de cliente invalidos (verifique nombre, telefono de 10 digitos y correo).");
        }
        if (sm.isPhoneTaken(phone.trim(), null)) {
            throw new IllegalArgumentException("El telefono ingresado ya pertenece a otro usuario.");
        }
        int nextCode = sm.getCustomerDirectory().stream().mapToInt(Customer::getCustomerCode).max().orElse(1000) + 1;
        Customer created = new Customer(nextCode, custId.trim(), name.trim(), phone.trim(), email.trim(), "cli" + nextCode, "1234");
        sm.getCustomerDirectory().add(created);
        return created;
    }

    public String completeSale(Customer customer, Seller seller, List<Product> cartProducts,
                               List<Integer> cartQuantities, float cashReceived, String channel) {
        if (cartProducts == null || cartProducts.isEmpty()) {
            throw new IllegalArgumentException("Agregue al menos un producto al carrito.");
        }
        if (customer == null) {
            throw new IllegalArgumentException("Debe seleccionar o registrar un cliente.");
        }
        float grandTotal = calculateCartGrandTotal(cartProducts, cartQuantities);
        SalesManagement sm = systemController.getSalesManagement();
        Payment payment = sm.processCashPayment(cashReceived, grandTotal);
        if (!payment.processPayment()) {
            throw new IllegalArgumentException(String.format("Efectivo insuficiente. Total a pagar: $%.2f USD", grandTotal));
        }

        Invoice invoice = sm.registerSale(
                customer, seller, new ArrayList<>(cartProducts), new ArrayList<>(cartQuantities),
                sm.getSystemId(), payment, channel
        );
        systemController.registerAuditEvent("VENTA_REGISTRADA", "Ventas",
                seller != null ? seller.getUsername() : "POS",
                "Factura " + invoice.getInvoiceNumber() + " por $" + String.format("%.2f", invoice.getTotalAmount()));
        systemController.saveAll();

        String receipt = sm.generateReceipt(invoice);
        return invoice.getInvoiceNumber() + "||" + receipt
                + String.format("\nVUELTO ENTREGADO: $%.2f USD", payment.getCashChangeGiven());
    }

    public void registerCashFunding(String amountText, String concept, String actor) {
        float amount;
        try {
            amount = Float.parseFloat(amountText.trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Ingrese un monto numerico valido.");
        }
        String cleanConcept = ValidationUtils.isNotBlank(concept) ? concept.trim() : "Fondeo de caja";
        systemController.getSalesManagement().addCashFunds(amount, cleanConcept);
        systemController.registerAuditEvent("FONDEO_CAJA", "Finanzas", actor,
                String.format("Ingreso de $%.2f (%s)", amount, cleanConcept));
        systemController.saveAll();
    }

    public PayrollRecord payEmployeeSalary(int employeeCode, String actor) {
        SalesManagement sm = systemController.getSalesManagement();
        StaffMember target = sm.findStaffByCode(employeeCode);
        if (target == null) {
            throw new IllegalArgumentException("Empleado no encontrado.");
        }
        PayrollRecord record = sm.payStaffPayroll(target);
        systemController.registerAuditEvent("PAGO_NOMINA", "Finanzas", actor,
                String.format("Pago a %s por $%.2f", target.getName(), record.getTotalPaid()));
        systemController.saveAll();
        return record;
    }
}