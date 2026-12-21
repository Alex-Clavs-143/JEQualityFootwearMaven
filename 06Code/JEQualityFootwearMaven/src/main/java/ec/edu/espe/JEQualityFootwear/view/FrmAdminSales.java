package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Invoice;
import ec.edu.espe.JEQualityFootwear.utils.UiThemeUtils;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmAdminSales extends javax.swing.JFrame {

    private final SystemController controller = SystemController.getInstance();
    private final JFrame parentFrame;

    public FrmAdminSales(JFrame parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        UiThemeUtils.styleTableHeader(tblInvoices);
        loadSalesTable();
    }

    private void addCashFundsAction() {
        String amountStr = UiThemeUtils.showStyledInput(this, "Monto en USD ($) a ingresar a la caja registradora:", "500.00");
        if (amountStr == null || amountStr.isBlank()) {
            return;
        }
        String concept = UiThemeUtils.showStyledInput(this, "Motivo / Concepto del ingreso:", "Reposicion de capital para operacion y nomina");
        try {
            controller.getSalesController().registerCashFunding(amountStr, concept, "Admin");
            loadSalesTable();
            UiThemeUtils.showStyledDialog(this,
                    String.format("Ingreso registrado en MongoDB (cash_movements).\nNuevo saldo en caja: $%.2f USD",
                            controller.getSalesManagement().getCashRegisterBalance()),
                    "Caja Actualizada", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            UiThemeUtils.showStyledDialog(this, ex.getMessage(), "Validacion", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void loadSalesTable() {
        DefaultTableModel model = (DefaultTableModel) tblInvoices.getModel();
        model.setRowCount(0);
        for (Invoice inv : controller.getSalesManagement().getSalesRegistry()) {
            model.addRow(new Object[]{
                inv.getInvoiceNumber(),
                inv.getCustomer() != null ? inv.getCustomer().getName() : "N/A",
                inv.getSeller() != null ? inv.getSeller().getName() : "Tienda Online",
                String.format("%.2f", inv.getSubtotal()),
                String.format("%.2f", inv.getVatAmount()),
                String.format("%.2f", inv.getTotalAmount()),
                inv.getIssuanceChannel()
            });
        }
        lblInfo.setText(String.format("Saldo en Caja Registradora: $%.2f USD  |  Facturas emitidas: %d",
                controller.getSalesManagement().getCashRegisterBalance(), model.getRowCount()));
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
        tblInvoices = new javax.swing.JTable();
        btnViewInvoiceDetail = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        menuNav = new javax.swing.JMenu();
        mniBack = new javax.swing.JMenuItem();
        mniLogout = new javax.swing.JMenuItem();
        menuCash = new javax.swing.JMenu();
        mniAddFunds = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Historial de Ventas y Caja Registradora");

        pnlTop.setBackground(new java.awt.Color(107, 20, 26));

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("JORGE ENRIQUEZ | Historial de Ventas y Caja");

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

        tblInvoices.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Nro Factura", "Cliente", "Vendedor", "Subtotal ($)", "IVA 15% ($)", "Total ($)", "Canal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblInvoices);

        btnViewInvoiceDetail.setForeground(new java.awt.Color(58, 42, 40));
        btnViewInvoiceDetail.setText("Ver Detalle Factura");
        btnViewInvoiceDetail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewInvoiceDetailActionPerformed(evt);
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

        menuCash.setText("Caja");

        mniAddFunds.setText("Ingresar Dinero / Fondear Caja");
        mniAddFunds.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniAddFundsActionPerformed(evt);
            }
        });
        menuCash.add(mniAddFunds);

        menuBar.add(menuCash);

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
                        .addComponent(btnViewInvoiceDetail, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                    .addComponent(btnViewInvoiceDetail, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnViewInvoiceDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewInvoiceDetailActionPerformed
        int row = tblInvoices.getSelectedRow();
        if (row < 0) {
            UiThemeUtils.showStyledDialog(this, "Seleccione una factura de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String invoiceNumber = String.valueOf(tblInvoices.getValueAt(row, 0));
        Invoice inv = controller.getSalesManagement().getSalesRegistry().stream()
                .filter(i -> invoiceNumber.equalsIgnoreCase(i.getInvoiceNumber()))
                .findFirst()
                .orElse(null);
        if (inv == null) {
            UiThemeUtils.showStyledDialog(this, "No se encontro el detalle de la factura seleccionada.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        new FrmInvoicePreview(this, inv.getInvoiceNumber(), inv.getDetails(), false).setVisible(true);
    }//GEN-LAST:event_btnViewInvoiceDetailActionPerformed

    private void mniBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniBackActionPerformed
        goBack();
    }//GEN-LAST:event_mniBackActionPerformed

    private void mniLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLogoutActionPerformed
        new FrmLogin().setVisible(true);
        if (parentFrame != null) parentFrame.dispose();
        dispose();
    }//GEN-LAST:event_mniLogoutActionPerformed

    private void mniAddFundsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniAddFundsActionPerformed
        addCashFundsAction();
    }//GEN-LAST:event_mniAddFundsActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnViewInvoiceDetail;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuCash;
    private javax.swing.JMenu menuNav;
    private javax.swing.JMenuItem mniAddFunds;
    private javax.swing.JMenuItem mniBack;
    private javax.swing.JMenuItem mniLogout;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTable tblInvoices;
    // End of variables declaration//GEN-END:variables
}