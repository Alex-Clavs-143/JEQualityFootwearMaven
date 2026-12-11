package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.*;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public class FrmLogin extends javax.swing.JFrame {

    private final SystemController controller;

    public FrmLogin() {
        this.controller = SystemController.getInstance();
        initComponents();
        setLocationRelativeTo(null);
        setupPasswordToggle();
        refreshStoreStatus();
    }

    private void refreshStoreStatus() {
        PromotionCalendar cal = controller.getPromotionCalendar();
        String estado = cal.isStoreOpen() ? "TIENDA ABIERTA (" + cal.getOpeningHour() + ":00 - " + cal.getClosingHour() + ":00)" : "TIENDA CERRADA";
        lblStoreStatus.setText("Sucursal: " + cal.getBranchName() + " | " + estado);
    }

    
    private void setupPasswordToggle() {
        final char defaultEchoChar = txtPassword.getEchoChar();
        final java.awt.Color wineColor = new java.awt.Color(109, 25, 36);
        final java.awt.Color goldColor = new java.awt.Color(196, 152, 59);

        javax.swing.JToggleButton btnTogglePwd = new javax.swing.JToggleButton();
        btnTogglePwd.setToolTipText("Mostrar / Ocultar contraseña");
        btnTogglePwd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnTogglePwd.setFocusPainted(false);
        btnTogglePwd.setBorderPainted(false);
        btnTogglePwd.setContentAreaFilled(false);
        btnTogglePwd.setPreferredSize(new java.awt.Dimension(30, 24));

        javax.swing.Icon eyeClosedIcon = new javax.swing.Icon() {
            @Override public int getIconWidth() { return 20; }
            @Override public int getIconHeight() { return 16; }
            @Override public void paintIcon(java.awt.Component c, java.awt.Graphics g, int x, int y) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(wineColor);
                g2.setStroke(new java.awt.BasicStroke(1.8f));
                g2.drawArc(x + 2, y + 3, 16, 10, 0, 180);
                g2.drawArc(x + 2, y + 3, 16, 10, 180, 180);
                g2.fillOval(x + 7, y + 5, 6, 6);
                g2.setColor(goldColor);
                g2.drawLine(x + 3, y + 13, x + 17, y + 3);
                g2.dispose();
            }
        };

        javax.swing.Icon eyeOpenIcon = new javax.swing.Icon() {
            @Override public int getIconWidth() { return 20; }
            @Override public int getIconHeight() { return 16; }
            @Override public void paintIcon(java.awt.Component c, java.awt.Graphics g, int x, int y) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(goldColor);
                g2.setStroke(new java.awt.BasicStroke(1.8f));
                g2.drawArc(x + 2, y + 3, 16, 10, 0, 180);
                g2.drawArc(x + 2, y + 3, 16, 10, 180, 180);
                g2.setColor(wineColor);
                g2.fillOval(x + 7, y + 5, 6, 6);
                g2.dispose();
            }
        };

        btnTogglePwd.setIcon(eyeClosedIcon);
        btnTogglePwd.setSelectedIcon(eyeOpenIcon);

        btnTogglePwd.addActionListener(e -> {
            if (btnTogglePwd.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar(defaultEchoChar);
            }
        });

        txtPassword.setLayout(new java.awt.BorderLayout());
        txtPassword.add(btnTogglePwd, java.awt.BorderLayout.EAST);
        javax.swing.border.Border currentBorder = txtPassword.getBorder();
        javax.swing.border.Border rightMargin = javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 32);
        txtPassword.setBorder(currentBorder != null
            ? javax.swing.BorderFactory.createCompoundBorder(currentBorder, rightMargin)
            : rightMargin);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        pnlAccentLine = new javax.swing.JPanel();
        pnlBody = new javax.swing.JPanel();
        lblUser = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPass = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnLogin = new javax.swing.JButton();
        btnRegister = new javax.swing.JButton();
        btnPromotions = new javax.swing.JButton();
        lblStoreStatus = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Jorge Enriquez - Inicio de Sesion");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(109, 25, 36));
        pnlHeader.setForeground(new java.awt.Color(255, 255, 255));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 21)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("JORGE ENRIQUEZ");

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(224, 187, 108));
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitle.setText("ESTILOS Y MODELOS  |  ACCESO AL SISTEMA");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, 421, Short.MAX_VALUE)
                    .addComponent(lblSubtitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pnlAccentLine.setBackground(new java.awt.Color(196, 152, 59));
        pnlAccentLine.setForeground(new java.awt.Color(58, 42, 40));

        javax.swing.GroupLayout pnlAccentLineLayout = new javax.swing.GroupLayout(pnlAccentLine);
        pnlAccentLine.setLayout(pnlAccentLineLayout);
        pnlAccentLineLayout.setHorizontalGroup(
            pnlAccentLineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        pnlAccentLineLayout.setVerticalGroup(
            pnlAccentLineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 4, Short.MAX_VALUE)
        );

        pnlBody.setBackground(new java.awt.Color(255, 255, 255));
        pnlBody.setForeground(new java.awt.Color(58, 42, 40));

        lblUser.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblUser.setForeground(new java.awt.Color(109, 25, 36));
        lblUser.setText("Usuario:");

        txtUsername.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        lblPass.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblPass.setForeground(new java.awt.Color(109, 25, 36));
        lblPass.setText("Contraseña:");

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPasswordActionPerformed(evt);
            }
        });

        btnLogin.setBackground(new java.awt.Color(109, 25, 36));
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setText("INICIAR SESION");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });

        btnRegister.setBackground(new java.awt.Color(196, 152, 59));
        btnRegister.setForeground(new java.awt.Color(58, 42, 40));
        btnRegister.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRegister.setForeground(new java.awt.Color(58, 42, 40));
        btnRegister.setText("Crear Cuenta Cliente");
        btnRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterActionPerformed(evt);
            }
        });

        btnPromotions.setBackground(new java.awt.Color(248, 245, 242));
        btnPromotions.setForeground(new java.awt.Color(58, 42, 40));
        btnPromotions.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPromotions.setForeground(new java.awt.Color(109, 25, 36));
        btnPromotions.setText("Promociones y Horarios");
        btnPromotions.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPromotionsActionPerformed(evt);
            }
        });

        lblStoreStatus.setFont(new java.awt.Font("Segoe UI", 2, 11)); // NOI18N
        lblStoreStatus.setForeground(new java.awt.Color(122, 102, 74));
        lblStoreStatus.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblStoreStatus.setText("Estado de tienda...");

        javax.swing.GroupLayout pnlBodyLayout = new javax.swing.GroupLayout(pnlBody);
        pnlBody.setLayout(pnlBodyLayout);
        pnlBodyLayout.setHorizontalGroup(
            pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBodyLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblUser)
                    .addComponent(txtUsername)
                    .addComponent(lblPass)
                    .addComponent(txtPassword)
                    .addComponent(btnLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlBodyLayout.createSequentialGroup()
                        .addComponent(btnRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnPromotions, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblStoreStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        pnlBodyLayout.setVerticalGroup(
            pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBodyLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblUser)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblPass)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(btnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPromotions, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblStoreStatus)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlAccentLine, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlBody, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(pnlAccentLine, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(pnlBody, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese usuario y contrasena.", "Campos requeridos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Person logged = controller.getSalesManagement().authenticateUser(user, pass);
        if (logged == null) {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas. Verifique sus datos.", "Acceso Denegado", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String roleName = (logged instanceof Admin) ? "Administrador" : (logged instanceof Seller) ? "Vendedor" : "Cliente";
        controller.registerAuditEvent("INICIO_SESION", "Autenticacion", logged.getName() + " (" + user + ")", "Inicio de sesion exitoso como " + roleName);

        this.dispose();
        if (logged instanceof Admin admin) {
            new FrmAdminDashboard(admin).setVisible(true);
        } else if (logged instanceof Seller seller) {
            new FrmSellerDashboard(seller).setVisible(true);
        } else if (logged instanceof Customer customer) {
            new FrmCustomerDashboard(customer).setVisible(true);
        }
    }//GEN-LAST:event_btnLoginActionPerformed

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed
        new FrmRegisterCustomer(this, true).setVisible(true);
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void btnPromotionsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPromotionsActionPerformed
        JOptionPane.showMessageDialog(this, controller.getPromotionCalendar().getStoreStatusReport(), "Calendario y Estado de Tienda", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnPromotionsActionPerformed

    private void txtPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPasswordActionPerformed
        btnLoginActionPerformed(evt);
    }//GEN-LAST:event_txtPasswordActionPerformed

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        java.awt.EventQueue.invokeLater(() -> new FrmLogin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton btnPromotions;
    private javax.swing.JButton btnRegister;
    private javax.swing.JLabel lblPass;
    private javax.swing.JLabel lblStoreStatus;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel pnlAccentLine;
    private javax.swing.JPanel pnlBody;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}