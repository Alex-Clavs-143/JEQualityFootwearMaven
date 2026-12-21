package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.PromotionCalendar;
import ec.edu.espe.JEQualityFootwear.utils.UiThemeUtils;
import ec.edu.espe.JEQualityFootwear.utils.ValidationUtils;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmAdminPromotions extends javax.swing.JFrame {

    private final SystemController controller = SystemController.getInstance();
    private final JFrame parentFrame;
    private final String actor;

    public FrmAdminPromotions(JFrame parentFrame) {
        this(parentFrame, "Admin");
    }

    public FrmAdminPromotions(JFrame parentFrame, String actor) {
        this.parentFrame = parentFrame;
        this.actor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        UiThemeUtils.styleTableHeader(tblPromotions);
        loadPromotionsTable();
    }

    private void loadPromotionsTable() {
        DefaultTableModel model = (DefaultTableModel) tblPromotions.getModel();
        model.setRowCount(0);
        for (String raw : controller.getPromotionCalendar().getScheduledPromotions()) {
            String[] parsed = PromotionCalendar.parsePromotionEntry(raw);
            model.addRow(new Object[]{parsed[0], parsed[1], parsed[2], parsed[3]});
        }
        lblInfo.setText("Promociones configuradas: " + model.getRowCount());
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
        tblPromotions = new javax.swing.JTable();
        btnAddPromo = new javax.swing.JButton();
        btnEditPromo = new javax.swing.JButton();
        btnDeletePromo = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        menuNav = new javax.swing.JMenu();
        mniBack = new javax.swing.JMenuItem();
        mniLogout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Calendario de Promociones Vigentes");

        pnlTop.setBackground(new java.awt.Color(107, 20, 26));

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("JORGE ENRIQUEZ | Calendario de Promociones");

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
        lblInfo.setText("Registros activos en el sistema");

        tblPromotions.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Fecha Inicio", "Fecha Fin", "Promocion", "Modelos Aplicables"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblPromotions);

        btnAddPromo.setBackground(new java.awt.Color(107, 20, 26));
        btnAddPromo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddPromo.setForeground(new java.awt.Color(255, 255, 255));
        btnAddPromo.setText("+ Agregar Promocion");
        btnAddPromo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddPromoActionPerformed(evt);
            }
        });

        btnEditPromo.setForeground(new java.awt.Color(58, 42, 40));
        btnEditPromo.setText("Editar Promocion");
        btnEditPromo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditPromoActionPerformed(evt);
            }
        });

        btnDeletePromo.setForeground(new java.awt.Color(58, 42, 40));
        btnDeletePromo.setText("Eliminar Promocion");
        btnDeletePromo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeletePromoActionPerformed(evt);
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
                        .addComponent(lblInfo)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAddPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEditPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnDeletePromo, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                    .addComponent(btnAddPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeletePromo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddPromoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddPromoActionPerformed
        FrmPromotionEditor editor = new FrmPromotionEditor(this, true, -1, actor);
        editor.setVisible(true);
        if (editor.isSaved()) {
            loadPromotionsTable();
        }
    }//GEN-LAST:event_btnAddPromoActionPerformed

    private void btnEditPromoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditPromoActionPerformed
        int row = tblPromotions.getSelectedRow();
        if (row < 0) {
            UiThemeUtils.showStyledDialog(this, "Seleccione una promocion de la tabla para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        FrmPromotionEditor editor = new FrmPromotionEditor(this, true, row, actor);
        editor.setVisible(true);
        if (editor.isSaved()) {
            loadPromotionsTable();
        }
    }//GEN-LAST:event_btnEditPromoActionPerformed

    private void btnDeletePromoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeletePromoActionPerformed
        int row = tblPromotions.getSelectedRow();
        if (row < 0) {
            UiThemeUtils.showStyledDialog(this, "Seleccione una promocion de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        UiThemeUtils.applyWineOptionPaneTheme();
        if (JOptionPane.showConfirmDialog(this, "Eliminar la promocion seleccionada?", "Confirmar", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            controller.getPromotionController().removePromotion(row, actor);
            loadPromotionsTable();
        } catch (IllegalArgumentException ex) {
            UiThemeUtils.showStyledDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnDeletePromoActionPerformed

    private void mniBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniBackActionPerformed
        goBack();
    }//GEN-LAST:event_mniBackActionPerformed

    private void mniLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLogoutActionPerformed
        new FrmLogin().setVisible(true);
        if (parentFrame != null) parentFrame.dispose();
        dispose();
    }//GEN-LAST:event_mniLogoutActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddPromo;
    private javax.swing.JButton btnDeletePromo;
    private javax.swing.JButton btnEditPromo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuNav;
    private javax.swing.JMenuItem mniBack;
    private javax.swing.JMenuItem mniLogout;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTable tblPromotions;
    // End of variables declaration//GEN-END:variables
}