package ec.edu.espe.JEQualityFootwear.controller;

import ec.edu.espe.JEQualityFootwear.model.Admin;
import ec.edu.espe.JEQualityFootwear.model.Customer;
import ec.edu.espe.JEQualityFootwear.model.SalesManagement;
import ec.edu.espe.JEQualityFootwear.model.Seller;
import ec.edu.espe.JEQualityFootwear.model.StaffMember;
import ec.edu.espe.JEQualityFootwear.utils.ValidationUtils;

public class StaffAndCustomerController {

    private final SystemController systemController;

    public StaffAndCustomerController(SystemController systemController) {
        this.systemController = systemController;
    }

    public StaffMember createStaffMember(String role, String salaryText, String id, String name, String phone,
                                         String email, String username, String password, String actor) {
        validatePersonFields(id, name, phone, email, username, password);
        float salary;
        try {
            salary = Float.parseFloat(salaryText.trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Ingrese un salario base numerico valido.");
        }
        if (salary <= 0) {
            throw new IllegalArgumentException("El salario base debe ser mayor a $0.00.");
        }

        SalesManagement sm = systemController.getSalesManagement();
        if (sm.isIdTaken(id.trim(), null)) {
            throw new IllegalArgumentException("Ya existe un usuario con esa Cedula.");
        }
        if (sm.isPhoneTaken(phone.trim(), null)) {
            throw new IllegalArgumentException("Ya existe un usuario con ese telefono.");
        }
        if (systemController.getAuthController().isUsernameTaken(username.trim(), null)) {
            throw new IllegalArgumentException("Ese nombre de usuario ya esta en uso.");
        }

        int nextCode = sm.getStaffList().stream().mapToInt(StaffMember::getEmployeeCode).max().orElse(100) + 1;
        StaffMember member = "Administrador".equalsIgnoreCase(role)
                ? new Admin(nextCode, salary, id.trim(), name.trim(), phone.trim(), email.trim(), username.trim(), password.trim())
                : new Seller(nextCode, salary, id.trim(), name.trim(), phone.trim(), email.trim(), username.trim(), password.trim());

        sm.getStaffList().add(member);
        systemController.registerAuditEvent("NUEVO_EMPLEADO", "Personal", actor,
                member.getRoleName() + " creado: " + member.getName());
        systemController.saveAll();
        return member;
    }

    public void updateStaffMember(int employeeCode, String name, String salaryText, String phone,
                                  String email, String username, String password, String actor) {
        SalesManagement sm = systemController.getSalesManagement();
        StaffMember target = sm.findStaffByCode(employeeCode);
        if (target == null) {
            throw new IllegalArgumentException("Empleado no encontrado.");
        }
        if (!ValidationUtils.isNotBlank(name) || !ValidationUtils.isValidPhone(phone)
                || !ValidationUtils.isValidEmail(email) || !ValidationUtils.isNotBlank(username)) {
            throw new IllegalArgumentException("Complete todos los campos con formato valido.");
        }
        if (sm.isPhoneTaken(phone.trim(), target)) {
            throw new IllegalArgumentException("Ese telefono ya pertenece a otro usuario.");
        }
        if (systemController.getAuthController().isUsernameTaken(username.trim(), target)) {
            throw new IllegalArgumentException("El nombre de usuario ya esta en uso.");
        }
        if (ValidationUtils.isNotBlank(salaryText)) {
            try {
                float salary = Float.parseFloat(salaryText.trim().replace(",", "."));
                target.setSalary(salary);
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("Salario base invalido.");
            }
        }
        target.setName(name.trim());
        target.setPhoneNumber(phone.trim());
        target.setEmail(email.trim());
        target.setUsername(username.trim());
        if (ValidationUtils.isNotBlank(password)) {
            target.setPassword(password.trim());
        }
        systemController.registerAuditEvent("EDICION_EMPLEADO", "Personal", actor, "Empleado editado: " + target.getName());
        systemController.saveAll();
    }

    public void deleteStaffMember(int employeeCode, String actor) {
        SalesManagement sm = systemController.getSalesManagement();
        StaffMember target = sm.findStaffByCode(employeeCode);
        if (target == null) {
            throw new IllegalArgumentException("Empleado no encontrado.");
        }
        sm.removeStaffByCode(employeeCode);
        systemController.registerAuditEvent("ELIMINACION_EMPLEADO", "Personal", actor, "Empleado eliminado: " + target.getName());
        systemController.saveAll();
    }

    public void updateCustomer(int customerCode, String name, String phone, String email, String actor) {
        SalesManagement sm = systemController.getSalesManagement();
        Customer target = sm.getCustomerDirectory().stream()
                .filter(c -> c.getCustomerCode() == customerCode)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado."));

        if (!ValidationUtils.isNotBlank(name) || !ValidationUtils.isValidPhone(phone) || !ValidationUtils.isValidEmail(email)) {
            throw new IllegalArgumentException("Verifique nombre, telefono de 10 digitos y correo electronico.");
        }
        if (sm.isPhoneTaken(phone.trim(), target)) {
            throw new IllegalArgumentException("Ese telefono ya pertenece a otro usuario.");
        }
        target.setName(name.trim());
        target.setPhoneNumber(phone.trim());
        target.setEmail(email.trim());
        systemController.registerAuditEvent("EDICION_CLIENTE", "Clientes", actor, "Cliente editado: " + target.getName());
        systemController.saveAll();
    }

    public void resetCustomerPassword(int customerCode, String newPassword, String actor) {
        if (!ValidationUtils.isNotBlank(newPassword) || newPassword.trim().length() < 4) {
            throw new IllegalArgumentException("La nueva contrasena debe tener al menos 4 caracteres.");
        }
        Customer target = systemController.getSalesManagement().getCustomerDirectory().stream()
                .filter(c -> c.getCustomerCode() == customerCode)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado."));
        target.setPassword(newPassword.trim());
        systemController.registerAuditEvent("RESET_CLAVE_CLIENTE", "Clientes", actor,
                "Clave restablecida para cliente #" + customerCode);
        systemController.saveAll();
    }

    public void deleteCustomer(int customerCode, String actor) {
        SalesManagement sm = systemController.getSalesManagement();
        Customer target = sm.getCustomerDirectory().stream()
                .filter(c -> c.getCustomerCode() == customerCode)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado."));
        sm.removeCustomerAccount(target);
        systemController.registerAuditEvent("ELIMINACION_CLIENTE", "Clientes", actor, "Cliente eliminado: " + target.getName());
        systemController.saveAll();
    }

    private void validatePersonFields(String id, String name, String phone, String email, String username, String password) {
        if (!ValidationUtils.isValidEcuadorIdOrRuc(id)) {
            throw new IllegalArgumentException("Cedula o RUC ecuatoriano invalido.");
        }
        if (!ValidationUtils.isNotBlank(name) || name.trim().length() < 3) {
            throw new IllegalArgumentException("Ingrese el nombre completo.");
        }
        if (!ValidationUtils.isValidPhone(phone)) {
            throw new IllegalArgumentException("El telefono debe tener 10 digitos.");
        }
        if (!ValidationUtils.isValidEmail(email)) {
            throw new IllegalArgumentException("Correo electronico invalido.");
        }
        if (!ValidationUtils.isNotBlank(username) || username.trim().length() < 4) {
            throw new IllegalArgumentException("El usuario debe tener al menos 4 caracteres.");
        }
        if (!ValidationUtils.isNotBlank(password) || password.trim().length() < 4) {
            throw new IllegalArgumentException("La contrasena debe tener al menos 4 caracteres.");
        }
    }
}