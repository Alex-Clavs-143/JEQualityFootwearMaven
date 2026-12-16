package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Customer;
import ec.edu.espe.JEQualityFootwear.model.Person;
import ec.edu.espe.JEQualityFootwear.model.StaffMember;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JToggleButton;

public class FrmUserProfile extends javax.swing.JFrame {

    private final Person user;
    private final Runnable onUpdatedCallback;

    public FrmUserProfile() {
        this(null, null, null);
    }

    public FrmUserProfile(JFrame parent, Person user, Runnable onUpdatedCallback) {
        this.user = user;
        this.onUpdatedCallback = onUpdatedCallback;
        initComponents();
        loadUserData();
        attachToggleEye(txtNewPassword);
        attachToggleEye(txtConfirmPassword);
        setLocationRelativeTo(parent);
    }

    private void loadUserData() {
        if (user == null) {
            return;
        }
        String roleLabel = "Usuario del Sistema";
        String codeLabel = "-";
        if (user instanceof StaffMember) {
            StaffMember sm = (StaffMember) user;
            roleLabel = sm.getClass().getSimpleName().equals("Admin") ? "Administrador" : "Vendedor";
            codeLabel = "#" + sm.getEmployeeCode();
        } else if (user instanceof Customer) {
            roleLabel = "Cliente";
            codeLabel = "#" + ((Customer) user).getCustomerCode();
        }

        txtRole.setText(roleLabel + " (" + codeLabel + ")");
        txtFullName.setText(user.getName());
        txtIdNumber.setText(user.getId());
        txtPhone.setText(user.getPhoneNumber());
        txtEmail.setText(user.getEmail());
        txtUsername.setText(user.getUsername());
    }

    private void attachToggleEye(JPasswordField field) {
        final char defaultEcho = field.getEchoChar();
        JToggleButton btnEye = new JToggleButton("Ver");
        btnEye.setFont(new Font("Segoe UI", Font.BOLD, 10));
        btnEye.setForeground(new Color(109, 25, 36));
        btnEye.setBackground(new Color(196, 152, 59));
        btnEye.setFocusPainted(false);
        btnEye.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEye.setPreferredSize(new Dimension(44, 22));
        btnEye.addActionListener(e -> field.setEchoChar(btnEye.isSelected() ? (char) 0 : defaultEcho));
        field.setLayout(new BorderLayout());
        field.add(btnEye, BorderLayout.EAST);
    }

    private void saveChanges() {
        if (user == null) {
            return;
        }
        String newUser = txtUsername.getText().trim();
        String newPass = new String(txtNewPassword.getPassword()).trim();
        String confPass = new String(txtConfirmPassword.getPassword()).trim();

        if (newUser.isEmpty() || newUser.length() < 4) {
            JOptionPane.showMessageDialog(this, "El nombre de usuario debe tener al menos 4 caracteres.", "Validacion", JOptionPane.WARNING_MESSAGE);
            return;
        }

        SystemController controller = SystemController.getInstance();
        for (StaffMember sm : controller.getSalesManagement().getStaffList()) {
            if (sm != user && sm.getUsername() != null && sm.getUsername().equalsIgnoreCase(newUser)) {
                JOptionPane.showMessageDialog(this, "Ese nombre de usuario ya esta en uso por otro empleado.", "Usuario Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        for (Customer c : controller.getSalesManagement().getCustomerDirectory()) {
            if (c != user && c.getUsername() != null && c.getUsername().equalsIgnoreCase(newUser)) {
                JOptionPane.showMessageDialog(this, "Ese nombre de usuario ya esta en uso por otro cliente.", "Usuario Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        if (!newPass.isEmpty() || !confPass.isEmpty()) {
            if (newPass.length() < 4) {
                JOptionPane.showMessageDialog(this, "La nueva contrasena debe tener al menos 4 caracteres.", "Validacion", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (!newPass.equals(confPass)) {
                JOptionPane.showMessageDialog(this, "Las contrasenas no coinciden.", "Validacion", JOptionPane.WARNING_MESSAGE);
                return;
            }
            user.setPassword(newPass);
        }

        user.setUsername(newUser);
        controller.saveAll();

        if (onUpdatedCallback != null) {
            onUpdatedCallback.run();
        }
        JOptionPane.showMessageDialog(this, "Datos actualizados y guardados correctamente en MongoDB.", "Perfil Actualizado", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblHeaderTitle = new javax.swing.JLabel();
        pnlBody = new javax.swing.JPanel();
        lblRole = new javax.swing.JLabel();
        txtRole = new javax.swing.JTextField();
        lblFullName = new javax.swing.JLabel();
        txtFullName = new javax.swing.JTextField();
        lblIdNumber = new javax.swing.JLabel();
        txtIdNumber = new javax.swing.JTextField();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblSectionCredentials = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblNewPass = new javax.swing.JLabel();
        txtNewPassword = new javax.swing.JPasswordField();
        lblConfirmPass = new javax.swing.JLabel();
        txtConfirmPassword = new javax.swing.JPasswordField();
        btnCancel = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Mi Perfil y Seguridad - Calzado Jorge Enriquez");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(109, 25, 36));

        lblHeaderTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblHeaderTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblHeaderTitle.setText("INFORMACION DE USUARIO Y CREDENCIALES");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblHeaderTitle)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblHeaderTitle)
                .addGap(16, 16, 16))
        );

        pnlBody.setBackground(new java.awt.Color(255, 255, 255));

        lblRole.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblRole.setForeground(new java.awt.Color(58, 42, 40));
        lblRole.setText("Rol / Codigo:");

        txtRole.setEditable(false);
        txtRole.setBackground(new java.awt.Color(248, 245, 242));

        lblFullName.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFullName.setForeground(new java.awt.Color(58, 42, 40));
        lblFullName.setText("Nombre Completo:");

        txtFullName.setEditable(false);
        txtFullName.setBackground(new java.awt.Color(248, 245, 242));

        lblIdNumber.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblIdNumber.setForeground(new java.awt.Color(58, 42, 40));
        lblIdNumber.setText("Cedula / RUC:");

        txtIdNumber.setEditable(false);
        txtIdNumber.setBackground(new java.awt.Color(248, 245, 242));

        lblPhone.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPhone.setForeground(new java.awt.Color(58, 42, 40));
        lblPhone.setText("Telefono:");

        txtPhone.setEditable(false);
        txtPhone.setBackground(new java.awt.Color(248, 245, 242));

        lblEmail.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblEmail.setForeground(new java.awt.Color(58, 42, 40));
        lblEmail.setText("Correo Electronico:");

        txtEmail.setEditable(false);
        txtEmail.setBackground(new java.awt.Color(248, 245, 242));

        lblSectionCredentials.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSectionCredentials.setForeground(new java.awt.Color(109, 25, 36));
        lblSectionCredentials.setText("ACTUALIZAR USUARIO Y CONTRASENA");

        lblUsername.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblUsername.setForeground(new java.awt.Color(58, 42, 40));
        lblUsername.setText("Nombre de Usuario:");

        lblNewPass.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNewPass.setForeground(new java.awt.Color(58, 42, 40));
        lblNewPass.setText("Nueva Contrasena:");

        lblConfirmPass.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblConfirmPass.setForeground(new java.awt.Color(58, 42, 40));
        lblConfirmPass.setText("Confirmar Contrasena:");

        btnCancel.setBackground(new java.awt.Color(248, 245, 242));
        btnCancel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCancel.setForeground(new java.awt.Color(58, 42, 40));
        btnCancel.setText("Cancelar");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        btnSave.setBackground(new java.awt.Color(109, 25, 36));
        btnSave.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setText("Guardar Cambios");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlBodyLayout = new javax.swing.GroupLayout(pnlBody);
        pnlBody.setLayout(pnlBodyLayout);
        pnlBodyLayout.setHorizontalGroup(
            pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBodyLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSectionCredentials, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlBodyLayout.createSequentialGroup()
                        .addGap(0, 150, Short.MAX_VALUE)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlBodyLayout.createSequentialGroup()
                        .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblRole, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblFullName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblIdNumber, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblPhone, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblEmail, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtRole)
                            .addComponent(txtFullName)
                            .addComponent(txtIdNumber)
                            .addComponent(txtPhone)
                            .addComponent(txtEmail)))
                    .addGroup(pnlBodyLayout.createSequentialGroup()
                        .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblUsername, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblNewPass, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblConfirmPass, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtUsername)
                            .addComponent(txtNewPassword)
                            .addComponent(txtConfirmPassword))))
                .addGap(26, 26, 26))
        );
        pnlBodyLayout.setVerticalGroup(
            pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBodyLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRole)
                    .addComponent(txtRole, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFullName)
                    .addComponent(txtFullName, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIdNumber)
                    .addComponent(txtIdNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPhone)
                    .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEmail)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblSectionCredentials)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUsername)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNewPass)
                    .addComponent(txtNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblConfirmPass)
                    .addComponent(txtConfirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlBody, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(pnlBody, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        dispose();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        saveChanges();
    }//GEN-LAST:event_btnSaveActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnSave;
    private javax.swing.JLabel lblConfirmPass;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblHeaderTitle;
    private javax.swing.JLabel lblIdNumber;
    private javax.swing.JLabel lblNewPass;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblSectionCredentials;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel pnlBody;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPasswordField txtConfirmPassword;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtIdNumber;
    private javax.swing.JPasswordField txtNewPassword;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtRole;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}