package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Customer;
import ec.edu.espe.JEQualityFootwear.model.Person;
import ec.edu.espe.JEQualityFootwear.model.StaffMember;
import ec.edu.espe.JEQualityFootwear.utils.UiThemeUtils;
import ec.edu.espe.JEQualityFootwear.utils.ValidationUtils;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JToggleButton;

public class FrmEditPerson extends javax.swing.JDialog {

    private final SystemController controller = SystemController.getInstance();
    private final Person person;
    private final String actor;
    private final Runnable onUpdated;
    private boolean saved = false;

    public FrmEditPerson(java.awt.Frame parent, boolean modal, Person person, String actor, Runnable onUpdated) {
        super(parent, modal);
        this.person = person;
        this.actor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        this.onUpdated = onUpdated;
        initComponents();
        applyTheme();
        attachToggleEye(txtNewPassword);
        attachToggleEye(txtConfirmPassword);
        loadPersonData();
        pack();
        setLocationRelativeTo(parent);
    }

    public boolean isSaved() {
        return saved;
    }

    private void applyTheme() {
        getContentPane().setBackground(UiThemeUtils.CREAM_BG);
        pnlPersonal.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UiThemeUtils.WINE_MAIN, 1),
                " Datos Personales ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                UiThemeUtils.WINE_MAIN
        ));
        pnlEmployment.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UiThemeUtils.GOLD_MAIN, 1),
                " Datos Laborales y Sueldo ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                UiThemeUtils.TEXT_DARK
        ));
        pnlCredentials.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UiThemeUtils.WINE_MAIN, 1),
                " Usuario y Restablecer Clave ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                UiThemeUtils.WINE_MAIN
        ));
        for (javax.swing.JTextField field : new javax.swing.JTextField[]{
            txtId, txtName, txtPhone, txtEmail, txtSalary, txtUsername, txtNewPassword, txtConfirmPassword
        }) {
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UiThemeUtils.WINE_MAIN, 1),
                    BorderFactory.createEmptyBorder(2, 6, 2, 6)
            ));
        }
        txtRoleCode.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 165, 160), 1),
                BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
    }

    private void loadPersonData() {
        if (person == null) {
            return;
        }
        txtId.setText(person.getId());
        txtName.setText(person.getName());
        txtPhone.setText(person.getPhoneNumber());
        txtEmail.setText(person.getEmail());
        txtUsername.setText(person.getUsername());

        if (person instanceof StaffMember staff) {
            String role = staff.getRoleName();
            setTitle("Editar Empleado #" + staff.getEmployeeCode() + " - Jorge Enriquez");
            lblTitle.setText("EDITAR DATOS DE EMPLEADO  |  #" + staff.getEmployeeCode());
            lblSubtitle.setText("Actualice datos personales, sueldo base, usuario o restablezca la clave.");
            pnlEmployment.setVisible(true);
            txtRoleCode.setText(role + " (#" + staff.getEmployeeCode() + ")");
            txtSalary.setText(String.format(Locale.US, "%.2f", staff.getSalary()));
        } else if (person instanceof Customer customer) {
            setTitle("Editar Cliente #" + customer.getCustomerCode() + " - Jorge Enriquez");
            lblTitle.setText("EDITAR DATOS DE CLIENTE  |  #" + customer.getCustomerCode());
            lblSubtitle.setText("Actualice datos personales, usuario o restablezca la clave de acceso.");
            lblId.setText("Cedula (10) o RUC (13) *:");
            pnlEmployment.setVisible(false);
        }
    }

    private void attachToggleEye(JPasswordField field) {
        final char defaultEcho = field.getEchoChar();
        JToggleButton btnEye = new JToggleButton("Ver");
        btnEye.setFont(new Font("Segoe UI", Font.BOLD, 10));
        btnEye.setForeground(UiThemeUtils.WINE_MAIN);
        btnEye.setBackground(UiThemeUtils.GOLD_SOFT);
        btnEye.setFocusPainted(false);
        btnEye.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEye.setPreferredSize(new Dimension(46, 22));
        btnEye.addActionListener(e -> field.setEchoChar(btnEye.isSelected() ? (char) 0 : defaultEcho));
        field.setLayout(new BorderLayout());
        field.add(btnEye, BorderLayout.EAST);
    }

    private void saveChanges() {
        if (person == null) {
            return;
        }
        String newId = txtId.getText().trim();
        String newName = txtName.getText().trim();
        String newPhone = txtPhone.getText().trim();
        String newEmail = txtEmail.getText().trim();
        String newUser = txtUsername.getText().trim();
        String newPass = new String(txtNewPassword.getPassword()).trim();
        String confirmPass = new String(txtConfirmPassword.getPassword()).trim();

        try {
            if (person instanceof StaffMember staff) {
                String salaryText = txtSalary.getText().trim();
                controller.getStaffAndCustomerController().updateStaffMember(
                        staff.getEmployeeCode(), newId, newName, salaryText, newPhone,
                        newEmail, newUser, newPass, confirmPass, actor
                );
            } else if (person instanceof Customer customer) {
                controller.getStaffAndCustomerController().updateCustomer(
                        customer.getCustomerCode(), newId, newName, newPhone,
                        newEmail, newUser, newPass, confirmPass, actor
                );
            }
            saved = true;
            if (onUpdated != null) {
                onUpdated.run();
            }
            UiThemeUtils.showStyledDialog(this,
                    "Datos actualizados y guardados correctamente en MongoDB.",
                    "Cambios Guardados", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (IllegalArgumentException ex) {
            UiThemeUtils.showStyledDialog(this, ex.getMessage(), "Validacion", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            UiThemeUtils.showStyledDialog(this, "Error al guardar los cambios: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        pnlContent = new javax.swing.JPanel();
        pnlPersonal = new javax.swing.JPanel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        pnlEmployment = new javax.swing.JPanel();
        lblRoleCode = new javax.swing.JLabel();
        txtRoleCode = new javax.swing.JTextField();
        lblSalary = new javax.swing.JLabel();
        txtSalary = new javax.swing.JTextField();
        pnlCredentials = new javax.swing.JPanel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblNewPassword = new javax.swing.JLabel();
        txtNewPassword = new javax.swing.JPasswordField();
        lblConfirmPassword = new javax.swing.JLabel();
        txtConfirmPassword = new javax.swing.JPasswordField();
        lblPasswordHint = new javax.swing.JLabel();
        btnCancel = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Editar Datos y Usuario - Jorge Enriquez");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(109, 25, 36));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("EDITAR DATOS Y USUARIO");

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(238, 221, 182));
        lblSubtitle.setText("Actualice la informacion del usuario");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addComponent(lblSubtitle))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblTitle)
                .addGap(2, 2, 2)
                .addComponent(lblSubtitle)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlContent.setBackground(new java.awt.Color(248, 245, 242));
        pnlContent.setLayout(new javax.swing.BoxLayout(pnlContent, javax.swing.BoxLayout.Y_AXIS));

        pnlPersonal.setBackground(new java.awt.Color(255, 255, 255));

        lblId.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblId.setForeground(new java.awt.Color(58, 42, 40));
        lblId.setText("Cedula (10 digitos) *:");

        lblName.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblName.setForeground(new java.awt.Color(58, 42, 40));
        lblName.setText("Nombre Completo *:");

        lblPhone.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPhone.setForeground(new java.awt.Color(58, 42, 40));
        lblPhone.setText("Telefono (10 digitos) *:");

        lblEmail.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblEmail.setForeground(new java.awt.Color(58, 42, 40));
        lblEmail.setText("Correo Electronico *:");

        javax.swing.GroupLayout pnlPersonalLayout = new javax.swing.GroupLayout(pnlPersonal);
        pnlPersonal.setLayout(pnlPersonalLayout);
        pnlPersonalLayout.setHorizontalGroup(
            pnlPersonalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPersonalLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlPersonalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlPersonalLayout.createSequentialGroup()
                        .addGroup(pnlPersonalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblId)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlPersonalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblName)
                            .addComponent(txtName, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)))
                    .addGroup(pnlPersonalLayout.createSequentialGroup()
                        .addGroup(pnlPersonalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPhone)
                            .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlPersonalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblEmail)
                            .addComponent(txtEmail))))
                .addGap(16, 16, 16))
        );
        pnlPersonalLayout.setVerticalGroup(
            pnlPersonalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPersonalLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlPersonalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId)
                    .addComponent(lblName))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPersonalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlPersonalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPhone)
                    .addComponent(lblEmail))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPersonalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlContent.add(pnlPersonal);

        pnlEmployment.setBackground(new java.awt.Color(248, 245, 242));

        lblRoleCode.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblRoleCode.setForeground(new java.awt.Color(58, 42, 40));
        lblRoleCode.setText("Rol / Codigo:");

        txtRoleCode.setEditable(false);
        txtRoleCode.setBackground(new java.awt.Color(248, 245, 242));

        lblSalary.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSalary.setForeground(new java.awt.Color(58, 42, 40));
        lblSalary.setText("Sueldo Base ($ USD) *:");

        javax.swing.GroupLayout pnlEmploymentLayout = new javax.swing.GroupLayout(pnlEmployment);
        pnlEmployment.setLayout(pnlEmploymentLayout);
        pnlEmploymentLayout.setHorizontalGroup(
            pnlEmploymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEmploymentLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlEmploymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRoleCode)
                    .addComponent(txtRoleCode, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlEmploymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSalary)
                    .addComponent(txtSalary, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE))
                .addGap(16, 16, 16))
        );
        pnlEmploymentLayout.setVerticalGroup(
            pnlEmploymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEmploymentLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlEmploymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRoleCode)
                    .addComponent(lblSalary))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlEmploymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtRoleCode, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSalary, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlContent.add(pnlEmployment);

        pnlCredentials.setBackground(new java.awt.Color(255, 255, 255));

        lblUsername.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblUsername.setForeground(new java.awt.Color(58, 42, 40));
        lblUsername.setText("Nombre de Usuario (min. 4 caract.) *:");

        lblNewPassword.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNewPassword.setForeground(new java.awt.Color(58, 42, 40));
        lblNewPassword.setText("Nueva Contrasena (opcional):");

        lblConfirmPassword.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblConfirmPassword.setForeground(new java.awt.Color(58, 42, 40));
        lblConfirmPassword.setText("Confirmar Nueva Contrasena:");

        lblPasswordHint.setFont(new java.awt.Font("Segoe UI", 2, 11)); // NOI18N
        lblPasswordHint.setForeground(new java.awt.Color(109, 25, 36));
        lblPasswordHint.setText("Deje los campos de contrasena en blanco si no desea restablecer la clave actual.");

        javax.swing.GroupLayout pnlCredentialsLayout = new javax.swing.GroupLayout(pnlCredentials);
        pnlCredentials.setLayout(pnlCredentialsLayout);
        pnlCredentialsLayout.setHorizontalGroup(
            pnlCredentialsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCredentialsLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlCredentialsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblUsername)
                    .addComponent(txtUsername)
                    .addComponent(lblPasswordHint, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlCredentialsLayout.createSequentialGroup()
                        .addGroup(pnlCredentialsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNewPassword)
                            .addComponent(txtNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlCredentialsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblConfirmPassword)
                            .addComponent(txtConfirmPassword, javax.swing.GroupLayout.DEFAULT_SIZE, 235, Short.MAX_VALUE))))
                .addGap(16, 16, 16))
        );
        pnlCredentialsLayout.setVerticalGroup(
            pnlCredentialsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCredentialsLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblUsername)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlCredentialsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNewPassword)
                    .addComponent(lblConfirmPassword))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlCredentialsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtConfirmPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(lblPasswordHint)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        pnlContent.add(pnlCredentials);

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlContent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(pnlContent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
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
    private javax.swing.JLabel lblConfirmPassword;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblNewPassword;
    private javax.swing.JLabel lblPasswordHint;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblRoleCode;
    private javax.swing.JLabel lblSalary;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel pnlContent;
    private javax.swing.JPanel pnlCredentials;
    private javax.swing.JPanel pnlEmployment;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlPersonal;
    private javax.swing.JPasswordField txtConfirmPassword;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtName;
    private javax.swing.JPasswordField txtNewPassword;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtRoleCode;
    private javax.swing.JTextField txtSalary;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
