package ec.edu.espe.JEQualityFootwear.controller;

import ec.edu.espe.JEQualityFootwear.model.Customer;
import ec.edu.espe.JEQualityFootwear.model.Person;
import ec.edu.espe.JEQualityFootwear.model.SalesManagement;
import ec.edu.espe.JEQualityFootwear.model.StaffMember;
import ec.edu.espe.JEQualityFootwear.utils.ValidationUtils;

public class AuthController {

    private final SystemController systemController;

    public AuthController(SystemController systemController) {
        this.systemController = systemController;
    }

    public Person authenticate(String username, String password) {
        if (!ValidationUtils.isNotBlank(username) || !ValidationUtils.isNotBlank(password)) {
            return null;
        }
        Person authenticated = systemController.getSalesManagement().authenticateUser(username.trim(), password.trim());
        if (authenticated != null) {
            systemController.registerAuditEvent(
                    "LOGIN",
                    authenticated.getRoleName(),
                    authenticated.getUsername(),
                    "Inicio de sesion exitoso (" + authenticated.getName() + ")"
            );
        }
        return authenticated;
    }

    public Customer registerCustomer(String id, String name, String phone, String email, String username, String password) {
        if (!ValidationUtils.isValidEcuadorIdOrRuc(id)) {
            throw new IllegalArgumentException("Ingrese una Cedula (10 digitos) o RUC (13 digitos terminados en 001) valido.");
        }
        if (!ValidationUtils.isNotBlank(name) || name.trim().length() < 3) {
            throw new IllegalArgumentException("Ingrese el nombre completo del cliente.");
        }
        if (!ValidationUtils.isValidPhone(phone)) {
            throw new IllegalArgumentException("El telefono debe tener exactamente 10 digitos numericos.");
        }
        if (!ValidationUtils.isValidEmail(email)) {
            throw new IllegalArgumentException("Ingrese un correo electronico valido.");
        }
        if (!ValidationUtils.isNotBlank(username) || username.trim().length() < 4) {
            throw new IllegalArgumentException("El nombre de usuario debe tener al menos 4 caracteres.");
        }
        if (!ValidationUtils.isNotBlank(password) || password.trim().length() < 4) {
            throw new IllegalArgumentException("La contrasena debe tener al menos 4 caracteres.");
        }

        SalesManagement sm = systemController.getSalesManagement();
        if (sm.isIdTaken(id.trim(), null)) {
            throw new IllegalArgumentException("Ya existe una cuenta registrada con esa Cedula/RUC.");
        }
        if (sm.isPhoneTaken(phone.trim(), null)) {
            throw new IllegalArgumentException("Ya existe una cuenta registrada con ese telefono.");
        }
        if (isUsernameTaken(username.trim(), null)) {
            throw new IllegalArgumentException("Ese nombre de usuario ya esta en uso.");
        }

        int nextCode = sm.getCustomerDirectory().stream()
                .mapToInt(Customer::getCustomerCode)
                .max()
                .orElse(1000) + 1;

        Customer customer = new Customer(nextCode, id.trim(), name.trim(), phone.trim(),
                email.trim(), username.trim(), password.trim());
        sm.getCustomerDirectory().add(customer);
        systemController.registerAuditEvent("REGISTRO_CLIENTE", "Clientes", customer.getUsername(),
                "Nuevo cliente registrado: " + customer.getName());
        systemController.saveAll();
        return customer;
    }

    public void updateProfile(Person user, String newUsername, String newPassword, String confirmPassword) {
        if (user == null) {
            throw new IllegalArgumentException("No hay un usuario activo en sesion.");
        }
        if (!ValidationUtils.isNotBlank(newUsername) || newUsername.trim().length() < 4) {
            throw new IllegalArgumentException("El nombre de usuario debe tener al menos 4 caracteres.");
        }
        if (isUsernameTaken(newUsername.trim(), user)) {
            throw new IllegalArgumentException("Ese nombre de usuario ya esta en uso por otra cuenta.");
        }
        if (ValidationUtils.isNotBlank(newPassword) || ValidationUtils.isNotBlank(confirmPassword)) {
            if (newPassword.trim().length() < 4) {
                throw new IllegalArgumentException("La nueva contrasena debe tener al menos 4 caracteres.");
            }
            if (!newPassword.trim().equals(confirmPassword.trim())) {
                throw new IllegalArgumentException("Las contrasenas no coinciden.");
            }
            user.setPassword(newPassword.trim());
        }
        user.setUsername(newUsername.trim());
        systemController.registerAuditEvent("ACTUALIZAR_PERFIL", user.getRoleName(), user.getUsername(),
                "Credenciales actualizadas por " + user.getName());
        systemController.saveAll();
    }

    public boolean isUsernameTaken(String username, Person excludedUser) {
        SalesManagement sm = systemController.getSalesManagement();
        for (StaffMember staff : sm.getStaffList()) {
            if (staff != excludedUser && staff.getUsername() != null
                    && staff.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        for (Customer customer : sm.getCustomerDirectory()) {
            if (customer != excludedUser && customer.getUsername() != null
                    && customer.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }
}