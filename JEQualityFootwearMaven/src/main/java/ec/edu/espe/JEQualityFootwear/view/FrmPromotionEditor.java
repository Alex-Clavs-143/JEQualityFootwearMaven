package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Product;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmPromotionEditor extends javax.swing.JDialog {

    private final SystemController controller = SystemController.getInstance();
    private final int editIndex;
    private boolean saved = false;

    public FrmPromotionEditor(java.awt.Frame parent, boolean modal, int editIndex) {
        super(parent, modal);
        this.editIndex = editIndex;
        initComponents();
        getContentPane().setBackground(java.awt.Color.WHITE);
        loadProductsTable();
        loadExistingPromotion();
    }

    public boolean isSaved() {
        return saved;
    }

    private void loadProductsTable() {
        DefaultTableModel model = (DefaultTableModel) tblSelectProducts.getModel();
        model.setRowCount(0);
        for (Product p : controller.getInventory().getProducts()) {
            model.addRow(new Object[]{
                Boolean.FALSE,
                p.getProductId(),
                p.getName(),
                "Talla " + p.getSize() + " - " + p.getColor(),
                p.getPrice()
            });
        }
    }

    private void loadExistingPromotion() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        if (editIndex < 0) {
            txtStartDate.setText(LocalDate.now().format(fmt));
            txtEndDate.setText(LocalDate.now().plusDays(7).format(fmt));
            return;
        }
        lblTitle.setText("Editar Promocion y Descuento por Producto");
        List<String> list = controller.getPromotionCalendar().getScheduledPromotions();
        if (editIndex >= list.size()) return;

        String raw = list.get(editIndex);
        Matcher mDates = Pattern.compile("Fechas:\\s*\\[(\\d{2}/\\d{2}/\\d{4})\\s*-\\s*(\\d{2}/\\d{2}/\\d{4})\\]").matcher(raw);
        if (mDates.find()) {
            txtStartDate.setText(mDates.group(1));
            txtEndDate.setText(mDates.group(2));
        }

        Matcher mPromo = Pattern.compile("Promo:\\s*([^|]+)").matcher(raw);
        if (mPromo.find()) {
            txtDescription.setText(mPromo.group(1).trim().replaceFirst("^\\d{1,2}\\s*%\\s*-\\s*", ""));
        }

        Matcher mPct = Pattern.compile("(\\d{1,2})\\s*%").matcher(raw);
        if (mPct.find()) {
            int pct = Integer.parseInt(mPct.group(1));
            if (pct >= 1 && pct <= 90) spnDiscount.setValue(pct);
        }

        int idxModels = raw.toUpperCase().indexOf("MODELOS:");
        if (idxModels != -1) {
            Set<String> selectedIds = new HashSet<>();
            for (String s : raw.substring(idxModels + 8).split("[,;]")) {
                selectedIds.add(s.trim().toUpperCase());
            }
            DefaultTableModel model = (DefaultTableModel) tblSelectProducts.getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                String code = String.valueOf(model.getValueAt(i, 1)).toUpperCase();
                if (selectedIds.contains(code)) {
                    model.setValueAt(Boolean.TRUE, i, 0);
                }
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblDesc = new javax.swing.JLabel();
        txtDescription = new javax.swing.JTextField();
        lblPct = new javax.swing.JLabel();
        spnDiscount = new javax.swing.JSpinner();
        lblStart = new javax.swing.JLabel();
        txtStartDate = new javax.swing.JTextField();
        lblEnd = new javax.swing.JLabel();
        txtEndDate = new javax.swing.JTextField();
        lblProductsHint = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSelectProducts = new javax.swing.JTable();
        btnSave = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestion de Promociones y Descuentos");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(107, 20, 26));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Configurar Promocion y Descuento por Producto");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitle)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTitle)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        lblDesc.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDesc.setText("Descripcion de la Promocion:");

        lblPct.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPct.setText("Descuento (%):");

        spnDiscount.setModel(new javax.swing.SpinnerNumberModel(15, 1, 90, 5));

        lblStart.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblStart.setText("Fecha Inicio (dd/MM/yyyy):");

        lblEnd.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblEnd.setText("Fecha Fin (dd/MM/yyyy):");

        lblProductsHint.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblProductsHint.setText("Seleccione los productos especificos donde aplica el descuento:");

        tblSelectProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Aplicar", "Codigo", "Modelo", "Talla / Color", "Precio Base ($)"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblSelectProducts);

        btnSave.setBackground(new java.awt.Color(191, 152, 55));
        btnSave.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSave.setText("Guardar Promocion");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnCancel.setText("Cancelar");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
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
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDesc)
                            .addComponent(txtDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblPct)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(spnDiscount)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblProductsHint)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblStart)
                                    .addComponent(txtStartDate, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblEnd)
                                    .addComponent(txtEndDate, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDesc)
                    .addComponent(lblPct))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStart)
                    .addComponent(lblEnd))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtStartDate, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEndDate, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblProductsHint)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(107, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        String desc = txtDescription.getText().trim().replace("|", "-");
        String startStr = txtStartDate.getText().trim();
        String endStr = txtEndDate.getText().trim();
        int pct = (Integer) spnDiscount.getValue();

        if (desc.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese una descripcion para la promocion.", "Dato requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            LocalDate d1 = LocalDate.parse(startStr, fmt);
            LocalDate d2 = LocalDate.parse(endStr, fmt);
            if (d2.isBefore(d1)) {
                JOptionPane.showMessageDialog(this, "La fecha de fin no puede ser anterior a la fecha de inicio.", "Rango invalido", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Formato de fecha invalido. Use dd/MM/yyyy (ej. 10/12/2026).", "Formato invalido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<String> selectedProducts = new ArrayList<>();
        DefaultTableModel model = (DefaultTableModel) tblSelectProducts.getModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            Boolean checked = (Boolean) model.getValueAt(i, 0);
            if (Boolean.TRUE.equals(checked)) {
                selectedProducts.add(String.valueOf(model.getValueAt(i, 1)));
            }
        }

        if (selectedProducts.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione al menos un producto especifico de la tabla.", "Seleccion requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String cleanDesc = desc.replaceFirst("^\\d{1,2}\\s*%\\s*-\\s*", "").trim(); String promoText = pct + "% - " + cleanDesc;
        String formatted = String.format("Fechas: [%s - %s] | Promo: %s | Modelos: %s",
                startStr, endStr, promoText, String.join(", ", selectedProducts));

        List<String> promos = controller.getPromotionCalendar().getScheduledPromotions();
        if (editIndex >= 0 && editIndex < promos.size()) {
            promos.set(editIndex, formatted);
        } else {
            promos.add(formatted);
        }

        controller.saveAll();
        saved = true;
        dispose();
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        dispose();
    }//GEN-LAST:event_btnCancelActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnSave;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDesc;
    private javax.swing.JLabel lblEnd;
    private javax.swing.JLabel lblPct;
    private javax.swing.JLabel lblProductsHint;
    private javax.swing.JLabel lblStart;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JSpinner spnDiscount;
    private javax.swing.JTable tblSelectProducts;
    private javax.swing.JTextField txtDescription;
    private javax.swing.JTextField txtEndDate;
    private javax.swing.JTextField txtStartDate;
    // End of variables declaration//GEN-END:variables
}