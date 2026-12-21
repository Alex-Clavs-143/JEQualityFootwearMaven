package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Admin;
import ec.edu.espe.JEQualityFootwear.model.Seller;
import ec.edu.espe.JEQualityFootwear.model.StaffMember;
import ec.edu.espe.JEQualityFootwear.utils.UiThemeUtils;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmAdminStaff extends javax.swing.JFrame {

    private final SystemController controller = SystemController.getInstance();
    private final JFrame parentFrame;
    private final Admin admin;

    public FrmAdminStaff(JFrame parentFrame) {
        this(parentFrame, null);
    }

    public FrmAdminStaff(JFrame parentFrame, Admin currentAdmin) {
        this.parentFrame = parentFrame;
        this.admin = currentAdmin != null
                ? currentAdmin
                : (Admin) controller.getSalesManagement().getStaffList().stream()
                        .filter(s -> s instanceof Admin)
                        .findFirst()
                        .orElse(null);
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        UiThemeUtils.styleTableHeader(tblStaff);
        loadStaffTable();
    }

    private void processPayrollAction(boolean payAll) {
        String actor = admin != null ? admin.getUsername() : "Admin";
        try {
            UiThemeUtils.applyWineOptionPaneTheme();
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
                if (opt != JOptionPane.YES_OPTION) {
                    return;
                }
                controller.getSalesController().payEmployeeSalary(sm.getEmployeeCode(), actor);
            } else {
                float totalNeeded = 0f;
                for (StaffMember s : controller.getSalesManagement().getStaffList()) {
                    totalNeeded += s.calculateSalary();
                }
                float cash = controller.getSalesManagement().getCashRegisterBalance();
                int opt = JOptionPane.showConfirmDialog(this,
                        String.format("Pagar rol mensual a TODOS (%d empleados)?\nTotal requerido: $%.2f\nSaldo actual en caja: $%.2f", controller.getSalesManagement().getStaffList().size(), totalNeeded, cash),
                        "Cierre de Rol Mensual", JOptionPane.YES_NO_OPTION);
                if (opt != JOptionPane.YES_OPTION) {
                    return;
                }
                if (totalNeeded > cash) {
                    showStyledDialog(String.format("Fondos insuficientes en caja ($%.2f) para cubrir toda la nomina ($%.2f).\nIngrese fondos en 'Historial de Ventas y Caja'.", cash, totalNeeded), "Caja Insuficiente", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                for (StaffMember s : new java.util.ArrayList<>(controller.getSalesManagement().getStaffList())) {
                    controller.getSalesController().payEmployeeSalary(s.getEmployeeCode(), actor);
                }
            }
            loadStaffTable();
            showStyledDialog(String.format("Pago registrado en MongoDB (payroll_history).\nNuevo saldo en caja: $%.2f USD", controller.getSalesManagement().getCashRegisterBalance()), "Pago Exitoso", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalStateException ex) {
            showStyledDialog(ex.getMessage() + "\nVaya a 'Historial de Ventas y Caja -> Caja -> Ingresar Fondos' para fondear la caja.", "Fondos Insuficientes", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            showStyledDialog(ex.getMessage(), "Validacion", JOptionPane.WARNING_MESSAGE);
        }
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
        btnEditStaffData = new javax.swing.JButton();
        btnDeleteStaff = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        menuNav = new javax.swing.JMenu();
        mniBack = new javax.swing.JMenuItem();
        mniLogout = new javax.swing.JMenuItem();
        menuPayroll = new javax.swing.JMenu();
        mniPaySelected = new javax.swing.JMenuItem();
        mniPayAll = new javax.swing.JMenuItem();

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

        btnEditStaffData.setBackground(new java.awt.Color(248, 245, 242));
        btnEditStaffData.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEditStaffData.setForeground(new java.awt.Color(58, 42, 40));
        btnEditStaffData.setText("Editar Datos y Usuario");
        btnEditStaffData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditStaffDataActionPerformed(evt);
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

        menuPayroll.setText("Rol de Pagos");

        mniPaySelected.setText("Pagar Rol al Empleado Seleccionado");
        mniPaySelected.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPaySelectedActionPerformed(evt);
            }
        });
        menuPayroll.add(mniPaySelected);

        mniPayAll.setText("Pagar Rol Mensual a Todo el Personal");
        mniPayAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPayAllActionPerformed(evt);
            }
        });
        menuPayroll.add(mniPayAll);

        menuBar.add(menuPayroll);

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
                                .addComponent(btnAddStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnEditStaffData, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnDeleteStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                    .addComponent(btnEditStaffData, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddStaffActionPerformed
        try {
            String codeInput = showStyledInput("Codigo numerico de empleado (ej. 205):", "");
            if (codeInput == null || codeInput.isBlank()) {
                return;
            }
            int empCode = Integer.parseInt(codeInput.trim());

            String id = showStyledInput("Cedula de identidad (exactamente 10 digitos):", "");
            if (id == null) {
                return;
            }
            String name = showStyledInput("Nombre completo:", "");
            if (name == null) {
                return;
            }
            String phone = showStyledInput("Telefono celular (exactamente 10 digitos):", "");
            if (phone == null) {
                return;
            }
            String email = showStyledInput("Correo electronico:", "");
            if (email == null) {
                return;
            }
            String salInput = showStyledInput("Sueldo base mensual ($):", "460.00");
            if (salInput == null) {
                return;
            }
            String user = showStyledInput("Usuario de acceso (minimo 4 caracteres):", "");
            if (user == null) {
                return;
            }
            String pass = showStyledInput("Contrasena (minimo 4 caracteres):", "");
            if (pass == null) {
                return;
            }

            String[] roles = {"Vendedor", "Administrador"};
            UiThemeUtils.applyWineOptionPaneTheme();
            String role = (String) JOptionPane.showInputDialog(this, "Seleccione Rol:", "Rol de Personal", JOptionPane.QUESTION_MESSAGE, null, roles, roles[0]);
            if (role == null) {
                return;
            }

            String actor = admin != null ? admin.getUsername() : "Admin";
            StaffMember staff = controller.getStaffAndCustomerController().createStaffMember(
                    empCode, role, salInput, id, name, phone, email, user, pass, actor
            );
            if (admin != null) {
                admin.manageUser(staff);
            }
            loadStaffTable();
            showStyledDialog("Empleado registrado y guardado en MongoDB correctamente.", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            showStyledDialog("Ingrese un valor numerico valido en el codigo de empleado.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            showStyledDialog(ex.getMessage(), "Datos Invalidos", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnAddStaffActionPerformed

    private void btnDeleteStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteStaffActionPerformed
        StaffMember sm = getSelectedStaffMember();
        if (sm == null) {
            showStyledDialog("Seleccione un empleado de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int code = sm.getEmployeeCode();
        if (admin != null && code == admin.getEmployeeCode()) {
            showStyledDialog("No puede eliminar su propio usuario en sesion.", "Operacion No Permitida", JOptionPane.WARNING_MESSAGE);
            return;
        }
        UiThemeUtils.applyWineOptionPaneTheme();
        if (JOptionPane.showConfirmDialog(this, "Dar de baja al empleado " + sm.getName() + " (#" + code + ")?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            String actor = admin != null ? admin.getUsername() : "Admin";
            controller.getStaffAndCustomerController().deleteStaffMember(code, actor);
            loadStaffTable();
        }
    }//GEN-LAST:event_btnDeleteStaffActionPerformed

    private void btnEditStaffDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditStaffDataActionPerformed
        editSelectedStaffAction();
    }//GEN-LAST:event_btnEditStaffDataActionPerformed

    private void mniBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniBackActionPerformed
        goBack();
    }//GEN-LAST:event_mniBackActionPerformed

    private void mniLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLogoutActionPerformed
        new FrmLogin().setVisible(true);
        if (parentFrame != null) parentFrame.dispose();
        dispose();
    }//GEN-LAST:event_mniLogoutActionPerformed

    private void mniPaySelectedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPaySelectedActionPerformed
        processPayrollAction(false);
    }//GEN-LAST:event_mniPaySelectedActionPerformed

    private void mniPayAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPayAllActionPerformed
        processPayrollAction(true);
    }//GEN-LAST:event_mniPayAllActionPerformed

    private void editSelectedStaffAction() {
        StaffMember sm = getSelectedStaffMember();
        if (sm == null) {
            showStyledDialog("Seleccione un empleado de la tabla para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String actor = admin != null ? admin.getUsername() : "Admin";
        FrmEditPerson editor = new FrmEditPerson(this, true, sm, actor, () -> {
            loadStaffTable();
            if (parentFrame instanceof FrmAdminDashboard dashboard) {
                dashboard.refreshAdminHeader();
            }
        });
        editor.setVisible(true);
    }

    private String showStyledInput(String message, String initialValue) {
        return UiThemeUtils.showStyledInput(this, message, initialValue);
    }

    private void showStyledDialog(String message, String title, int messageType) {
        UiThemeUtils.showStyledDialog(this, message, title, messageType);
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
    private javax.swing.JButton btnEditStaffData;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuNav;
    private javax.swing.JMenu menuPayroll;
    private javax.swing.JMenuItem mniBack;
    private javax.swing.JMenuItem mniLogout;
    private javax.swing.JMenuItem mniPayAll;
    private javax.swing.JMenuItem mniPaySelected;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTable tblStaff;
    // End of variables declaration//GEN-END:variables
}