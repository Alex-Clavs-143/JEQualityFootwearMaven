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
        int nextCode = systemController.getSalesManagement().getStaffList().stream()
                .mapToInt(StaffMember::getEmployeeCode).max().orElse(100) + 1;
        return createStaffMember(nextCode, role, salaryText, id, name, phone, email, username, password, actor);
    }

    public StaffMember createStaffMember(int employeeCode, String role, String salaryText, String id, String name, String phone,
                                         String email, String username, String password, String actor) {
        if (employeeCode <= 0) {
            throw new IllegalArgumentException("El codigo de empleado debe ser mayor a 0.");
        }
        SalesManagement sm = systemController.getSalesManagement();
        if (sm.findStaffByCode(employeeCode) != null) {
            throw new IllegalArgumentException("Ya existe un empleado con el codigo #" + employeeCode + ".");
        }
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

        if (sm.isIdTaken(id.trim(), null)) {
            throw new IllegalArgumentException("Ya existe un usuario con esa Cedula.");
        }
        if (sm.isPhoneTaken(phone.trim(), null)) {
            throw new IllegalArgumentException("Ya existe un usuario con ese telefono.");
        }
        if (systemController.getAuthController().isUsernameTaken(username.trim(), null)) {
            throw new IllegalArgumentException("Ese nombre de usuario ya esta en uso.");
        }

        StaffMember member = "Administrador".equalsIgnoreCase(role)
                ? new Admin(employeeCode, salary, id.trim(), name.trim(), phone.trim(), email.trim(), username.trim(), password.trim())
                : new Seller(employeeCode, salary, id.trim(), name.trim(), phone.trim(), email.trim(), username.trim(), password.trim());

        sm.getStaffList().add(member);
        String safeActor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        systemController.registerAuditEvent("NUEVO_EMPLEADO", "Personal", safeActor,
                member.getRoleName() + " creado: #" + employeeCode + " " + member.getName());
        systemController.saveAll();
        return member;
    }

    public void updateStaffMember(int employeeCode, String name, String salaryText, String phone,
                                  String email, String username, String password, String actor) {
        StaffMember target = systemController.getSalesManagement().findStaffByCode(employeeCode);
        if (target == null) {
            throw new IllegalArgumentException("Empleado no encontrado.");
        }
        updateStaffMember(employeeCode, target.getId(), name, salaryText, phone, email, username, password, password, actor);
    }

    public void updateStaffMember(int employeeCode, String id, String name, String salaryText, String phone,
                                  String email, String username, String newPassword, String confirmPassword, String actor) {
        SalesManagement sm = systemController.getSalesManagement();
        StaffMember target = sm.findStaffByCode(employeeCode);
        if (target == null) {
            throw new IllegalArgumentException("Empleado no encontrado.");
        }
        validateEditablePersonFields(target, id, name, phone, email, username, newPassword, confirmPassword);

        if (!ValidationUtils.isNotBlank(salaryText)) {
            throw new IllegalArgumentException("Ingrese el sueldo base mensual del empleado.");
        }
        float salary;
        try {
            salary = Float.parseFloat(salaryText.trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Ingrese un sueldo base numerico valido (ej. 460.00).");
        }
        if (salary < 0) {
            throw new IllegalArgumentException("El sueldo base no puede ser negativo.");
        }

        target.setId(id.trim());
        target.setName(name.trim());
        target.setPhoneNumber(phone.trim());
        target.setEmail(email.trim());
        target.setUsername(username.trim());
        target.setSalary(salary);
        boolean passwordChanged = false;
        if (ValidationUtils.isNotBlank(newPassword)) {
            target.setPassword(newPassword.trim());
            passwordChanged = true;
        }
        String safeActor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        String detail = "Empleado editado: #" + employeeCode + " " + target.getName()
                + String.format(" (Sueldo: $%.2f", salary) + (passwordChanged ? ", clave restablecida)" : ")");
        systemController.registerAuditEvent("EDICION_EMPLEADO", "Personal", safeActor, detail);
        systemController.saveAll();
    }

    public void deleteStaffMember(int employeeCode, String actor) {
        SalesManagement sm = systemController.getSalesManagement();
        StaffMember target = sm.findStaffByCode(employeeCode);
        if (target == null) {
            throw new IllegalArgumentException("Empleado no encontrado.");
        }
        sm.removeStaffByCode(employeeCode);
        String safeActor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        systemController.registerAuditEvent("ELIMINACION_EMPLEADO", "Personal", safeActor, "Empleado eliminado: " + target.getName());
        systemController.saveAll();
    }

    public void updateCustomer(int customerCode, String name, String phone, String email, String actor) {
        Customer target = findCustomerByCode(customerCode);
        updateCustomer(customerCode, target.getId(), name, phone, email, target.getUsername(), null, null, actor);
    }

    public void updateCustomer(int customerCode, String id, String name, String phone, String email,
                               String username, String newPassword, String confirmPassword, String actor) {
        Customer target = findCustomerByCode(customerCode);
        validateEditablePersonFields(target, id, name, phone, email, username, newPassword, confirmPassword);

        target.setId(id.trim());
        target.setName(name.trim());
        target.setPhoneNumber(phone.trim());
        target.setEmail(email.trim());
        target.setUsername(username.trim());
        boolean passwordChanged = false;
        if (ValidationUtils.isNotBlank(newPassword)) {
            target.setPassword(newPassword.trim());
            passwordChanged = true;
        }
        String safeActor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        String detail = "Cliente editado: #" + customerCode + " " + target.getName()
                + (passwordChanged ? " (clave restablecida)" : "");
        systemController.registerAuditEvent("EDICION_CLIENTE", "Clientes", safeActor, detail);
        systemController.saveAll();
    }

    public void resetCustomerPassword(int customerCode, String newPassword, String actor) {
        if (!ValidationUtils.isNotBlank(newPassword) || newPassword.trim().length() < 4) {
            throw new IllegalArgumentException("La nueva contrasena debe tener al menos 4 caracteres.");
        }
        Customer target = findCustomerByCode(customerCode);
        target.setPassword(newPassword.trim());
        String safeActor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        systemController.registerAuditEvent("RESET_CLAVE_CLIENTE", "Clientes", safeActor,
                "Clave restablecida para cliente #" + customerCode);
        systemController.saveAll();
    }

    public void deleteCustomer(int customerCode, String actor) {
        SalesManagement sm = systemController.getSalesManagement();
        Customer target = findCustomerByCode(customerCode);
        sm.removeCustomerAccount(target);
        String safeActor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        systemController.registerAuditEvent("ELIMINACION_CLIENTE", "Clientes", safeActor, "Cliente eliminado: " + target.getName());
        systemController.saveAll();
    }

    private Customer findCustomerByCode(int customerCode) {
        return systemController.getSalesManagement().getCustomerDirectory().stream()
                .filter(c -> c.getCustomerCode() == customerCode)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado."));
    }

    private void validateEditablePersonFields(ec.edu.espe.JEQualityFootwear.model.Person target,
                                              String id, String name, String phone, String email,
                                              String username, String newPassword, String confirmPassword) {
        boolean isCustomer = target instanceof Customer;
        if (isCustomer) {
            if (!ValidationUtils.isValidEcuadorIdOrRuc(id)) {
                throw new IllegalArgumentException("Ingrese una Cedula (10 digitos) o RUC (13 digitos terminados en 001) valido.");
            }
        } else if (!ValidationUtils.isNotBlank(id) || !id.trim().matches("\\d{10}")) {
            throw new IllegalArgumentException("La cedula debe tener exactamente 10 digitos numericos.");
        }
        SalesManagement sm = systemController.getSalesManagement();
        if (sm.isIdTaken(id.trim(), target)) {
            throw new IllegalArgumentException("La cedula " + id.trim() + " ya esta registrada en otro usuario.");
        }
        if (!ValidationUtils.isNotBlank(name) || name.trim().length() < 3) {
            throw new IllegalArgumentException("Ingrese el nombre completo (minimo 3 caracteres).");
        }
        if (!ValidationUtils.isValidPhone(phone)) {
            throw new IllegalArgumentException("El telefono debe tener exactamente 10 digitos numericos.");
        }
        if (sm.isPhoneTaken(phone.trim(), target)) {
            throw new IllegalArgumentException("El telefono " + phone.trim() + " ya pertenece a otro usuario.");
        }
        if (!ValidationUtils.isValidEmail(email)) {
            throw new IllegalArgumentException("Ingrese un correo electronico valido.");
        }
        if (!ValidationUtils.isNotBlank(username) || username.trim().length() < 4) {
            throw new IllegalArgumentException("El nombre de usuario debe tener al menos 4 caracteres.");
        }
        if (systemController.getAuthController().isUsernameTaken(username.trim(), target)) {
            throw new IllegalArgumentException("El nombre de usuario '" + username.trim() + "' ya esta en uso.");
        }
        if (ValidationUtils.isNotBlank(newPassword) || ValidationUtils.isNotBlank(confirmPassword)) {
            String p1 = newPassword != null ? newPassword.trim() : "";
            String p2 = confirmPassword != null ? confirmPassword.trim() : "";
            if (p1.length() < 4) {
                throw new IllegalArgumentException("La nueva contrasena debe tener al menos 4 caracteres.");
            }
            if (!p1.equals(p2)) {
                throw new IllegalArgumentException("Las contrasenas no coinciden.");
            }
        }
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