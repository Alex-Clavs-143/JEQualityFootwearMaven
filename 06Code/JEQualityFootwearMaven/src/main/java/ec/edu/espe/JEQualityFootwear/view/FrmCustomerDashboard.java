package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.*;
import ec.edu.espe.JEQualityFootwear.utils.UiThemeUtils;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class FrmCustomerDashboard extends javax.swing.JFrame {

    private final Customer customer;
    private final SystemController controller;

    public FrmCustomerDashboard(Customer customer) {
        this.customer = customer;
        this.controller = SystemController.getInstance();
        initComponents();
        UiThemeUtils.applyComboWineRenderer(this.getContentPane());
        setupCustomerNavigationMenus();
        setLocationRelativeTo(null);
        UiThemeUtils.styleTableHeader(tblProducts);
        updateWelcomeLabel();
        loadCatalog("Todos");
    }

    private void updateWelcomeLabel() {
        lblWelcome.setText("JORGE ENRIQUEZ  |  Bienvenido/a: " + customer.getName() + " (Cliente #" + customer.getCustomerCode() + ")");
    }

    private void loadCatalog(String section) {
        DefaultTableModel model = (DefaultTableModel) tblProducts.getModel();
        model.setRowCount(0);
        List<Product> list = section.equals("Todos")
                ? controller.getInventory().getProducts()
                : controller.getInventory().filterBySection(section);

        for (Product p : list) {
            String sec = p.getCategory() != null ? p.getCategory().getGender() : "";
            model.addRow(new Object[]{
                p.getProductId(), p.getName(), sec,
                controller.getPromotionCalendar().getDiscountStatusLabel(p.getProductId()),
                p.getSize(), p.getColor(), p.getPrice(), p.getCurrentStock()
            });
        }
    }

    private void setupCustomerNavigationMenus() {
        UiThemeUtils.hideTabbedPaneHeaders(tabCustomer);
        try {
            javax.swing.table.TableColumn col = tblProducts.getColumn("Categoria");
            tblProducts.removeColumn(col);
        } catch (Exception ignored) {
        }
        UiThemeUtils.applyMenuHoverStyle(customerMenuBar);
    }

@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        tabCustomer = new javax.swing.JTabbedPane();
        pnlCatalog = new javax.swing.JPanel();
        lblFilter = new javax.swing.JLabel();
        cmbSection = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProducts = new javax.swing.JTable();
        customerMenuBar = new javax.swing.JMenuBar();
        menuStore = new javax.swing.JMenu();
        mniCatalog = new javax.swing.JMenuItem();
        mniReviews = new javax.swing.JMenuItem();
        menuQueries = new javax.swing.JMenu();
        subHistory = new javax.swing.JMenu();
        mniInvoices = new javax.swing.JMenuItem();
        mniPromos = new javax.swing.JMenuItem();
        menuSession = new javax.swing.JMenu();
        mniProfile = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        mniExitSession = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Catalogo y Portal de Cliente - Jorge Enriquez");

        pnlTop.setBackground(new java.awt.Color(109, 25, 36));

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblWelcome.setForeground(new java.awt.Color(255, 255, 255));
        lblWelcome.setText("Bienvenido/a");

        javax.swing.GroupLayout pnlTopLayout = new javax.swing.GroupLayout(pnlTop);
        pnlTop.setLayout(pnlTopLayout);
        pnlTopLayout.setHorizontalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlTopLayout.setVerticalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblWelcome)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        pnlCatalog.setBackground(new java.awt.Color(255, 255, 255));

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
            new Object [][] {

            },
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

        menuStore.setText("Tienda y Catalogo");

        mniCatalog.setText("Catalogo de Calzado");
        mniCatalog.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniCatalogActionPerformed(evt);
            }
        });
        menuStore.add(mniCatalog);

        mniReviews.setText("Dejar Resena / Comentario");
        mniReviews.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniReviewsActionPerformed(evt);
            }
        });
        menuStore.add(mniReviews);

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

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbSectionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSectionActionPerformed
        loadCatalog(cmbSection.getSelectedItem().toString());
    }//GEN-LAST:event_cmbSectionActionPerformed

    private void mniCatalogActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniCatalogActionPerformed
        if (tabCustomer.getSelectedIndex() == 0) {
            UiThemeUtils.showStyledDialog(this,
                    "Ya se encuentra en la pantalla de Catalogo de Calzado.",
                    "Navegacion", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        tabCustomer.setSelectedIndex(0);
    }//GEN-LAST:event_mniCatalogActionPerformed

    private void mniReviewsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniReviewsActionPerformed
        this.setVisible(false);
        new FrmCustomerReviews(this, this.customer).setVisible(true);
    }//GEN-LAST:event_mniReviewsActionPerformed

    private void mniInvoicesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniInvoicesActionPerformed
        this.setVisible(false);
        new FrmCustomerOrders(this, customer).setVisible(true);
    }//GEN-LAST:event_mniInvoicesActionPerformed

    private void mniPromosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPromosActionPerformed
        this.setVisible(false);
        new FrmCustomerPromotions(this).setVisible(true);
    }//GEN-LAST:event_mniPromosActionPerformed

    private void mniProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniProfileActionPerformed
        if (this.customer != null) {
            new FrmUserProfile(this, this.customer, this::updateWelcomeLabel).setVisible(true);
        }
    }//GEN-LAST:event_mniProfileActionPerformed

    private void mniExitSessionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExitSessionActionPerformed
        this.dispose();
        new FrmLogin().setVisible(true);
    }//GEN-LAST:event_mniExitSessionActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmbSection;
    private javax.swing.JMenuBar customerMenuBar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JLabel lblFilter;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JMenu menuQueries;
    private javax.swing.JMenu menuSession;
    private javax.swing.JMenu menuStore;
    private javax.swing.JMenuItem mniCatalog;
    private javax.swing.JMenuItem mniExitSession;
    private javax.swing.JMenuItem mniInvoices;
    private javax.swing.JMenuItem mniProfile;
    private javax.swing.JMenuItem mniPromos;
    private javax.swing.JMenuItem mniReviews;
    private javax.swing.JPanel pnlCatalog;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JMenu subHistory;
    private javax.swing.JTabbedPane tabCustomer;
    private javax.swing.JTable tblProducts;
    // End of variables declaration//GEN-END:variables
}