package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Product;
import ec.edu.espe.JEQualityFootwear.utils.UiThemeUtils;
import ec.edu.espe.JEQualityFootwear.utils.ValidationUtils;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;

public class FrmProductEditor extends javax.swing.JDialog {

    private final SystemController controller = SystemController.getInstance();
    private final Product productToEdit;
    private final String actor;
    private boolean saved = false;

    public FrmProductEditor(java.awt.Frame parent, boolean modal, Product productToEdit, String actor) {
        super(parent, modal);
        this.productToEdit = productToEdit;
        this.actor = ValidationUtils.isNotBlank(actor) ? actor.trim() : "Admin";
        initComponents();
        applyTheme();
        configureMode();
        pack();
        setLocationRelativeTo(parent);
    }

    public boolean isSaved() {
        return saved;
    }

    private void applyTheme() {
        getContentPane().setBackground(UiThemeUtils.CREAM_BG);
        UiThemeUtils.styleComboBox(cmbSection);
        pnlEditable.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UiThemeUtils.WINE_MAIN, 1),
                " Datos del Catalogo ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12),
                UiThemeUtils.WINE_MAIN
        ));
        pnlControl.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UiThemeUtils.GOLD_MAIN, 1),
                " Datos de Control ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12),
                UiThemeUtils.TEXT_DARK
        ));
        for (javax.swing.JTextField field : new javax.swing.JTextField[]{
            txtProductId, txtName, txtSize, txtColor, txtPrice
        }) {
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UiThemeUtils.WINE_MAIN, 1),
                    BorderFactory.createEmptyBorder(2, 6, 2, 6)
            ));
        }
        for (javax.swing.JTextField ro : new javax.swing.JTextField[]{txtDiscount, txtStock, txtUnitsSold}) {
            ro.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(180, 165, 160), 1),
                    BorderFactory.createEmptyBorder(2, 6, 2, 6)
            ));
        }
    }

    private void configureMode() {
        if (productToEdit == null) {
            setTitle("Registrar Nuevo Producto - Jorge Enriquez");
            lblTitle.setText("REGISTRAR NUEVO PRODUCTO");
            lblSubtitle.setText("Ingrese los datos del nuevo producto. Codigo y modelo no pueden repetirse.");
            btnSave.setText("Registrar Producto");
            txtDiscount.setText("Sin descuento (se asigna en Promociones)");
            txtStock.setEditable(true);
            txtStock.setBackground(Color.WHITE);
            txtStock.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UiThemeUtils.WINE_MAIN, 1),
                    BorderFactory.createEmptyBorder(2, 6, 2, 6)
            ));
            txtStock.setText("0");
            lblStock.setText("Stock Inicial *:");
            txtUnitsSold.setText("0");
            lblControlHint.setText("Nota: El descuento se gestiona en Ventas y Promociones -> Calendario de Promociones.");
        } else {
            setTitle("Editar Producto " + productToEdit.getProductId() + " - Jorge Enriquez");
            lblTitle.setText("EDITAR PRODUCTO  |  " + productToEdit.getProductId());
            lblSubtitle.setText("Modifique los datos del producto. Stock, vendidos y descuento son de solo lectura.");
            btnSave.setText("Guardar Cambios");

            txtProductId.setText(productToEdit.getProductId());
            txtName.setText(productToEdit.getName());
            if (productToEdit.getCategory() != null) {
                selectSection(productToEdit.getCategory().getGender());
            }
            txtSize.setText(String.valueOf(productToEdit.getSize()));
            txtColor.setText(productToEdit.getColor());
            txtPrice.setText(String.format(java.util.Locale.US, "%.2f", productToEdit.getPrice()));

            String discountStatus = controller.getPromotionCalendar().getDiscountStatusLabel(productToEdit.getProductId());
            txtDiscount.setText(discountStatus);
            txtStock.setEditable(false);
            txtStock.setBackground(UiThemeUtils.CREAM_BG);
            lblStock.setText("Stock Actual:");
            txtStock.setText(String.valueOf(productToEdit.getCurrentStock()));
            txtUnitsSold.setText(String.valueOf(productToEdit.getUnitsSold()));
            lblControlHint.setText("Nota: El stock se ajusta en 'Auditoria Fisica de Stock', y el descuento en 'Calendario de Promociones'.");
        }
    }

    private void selectSection(String gender) {
        if (gender == null) {
            return;
        }
        String normalized = gender.trim().equalsIgnoreCase("Niños") ? "Ninos" : gender.trim();
        for (int i = 0; i < cmbSection.getItemCount(); i++) {
            if (cmbSection.getItemAt(i).equalsIgnoreCase(normalized)) {
                cmbSection.setSelectedIndex(i);
                return;
            }
        }
    }

    private void saveProduct() {
        String code = txtProductId.getText().trim();
        String name = txtName.getText().trim();
        String section = String.valueOf(cmbSection.getSelectedItem());
        String sizeText = txtSize.getText().trim();
        String color = txtColor.getText().trim();
        String priceText = txtPrice.getText().trim();

        try {
            if (productToEdit == null) {
                String stockText = txtStock.getText().trim();
                controller.getInventoryController().createProduct(
                        code, name, priceText, stockText, section, color, sizeText, actor
                );
                saved = true;
                UiThemeUtils.showStyledDialog(this,
                        "Producto registrado correctamente en el inventario.",
                        "Producto Creado", JOptionPane.INFORMATION_MESSAGE);
            } else {
                String originalCode = productToEdit.getProductId();
                controller.getInventoryController().updateProduct(
                        originalCode, code, name, section, sizeText, color, priceText, actor
                );
                saved = true;
                UiThemeUtils.showStyledDialog(this,
                        "Producto actualizado correctamente en MongoDB.",
                        "Inventario Actualizado", JOptionPane.INFORMATION_MESSAGE);
            }
            dispose();
        } catch (IllegalArgumentException ex) {
            UiThemeUtils.showStyledDialog(this, ex.getMessage(), "Validacion de Producto", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            UiThemeUtils.showStyledDialog(this, "Error al guardar el producto: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        pnlEditable = new javax.swing.JPanel();
        lblProductId = new javax.swing.JLabel();
        txtProductId = new javax.swing.JTextField();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblSection = new javax.swing.JLabel();
        cmbSection = new javax.swing.JComboBox<>();
        lblColor = new javax.swing.JLabel();
        txtColor = new javax.swing.JTextField();
        lblSize = new javax.swing.JLabel();
        txtSize = new javax.swing.JTextField();
        lblPrice = new javax.swing.JLabel();
        txtPrice = new javax.swing.JTextField();
        pnlControl = new javax.swing.JPanel();
        lblDiscount = new javax.swing.JLabel();
        txtDiscount = new javax.swing.JTextField();
        lblStock = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        lblUnitsSold = new javax.swing.JLabel();
        txtUnitsSold = new javax.swing.JTextField();
        lblControlHint = new javax.swing.JLabel();
        btnCancel = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestion de Producto - Jorge Enriquez");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(109, 25, 36));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("EDITAR PRODUCTO");

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(238, 221, 182));
        lblSubtitle.setText("Complete los datos del catalogo");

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

        pnlEditable.setBackground(new java.awt.Color(255, 255, 255));

        lblProductId.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblProductId.setForeground(new java.awt.Color(58, 42, 40));
        lblProductId.setText("Codigo del Producto *:");

        lblName.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblName.setForeground(new java.awt.Color(58, 42, 40));
        lblName.setText("Modelo / Nombre *:");

        lblSection.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSection.setForeground(new java.awt.Color(58, 42, 40));
        lblSection.setText("Seccion *:");

        cmbSection.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Hombres", "Mujeres", "Ninos", "Accesorios" }));

        lblSize.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSize.setForeground(new java.awt.Color(58, 42, 40));
        lblSize.setText("Talla (0 si accesorio) *:");

        lblColor.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblColor.setForeground(new java.awt.Color(58, 42, 40));
        lblColor.setText("Color *:");

        lblPrice.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPrice.setForeground(new java.awt.Color(58, 42, 40));
        lblPrice.setText("Precio Base ($ USD) *:");

        javax.swing.GroupLayout pnlEditableLayout = new javax.swing.GroupLayout(pnlEditable);
        pnlEditable.setLayout(pnlEditableLayout);
        pnlEditableLayout.setHorizontalGroup(
            pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEditableLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlEditableLayout.createSequentialGroup()
                        .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblProductId)
                            .addComponent(txtProductId, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblName)
                            .addComponent(txtName)))
                    .addGroup(pnlEditableLayout.createSequentialGroup()
                        .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSection)
                            .addComponent(cmbSection, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblColor)
                            .addComponent(txtColor)))
                    .addGroup(pnlEditableLayout.createSequentialGroup()
                        .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSize)
                            .addComponent(txtSize, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPrice)
                            .addComponent(txtPrice, javax.swing.GroupLayout.DEFAULT_SIZE, 290, Short.MAX_VALUE))))
                .addGap(16, 16, 16))
        );
        pnlEditableLayout.setVerticalGroup(
            pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEditableLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblProductId)
                    .addComponent(lblName))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtProductId, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSection)
                    .addComponent(lblColor))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbSection, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtColor, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSize)
                    .addComponent(lblPrice))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlEditableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSize, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pnlControl.setBackground(new java.awt.Color(248, 245, 242));

        lblDiscount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDiscount.setForeground(new java.awt.Color(58, 42, 40));
        lblDiscount.setText("Descuento Actual:");

        txtDiscount.setEditable(false);
        txtDiscount.setBackground(new java.awt.Color(248, 245, 242));
        txtDiscount.setForeground(new java.awt.Color(109, 25, 36));

        lblStock.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblStock.setForeground(new java.awt.Color(58, 42, 40));
        lblStock.setText("Stock Actual:");

        txtStock.setEditable(false);
        txtStock.setBackground(new java.awt.Color(248, 245, 242));

        lblUnitsSold.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblUnitsSold.setForeground(new java.awt.Color(58, 42, 40));
        lblUnitsSold.setText("Unidades Vendidas:");

        txtUnitsSold.setEditable(false);
        txtUnitsSold.setBackground(new java.awt.Color(248, 245, 242));

        lblControlHint.setFont(new java.awt.Font("Segoe UI", 2, 11)); // NOI18N
        lblControlHint.setForeground(new java.awt.Color(109, 25, 36));
        lblControlHint.setText("Nota: El stock se ajusta en Auditoria Fisica y el descuento en Promociones.");

        javax.swing.GroupLayout pnlControlLayout = new javax.swing.GroupLayout(pnlControl);
        pnlControl.setLayout(pnlControlLayout);
        pnlControlLayout.setHorizontalGroup(
            pnlControlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlControlLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlControlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblControlHint, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlControlLayout.createSequentialGroup()
                        .addGroup(pnlControlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDiscount)
                            .addComponent(txtDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlControlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblStock)
                            .addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlControlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblUnitsSold)
                            .addComponent(txtUnitsSold))))
                .addGap(16, 16, 16))
        );
        pnlControlLayout.setVerticalGroup(
            pnlControlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlControlLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlControlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDiscount)
                    .addComponent(lblStock)
                    .addComponent(lblUnitsSold))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlControlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtUnitsSold, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(lblControlHint)
                .addContainerGap(12, Short.MAX_VALUE))
        );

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
                    .addComponent(pnlEditable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlControl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                .addGap(16, 16, 16)
                .addComponent(pnlEditable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(pnlControl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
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
        saveProduct();
    }//GEN-LAST:event_btnSaveActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnSave;
    private javax.swing.JComboBox<String> cmbSection;
    private javax.swing.JLabel lblColor;
    private javax.swing.JLabel lblControlHint;
    private javax.swing.JLabel lblDiscount;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblPrice;
    private javax.swing.JLabel lblProductId;
    private javax.swing.JLabel lblSection;
    private javax.swing.JLabel lblSize;
    private javax.swing.JLabel lblStock;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUnitsSold;
    private javax.swing.JPanel pnlControl;
    private javax.swing.JPanel pnlEditable;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JTextField txtColor;
    private javax.swing.JTextField txtDiscount;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtProductId;
    private javax.swing.JTextField txtSize;
    private javax.swing.JTextField txtStock;
    private javax.swing.JTextField txtUnitsSold;
    // End of variables declaration//GEN-END:variables
}
