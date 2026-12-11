package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JFrame;
import javax.swing.table.DefaultTableModel;

public class FrmCustomerPromotions extends javax.swing.JFrame {

    private final SystemController controller = SystemController.getInstance();
    private final JFrame parentFrame;

    public FrmCustomerPromotions(JFrame parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        tblActivePromos.getTableHeader().setBackground(new java.awt.Color(107, 20, 26));
        tblActivePromos.getTableHeader().setForeground(java.awt.Color.WHITE);
        loadPromotionsTable();
    }

    private void loadPromotionsTable() {
        DefaultTableModel model = (DefaultTableModel) tblActivePromos.getModel();
        model.setRowCount(0);
        for (String raw : controller.getPromotionCalendar().getScheduledPromotions()) {
            String start = "-", end = "-", desc = raw, models = "-";
            Matcher mDates = Pattern.compile("Fechas:\\s*\\[([^\\]-]+)-([^\\]]+)\\]").matcher(raw);
            if (mDates.find()) {
                start = mDates.group(1).trim();
                end = mDates.group(2).trim();
            }
            Matcher mPromo = Pattern.compile("Promo:\\s*([^|]+)").matcher(raw);
            if (mPromo.find()) desc = mPromo.group(1).trim();
            int idxM = raw.toUpperCase().indexOf("MODELOS:");
            if (idxM != -1) models = raw.substring(idxM + 8).trim();
            model.addRow(new Object[]{start, end, desc, models});
        }
        lblInfo.setText("Promociones vigentes disponibles en tienda: " + model.getRowCount());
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
        tblActivePromos = new javax.swing.JTable();
        menuBar = new javax.swing.JMenuBar();
        menuNav = new javax.swing.JMenu();
        mniBack = new javax.swing.JMenuItem();
        mniLogout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Promociones y Descuentos Vigentes");

        pnlTop.setBackground(new java.awt.Color(107, 20, 26));

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("JORGE ENRIQUEZ | Promociones y Descuentos Vigentes");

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

        tblActivePromos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Fecha Inicio", "Fecha Fin", "Promocion / Descuento", "Modelos Aplicables"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblActivePromos);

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
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 425, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void mniBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniBackActionPerformed
        goBack();
    }//GEN-LAST:event_mniBackActionPerformed

    private void mniLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLogoutActionPerformed
        new FrmLogin().setVisible(true);
        if (parentFrame != null) parentFrame.dispose();
        dispose();
    }//GEN-LAST:event_mniLogoutActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuNav;
    private javax.swing.JMenuItem mniBack;
    private javax.swing.JMenuItem mniLogout;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTable tblActivePromos;
    // End of variables declaration//GEN-END:variables
}