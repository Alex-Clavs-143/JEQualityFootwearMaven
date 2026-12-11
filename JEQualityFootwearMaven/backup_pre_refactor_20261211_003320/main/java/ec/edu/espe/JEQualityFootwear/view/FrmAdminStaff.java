package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Admin;
import ec.edu.espe.JEQualityFootwear.model.Person;
import ec.edu.espe.JEQualityFootwear.model.Seller;
import ec.edu.espe.JEQualityFootwear.model.StaffMember;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmAdminStaff extends javax.swing.JFrame {

    private final SystemController controller = SystemController.getInstance();
    private final JFrame parentFrame;
    private final Admin admin;

    public FrmAdminStaff(JFrame parentFrame) {
        this.parentFrame = parentFrame;
        this.admin = (Admin) controller.getSalesManagement().getStaffList().stream().filter(s -> s instanceof Admin).findFirst().orElse(null);
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        tblStaff.getTableHeader().setBackground(new java.awt.Color(107, 20, 26)); tblStaff.getTableHeader().setForeground(java.awt.Color.WHITE);
                loadAllTables();
        javax.swing.JMenu menuPayroll = new javax.swing.JMenu("Rol de Pagos");
        javax.swing.JMenuItem mniPaySelected = new javax.swing.JMenuItem("Pagar Rol al Empleado Seleccionado");
        mniPaySelected.addActionListener(e -> processPayrollAction(false));
        javax.swing.JMenuItem mniPayAll = new javax.swing.JMenuItem("Pagar Rol Mensual a Todo el Personal");
        mniPayAll.addActionListener(e -> processPayrollAction(true));
        menuPayroll.add(mniPaySelected);
        menuPayroll.add(mniPayAll);
        menuBar.add(menuPayroll);
    }

    private void processPayrollAction(boolean payAll) {
        try {
            if (!payAll) {
                StaffMember sm = getSelectedStaffMember();
                if (sm == null) {
                    showStyledDialog("Seleccione un empleado de la tabla para pagar su rol.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                float amount = sm.calculateSalary();
                float cash = controller.getSalesManagement().getCashRegisterBalance();
                int opt = JOptionPane.showConfirmDialog(this,
                        String.format("Pagar rol a %s?\nTotal a pagar: $%.2f\nSaldo actual en caja: $%.2f\n(Si es vendedor, su comision y ventas del mes se reiniciaran a 0)", sm.getName(), amount, cash),
                        "Confirmar Pago de Rol", JOptionPane.YES_NO_OPTION);
                if (opt != JOptionPane.YES_OPTION) return;
                controller.getSalesManagement().payStaffPayroll(sm);
            } else {
                float totalNeeded = 0f;
                for (StaffMember s : controller.getSalesManagement().getStaffList()) totalNeeded += s.calculateSalary();
                float cash = controller.getSalesManagement().getCashRegisterBalance();
                int opt = JOptionPane.showConfirmDialog(this,
                        String.format("Pagar rol mensual a TODOS (%d empleados)?\nTotal requerido: $%.2f\nSaldo actual en caja: $%.2f", controller.getSalesManagement().getStaffList().size(), totalNeeded, cash),
                        "Cierre de Rol Mensual", JOptionPane.YES_NO_OPTION);
                if (opt != JOptionPane.YES_OPTION) return;
                if (totalNeeded > cash) {
                    showStyledDialog(String.format("Fondos insuficientes en caja ($%.2f) para cubrir toda la nomina ($%.2f).\nIngrese fondos en 'Historial de Ventas y Caja'.", cash, totalNeeded), "Caja Insuficiente", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                for (StaffMember s : controller.getSalesManagement().getStaffList()) {
                    controller.getSalesManagement().payStaffPayroll(s);
                }
            }
            controller.saveAll();
            loadStaffTable();
            showStyledDialog(String.format("Pago registrado en MongoDB (payroll_history).\nNuevo saldo en caja: $%.2f USD", controller.getSalesManagement().getCashRegisterBalance()), "Pago Exitoso", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalStateException ex) {
            showStyledDialog(ex.getMessage() + "\nVaya a 'Historial de Ventas y Caja -> Caja -> Ingresar Fondos' para fondear la caja.", "Fondos Insuficientes", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadAllTables() {
        loadStaffTable();
    }

    private void loadStaffTable() {
        DefaultTableModel model = (DefaultTableModel) tblStaff.getModel();
        model.setRowCount(0);
        for (StaffMember s : controller.getSalesManagement().getStaffList()) {
            String role = (s instanceof Seller) ? "Vendedor" : "Administrador";
            double comm = (s instanceof Seller) ? ((Seller) s).getAccumulatedCommission() : 0.0;
            int sales = (s instanceof Seller) ? ((Seller) s).getCompletedSalesCount() : 0;
            model.addRow(new Object[]{
                s.getEmployeeCode(), role, s.getId(), s.getName(),
                s.getPhoneNumber(), s.getUsername(), s.getSalary(), comm, s.calculateSalary(), sales
            });
        }
        lblInfo.setText("Total de personal registrado: " + model.getRowCount());
    }

    private void goBack() {
        if (parentFrame != null) {
            parentFrame.setVisible(true);
        }
        dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        lblInfo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblStaff = new javax.swing.JTable();
        btnAddStaff = new javax.swing.JButton();
        btnEditStaff = new javax.swing.JButton();
        btnDeleteStaff = new javax.swing.JButton();
        btnResetStaffPass = new javax.swing.JButton();
        btnEditStaffData = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        menuNav = new javax.swing.JMenu();
        mniBack = new javax.swing.JMenuItem();
        mniLogout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestion de Empleados y Rol de Pagos");

        pnlTop.setBackground(new java.awt.Color(107, 20, 26));

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("JORGE ENRIQUEZ | Empleados y Rol de Pagos");

        javax.swing.GroupLayout pnlTopLayout = new javax.swing.GroupLayout(pnlTop);
        pnlTop.setLayout(pnlTopLayout);
        pnlTopLayout.setHorizontalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblHeader)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlTopLayout.setVerticalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblHeader)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lblInfo.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblInfo.setForeground(new java.awt.Color(107, 20, 26));
        lblInfo.setText("Personal registrado en el sistema");

        tblStaff.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo", "Rol", "Cedula", "Nombre", "Telefono", "Usuario", "Sueldo Base ($)", "Comision ($)", "Total a Pagar ($)", "Ventas"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblStaff);

        btnAddStaff.setBackground(new java.awt.Color(109, 25, 36));
        btnAddStaff.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddStaff.setForeground(new java.awt.Color(255, 255, 255));
        btnAddStaff.setText("+ Agregar Empleado");
        btnAddStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddStaffActionPerformed(evt);
            }
        });

        btnEditStaff.setBackground(new java.awt.Color(248, 245, 242));
        btnEditStaff.setForeground(new java.awt.Color(58, 42, 40));
        btnEditStaff.setText("Editar Sueldo");
        btnEditStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditStaffActionPerformed(evt);
            }
        });

        btnDeleteStaff.setBackground(new java.awt.Color(248, 245, 242));
        btnDeleteStaff.setForeground(new java.awt.Color(58, 42, 40));
        btnDeleteStaff.setText("Dar de Baja Empleado");
        btnDeleteStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteStaffActionPerformed(evt);
            }
        });

        btnResetStaffPass.setBackground(new java.awt.Color(109, 25, 36));
        btnResetStaffPass.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnResetStaffPass.setForeground(new java.awt.Color(255, 255, 255));
        btnResetStaffPass.setText("Restablecer Clave");
        btnResetStaffPass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetStaffPassActionPerformed(evt);
            }
        });

        btnEditStaffData.setBackground(new java.awt.Color(109, 25, 36));
        btnEditStaffData.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEditStaffData.setForeground(new java.awt.Color(255, 255, 255));
        btnEditStaffData.setText("Editar Datos y Usuario");
        btnEditStaffData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditStaffDataActionPerformed(evt);
            }
        });

        menuNav.setText("Navegacion");

        mniBack.setText("Volver al Panel Principal");
        mniBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniBackActionPerformed(evt);
            }
        });
        menuNav.add(mniBack);

        mniLogout.setText("Cerrar Sesion");
        mniLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniLogoutActionPerformed(evt);
            }
        });
        menuNav.add(mniLogout);

        menuBar.add(menuNav);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlTop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblInfo)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnAddStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnEditStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnDeleteStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnResetStaffPass, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnEditStaffData, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlTop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblInfo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 370, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAddStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnResetStaffPass, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditStaffData, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddStaffActionPerformed(java.awt.event.ActionEvent evt) {                                            
        try {
            String codeInput = showStyledInput("Codigo numerico de empleado (ej. 205):", "");
            if (codeInput == null || codeInput.isBlank()) return;
            int empCode = Integer.parseInt(codeInput.trim());
            if (controller.getSalesManagement().findStaffByCode(empCode) != null) {
                showStyledDialog("Ya existe un empleado con el codigo #" + empCode + ".", "Codigo Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String id = showStyledInput("Cedula de identidad (exactamente 10 digitos):", "");
            if (id == null) return;
            id = id.trim();
            if (!id.matches("\\d{10}")) {
                showStyledDialog("La cedula debe contener exactamente 10 digitos numericos.", "Validacion de Cedula", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (controller.getSalesManagement().isIdTaken(id, null)) {
                showStyledDialog("La cedula " + id + " ya pertenece a otro empleado o cliente.", "Cedula Duplicada", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String name = showStyledInput("Nombre completo:", "");
            if (name == null || name.isBlank()) return;

            String phone = showStyledInput("Telefono celular (exactamente 10 digitos):", "");
            if (phone == null) return;
            phone = phone.trim();
            if (!phone.matches("\\d{10}")) {
                showStyledDialog("El telefono debe contener exactamente 10 digitos numericos.", "Validacion de Telefono", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (controller.getSalesManagement().isPhoneTaken(phone, null)) {
                showStyledDialog("El telefono " + phone + " ya esta registrado en otro usuario.", "Telefono Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String email = showStyledInput("Correo electronico:", "");
            if (email == null || email.isBlank()) return;

            String salInput = showStyledInput("Sueldo base mensual ($):", "460.00");
            if (salInput == null || salInput.isBlank()) return;
            float salary = Float.parseFloat(salInput.trim().replace(",", "."));

            String user = showStyledInput("Usuario de acceso:", "");
            if (user == null || user.isBlank()) return;
            if (controller.getSalesManagement().findPersonByIdOrUsername(user.trim()) != null) {
                showStyledDialog("El nombre de usuario '" + user.trim() + "' ya esta en uso.", "Usuario Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String pass = showStyledInput("Contrasena:", "");
            if (pass == null || pass.isBlank()) return;

            String[] roles = {"Vendedor", "Administrador"};
            applyWineOptionPaneTheme();
            String role = (String) JOptionPane.showInputDialog(this, "Seleccione Rol:", "Rol de Personal", JOptionPane.QUESTION_MESSAGE, null, roles, roles[0]);
            if (role == null) return;

            StaffMember staff = role.equals("Administrador")
                    ? new Admin(empCode, salary, id, name.trim(), phone, email.trim(), user.trim(), pass.trim())
                    : new Seller(empCode, salary, id, name.trim(), phone, email.trim(), user.trim(), pass.trim());

            controller.getSalesManagement().getStaffList().add(staff);
            admin.manageUser(staff);
            controller.saveAll();
            loadStaffTable();
            showStyledDialog("Empleado registrado y guardado en MongoDB correctamente.", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            showStyledDialog("Ingrese un valor numerico valido en codigo o sueldo.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            showStyledDialog(ex.getMessage(), "Datos Invalidos", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnEditStaffActionPerformed(java.awt.event.ActionEvent evt) {                                             
    editSelectedStaffSalaryAction();
}

    private void btnDeleteStaffActionPerformed(java.awt.event.ActionEvent evt) {                                               
        int row = tblStaff.getSelectedRow();
        if (row < 0) return;
        int code = Integer.parseInt(tblStaff.getValueAt(row, 0).toString());
        if (code == admin.getEmployeeCode()) {
            JOptionPane.showMessageDialog(this, "No puede eliminar su propio usuario en sesion.");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Dar de baja al empleado #" + code + "?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            controller.getSalesManagement().removeStaffByCode(code);
            controller.saveAll();
            loadStaffTable();
        }
    }

    private void btnResetStaffPassActionPerformed(java.awt.event.ActionEvent evt) {
        resetSelectedStaffPasswordAction();
    }

    private void btnEditStaffDataActionPerformed(java.awt.event.ActionEvent evt) {
        editSelectedStaffAction();
    }

    private void mniBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniBackActionPerformed
        goBack();
    }//GEN-LAST:event_mniBackActionPerformed

    private void mniLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLogoutActionPerformed
        new FrmLogin().setVisible(true);
        if (parentFrame != null) parentFrame.dispose();
        dispose();
    }//GEN-LAST:event_mniLogoutActionPerformed

    private void editSelectedStaffSalaryAction() {
        ec.edu.espe.JEQualityFootwear.model.StaffMember sm = getSelectedStaffMember();
        if (sm == null) return;

        String input = javax.swing.JOptionPane.showInputDialog(
                this,
                "Ingrese el nuevo sueldo base ($) para " + sm.getName() + " (Cod #" + sm.getEmployeeCode() + "):",
                String.valueOf(sm.getSalary())
        );
        if (input == null) return;

        try {
            float newSalary = Float.parseFloat(input.trim());
            if (newSalary < 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "El sueldo no puede ser negativo.", "Validacion", javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }
            sm.setSalary(newSalary);
            controller.saveAll();
            try {
                java.lang.reflect.Method refresh = this.getClass().getDeclaredMethod("loadAllTables");
                refresh.setAccessible(true);
                refresh.invoke(this);
            } catch (Exception ignored) {}
            javax.swing.JOptionPane.showMessageDialog(this, "Sueldo base actualizado correctamente a $" + String.format("%.2f", newSalary), "Exito", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Ingrese un valor numerico valido.", "Error de Formato", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetSelectedStaffPasswordAction() {
        ec.edu.espe.JEQualityFootwear.model.StaffMember sm = getSelectedStaffMember();
        if (sm == null) return;

        javax.swing.JPasswordField txtNewPass = new javax.swing.JPasswordField();
        javax.swing.JPasswordField txtConfirmPass = new javax.swing.JPasswordField();
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridLayout(0, 1, 4, 4));
        panel.add(new javax.swing.JLabel("Empleado: " + sm.getName() + " (Usuario: " + sm.getUsername() + ")"));
        panel.add(new javax.swing.JLabel("Nueva Contrasena (minimo 4 caracteres):"));
        panel.add(txtNewPass);
        panel.add(new javax.swing.JLabel("Confirmar Nueva Contrasena:"));
        panel.add(txtConfirmPass);

        int res = javax.swing.JOptionPane.showConfirmDialog(this, panel, "Restablecer Clave de Acceso", javax.swing.JOptionPane.OK_CANCEL_OPTION, javax.swing.JOptionPane.PLAIN_MESSAGE);
        if (res != javax.swing.JOptionPane.OK_OPTION) return;

        String p1 = new String(txtNewPass.getPassword()).trim();
        String p2 = new String(txtConfirmPass.getPassword()).trim();

        if (p1.length() < 4) {
            javax.swing.JOptionPane.showMessageDialog(this, "La contrasena debe tener al menos 4 caracteres.", "Validacion", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!p1.equals(p2)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Las contrasenas no coinciden.", "Validacion", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        sm.setPassword(p1);
        controller.saveAll();
        javax.swing.JOptionPane.showMessageDialog(this, "Clave restablecida y guardada en MongoDB correctamente.", "Exito", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void editSelectedStaffAction() {
        StaffMember sm = getSelectedStaffMember();
        if (sm != null) {
            openEditPersonDialog(sm, "Empleado #" + sm.getEmployeeCode());
        }
    }

    

    private void openEditPersonDialog(ec.edu.espe.JEQualityFootwear.model.Person person, String roleTitle) {
        java.awt.Color darkText = new java.awt.Color(58, 42, 40);
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridBagLayout());
        panel.setBackground(new java.awt.Color(248, 245, 242));
        panel.setPreferredSize(new java.awt.Dimension(430, 235));
        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.insets = new java.awt.Insets(5, 6, 5, 6);
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;

        javax.swing.JTextField txtId = new javax.swing.JTextField(person.getId());
        javax.swing.JTextField txtName = new javax.swing.JTextField(person.getName());
        javax.swing.JTextField txtPhone = new javax.swing.JTextField(person.getPhoneNumber());
        javax.swing.JTextField txtEmail = new javax.swing.JTextField(person.getEmail());
        javax.swing.JTextField txtUser = new javax.swing.JTextField(person.getUsername());

        String[] labels = {"Cedula (10 digitos):", "Nombre Completo:", "Telefono (10 digitos):", "Correo Electronico:", "Nombre de Usuario:"};
        javax.swing.JTextField[] fields = {txtId, txtName, txtPhone, txtEmail, txtUser};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; gbc.weightx = 0.38;
            javax.swing.JLabel lbl = new javax.swing.JLabel(labels[i]);
            lbl.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
            lbl.setForeground(darkText);
            panel.add(lbl, gbc);

            gbc.gridx = 1; gbc.weightx = 0.62;
            fields[i].setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
            panel.add(fields[i], gbc);
        }

        applyWineOptionPaneTheme();
        if (javax.swing.JOptionPane.showConfirmDialog(this, panel, "Editar Datos de " + roleTitle, javax.swing.JOptionPane.OK_CANCEL_OPTION, javax.swing.JOptionPane.PLAIN_MESSAGE) != javax.swing.JOptionPane.OK_OPTION) {
            return;
        }

        String newId = txtId.getText().trim();
        String newName = txtName.getText().trim();
        String newPhone = txtPhone.getText().trim();
        String newEmail = txtEmail.getText().trim();
        String newUser = txtUser.getText().trim();

        if (!newId.matches("\\d{10}")) {
            showStyledDialog("La cedula debe tener exactamente 10 digitos numericos.", "Validacion de Cedula", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (controller.getSalesManagement().isIdTaken(newId, person)) {
            showStyledDialog("La cedula " + newId + " ya esta registrada en otro empleado o cliente.", "Cedula Duplicada", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!newPhone.matches("\\d{10}")) {
            showStyledDialog("El telefono debe tener exactamente 10 digitos numericos.", "Validacion de Telefono", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (controller.getSalesManagement().isPhoneTaken(newPhone, person)) {
            showStyledDialog("El telefono " + newPhone + " ya esta registrado en otro usuario.", "Telefono Duplicado", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (newName.isEmpty() || newEmail.isEmpty() || newUser.length() < 4) {
            showStyledDialog("Complete todos los campos correctamente (usuario minimo 4 caracteres).", "Validacion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Person existingUser = controller.getSalesManagement().findPersonByIdOrUsername(newUser);
        if (existingUser != null && existingUser != person) {
            showStyledDialog("El nombre de usuario '" + newUser + "' ya esta en uso.", "Usuario Duplicado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            person.setId(newId);
            person.setName(newName);
            person.setPhoneNumber(newPhone);
            person.setEmail(newEmail);
            person.setUsername(newUser);
            controller.saveAll();
            loadAllTables();
            showStyledDialog("Datos actualizados correctamente en MongoDB.", "Exito", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            showStyledDialog(ex.getMessage(), "Error de Validacion", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String showStyledInput(String message, String initialValue) {
        applyWineOptionPaneTheme();
        Object res = JOptionPane.showInputDialog(this, message, "Calzado Jorge Enriquez", JOptionPane.PLAIN_MESSAGE, null, null, initialValue);
        return res != null ? res.toString() : null;
    }

    private void showStyledDialog(String message, String title, int messageType) {
        applyWineOptionPaneTheme();
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }

    private void applyWineOptionPaneTheme() {
        javax.swing.UIManager.put("OptionPane.background", new java.awt.Color(248, 245, 242));
        javax.swing.UIManager.put("Panel.background", new java.awt.Color(248, 245, 242));
        javax.swing.UIManager.put("OptionPane.messageForeground", new java.awt.Color(58, 42, 40));
    }

        private StaffMember getSelectedStaffMember() {
        int row = tblStaff.getSelectedRow();
        if (row < 0) {
            return null;
        }
        int code = Integer.parseInt(String.valueOf(tblStaff.getValueAt(row, 0)));
        return controller.getSalesManagement().findStaffByCode(code);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddStaff;
    private javax.swing.JButton btnDeleteStaff;
    private javax.swing.JButton btnEditStaff;
    private javax.swing.JButton btnEditStaffData;
    private javax.swing.JButton btnResetStaffPass;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuNav;
    private javax.swing.JMenuItem mniBack;
    private javax.swing.JMenuItem mniLogout;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTable tblStaff;
    // End of variables declaration//GEN-END:variables
}