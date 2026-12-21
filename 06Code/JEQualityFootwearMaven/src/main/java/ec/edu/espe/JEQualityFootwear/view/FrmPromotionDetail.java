package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Product;
import ec.edu.espe.JEQualityFootwear.model.PromotionCalendar;
import ec.edu.espe.JEQualityFootwear.utils.UiThemeUtils;
import java.awt.Color;
import java.awt.Font;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableModel;

public class FrmPromotionDetail extends javax.swing.JDialog {

    private final SystemController controller = SystemController.getInstance();

    public FrmPromotionDetail(java.awt.Frame parent, boolean modal, String rawPromotionEntry) {
        super(parent, modal);
        initComponents();
        applyTheme();
        loadPromotion(rawPromotionEntry);
        pack();
        setLocationRelativeTo(parent);
    }

    private void applyTheme() {
        getContentPane().setBackground(UiThemeUtils.CREAM_BG);
        UiThemeUtils.styleTableHeader(tblApplicableProducts);
        pnlHighlight.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiThemeUtils.GOLD_MAIN, 1),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)
        ));
        pnlDescription.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UiThemeUtils.WINE_MAIN, 1),
                " Descripcion de la Promocion ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                UiThemeUtils.WINE_MAIN
        ));
        pnlProducts.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UiThemeUtils.WINE_MAIN, 1),
                " Productos Incluidos ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                UiThemeUtils.WINE_MAIN
        ));
        txtDescription.setBackground(Color.WHITE);
        txtDescription.setForeground(UiThemeUtils.TEXT_DARK);
        txtDescription.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
    }

    private void loadPromotion(String rawEntry) {
        if (rawEntry == null || rawEntry.isBlank()) {
            return;
        }
        String[] parsed = PromotionCalendar.parsePromotionEntry(rawEntry);
        String startStr = parsed[0];
        String endStr = parsed[1];
        String promoText = parsed[2];
        String modelsRaw = parsed[3];
        int pct = PromotionCalendar.extractDiscountPercent(rawEntry);
        String cleanDesc = promoText.replaceFirst("^\\d{1,2}\\s*%\\s*-\\s*", "").trim();

        setTitle("Detalle de Promocion - Jorge Enriquez");
        lblBadge.setText(pct > 0 ? (pct + "% DE DESCUENTO ACTIVO") : "PROMOCION ACTIVA");
        lblDates.setText("Vigencia: del " + startStr + " al " + endStr);
        lblRemaining.setText(buildRemainingText(endStr));
        txtDescription.setText(cleanDesc.isEmpty() ? promoText : cleanDesc);
        txtDescription.setCaretPosition(0);

        DefaultTableModel model = (DefaultTableModel) tblApplicableProducts.getModel();
        model.setRowCount(0);
        if (!"-".equals(modelsRaw)) {
            for (String token : modelsRaw.split("[,;]")) {
                String code = token.trim();
                if (code.isEmpty()) {
                    continue;
                }
                Product product = controller.getInventory().findProduct(code);
                if (product != null) {
                    double base = product.getPrice();
                    double finalPrice = pct > 0
                            ? Math.round(base * (1.0 - pct / 100.0) * 100.0) / 100.0
                            : base;
                    model.addRow(new Object[]{
                        product.getProductId(),
                        product.getName(),
                        "Talla " + product.getSize() + " - " + product.getColor(),
                        String.format(Locale.US, "$%.2f", base),
                        String.format(Locale.US, "$%.2f", finalPrice)
                    });
                } else {
                    model.addRow(new Object[]{code.toUpperCase(), "Modelo no encontrado", "-", "-", "-"});
                }
            }
        }
    }

    private String buildRemainingText(String endStr) {
        try {
            LocalDate end = PromotionCalendar.parseStrictDate(endStr);
            long days = ChronoUnit.DAYS.between(LocalDate.now(), end);
            if (days == 0) {
                return "Ultimo dia disponible!";
            }
            if (days == 1) {
                return "Queda 1 dia de promocion";
            }
            if (days > 1) {
                return "Quedan " + days + " dias de promocion";
            }
            return "Promocion finalizada";
        } catch (IllegalArgumentException ex) {
            return "";
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        pnlHighlight = new javax.swing.JPanel();
        lblBadge = new javax.swing.JLabel();
        lblDates = new javax.swing.JLabel();
        lblRemaining = new javax.swing.JLabel();
        pnlDescription = new javax.swing.JPanel();
        jScrollPaneDesc = new javax.swing.JScrollPane();
        txtDescription = new javax.swing.JTextArea();
        pnlProducts = new javax.swing.JPanel();
        jScrollPaneTable = new javax.swing.JScrollPane();
        tblApplicableProducts = new javax.swing.JTable();
        btnClose = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Detalle de Promocion - Jorge Enriquez");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(109, 25, 36));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("PROMOCION VIGENTE");

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(238, 221, 182));
        lblSubtitle.setText("Calzado Jorge Enriquez  |  Beneficio disponible en tienda");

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

        pnlHighlight.setBackground(new java.awt.Color(255, 255, 255));

        lblBadge.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblBadge.setForeground(new java.awt.Color(109, 25, 36));
        lblBadge.setText("20% DE DESCUENTO ACTIVO");

        lblDates.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDates.setForeground(new java.awt.Color(58, 42, 40));
        lblDates.setText("Vigencia: -");

        lblRemaining.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblRemaining.setForeground(new java.awt.Color(196, 152, 59));
        lblRemaining.setText("Disponible ahora");

        javax.swing.GroupLayout pnlHighlightLayout = new javax.swing.GroupLayout(pnlHighlight);
        pnlHighlight.setLayout(pnlHighlightLayout);
        pnlHighlightLayout.setHorizontalGroup(
            pnlHighlightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHighlightLayout.createSequentialGroup()
                .addGroup(pnlHighlightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblBadge, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE)
                    .addGroup(pnlHighlightLayout.createSequentialGroup()
                        .addComponent(lblDates)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblRemaining)))
                .addContainerGap())
        );
        pnlHighlightLayout.setVerticalGroup(
            pnlHighlightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHighlightLayout.createSequentialGroup()
                .addComponent(lblBadge)
                .addGap(8, 8, 8)
                .addGroup(pnlHighlightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDates)
                    .addComponent(lblRemaining)))
        );

        pnlDescription.setBackground(new java.awt.Color(255, 255, 255));

        txtDescription.setEditable(false);
        txtDescription.setColumns(20);
        txtDescription.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDescription.setLineWrap(true);
        txtDescription.setRows(3);
        txtDescription.setWrapStyleWord(true);
        jScrollPaneDesc.setViewportView(txtDescription);

        javax.swing.GroupLayout pnlDescriptionLayout = new javax.swing.GroupLayout(pnlDescription);
        pnlDescription.setLayout(pnlDescriptionLayout);
        pnlDescriptionLayout.setHorizontalGroup(
            pnlDescriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDescriptionLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jScrollPaneDesc)
                .addGap(10, 10, 10))
        );
        pnlDescriptionLayout.setVerticalGroup(
            pnlDescriptionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDescriptionLayout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jScrollPaneDesc, javax.swing.GroupLayout.DEFAULT_SIZE, 86, Short.MAX_VALUE)
                .addGap(10, 10, 10))
        );

        pnlProducts.setBackground(new java.awt.Color(255, 255, 255));

        tblApplicableProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Codigo", "Modelo", "Talla / Color", "Precio Base", "Precio Promo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneTable.setViewportView(tblApplicableProducts);

        javax.swing.GroupLayout pnlProductsLayout = new javax.swing.GroupLayout(pnlProducts);
        pnlProducts.setLayout(pnlProductsLayout);
        pnlProductsLayout.setHorizontalGroup(
            pnlProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlProductsLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jScrollPaneTable)
                .addGap(10, 10, 10))
        );
        pnlProductsLayout.setVerticalGroup(
            pnlProductsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlProductsLayout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jScrollPaneTable, javax.swing.GroupLayout.DEFAULT_SIZE, 165, Short.MAX_VALUE)
                .addGap(10, 10, 10))
        );

        btnClose.setBackground(new java.awt.Color(109, 25, 36));
        btnClose.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClose.setForeground(new java.awt.Color(255, 255, 255));
        btnClose.setText("Cerrar");
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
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
                    .addComponent(pnlHighlight, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlDescription, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlProducts, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(pnlHighlight, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(pnlDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(pnlProducts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        dispose();
    }//GEN-LAST:event_btnCloseActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClose;
    private javax.swing.JScrollPane jScrollPaneDesc;
    private javax.swing.JScrollPane jScrollPaneTable;
    private javax.swing.JLabel lblBadge;
    private javax.swing.JLabel lblDates;
    private javax.swing.JLabel lblRemaining;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlDescription;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlHighlight;
    private javax.swing.JPanel pnlProducts;
    private javax.swing.JTable tblApplicableProducts;
    private javax.swing.JTextArea txtDescription;
    // End of variables declaration//GEN-END:variables
}
