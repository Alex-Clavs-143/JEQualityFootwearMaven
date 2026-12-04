package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.*;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmSellerDashboard extends javax.swing.JFrame {
    private ec.edu.espe.JEQualityFootwear.model.Seller currentSellerRef;

    private final Seller seller;
    private final SystemController controller;
    private final List<Product> cartProducts = new ArrayList<>();
    private final List<Integer> cartQuantities = new ArrayList<>();

    public FrmSellerDashboard(Seller seller) {
        this.seller = seller;
        this.controller = SystemController.getInstance();
        initComponents();
        setupSellerNavigationMenus();
        setLocationRelativeTo(null);
        styleTables();
        lblWelcome.setText("JORGE ENRIQUEZ  |  Vendedor: " + seller.getName() + " (Cod #" + seller.getEmployeeCode() + ")");
        loadCatalog("Todos");
        refreshCommissionsTab();
    }

    private void styleTables() {
        Color wine = new Color(109, 25, 36);
        Color white = Color.WHITE;
        tblCatalog.getTableHeader().setBackground(wine);
        tblCatalog.getTableHeader().setForeground(white);
        tblCart.getTableHeader().setBackground(wine);
        tblCart.getTableHeader().setForeground(white);
        tblMySales.getTableHeader().setBackground(wine);
        tblMySales.getTableHeader().setForeground(white);
    }

    private void loadCatalog(String section) {
        DefaultTableModel model = (DefaultTableModel) tblCatalog.getModel();
        model.setRowCount(0);
        List<Product> list = section.equals("Todos")
                ? controller.getInventory().getProducts()
                : controller.getInventory().filterBySection(section);

        for (Product p : list) {
            String sec = p.getCategory() != null ? p.getCategory().getGender() : "";
            model.addRow(new Object[]{p.getProductId(), p.getName(), sec, p.getSize(), p.getColor(), p.getPrice(), p.getCurrentStock()});
        }
    }

    private void refreshCartTable() {
        DefaultTableModel model = (DefaultTableModel) tblCart.getModel();
        model.setRowCount(0);
        float subtotal = 0.0f;
        for (int i = 0; i < cartProducts.size(); i++) {
            Product p = cartProducts.get(i);
            int q = cartQuantities.get(i);
            float lineTotal = p.getPrice() * q;
            subtotal += lineTotal;
            model.addRow(new Object[]{p.getProductId(), p.getName(), q, p.getPrice(), lineTotal});
        }
        float vat = subtotal * Invoice.VAT_RATE;
        float total = subtotal + vat;
        lblTotals.setText(String.format("Subtotal: $%.2f  |  IVA (15%%): $%.2f  |  TOTAL A PAGAR: $%.2f USD", subtotal, vat, total));
    }

    private void refreshCommissionsTab() {
        lblCommissionSummary.setText(String.format(
                "Ventas Cerradas: %d   |   Sueldo Base: $%.2f   |   Comisiones Acumuladas: $%.2f   |   SUELDO TOTAL: $%.2f USD",
                seller.getCompletedSalesCount(), seller.getSalary(), seller.getAccumulatedCommission(), seller.calculateSalary()
        ));
        DefaultTableModel model = (DefaultTableModel) tblMySales.getModel();
        model.setRowCount(0);
        for (Invoice inv : controller.getSalesManagement().getSalesRegistry()) {
            if (inv.getSeller() != null && inv.getSeller().getEmployeeCode() == seller.getEmployeeCode()) {
                model.addRow(new Object[]{inv.getInvoiceNumber(), inv.getCustomer().getName(), String.format("%.2f", inv.getSubtotal()), String.format("%.2f", inv.getTotalAmount()), inv.getIssuanceChannel()});
            }
        }
    }

        private void hideTabbedPaneHeaders(javax.swing.JTabbedPane tabbedPane) {
        tabbedPane.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        tabbedPane.setUI(new javax.swing.plaf.basic.BasicTabbedPaneUI() {
            @Override
            protected int calculateTabAreaHeight(int tabPlacement, int horizRunCount, int maxTabHeight) {
                return 0;
            }
            @Override
            protected int calculateTabAreaWidth(int tabPlacement, int vertRunCount, int maxTabWidth) {
                return 0;
            }
            @Override
            protected void paintTabArea(java.awt.Graphics g, int tabPlacement, int selectedIndex) {
            }
            @Override
            protected void paintContentBorder(java.awt.Graphics g, int tabPlacement, int selectedIndex) {
            }
        });
    }

    private void applyMenuHoverStyle(javax.swing.JMenuBar bar) {
        final java.awt.Color wineBg = new java.awt.Color(109, 25, 36);
        final java.awt.Color darkFg = new java.awt.Color(58, 42, 40);
        bar.setBackground(java.awt.Color.WHITE);
        bar.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, wineBg));

        for (int i = 0; i < bar.getMenuCount(); i++) {
            javax.swing.JMenu menu = bar.getMenu(i);
            if (menu != null) {
                styleMenuRecursive(menu, wineBg, darkFg);
            }
        }
    }

    private void styleMenuRecursive(javax.swing.JMenuItem item, java.awt.Color wineBg, java.awt.Color darkFg) {
        item.setOpaque(true);
        item.setBackground(java.awt.Color.WHITE);
        item.setForeground(darkFg);
        item.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        item.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        item.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                item.setBackground(wineBg);
                item.setForeground(java.awt.Color.WHITE);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                if (!(item instanceof javax.swing.JMenu && ((javax.swing.JMenu) item).isSelected())) {
                    item.setBackground(java.awt.Color.WHITE);
                    item.setForeground(darkFg);
                }
            }
        });

        if (item instanceof javax.swing.JMenu) {
            javax.swing.JMenu menu = (javax.swing.JMenu) item;
            menu.addMenuListener(new javax.swing.event.MenuListener() {
                @Override
                public void menuSelected(javax.swing.event.MenuEvent e) {
                    menu.setBackground(wineBg);
                    menu.setForeground(java.awt.Color.WHITE);
                }
                @Override
                public void menuDeselected(javax.swing.event.MenuEvent e) {
                    menu.setBackground(java.awt.Color.WHITE);
                    menu.setForeground(darkFg);
                }
                @Override
                public void menuCanceled(javax.swing.event.MenuEvent e) {
                    menu.setBackground(java.awt.Color.WHITE);
                    menu.setForeground(darkFg);
                }
            });
            for (int j = 0; j < menu.getItemCount(); j++) {
                javax.swing.JMenuItem sub = menu.getItem(j);
                if (sub != null) {
                    styleMenuRecursive(sub, wineBg, darkFg);
                }
            }
        }
    }

    private void setupSellerNavigationMenus() {
        hideTabbedPaneHeaders(tabSeller);
        try {
            javax.swing.table.TableColumn col = tblCatalog.getColumn("Subcategoria");
            tblCatalog.removeColumn(col);
        } catch (Exception ignored) {}
        if (btnLogout != null) {
            btnLogout.setVisible(false);
        }
        applyMenuHoverStyle(sellerMenuBar);
    }

@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        tabSeller = new javax.swing.JTabbedPane();
        pnlPos = new javax.swing.JPanel();
        lblFilter = new javax.swing.JLabel();
        cmbSectionFilter = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCatalog = new javax.swing.JTable();
        btnAddToCart = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCart = new javax.swing.JTable();
        btnClearCart = new javax.swing.JButton();
        lblCustomerId = new javax.swing.JLabel();
        txtCustomerId = new javax.swing.JTextField();
        lblCash = new javax.swing.JLabel();
        txtCashReceived = new javax.swing.JTextField();
        lblChannel = new javax.swing.JLabel();
        cmbChannel = new javax.swing.JComboBox<>();
        lblTotals = new javax.swing.JLabel();
        btnProcessSale = new javax.swing.JButton();
        pnlMySales = new javax.swing.JPanel();
        lblCommissionSummary = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblMySales = new javax.swing.JTable();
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

        btnLogout.setBackground(new java.awt.Color(196, 152, 59));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(58, 42, 40));
        btnLogout.setText("Cerrar Sesion");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlTopLayout = new javax.swing.GroupLayout(pnlTop);
        pnlTop.setLayout(pnlTopLayout);
        pnlTopLayout.setHorizontalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlTopLayout.setVerticalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblWelcome)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(12, Short.MAX_VALUE))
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
                "Codigo", "Modelo", "Seccion", "Talla", "Color", "Precio ($)", "Stock"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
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

        btnClearCart.setBackground(new java.awt.Color(248, 245, 242));
        btnClearCart.setText("Vaciar Carrito");
        btnClearCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearCartActionPerformed(evt);
            }
        });

        lblCustomerId.setForeground(new java.awt.Color(58, 42, 40));
        lblCustomerId.setText("Cedula/RUC Cliente:");

        lblCash.setForeground(new java.awt.Color(58, 42, 40));
        lblCash.setText("Efectivo Recibido ($):");

        lblChannel.setForeground(new java.awt.Color(58, 42, 40));
        lblChannel.setText("Entrega Factura:");

        cmbChannel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "FISICA (IMPRESA EN CAJA)", "ELECTRONICA (PDF VIA EMAIL)", "FISICA IMPRESA + ELECTRONICA (PDF VIA EMAIL)" }));

        lblTotals.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTotals.setForeground(new java.awt.Color(109, 25, 36));
        lblTotals.setText("Subtotal: $0.00  |  IVA (15%): $0.00  |  TOTAL A PAGAR: $0.00 USD");

        btnProcessSale.setBackground(new java.awt.Color(109, 25, 36));
        btnProcessSale.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnProcessSale.setForeground(new java.awt.Color(255, 255, 255));
        btnProcessSale.setText("COBRAR Y EMITIR FACTURA");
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
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlPosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(pnlPosLayout.createSequentialGroup()
                        .addComponent(lblCustomerId)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCustomerId, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnClearCart))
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
                    .addComponent(txtCustomerId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClearCart))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlPosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 390, Short.MAX_VALUE)
                    .addGroup(pnlPosLayout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblTotals)
                        .addGap(14, 14, 14)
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

        pnlMySales.setBackground(new java.awt.Color(255, 255, 255));

        lblCommissionSummary.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblCommissionSummary.setForeground(new java.awt.Color(109, 25, 36));
        lblCommissionSummary.setText("Resumen de Comisiones...");

        tblMySales.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nro Factura", "Cliente", "Subtotal ($)", "Total ($)", "Canal Entrega"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblMySales);

        javax.swing.GroupLayout pnlMySalesLayout = new javax.swing.GroupLayout(pnlMySales);
        pnlMySales.setLayout(pnlMySalesLayout);
        pnlMySalesLayout.setHorizontalGroup(
            pnlMySalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMySalesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMySalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCommissionSummary, javax.swing.GroupLayout.DEFAULT_SIZE, 956, Short.MAX_VALUE)
                    .addComponent(jScrollPane3))
                .addContainerGap())
        );
        pnlMySalesLayout.setVerticalGroup(
            pnlMySalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMySalesLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblCommissionSummary)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 396, Short.MAX_VALUE)
                .addContainerGap())
        );

        tabSeller.addTab("Mis Ventas y Comisiones", pnlMySales);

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

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        controller.saveAll();
        this.dispose();
        new FrmLogin().setVisible(true);
    }//GEN-LAST:event_btnLogoutActionPerformed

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

    private void btnClearCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearCartActionPerformed
        cartProducts.clear();
        cartQuantities.clear();
        refreshCartTable();
    }//GEN-LAST:event_btnClearCartActionPerformed

    private void btnProcessSaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProcessSaleActionPerformed
        if (cartProducts.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Agregue al menos un producto al carrito.");
            return;
        }
        String custId = txtCustomerId.getText().trim();
        if (!SystemController.isValidEcuadorIdOrRuc(custId)) {
            JOptionPane.showMessageDialog(this, "Ingrese una Cedula (10 digitos) o RUC (13 digitos terminados en 001) valido.");
            return;
        }

        Customer customer = controller.getSalesManagement().findCustomerById(custId);
        if (customer == null) {
            int opt = JOptionPane.showConfirmDialog(this, "Cliente no registrado. Desea crear registro rapido para facturacion?", "Cliente Nuevo", JOptionPane.YES_NO_OPTION);
            if (opt != JOptionPane.YES_OPTION) return;
            try {
                String name = JOptionPane.showInputDialog(this, "Nombre completo del cliente:");
                String phone = JOptionPane.showInputDialog(this, "Telefono (10 digitos):");
                String email = JOptionPane.showInputDialog(this, "Correo electronico:");
                int newCode = controller.getSalesManagement().getCustomerDirectory().size() + 1001;
                customer = new Customer(newCode, custId, name, phone, email, "cli" + newCode, "1234");
                controller.getSalesManagement().getCustomerDirectory().add(customer);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error registrando cliente: " + ex.getMessage());
                return;
            }
        }

        float subtotal = 0.0f;
        for (int i = 0; i < cartProducts.size(); i++) {
            subtotal += cartProducts.get(i).getPrice() * cartQuantities.get(i);
        }
        float grandTotal = subtotal + (subtotal * Invoice.VAT_RATE);

        float cashReceived;
        try {
            cashReceived = Float.parseFloat(txtCashReceived.getText().trim().replace(",", "."));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un monto de efectivo valido.");
            return;
        }

        Payment payment = controller.getSalesManagement().processCashPayment(cashReceived, grandTotal);
        if (!payment.processPayment()) {
            JOptionPane.showMessageDialog(this, String.format("Efectivo insuficiente. Total a pagar: $%.2f USD", grandTotal), "Error de Pago", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String channel = cmbChannel.getSelectedItem().toString();
        Invoice invoice = controller.getSalesManagement().registerSale(
                customer, seller, new ArrayList<>(cartProducts), new ArrayList<>(cartQuantities),
                controller.getSalesManagement().getSystemId(), payment, channel
        );

        controller.saveAll();
        String receipt = controller.getSalesManagement().generateReceipt(invoice);
        JOptionPane.showMessageDialog(this, receipt + String.format("\nVUELTO ENTREGADO: $%.2f USD", payment.getChangeGiven()), "Venta Completada", JOptionPane.INFORMATION_MESSAGE);

        cartProducts.clear();
        cartQuantities.clear();
        txtCustomerId.setText("");
        txtCashReceived.setText("");
        refreshCartTable();
        loadCatalog(cmbSectionFilter.getSelectedItem().toString());
        refreshCommissionsTab();
    }//GEN-LAST:event_btnProcessSaleActionPerformed

        private void mniNewSaleActionPerformed(java.awt.event.ActionEvent evt) {
        tabSeller.setSelectedIndex(0);
    }

    private void mniMySalesActionPerformed(java.awt.event.ActionEvent evt) {
        tabSeller.setSelectedIndex(1);
    }

    private void mniProfileActionPerformed(java.awt.event.ActionEvent evt) {
        if (this.seller != null) {
            new FrmUserProfile(this, this.seller, () -> {
                lblWelcome.setText("JORGE ENRIQUEZ  |  Vendedor: " + seller.getName() + " (Cod #" + seller.getEmployeeCode() + ")");
            }).setVisible(true);
        }
    }

    private void mniExitSessionActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
        new FrmLogin().setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddToCart;
    private javax.swing.JButton btnClearCart;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnProcessSale;
    private javax.swing.JComboBox<String> cmbChannel;
    private javax.swing.JComboBox<String> cmbSectionFilter;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JLabel lblCash;
    private javax.swing.JLabel lblChannel;
    private javax.swing.JLabel lblCommissionSummary;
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
    private javax.swing.JPanel pnlMySales;
    private javax.swing.JPanel pnlPos;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JMenuBar sellerMenuBar;
    private javax.swing.JMenu subBilling;
    private javax.swing.JTabbedPane tabSeller;
    private javax.swing.JTable tblCart;
    private javax.swing.JTable tblCatalog;
    private javax.swing.JTable tblMySales;
    private javax.swing.JTextField txtCashReceived;
    private javax.swing.JTextField txtCustomerId;
    // End of variables declaration//GEN-END:variables
}