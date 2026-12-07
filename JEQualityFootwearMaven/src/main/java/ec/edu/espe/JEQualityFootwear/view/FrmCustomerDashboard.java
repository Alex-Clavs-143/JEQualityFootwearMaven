package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.*;
import java.awt.Color;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmCustomerDashboard extends javax.swing.JFrame {
    private ec.edu.espe.JEQualityFootwear.model.Customer currentCustomerRef;

    private final Customer customer;
    private final SystemController controller;

    public FrmCustomerDashboard(Customer customer) {
        this.customer = customer;
        this.controller = SystemController.getInstance();
        initComponents();
    // Corregir texto blanco sobre fondo vino en hover de todos los JComboBox
    applyComboWineRenderer(this.getContentPane());
        setupCustomerNavigationMenus();
        setLocationRelativeTo(null);
        tblProducts.getTableHeader().setBackground(new Color(109, 25, 36));
        tblProducts.getTableHeader().setForeground(Color.WHITE);
        lblWelcome.setText("JORGE ENRIQUEZ  |  Bienvenido/a: " + customer.getName() + " (Cliente #" + customer.getCustomerCode() + ")");
        loadCatalog("Todos");
        loadInvoicesAndPromos();
    }

    private void loadCatalog(String section) {
        DefaultTableModel model = (DefaultTableModel) tblProducts.getModel();
        model.setRowCount(0);
        List<Product> list = section.equals("Todos")
                ? controller.getInventory().getProducts()
                : controller.getInventory().filterBySection(section);

        for (Product p : list) {
            String sec = p.getCategory() != null ? p.getCategory().getGender() : "";
            String sub = p.getCategory() != null ? p.getCategory().getCategoryName() : "";
            model.addRow(new Object[]{p.getProductId(), p.getName(), sec, sub, p.getSize(), p.getColor(), p.getPrice(), p.getCurrentStock()});
        }
    }

    private void loadInvoicesAndPromos() {
        StringBuilder sb = new StringBuilder();
        if (customer.getPurchaseHistory().isEmpty()) {
            sb.append("Aun no registra facturas asociadas a su cuenta.");
        } else {
            for (Invoice inv : customer.getPurchaseHistory()) {
                sb.append(inv.getDetails()).append("\n");
            }
        }
        txtInvoicesHistory.setText(sb.toString());
        txtStoreInfo.setText(controller.getPromotionCalendar().getStoreStatusReport());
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

    private void setupCustomerNavigationMenus() {
        hideTabbedPaneHeaders(tabCustomer);
        try {
            javax.swing.table.TableColumn col = tblProducts.getColumn("Subcategoria");
            tblProducts.removeColumn(col);
        } catch (Exception ignored) {}
        try {
            javax.swing.table.TableColumn col2 = tblProducts.getColumn("Categoria");
            tblProducts.removeColumn(col2);
        } catch (Exception ignored) {}
        if (btnLogout != null) {
            btnLogout.setVisible(false);
        }
        applyMenuHoverStyle(customerMenuBar);
    }

@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        tabCustomer = new javax.swing.JTabbedPane();
        customerMenuBar = new javax.swing.JMenuBar();
        menuStore = new javax.swing.JMenu();
        mniCatalog = new javax.swing.JMenuItem();
        menuQueries = new javax.swing.JMenu();
        subHistory = new javax.swing.JMenu();
        mniInvoices = new javax.swing.JMenuItem();
        mniPromos = new javax.swing.JMenuItem();
        menuSession = new javax.swing.JMenu();
        mniProfile = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        mniExitSession = new javax.swing.JMenuItem();
        pnlCatalog = new javax.swing.JPanel();
        lblFilter = new javax.swing.JLabel();
        cmbSection = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProducts = new javax.swing.JTable();
        pnlInvoices = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtInvoicesHistory = new javax.swing.JTextArea();
        pnlPromosAccount = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtStoreInfo = new javax.swing.JTextArea();
        btnDeleteAccount = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Catalogo y Portal de Cliente - Jorge Enriquez");

        pnlTop.setBackground(new java.awt.Color(109, 25, 36));
        pnlTop.setForeground(new java.awt.Color(255, 255, 255));

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblWelcome.setForeground(new java.awt.Color(255, 255, 255));
        lblWelcome.setText("Bienvenido/a");

        btnLogout.setBackground(new java.awt.Color(196, 152, 59));
        btnLogout.setForeground(new java.awt.Color(58, 42, 40));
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
                .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 75, Short.MAX_VALUE)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        pnlCatalog.setBackground(new java.awt.Color(255, 255, 255));
        pnlCatalog.setForeground(new java.awt.Color(58, 42, 40));

        lblFilter.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFilter.setForeground(new java.awt.Color(109, 25, 36));
        lblFilter.setText("CATEGORIAS:");

        cmbSection.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Hombres", "Mujeres", "Ninos", "Accesorios" }));
        cmbSection.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbSectionActionPerformed(evt);
            }
        });

        tblProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Codigo", "Modelo", "Seccion", "Categoria", "Talla", "Color", "Precio ($)", "Disponibles"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblProducts);

        javax.swing.GroupLayout pnlCatalogLayout = new javax.swing.GroupLayout(pnlCatalog);
        pnlCatalog.setLayout(pnlCatalogLayout);
        pnlCatalogLayout.setHorizontalGroup(
            pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCatalogLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 788, Short.MAX_VALUE)
                    .addGroup(pnlCatalogLayout.createSequentialGroup()
                        .addComponent(lblFilter)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbSection, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlCatalogLayout.setVerticalGroup(
            pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCatalogLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlCatalogLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFilter)
                    .addComponent(cmbSection, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE)
                .addContainerGap())
        );

        tabCustomer.addTab("Catalogo de Calzado", pnlCatalog);

        pnlInvoices.setBackground(new java.awt.Color(255, 255, 255));
        pnlInvoices.setForeground(new java.awt.Color(58, 42, 40));

        txtInvoicesHistory.setEditable(false);
        txtInvoicesHistory.setBackground(new java.awt.Color(248, 245, 242));
        txtInvoicesHistory.setForeground(new java.awt.Color(58, 42, 40));
        txtInvoicesHistory.setColumns(20);
        txtInvoicesHistory.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        txtInvoicesHistory.setRows(5);
        jScrollPane2.setViewportView(txtInvoicesHistory);

        javax.swing.GroupLayout pnlInvoicesLayout = new javax.swing.GroupLayout(pnlInvoices);
        pnlInvoices.setLayout(pnlInvoicesLayout);
        pnlInvoicesLayout.setHorizontalGroup(
            pnlInvoicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInvoicesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 788, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlInvoicesLayout.setVerticalGroup(
            pnlInvoicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInvoicesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 398, Short.MAX_VALUE)
                .addContainerGap())
        );

        tabCustomer.addTab("Mis Facturas y Compras", pnlInvoices);

        pnlPromosAccount.setBackground(new java.awt.Color(255, 255, 255));
        pnlPromosAccount.setForeground(new java.awt.Color(58, 42, 40));

        txtStoreInfo.setEditable(false);
        txtStoreInfo.setBackground(new java.awt.Color(248, 245, 242));
        txtStoreInfo.setForeground(new java.awt.Color(58, 42, 40));
        txtStoreInfo.setColumns(20);
        txtStoreInfo.setRows(5);
        jScrollPane3.setViewportView(txtStoreInfo);

        btnDeleteAccount.setBackground(new java.awt.Color(109, 25, 36));
        btnDeleteAccount.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteAccount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDeleteAccount.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteAccount.setText("Eliminar Mi Cuenta Permanentemente");
        btnDeleteAccount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteAccountActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlPromosAccountLayout = new javax.swing.GroupLayout(pnlPromosAccount);
        pnlPromosAccount.setLayout(pnlPromosAccountLayout);
        pnlPromosAccountLayout.setHorizontalGroup(
            pnlPromosAccountLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPromosAccountLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPromosAccountLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 788, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlPromosAccountLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnDeleteAccount, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        pnlPromosAccountLayout.setVerticalGroup(
            pnlPromosAccountLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPromosAccountLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 348, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDeleteAccount, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        tabCustomer.addTab("Promociones y Mi Cuenta", pnlPromosAccount);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlTop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabCustomer)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlTop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tabCustomer))
        );

                menuStore.setText("Tienda y Catalogo");
        mniCatalog.setText("Catalogo de Calzado");
        mniCatalog.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniCatalogActionPerformed(evt);
            }
        });
        menuStore.add(mniCatalog);
        customerMenuBar.add(menuStore);

        menuQueries.setText("Compras y Beneficios");
        subHistory.setText("Mis Movimientos");

        mniInvoices.setText("Mis Facturas y Compras");
        mniInvoices.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniInvoicesActionPerformed(evt);
            }
        });
        subHistory.add(mniInvoices);

        mniPromos.setText("Promociones Vigentes");
        mniPromos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPromosActionPerformed(evt);
            }
        });
        subHistory.add(mniPromos);
        menuQueries.add(subHistory);
        customerMenuBar.add(menuQueries);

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
        customerMenuBar.add(menuSession);

        setJMenuBar(customerMenuBar);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        this.dispose();
        new FrmLogin().setVisible(true);
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void cmbSectionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSectionActionPerformed
        loadCatalog(cmbSection.getSelectedItem().toString());
    }//GEN-LAST:event_cmbSectionActionPerformed

    private void btnDeleteAccountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteAccountActionPerformed
        int opt = JOptionPane.showConfirmDialog(this, "Esta seguro de eliminar permanentemente su cuenta?", "Confirmar Eliminacion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (opt == JOptionPane.YES_OPTION) {
            controller.getSalesManagement().removeCustomerAccount(customer);
            controller.saveAll();
            JOptionPane.showMessageDialog(this, "Cuenta eliminada exitosamente.");
            this.dispose();
            new FrmLogin().setVisible(true);
        }
    }//GEN-LAST:event_btnDeleteAccountActionPerformed

        private void mniCatalogActionPerformed(java.awt.event.ActionEvent evt) {
        tabCustomer.setSelectedIndex(0);
    }

    private void mniInvoicesActionPerformed(java.awt.event.ActionEvent evt) {
        tabCustomer.setSelectedIndex(1);
    }

    private void mniPromosActionPerformed(java.awt.event.ActionEvent evt) {
        tabCustomer.setSelectedIndex(2);
    }

    private void mniProfileActionPerformed(java.awt.event.ActionEvent evt) {
        if (this.customer != null) {
            new FrmUserProfile(this, this.customer, () -> {
                lblWelcome.setText("JORGE ENRIQUEZ  |  Bienvenido/a: " + customer.getName() + " (Cliente #" + customer.getCustomerCode() + ")");
            }).setVisible(true);
        }
    }

    private void mniExitSessionActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
        new FrmLogin().setVisible(true);
    }

    private void applyComboWineRenderer(java.awt.Container container) {
    final java.awt.Color wineBg = new java.awt.Color(109, 25, 36);
    final java.awt.Color darkFg = new java.awt.Color(58, 42, 40);
    for (java.awt.Component comp : container.getComponents()) {
        if (comp instanceof javax.swing.JComboBox) {
            javax.swing.JComboBox<?> combo = (javax.swing.JComboBox<?>) comp;
            combo.setBackground(java.awt.Color.WHITE);
            combo.setForeground(darkFg);
            combo.setRenderer(new javax.swing.DefaultListCellRenderer() {
                @Override
                public java.awt.Component getListCellRendererComponent(
                        javax.swing.JList<?> list, Object value, int index,
                        boolean isSelected, boolean cellHasFocus) {
                    javax.swing.JLabel lbl = (javax.swing.JLabel) super.getListCellRendererComponent(
                            list, value, index, isSelected, cellHasFocus);
                    lbl.setOpaque(true);
                    lbl.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8));
                    if (isSelected) {
                        lbl.setBackground(wineBg);
                        lbl.setForeground(java.awt.Color.WHITE);
                    } else {
                        lbl.setBackground(java.awt.Color.WHITE);
                        lbl.setForeground(darkFg);
                    }
                    return lbl;
                }
            });
        } else if (comp instanceof java.awt.Container) {
            applyComboWineRenderer((java.awt.Container) comp);
        }
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar customerMenuBar;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JMenu menuQueries;
    private javax.swing.JMenu menuSession;
    private javax.swing.JMenu menuStore;
    private javax.swing.JMenuItem mniCatalog;
    private javax.swing.JMenuItem mniExitSession;
    private javax.swing.JMenuItem mniInvoices;
    private javax.swing.JMenuItem mniProfile;
    private javax.swing.JMenuItem mniPromos;
    private javax.swing.JMenu subHistory;
    private javax.swing.JButton btnDeleteAccount;
    private javax.swing.JButton btnLogout;
    private javax.swing.JComboBox<String> cmbSection;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblFilter;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel pnlCatalog;
    private javax.swing.JPanel pnlInvoices;
    private javax.swing.JPanel pnlPromosAccount;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTabbedPane tabCustomer;
    private javax.swing.JTable tblProducts;
    private javax.swing.JTextArea txtInvoicesHistory;
    private javax.swing.JTextArea txtStoreInfo;
    // End of variables declaration//GEN-END:variables
}