package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Customer;
import javax.swing.JOptionPane;

public class FrmRegisterCustomer extends javax.swing.JDialog {

    private final SystemController controller;

    public FrmRegisterCustomer(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        this.controller = SystemController.getInstance();
        initComponents();
        setLocationRelativeTo(parent);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMain = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblUser = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPass = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnSave = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registro de Nuevo Cliente - Jorge Enriquez");
        setResizable(false);

        pnlMain.setBackground(new java.awt.Color(255, 255, 255));
        pnlMain.setForeground(new java.awt.Color(58, 42, 40));

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(109, 25, 36));
        lblHeader.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHeader.setText("REGISTRO DE CUENTA DE CLIENTE");

        lblId.setForeground(new java.awt.Color(58, 42, 40));
        lblId.setText("Cedula (10 digitos) o RUC (13 digitos):");

        lblName.setForeground(new java.awt.Color(58, 42, 40));
        lblName.setText("Nombre Completo:");

        lblPhone.setForeground(new java.awt.Color(58, 42, 40));
        lblPhone.setText("Telefono Celular (10 digitos):");

        lblEmail.setForeground(new java.awt.Color(58, 42, 40));
        lblEmail.setText("Correo Electronico:");

        lblUser.setForeground(new java.awt.Color(58, 42, 40));
        lblUser.setText("Nombre de Usuario:");

        lblPass.setForeground(new java.awt.Color(58, 42, 40));
        lblPass.setText("Contrasena:");

        btnSave.setBackground(new java.awt.Color(109, 25, 36));
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setText("Registrar Cuenta");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnCancel.setBackground(new java.awt.Color(248, 245, 242));
        btnCancel.setForeground(new java.awt.Color(58, 42, 40));
        btnCancel.setForeground(new java.awt.Color(109, 25, 36));
        btnCancel.setText("Cancelar");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlMainLayout = new javax.swing.GroupLayout(pnlMain);
        pnlMain.setLayout(pnlMainLayout);
        pnlMainLayout.setHorizontalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblHeader, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
                    .addComponent(lblId)
                    .addComponent(txtId)
                    .addComponent(lblName)
                    .addComponent(txtName)
                    .addComponent(lblPhone)
                    .addComponent(txtPhone)
                    .addComponent(lblEmail)
                    .addComponent(txtEmail)
                    .addComponent(lblUser)
                    .addComponent(txtUsername)
                    .addComponent(lblPass)
                    .addComponent(txtPassword)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMainLayout.createSequentialGroup()
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        pnlMainLayout.setVerticalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblHeader)
                .addGap(18, 18, 18)
                .addComponent(lblId)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblPhone)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblEmail)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblUser)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblPass)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        try {
            String id = txtId.getText().trim();
            String name = txtName.getText().trim();
            String phone = txtPhone.getText().trim();
            String email = txtEmail.getText().trim();
            String user = txtUsername.getText().trim();
            String pass = new String(txtPassword.getPassword()).trim();

            if (!id.matches("\\d{10}")) {
                showStyledAlert("La cedula debe contener exactamente 10 digitos numericos.", "Validacion de Cedula", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!phone.matches("\\d{10}")) {
                showStyledAlert("El telefono celular debe contener exactamente 10 digitos numericos.", "Validacion de Telefono", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (controller.getSalesManagement().isIdTaken(id, null)) {
                showStyledAlert("Ya existe un usuario o empleado registrado con esa Cedula.", "Cedula Duplicada", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (controller.getSalesManagement().isPhoneTaken(phone, null)) {
                showStyledAlert("Ese numero de telefono ya esta registrado en otro usuario.", "Telefono Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (controller.getSalesManagement().findPersonByIdOrUsername(user) != null) {
                showStyledAlert("Ese nombre de usuario ya esta en uso.", "Usuario Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int code = controller.getSalesManagement().getCustomerDirectory().size() + 1001;
            Customer newCustomer = new Customer(code, id, name, phone, email, user, pass);
            controller.getSalesManagement().getCustomerDirectory().add(newCustomer);
            controller.saveAll();

            showStyledAlert("Cuenta creada exitosamente. Ya puede iniciar sesion.", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
            this.dispose();
        } catch (IllegalArgumentException ex) {
            showStyledAlert(ex.getMessage(), "Datos Invalidos", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void showStyledAlert(String msg, String title, int type) {
        javax.swing.UIManager.put("OptionPane.background", new java.awt.Color(248, 245, 242));
        javax.swing.UIManager.put("Panel.background", new java.awt.Color(248, 245, 242));
        javax.swing.UIManager.put("OptionPane.messageForeground", new java.awt.Color(58, 42, 40));
        javax.swing.UIManager.put("Button.background", new java.awt.Color(109, 25, 36));
        javax.swing.UIManager.put("Button.foreground", java.awt.Color.WHITE);
        JOptionPane.showMessageDialog(this, msg, title, type);
    }

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCancelActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnSave;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblPass;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel pnlMain;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtName;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}