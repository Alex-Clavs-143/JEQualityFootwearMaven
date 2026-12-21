package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.*;
import ec.edu.espe.JEQualityFootwear.utils.UiThemeUtils;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmSellerDashboard extends javax.swing.JFrame {

    private final Seller seller;
    private final SystemController controller;
    private final List<Product> cartProducts = new ArrayList<>();
    private final List<Integer> cartQuantities = new ArrayList<>();

    public FrmSellerDashboard(Seller seller) {
        this.seller = seller;
        this.controller = SystemController.getInstance();
        initComponents();
        UiThemeUtils.styleComboBox(cmbChannel);
        UiThemeUtils.styleComboBox(cmbSectionFilter);
        UiThemeUtils.hideTabbedPaneHeaders(tabSeller);
        UiThemeUtils.applyMenuHoverStyle(sellerMenuBar);
        setLocationRelativeTo(null);
        styleTables();
        updateWelcomeLabel();
        loadCatalog("Todos");
    }

    private void updateWelcomeLabel() {
        lblWelcome.setText("JORGE ENRIQUEZ  |  Vendedor: " + seller.getName() + " (Cod #" + seller.getEmployeeCode() + ")");
    }

    private void styleTables() {
        UiThemeUtils.styleTableHeader(tblCatalog);
        UiThemeUtils.styleTableHeader(tblCart);
    }

    private void loadCatalog(String section) {
        DefaultTableModel model = (DefaultTableModel) tblCatalog.getModel();
        model.setRowCount(0);
        List<Product> list = section.equals("Todos")
                ? controller.getInventory().getProducts()
                : controller.getInventory().filterBySection(section);

        for (Product p : list) {
            String sec = p.getCategory() != null ? p.getCategory().getGender() : "";
            String disc = controller.getPromotionCalendar().getDiscountStatusLabel(p.getProductId());
            model.addRow(new Object[]{
                p.getProductId(),
                p.getName(),
                sec,
                disc,
                p.getSize(),
                p.getColor(),
                String.format("%.2f", p.getPrice()),
                p.getCurrentStock()
            });
        }
    }

    private void refreshCartTable() {
        DefaultTableModel model = (DefaultTableModel) tblCart.getModel();
        model.setRowCount(0);
        float subtotal = 0.0f;
        double totalSavings = 0.0;
        List<String> appliedDiscounts = new ArrayList<>();

        for (int i = 0; i < cartProducts.size(); i++) {
            Product p = cartProducts.get(i);
            int q = cartQuantities.get(i);
            int pct = controller.getPromotionCalendar().getActiveDiscountForProduct(p.getProductId());
            double unitPrice = controller.getSalesController().getEffectiveUnitPrice(p);
            double lineTotal = unitPrice * q;
            subtotal += lineTotal;
            if (pct > 0) {
                double saving = Math.max(0.0, (p.getPrice() - unitPrice) * q);
                totalSavings += saving;
                appliedDiscounts.add(p.getProductId() + " (" + pct + "%)");
            }
            model.addRow(new Object[]{
                p.getProductId(),
                p.getName(),
                q,
                String.format("%.2f", unitPrice),
                String.format("%.2f", lineTotal)
            });
        }

        if (appliedDiscounts.isEmpty()) {
            lblCartDiscount.setText("Descuento aplicado: Sin descuento");
            lblCartDiscount.setForeground(UiThemeUtils.TEXT_DARK);
        } else {
            lblCartDiscount.setText(String.format("Descuento aplicado: %s  |  Ahorro: -$%.2f USD",
                    String.join(", ", appliedDiscounts), totalSavings));
            lblCartDiscount.setForeground(UiThemeUtils.WINE_MAIN);
        }

        float vat = subtotal * Invoice.VAT_RATE;
        float total = subtotal + vat;
        lblTotals.setText(String.format("Subtotal: $%.2f  |  IVA (15%%): $%.2f  |  TOTAL A PAGAR: $%.2f USD", subtotal, vat, total));
    }

@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        tabSeller = new javax.swing.JTabbedPane();
        pnlPos = new javax.swing.JPanel();
        lblFilter = new javax.swing.JLabel();
        cmbSectionFilter = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCatalog = new javax.swing.JTable();
        btnAddToCart = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCart = new javax.swing.JTable();
        btnRemoveFromCart = new javax.swing.JButton();
        btnClearCart = new javax.swing.JButton();
        lblCartDiscount = new javax.swing.JLabel();
        lblCustomerId = new javax.swing.JLabel();
        txtCustomerId = new javax.swing.JTextField();
        lblCash = new javax.swing.JLabel();
        txtCashReceived = new javax.swing.JTextField();
        lblChannel = new javax.swing.JLabel();
        cmbChannel = new javax.swing.JComboBox<>();
        lblTotals = new javax.swing.JLabel();
        btnProcessSale = new javax.swing.JButton();
        sellerMenuBar = new javax.swing.JMenuBar();
        menuPos = new javax.swing.JMenu();
        subBilling = new javax.swing.JMenu();
        mniNewSale = new javax.swing.JMenuItem();
        mniMySales = new javax.swing.JMenuItem();
        menuSession = new javax.swing.JMenu();
        mniProfile = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        mniExitSession = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Punto de Venta - Jorge Enriquez");

        pnlTop.setBackground(new java.awt.Color(109, 25, 36));

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblWelcome.setForeground(new java.awt.Color(255, 255, 255));
        lblWelcome.setText("Punto de Venta - Vendedor");

        javax.swing.GroupLayout pnlTopLayout = new javax.swing.GroupLayout(pnlTop);
        pnlTop.setLayout(pnlTopLayout);
        pnlTopLayout.setHorizontalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlTopLayout.setVerticalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblWelcome)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        pnlPos.setBackground(new java.awt.Color(255, 255, 255));

        lblFilter.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFilter.setForeground(new java.awt.Color(109, 25, 36));
        lblFilter.setText("Filtrar Catalogo:");

        cmbSectionFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Hombres", "Mujeres", "Ninos", "Accesorios" }));
        cmbSectionFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbSectionFilterActionPerformed(evt);
            }
        });

        tblCatalog.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo", "Modelo", "Seccion", "Descuento", "Talla", "Color", "Precio ($)", "Stock"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblCatalog);

        btnAddToCart.setBackground(new java.awt.Color(196, 152, 59));
        btnAddToCart.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddToCart.setForeground(new java.awt.Color(58, 42, 40));
        btnAddToCart.setText("Agregar al Carrito >>");
        btnAddToCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddToCartActionPerformed(evt);
            }
        });

        tblCart.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cod.", "Producto", "Cant.", "P. Unit ($)", "Subtotal ($)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblCart);

        btnRemoveFromCart.setBackground(new java.awt.Color(246, 224, 228));
        btnRemoveFromCart.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRemoveFromCart.setForeground(new java.awt.Color(109, 25, 36));
        btnRemoveFromCart.setText("Eliminar Producto");
        btnRemoveFromCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoveFromCartActionPerformed(evt);
            }
        });

        btnClearCart.setBackground(new java.awt.Color(248, 245, 242));
        btnClearCart.setText("Vaciar Carrito");
        btnClearCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearCartActionPerformed(evt);
            }
        });

        lblCartDiscount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCartDiscount.setForeground(new java.awt.Color(58, 42, 40));
        lblCartDiscount.setText("Descuento aplicado: Sin descuento");

        lblCustomerId.setForeground(new java.awt.Color(58, 42, 40));
        lblCustomerId.setText("Cedula/RUC Cliente:");

        lblCash.setForeground(new java.awt.Color(58, 42, 40));
        lblCash.setText("Efectivo Recibido ($):");

        lblChannel.setForeground(new java.awt.Color(58, 42, 40));
        lblChannel.setText("Entrega Factura:");

        cmbChannel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "NO EMITIR FACTURA", "IMPRIMIR FACTURA" }));

        lblTotals.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTotals.setForeground(new java.awt.Color(109, 25, 36));
        lblTotals.setText("Subtotal: $0.00  |  IVA (15%): $0.00  |  TOTAL A PAGAR: $0.00 USD");

        btnProcessSale.setBackground(new java.awt.Color(109, 25, 36));
        btnProcessSale.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnProcessSale.setForeground(new java.awt.Color(255, 255, 255));
        btnProcessSale.setText("COBRAR");
        btnProcessSale.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProcessSaleActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlPosLayout = new javax.swing.GroupLayout(pnlPos);
        pnlPos.setLayout(pnlPosLayout);
        pnlPosLayout.setHorizontalGroup(
            pnlPosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlPosLayout.createSequentialGroup()
                        .addComponent(lblFilter)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbSectionFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAddToCart, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlPosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(pnlPosLayout.createSequentialGroup()
                        .addComponent(lblCustomerId)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCustomerId, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnlPosLayout.createSequentialGroup()
                        .addComponent(btnRemoveFromCart, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnClearCart, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(lblCartDiscount, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlPosLayout.createSequentialGroup()
                        .addComponent(lblCash)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCashReceived, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblChannel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbChannel, 0, 152, Short.MAX_VALUE))
                    .addComponent(lblTotals, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnProcessSale, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlPosLayout.setVerticalGroup(
            pnlPosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPosLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlPosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFilter)
                    .addComponent(cmbSectionFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddToCart, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCustomerId)
                    .addComponent(txtCustomerId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlPosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 405, Short.MAX_VALUE)
                    .addGroup(pnlPosLayout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnlPosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnRemoveFromCart, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnClearCart, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblCartDiscount)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblTotals)
                        .addGap(12, 12, 12)
                        .addGroup(pnlPosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblCash)
                            .addComponent(txtCashReceived, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblChannel)
                            .addComponent(cmbChannel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnProcessSale, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        tabSeller.addTab("Nueva Venta", pnlPos);

        menuPos.setText("Punto de Venta");

        subBilling.setText("Operaciones de Caja");

        mniNewSale.setText("Nueva Venta ");
        mniNewSale.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniNewSaleActionPerformed(evt);
            }
        });
        subBilling.add(mniNewSale);

        mniMySales.setText("Mis Ventas y Comisiones");
        mniMySales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniMySalesActionPerformed(evt);
            }
        });
        subBilling.add(mniMySales);

        menuPos.add(subBilling);

        sellerMenuBar.add(menuPos);

        menuSession.setText("Mi Cuenta y Sesion");

        mniProfile.setText("Ver Perfil / Cambiar Usuario y Contrasena");
        mniProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniProfileActionPerformed(evt);
            }
        });
        menuSession.add(mniProfile);
        menuSession.add(jSeparator1);

        mniExitSession.setText("Cerrar Sesion");
        mniExitSession.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExitSessionActionPerformed(evt);
            }
        });
        menuSession.add(mniExitSession);

        sellerMenuBar.add(menuSession);

        setJMenuBar(sellerMenuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlTop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabSeller)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlTop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tabSeller))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbSectionFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSectionFilterActionPerformed
        loadCatalog(cmbSectionFilter.getSelectedItem().toString());
    }//GEN-LAST:event_cmbSectionFilterActionPerformed

    private void btnAddToCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddToCartActionPerformed
        int row = tblCatalog.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un calzado/accesorio del catalogo.");
            return;
        }
        String code = tblCatalog.getValueAt(row, 0).toString();
        Product p = controller.getInventory().findProduct(code);
        if (p == null || p.getCurrentStock() <= 0) {
            JOptionPane.showMessageDialog(this, "Producto sin stock disponible.", "Sin Stock", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String qtyStr = JOptionPane.showInputDialog(this, "Cantidad a llevar (Disponible: " + p.getCurrentStock() + "):", "1");
        if (qtyStr == null) return;
        try {
            int qty = Integer.parseInt(qtyStr);
            if (qty <= 0 || qty > p.getCurrentStock()) {
                JOptionPane.showMessageDialog(this, "Cantidad invalida o supera el stock disponible.");
                return;
            }
            int existingIdx = cartProducts.indexOf(p);
            if (existingIdx >= 0) {
                int combined = cartQuantities.get(existingIdx) + qty;
                if (combined > p.getCurrentStock()) {
                    JOptionPane.showMessageDialog(this, "El total supera el stock disponible.");
                    return;
                }
                cartQuantities.set(existingIdx, combined);
            } else {
                cartProducts.add(p);
                cartQuantities.add(qty);
            }
            refreshCartTable();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un numero entero valido.");
        }
    }//GEN-LAST:event_btnAddToCartActionPerformed

    private void btnRemoveFromCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveFromCartActionPerformed
        int row = tblCart.getSelectedRow();
        if (row < 0 || row >= cartProducts.size()) {
            UiThemeUtils.showStyledDialog(this, "Seleccione un producto del carrito para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        cartProducts.remove(row);
        cartQuantities.remove(row);
        refreshCartTable();
    }//GEN-LAST:event_btnRemoveFromCartActionPerformed

    private void btnClearCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearCartActionPerformed
        if (cartProducts.isEmpty()) {
            UiThemeUtils.showStyledDialog(this, "El carrito ya se encuentra vacio.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        UiThemeUtils.applyWineOptionPaneTheme();
        if (JOptionPane.showConfirmDialog(this, "Desea vaciar todos los productos del carrito?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            cartProducts.clear();
            cartQuantities.clear();
            refreshCartTable();
        }
    }//GEN-LAST:event_btnClearCartActionPerformed

    private void btnProcessSaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProcessSaleActionPerformed
        if (cartProducts.isEmpty()) {
            UiThemeUtils.showStyledDialog(this, "Agregue al menos un producto al carrito.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String custId = txtCustomerId.getText().trim();
        if (!SystemController.isValidEcuadorIdOrRuc(custId)) {
            UiThemeUtils.showStyledDialog(this,
                    "Ingrese una Cedula (10 digitos) o RUC (13 digitos terminados en 001) valido.",
                    "Validacion de Cliente", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Customer customer = controller.getSalesManagement().findCustomerById(custId);
        if (customer == null) {
            UiThemeUtils.applyWineOptionPaneTheme();
            int opt = JOptionPane.showConfirmDialog(this,
                    "Cliente no registrado. Desea crear registro rapido para facturacion?",
                    "Cliente Nuevo", JOptionPane.YES_NO_OPTION);
            if (opt != JOptionPane.YES_OPTION) {
                return;
            }
            try {
                String name = UiThemeUtils.showStyledInput(this, "Nombre completo o Razon Social:", "");
                if (name == null) {
                    return;
                }
                String phone = UiThemeUtils.showStyledInput(this, "Telefono (10 digitos):", "");
                if (phone == null) {
                    return;
                }
                String email = UiThemeUtils.showStyledInput(this, "Correo electronico:", "");
                if (email == null) {
                    return;
                }
                customer = controller.getSalesController().findOrQuickRegisterCustomer(custId, name, phone, email);
            } catch (Exception ex) {
                UiThemeUtils.showStyledDialog(this, "Error registrando cliente: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        float cashReceived;
        try {
            cashReceived = Float.parseFloat(txtCashReceived.getText().trim().replace(",", "."));
        } catch (Exception ex) {
            UiThemeUtils.showStyledDialog(this, "Ingrese un monto de efectivo valido.", "Validacion de Pago", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String channel = cmbChannel.getSelectedItem().toString();
        try {
            String saleResult = controller.getSalesController().completeSale(
                    customer, seller, cartProducts, cartQuantities, cashReceived, channel
            );
            String[] parts = saleResult.split("\\|\\|", 2);
            String invoiceNumber = parts[0];
            String fullDoc = parts.length > 1 ? parts[1] : saleResult;
            if ("IMPRIMIR FACTURA".equalsIgnoreCase(channel)) {
                new FrmInvoicePreview(this, invoiceNumber, fullDoc).setVisible(true);
            } else {
                new FrmInvoicePreview(this, invoiceNumber, fullDoc, false).setVisible(true);
            }

            cartProducts.clear();
            cartQuantities.clear();
            txtCustomerId.setText("");
            txtCashReceived.setText("");
            refreshCartTable();
            loadCatalog(cmbSectionFilter.getSelectedItem().toString());
        } catch (IllegalArgumentException ex) {
            UiThemeUtils.showStyledDialog(this, ex.getMessage(), "Error de Pago", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            UiThemeUtils.showStyledDialog(this, "No se pudo completar la venta: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnProcessSaleActionPerformed

    private void mniNewSaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniNewSaleActionPerformed
        if (tabSeller.getSelectedIndex() == 0) {
            UiThemeUtils.showStyledDialog(this,
                    "Ya se encuentra en la pantalla de Nueva Venta.",
                    "Navegacion", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        tabSeller.setSelectedIndex(0);
    }//GEN-LAST:event_mniNewSaleActionPerformed

    private void mniMySalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniMySalesActionPerformed
        this.setVisible(false);
        new FrmSellerSalesHistory(this, seller).setVisible(true);
    }//GEN-LAST:event_mniMySalesActionPerformed

    private void mniProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniProfileActionPerformed
        if (this.seller != null) {
            new FrmUserProfile(this, this.seller, this::updateWelcomeLabel).setVisible(true);
        }
    }//GEN-LAST:event_mniProfileActionPerformed

    private void mniExitSessionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExitSessionActionPerformed
        this.dispose();
        new FrmLogin().setVisible(true);
    }//GEN-LAST:event_mniExitSessionActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddToCart;
    private javax.swing.JButton btnClearCart;
    private javax.swing.JButton btnProcessSale;
    private javax.swing.JButton btnRemoveFromCart;
    private javax.swing.JComboBox<String> cmbChannel;
    private javax.swing.JComboBox<String> cmbSectionFilter;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JLabel lblCartDiscount;
    private javax.swing.JLabel lblCash;
    private javax.swing.JLabel lblChannel;
    private javax.swing.JLabel lblCustomerId;
    private javax.swing.JLabel lblFilter;
    private javax.swing.JLabel lblTotals;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JMenu menuPos;
    private javax.swing.JMenu menuSession;
    private javax.swing.JMenuItem mniExitSession;
    private javax.swing.JMenuItem mniMySales;
    private javax.swing.JMenuItem mniNewSale;
    private javax.swing.JMenuItem mniProfile;
    private javax.swing.JPanel pnlPos;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JMenuBar sellerMenuBar;
    private javax.swing.JMenu subBilling;
    private javax.swing.JTabbedPane tabSeller;
    private javax.swing.JTable tblCart;
    private javax.swing.JTable tblCatalog;
    private javax.swing.JTextField txtCashReceived;
    private javax.swing.JTextField txtCustomerId;
    // End of variables declaration//GEN-END:variables
}