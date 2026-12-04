package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import javax.swing.UIManager;

public class FrmSplash extends javax.swing.JFrame {

    private javax.swing.Timer autoAdvanceTimer;
    private boolean navigated = false;

    public FrmSplash() {
        initComponents();
        setLocationRelativeTo(null);
        btnContinue.setEnabled(true);
        btnContinue.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        startAutoAdvanceTimer();
    }

    private void startAutoAdvanceTimer() {
        autoAdvanceTimer = new javax.swing.Timer(7000, e -> goToLogin());
        autoAdvanceTimer.setRepeats(false);
        autoAdvanceTimer.start();
    }

    private synchronized void goToLogin() {
        if (navigated) {
            return;
        }
        navigated = true;
        if (autoAdvanceTimer != null && autoAdvanceTimer.isRunning()) {
            autoAdvanceTimer.stop();
        }
        btnContinue.setEnabled(false);
        setCursor(new java.awt.Cursor(java.awt.Cursor.WAIT_CURSOR));
        try {
            SystemController.getInstance();
            this.dispose();
            new FrmLogin().setVisible(true);
        } catch (Exception ex) {
            navigated = false;
            btnContinue.setEnabled(true);
            setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Error al iniciar el sistema:\n" + ex.getMessage(),
                "Error de Conexion",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMain = new javax.swing.JPanel();
        pnlTopStripe = new javax.swing.JPanel();
        lblBrandPrimary = new javax.swing.JLabel();
        lblBrandSecondary = new javax.swing.JLabel();
        lblTagline = new javax.swing.JLabel();
        lblSlogan = new javax.swing.JLabel();
        btnContinue = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblVersion = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Calzado Jorge Enriquez - Bienvenido");
        setResizable(false);

        pnlMain.setBackground(new java.awt.Color(255, 255, 255));
        pnlMain.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(109, 25, 36), 2));

        pnlTopStripe.setBackground(new java.awt.Color(109, 25, 36));

        javax.swing.GroupLayout pnlTopStripeLayout = new javax.swing.GroupLayout(pnlTopStripe);
        pnlTopStripe.setLayout(pnlTopStripeLayout);
        pnlTopStripeLayout.setHorizontalGroup(
            pnlTopStripeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        pnlTopStripeLayout.setVerticalGroup(
            pnlTopStripeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        lblBrandPrimary.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblBrandPrimary.setForeground(new java.awt.Color(109, 25, 36));
        lblBrandPrimary.setText("JORGE ENRIQUEZ");

        lblBrandSecondary.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblBrandSecondary.setForeground(new java.awt.Color(156, 132, 86));
        lblBrandSecondary.setText("estilos y modelos");

        lblTagline.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTagline.setForeground(new java.awt.Color(196, 152, 59));
        lblTagline.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTagline.setText("CALIDAD ECUATORIANA EN CADA PASO");

        lblSlogan.setForeground(new java.awt.Color(90, 74, 72));
        lblSlogan.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSlogan.setText("Sistema Integral de Gestion de Ventas e Inventario");

        btnContinue.setBackground(new java.awt.Color(196, 152, 59));
        btnContinue.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnContinue.setForeground(new java.awt.Color(58, 42, 40));
        btnContinue.setText("CONTINUAR");
        btnContinue.setFocusPainted(false);
        btnContinue.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnContinueActionPerformed(evt);
            }
        });

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\david\\POO\\JEQualityFootwearMaven\\JEQualityFootwearMaven\\icons\\infiniteLoops.png")); // NOI18N

        jLabel2.setIcon(new javax.swing.ImageIcon("C:\\Users\\david\\POO\\JEQualityFootwearMaven\\JEQualityFootwearMaven\\icons\\JorgeEnriquez.jpg")); // NOI18N

        lblVersion.setForeground(new java.awt.Color(90, 74, 72));
        lblVersion.setText("0.9.0      ©Infinite Loops");

        javax.swing.GroupLayout pnlMainLayout = new javax.swing.GroupLayout(pnlMain);
        pnlMain.setLayout(pnlMainLayout);
        pnlMainLayout.setHorizontalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlTopStripe, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMainLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblBrandPrimary, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(163, 163, 163))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMainLayout.createSequentialGroup()
                .addContainerGap(112, Short.MAX_VALUE)
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMainLayout.createSequentialGroup()
                        .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblTagline, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblSlogan, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlMainLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel2)))
                        .addGap(113, 113, 113))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMainLayout.createSequentialGroup()
                        .addComponent(lblVersion)
                        .addGap(264, 264, 264))))
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMainLayout.createSequentialGroup()
                        .addGap(228, 228, 228)
                        .addComponent(lblBrandSecondary, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlMainLayout.createSequentialGroup()
                        .addGap(234, 234, 234)
                        .addComponent(btnContinue, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlMainLayout.setVerticalGroup(
            pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainLayout.createSequentialGroup()
                .addComponent(pnlTopStripe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addComponent(lblBrandPrimary)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblBrandSecondary)
                .addGap(18, 18, 18)
                .addGroup(pnlMainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addGroup(pnlMainLayout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(jLabel1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTagline)
                .addGap(18, 18, 18)
                .addComponent(lblSlogan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnContinue, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblVersion)
                .addGap(21, 21, 21))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlMain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlMain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

        private void btnContinueActionPerformed(java.awt.event.ActionEvent evt) {                                            
        goToLogin();
    }                                                                                                                                 

    public static void main(String args[]) {
        try {
            final java.awt.Color wineDark   = new java.awt.Color(75, 15, 24);    // #4B0F18 Vino oscuro borde
            final java.awt.Color wineMain   = new java.awt.Color(109, 25, 36);   // #6D1924 Vino principal
            final java.awt.Color wineSoft   = new java.awt.Color(246, 224, 228); // #F6E0E4 Fondo rosado-vino suave
            final java.awt.Color goldMain   = new java.awt.Color(196, 152, 59);  // #C4983B Dorado principal
            final java.awt.Color goldSoft   = new java.awt.Color(238, 221, 182); // #EEDDB6 Dorado claro
            final java.awt.Color textDark   = new java.awt.Color(58, 42, 40);    // #3A2A28 Cafe oscuro

            javax.swing.plaf.metal.MetalLookAndFeel.setCurrentTheme(new javax.swing.plaf.metal.DefaultMetalTheme() {
                @Override public String getName() { return "JorgeEnriquezWineGold"; }
                @Override protected javax.swing.plaf.ColorUIResource getPrimary1() { return new javax.swing.plaf.ColorUIResource(wineDark); }
                @Override protected javax.swing.plaf.ColorUIResource getPrimary2() { return new javax.swing.plaf.ColorUIResource(wineMain); }
                @Override protected javax.swing.plaf.ColorUIResource getPrimary3() { return new javax.swing.plaf.ColorUIResource(goldMain); }
                @Override protected javax.swing.plaf.ColorUIResource getSecondary1() { return new javax.swing.plaf.ColorUIResource(wineMain); }
                @Override protected javax.swing.plaf.ColorUIResource getSecondary2() { return new javax.swing.plaf.ColorUIResource(goldSoft); }
                @Override protected javax.swing.plaf.ColorUIResource getSecondary3() { return new javax.swing.plaf.ColorUIResource(java.awt.Color.WHITE); }
                @Override public javax.swing.plaf.ColorUIResource getWindowTitleBackground() { return new javax.swing.plaf.ColorUIResource(wineMain); }
                @Override public javax.swing.plaf.ColorUIResource getWindowTitleForeground() { return new javax.swing.plaf.ColorUIResource(java.awt.Color.WHITE); }
                @Override public javax.swing.plaf.ColorUIResource getWindowTitleInactiveBackground() { return new javax.swing.plaf.ColorUIResource(wineDark); }
                @Override public javax.swing.plaf.ColorUIResource getWindowTitleInactiveForeground() { return new javax.swing.plaf.ColorUIResource(goldSoft); }
                @Override public javax.swing.plaf.ColorUIResource getControlTextColor() { return new javax.swing.plaf.ColorUIResource(textDark); }
                @Override public javax.swing.plaf.ColorUIResource getSystemTextColor() { return new javax.swing.plaf.ColorUIResource(textDark); }
            });

            UIManager.setLookAndFeel(new javax.swing.plaf.metal.MetalLookAndFeel());
            javax.swing.JDialog.setDefaultLookAndFeelDecorated(true);

            // Icono dorado personalizado en lugar del '?' verde
            javax.swing.Icon goldBadgeIcon = new javax.swing.Icon() {
                @Override public int getIconWidth() { return 32; }
                @Override public int getIconHeight() { return 32; }
                @Override public void paintIcon(java.awt.Component c, java.awt.Graphics g, int x, int y) {
                    java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                    g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(goldMain);
                    g2.fillRoundRect(x, y, 32, 32, 8, 8);
                    g2.setColor(wineMain);
                    g2.setStroke(new java.awt.BasicStroke(2f));
                    g2.drawRoundRect(x + 1, y + 1, 29, 29, 8, 8);
                    g2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
                    g2.drawString("JE", x + 7, y + 22);
                    g2.dispose();
                }
            };

            UIManager.put("OptionPane.questionIcon", goldBadgeIcon);
            UIManager.put("OptionPane.informationIcon", goldBadgeIcon);
            UIManager.put("OptionPane.warningIcon", goldBadgeIcon);
            UIManager.put("OptionPane.errorIcon", goldBadgeIcon);

            UIManager.put("MenuBar.background", java.awt.Color.WHITE);
            UIManager.put("MenuBar.foreground", textDark);
            UIManager.put("MenuBar.border", javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, wineMain));
            UIManager.put("Menu.background", java.awt.Color.WHITE);
            UIManager.put("Menu.foreground", textDark);
            UIManager.put("Menu.selectionBackground", wineMain);
            UIManager.put("Menu.selectionForeground", java.awt.Color.WHITE);
            UIManager.put("Menu.opaque", true);
            UIManager.put("MenuItem.background", java.awt.Color.WHITE);
            UIManager.put("MenuItem.foreground", textDark);
            UIManager.put("MenuItem.selectionBackground", wineMain);
            UIManager.put("MenuItem.selectionForeground", java.awt.Color.WHITE);
            UIManager.put("MenuItem.acceleratorSelectionForeground", java.awt.Color.WHITE);
            UIManager.put("PopupMenu.border", javax.swing.BorderFactory.createLineBorder(wineMain, 1));
            UIManager.put("Menu.background", java.awt.Color.WHITE);
            UIManager.put("MenuItem.background", java.awt.Color.WHITE);
            UIManager.put("Viewport.background", java.awt.Color.WHITE);
            UIManager.put("ScrollPane.background", java.awt.Color.WHITE);
            UIManager.put("Table.background", java.awt.Color.WHITE);
            UIManager.put("OptionPane.background", wineSoft);
            UIManager.put("Panel.background", java.awt.Color.WHITE);
            javax.swing.border.Border wineWindowBorder = javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(wineDark, 2),
                javax.swing.BorderFactory.createLineBorder(goldMain, 1)
            );
            UIManager.put("RootPane.frameBorder", wineWindowBorder);
            UIManager.put("RootPane.plainDialogBorder", wineWindowBorder);
            UIManager.put("RootPane.informationDialogBorder", wineWindowBorder);
            UIManager.put("RootPane.questionDialogBorder", wineWindowBorder);
            UIManager.put("RootPane.warningDialogBorder", wineWindowBorder);
            UIManager.put("RootPane.errorDialogBorder", wineWindowBorder);
            UIManager.put("OptionPane.questionDialog.titlePane.background", wineMain);
            UIManager.put("OptionPane.questionDialog.titlePane.foreground", java.awt.Color.WHITE);
            UIManager.put("OptionPane.questionDialog.titlePane.shadow", wineDark);
            UIManager.put("OptionPane.warningDialog.titlePane.background", goldMain);
            UIManager.put("OptionPane.warningDialog.titlePane.foreground", textDark);
            UIManager.put("OptionPane.warningDialog.titlePane.shadow", goldSoft);
            UIManager.put("OptionPane.errorDialog.titlePane.background", wineDark);
            UIManager.put("OptionPane.errorDialog.titlePane.foreground", java.awt.Color.WHITE);
            UIManager.put("OptionPane.errorDialog.titlePane.shadow", wineMain);
            UIManager.put("OptionPane.border", javax.swing.BorderFactory.createLineBorder(wineMain, 2));
            UIManager.put("OptionPane.messageForeground", textDark);
            UIManager.put("OptionPane.messageFont", new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
            UIManager.put("OptionPane.buttonFont", new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));

            UIManager.put("Button.background", goldSoft);
            UIManager.put("Button.foreground", textDark);
            UIManager.put("Button.select", goldMain);
            UIManager.put("Button.focus", goldMain);

            UIManager.put("TextField.background", java.awt.Color.WHITE);
            UIManager.put("TextField.foreground", textDark);
            UIManager.put("ComboBox.background", java.awt.Color.WHITE);
            UIManager.put("ComboBox.foreground", textDark);
        } catch (Exception ignored) {}

        java.awt.EventQueue.invokeLater(() -> new FrmSplash().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnContinue;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lblBrandPrimary;
    private javax.swing.JLabel lblBrandSecondary;
    private javax.swing.JLabel lblSlogan;
    private javax.swing.JLabel lblTagline;
    private javax.swing.JLabel lblVersion;
    private javax.swing.JPanel pnlMain;
    private javax.swing.JPanel pnlTopStripe;
    // End of variables declaration//GEN-END:variables
}