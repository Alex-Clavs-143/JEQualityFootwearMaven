package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Customer;
import ec.edu.espe.JEQualityFootwear.model.Person;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

public class FrmAdminCustomers extends javax.swing.JFrame {

    private final SystemController controller = SystemController.getInstance();
    private final JFrame parentFrame;

    public FrmAdminCustomers(JFrame parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        tblCustomers.getTableHeader().setBackground(new java.awt.Color(107, 20, 26));
        tblCustomers.getTableHeader().setForeground(java.awt.Color.WHITE);
        loadCustomersTable();
    }

    private void loadCustomersTable() {
        DefaultTableModel model = (DefaultTableModel) tblCustomers.getModel();
        model.setRowCount(0);
        for (Customer c : controller.getSalesManagement().getCustomerDirectory()) {
            int purchases = c.getPurchaseHistory() != null ? c.getPurchaseHistory().size() : 0;
            model.addRow(new Object[]{
                c.getCustomerCode(), c.getId(), c.getName(),
                c.getPhoneNumber(), c.getEmail(), c.getUsername(), purchases
            });
        }
        lblInfo.setText("Total de clientes registrados: " + model.getRowCount());
    }

    private Customer getSelectedCustomer() {
        int row = tblCustomers.getSelectedRow();
        if (row < 0) {
            return null;
        }
        String cedula = String.valueOf(tblCustomers.getValueAt(row, 1));
        return controller.getSalesManagement().findCustomerById(cedula);
    }

    private void goBack() {
        if (parentFrame != null) {
            parentFrame.setVisible(true);
        }
        dispose();
    }

    private void applyWineOptionPaneTheme() {
        Color cream = new Color(248, 245, 242);
        Color wine = new Color(109, 25, 36);
        UIManager.put("OptionPane.background", cream);
        UIManager.put("Panel.background", cream);
        UIManager.put("OptionPane.messageForeground", new Color(58, 42, 40));
    }

    private void openEditPersonDialog(Person person, String title) {
        applyWineOptionPaneTheme();
        Color wine = new Color(109, 25, 36);
        Color cream = new Color(248, 245, 242);
        Color dark = new Color(58, 42, 40);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBackground(cream);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        Font lblFont = new Font("Segoe UI", Font.BOLD, 12);
        JLabel lId = new JLabel("Cedula (10 digitos):"); lId.setFont(lblFont); lId.setForeground(dark);
        JLabel lName = new JLabel("Nombre Completo:"); lName.setFont(lblFont); lName.setForeground(dark);
        JLabel lPhone = new JLabel("Telefono (10 digitos):"); lPhone.setFont(lblFont); lPhone.setForeground(dark);
        JLabel lEmail = new JLabel("Correo Electronico:"); lEmail.setFont(lblFont); lEmail.setForeground(dark);
        JLabel lUser = new JLabel("Nombre de Usuario:"); lUser.setFont(lblFont); lUser.setForeground(dark);

        JTextField txtId = new JTextField(person.getId(), 20);
        JTextField txtName = new JTextField(person.getName(), 20);
        JTextField txtPhone = new JTextField(person.getPhoneNumber(), 20);
        JTextField txtEmail = new JTextField(person.getEmail(), 20);
        JTextField txtUser = new JTextField(person.getUsername(), 20);

        for (JTextField tf : new JTextField[]{txtId, txtName, txtPhone, txtEmail, txtUser}) {
            tf.setBorder(new LineBorder(wine, 1));
        }

        panel.add(lId); panel.add(txtId);
        panel.add(lName); panel.add(txtName);
        panel.add(lPhone); panel.add(txtPhone);
        panel.add(lEmail); panel.add(txtEmail);
        panel.add(lUser); panel.add(txtUser);

        int res = JOptionPane.showConfirmDialog(this, panel, title, JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res != JOptionPane.OK_OPTION) return;

        try {
            String newId = txtId.getText().trim();
            String newName = txtName.getText().trim();
            String newPhone = txtPhone.getText().trim();
            String newEmail = txtEmail.getText().trim();
            String newUser = txtUser.getText().trim();

            if (!newId.equals(person.getId()) && controller.getSalesManagement().isIdTaken(newId, person)) {
                throw new IllegalArgumentException("La cedula ingresada ya pertenece a otro usuario.");
            }
            if (!newPhone.equals(person.getPhoneNumber()) && controller.getSalesManagement().isPhoneTaken(newPhone, person)) {
                throw new IllegalArgumentException("El telefono ingresado ya pertenece a otro usuario.");
            }
            Person existingUser = controller.getSalesManagement().findPersonByIdOrUsername(newUser);
            if (existingUser != null && existingUser != person) {
                throw new IllegalArgumentException("El nombre de usuario ya esta en uso.");
            }

            person.setId(newId);
            person.setName(newName);
            person.setPhoneNumber(newPhone);
            person.setEmail(newEmail);
            person.setUsername(newUser);

            controller.saveAll();
            loadCustomersTable();
            JOptionPane.showMessageDialog(this, "Datos actualizados exitosamente.", "Actualizacion Exitosa", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Validacion", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        lblInfo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCustomers = new javax.swing.JTable();
        btnResetPass = new javax.swing.JButton();
        btnDeleteCustomer = new javax.swing.JButton();
        btnEditCustomerData = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        menuNav = new javax.swing.JMenu();
        mniBack = new javax.swing.JMenuItem();
        mniLogout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Clientes Registrados");

        pnlTop.setBackground(new java.awt.Color(107, 20, 26));

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("JORGE ENRIQUEZ | Clientes Registrados");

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
        lblInfo.setText("Clientes registrados en el sistema");

        tblCustomers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Codigo", "Cedula", "Nombre", "Telefono", "Correo", "Usuario", "Compras"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblCustomers);

        btnResetPass.setBackground(new java.awt.Color(109, 25, 36));
        btnResetPass.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnResetPass.setForeground(new java.awt.Color(255, 255, 255));
        btnResetPass.setText("Restablecer Clave");
        btnResetPass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetPassActionPerformed(evt);
            }
        });

        btnDeleteCustomer.setBackground(new java.awt.Color(248, 245, 242));
        btnDeleteCustomer.setForeground(new java.awt.Color(58, 42, 40));
        btnDeleteCustomer.setText("Eliminar Cuenta Cliente");
        btnDeleteCustomer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteCustomerActionPerformed(evt);
            }
        });

        btnEditCustomerData.setBackground(new java.awt.Color(109, 25, 36));
        btnEditCustomerData.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEditCustomerData.setForeground(new java.awt.Color(255, 255, 255));
        btnEditCustomerData.setText("Editar Datos y Usuario");
        btnEditCustomerData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditCustomerDataActionPerformed(evt);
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
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 860, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblInfo)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnResetPass, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnDeleteCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnEditCustomerData, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                    .addComponent(btnResetPass, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditCustomerData, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnResetPassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetPassActionPerformed
        Customer c = getSelectedCustomer();
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla.");
            return;
        }
        applyWineOptionPaneTheme();
        JPanel p = new JPanel(new GridLayout(1, 2, 10, 10));
        p.setBackground(new Color(248, 245, 242));
        p.setBorder(new EmptyBorder(10, 10, 10, 10));
        JLabel lbl = new JLabel("Nueva Contrasena:");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(new Color(58, 42, 40));
        JPasswordField txtPass = new JPasswordField(18);
        txtPass.setBorder(new LineBorder(new Color(109, 25, 36), 1));
        p.add(lbl);
        p.add(txtPass);

        int res = JOptionPane.showConfirmDialog(this, p, "Restablecer Clave - " + c.getName(), JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res != JOptionPane.OK_OPTION) return;
        try {
            c.setPassword(new String(txtPass.getPassword()).trim());
            controller.saveAll();
            JOptionPane.showMessageDialog(this, "Contrasena actualizada exitosamente.", "Seguridad", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validacion", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnResetPassActionPerformed

    private void btnDeleteCustomerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteCustomerActionPerformed
        Customer c = getSelectedCustomer();
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla.");
            return;
        }
        applyWineOptionPaneTheme();
        if (JOptionPane.showConfirmDialog(this, "Eliminar la cuenta de " + c.getName() + "?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            controller.getSalesManagement().removeCustomerAccount(c);
            controller.saveAll();
            loadCustomersTable();
        }
    }//GEN-LAST:event_btnDeleteCustomerActionPerformed

    private void btnEditCustomerDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditCustomerDataActionPerformed
        Customer c = getSelectedCustomer();
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla.");
            return;
        }
        openEditPersonDialog(c, "Editar Datos de Cliente #" + c.getCustomerCode());
    }//GEN-LAST:event_btnEditCustomerDataActionPerformed

    private void mniBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniBackActionPerformed
        goBack();
    }//GEN-LAST:event_mniBackActionPerformed

    private void mniLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLogoutActionPerformed
        new FrmLogin().setVisible(true);
        if (parentFrame != null) parentFrame.dispose();
        dispose();
    }//GEN-LAST:event_mniLogoutActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDeleteCustomer;
    private javax.swing.JButton btnEditCustomerData;
    private javax.swing.JButton btnResetPass;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuNav;
    private javax.swing.JMenuItem mniBack;
    private javax.swing.JMenuItem mniLogout;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTable tblCustomers;
    // End of variables declaration//GEN-END:variables
}