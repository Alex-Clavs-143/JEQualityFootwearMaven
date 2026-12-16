package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.*;
import ec.edu.espe.JEQualityFootwear.utils.UiThemeUtils;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmAdminDashboard extends javax.swing.JFrame {

    private final Admin admin;
    private final SystemController controller;

    public FrmAdminDashboard(Admin admin) {
        this.admin = admin;
        this.controller = SystemController.getInstance();
        initComponents();
        setLocationRelativeTo(null);
        UiThemeUtils.styleTableHeader(tblProducts);
        UiThemeUtils.hideTabbedPaneHeaders(tabMain);
        updateWelcomeLabel();
        loadProductsTable();
    }

    private void updateWelcomeLabel() {
        lblWelcome.setText("JORGE ENRIQUEZ  |  Administrador: " + admin.getName() + " (Cod #" + admin.getEmployeeCode() + ")");
    }

    private void loadProductsTable() {
        DefaultTableModel model = (DefaultTableModel) tblProducts.getModel();
        model.setRowCount(0);
        for (Product p : controller.getInventory().getProducts()) {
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
                p.getCurrentStock(),
                p.getUnitsSold()
            });
        }
    }

    private void notifySinglePdfExported(String fileName) {
        JOptionPane.showMessageDialog(
            this,
            "Archivo PDF generado exitosamente en la carpeta del proyecto:\n- " + fileName,
            "Exportacion Individual PDF",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void notifySingleReportExported(String fileName) {
        JOptionPane.showMessageDialog(
                this,
                "Reporte generado exitosamente en la carpeta raiz:\n" + fileName,
                "Exportacion Individual CSV",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        tabMain = new javax.swing.JTabbedPane();
        pnlInventory = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProducts = new javax.swing.JTable();
        btnAddProduct = new javax.swing.JButton();
        btnEditProduct = new javax.swing.JButton();
        btnDeleteProduct = new javax.swing.JButton();
        btnAuditStock = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        menuFile = new javax.swing.JMenu();
        menuReports = new javax.swing.JMenu();
        mniExportAllCsv = new javax.swing.JMenuItem();
        sepReports = new javax.swing.JPopupMenu.Separator();
        mniExportProductsCsv = new javax.swing.JMenuItem();
        mniExportStaffCsv = new javax.swing.JMenuItem();
        mniExportCustomersCsv = new javax.swing.JMenuItem();
        mniExportSalesCsv = new javax.swing.JMenuItem();
        mniExportFinanceCsv = new javax.swing.JMenuItem();
        mniExportPromosCsv = new javax.swing.JMenuItem();
        mniExportCatCsv = new javax.swing.JMenuItem();
        mniExportKardexCsv = new javax.swing.JMenuItem();
        mniExportPayrollCsv = new javax.swing.JMenuItem();
        mniExportCashCsv = new javax.swing.JMenuItem();
        mniExportAuditCsv = new javax.swing.JMenuItem();
        mniExportReviewsCsv = new javax.swing.JMenuItem();
        sepReportsExt = new javax.swing.JPopupMenu.Separator();
        menuReportsPdf = new javax.swing.JMenu();
        mniPdfAll = new javax.swing.JMenuItem();
        sepPdf = new javax.swing.JPopupMenu.Separator();
        mniPdfInv = new javax.swing.JMenuItem();
        mniPdfAdm = new javax.swing.JMenuItem();
        mniPdfSel = new javax.swing.JMenuItem();
        mniPdfCus = new javax.swing.JMenuItem();
        mniPdfFac = new javax.swing.JMenuItem();
        mniPdfPro = new javax.swing.JMenuItem();
        mniPdfCat = new javax.swing.JMenuItem();
        mniPdfKardex = new javax.swing.JMenuItem();
        mniPdfPayroll = new javax.swing.JMenuItem();
        mniPdfCash = new javax.swing.JMenuItem();
        mniPdfAudit = new javax.swing.JMenuItem();
        mniPdfReviews = new javax.swing.JMenuItem();
        sepPdfExt = new javax.swing.JPopupMenu.Separator();
        menuInventory = new javax.swing.JMenu();
        mniCatalog = new javax.swing.JMenuItem();
        menuStaff = new javax.swing.JMenu();
        mniStaffList = new javax.swing.JMenuItem();
        menuCustomers = new javax.swing.JMenu();
        mniCustList = new javax.swing.JMenuItem();
        menuOperations = new javax.swing.JMenu();
        subSales = new javax.swing.JMenu();
        mniSalesBox = new javax.swing.JMenuItem();
        mniPromos = new javax.swing.JMenuItem();
        menuSession = new javax.swing.JMenu();
        mniProfile = new javax.swing.JMenuItem();
        sepSession = new javax.swing.JPopupMenu.Separator();
        mniExitSession = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Panel de Administracion - Jorge Enriquez");

        pnlTop.setBackground(new java.awt.Color(109, 25, 36));

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblWelcome.setForeground(new java.awt.Color(255, 255, 255));
        lblWelcome.setText("Panel Administrador");

        javax.swing.GroupLayout pnlTopLayout = new javax.swing.GroupLayout(pnlTop);
        pnlTop.setLayout(pnlTopLayout);
        pnlTopLayout.setHorizontalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(16, 16, 16)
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

        pnlInventory.setBackground(new java.awt.Color(255, 255, 255));

        tblProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo", "Modelo", "Seccion", "Descuento", "Talla", "Color", "Precio ($)", "Stock", "Vendidos"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblProducts);

        btnAddProduct.setBackground(new java.awt.Color(109, 25, 36));
        btnAddProduct.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddProduct.setForeground(new java.awt.Color(255, 255, 255));
        btnAddProduct.setText("+ Nuevo Producto");
        btnAddProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddProductActionPerformed(evt);
            }
        });

        btnEditProduct.setBackground(new java.awt.Color(248, 245, 242));
        btnEditProduct.setText("Editar Seleccionado");
        btnEditProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditProductActionPerformed(evt);
            }
        });

        btnDeleteProduct.setBackground(new java.awt.Color(248, 245, 242));
        btnDeleteProduct.setText("Eliminar Producto");
        btnDeleteProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteProductActionPerformed(evt);
            }
        });

        btnAuditStock.setBackground(new java.awt.Color(196, 152, 59));
        btnAuditStock.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAuditStock.setForeground(new java.awt.Color(58, 42, 40));
        btnAuditStock.setText("Auditoria Fisica de Stock");
        btnAuditStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAuditStockActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlInventoryLayout = new javax.swing.GroupLayout(pnlInventory);
        pnlInventory.setLayout(pnlInventoryLayout);
        pnlInventoryLayout.setHorizontalGroup(
            pnlInventoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInventoryLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInventoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 948, Short.MAX_VALUE)
                    .addGroup(pnlInventoryLayout.createSequentialGroup()
                        .addComponent(btnAddProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEditProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnDeleteProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAuditStock, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        pnlInventoryLayout.setVerticalGroup(
            pnlInventoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInventoryLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlInventoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAddProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAuditStock, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        tabMain.addTab("Inventario y Catalogo", pnlInventory);

        menuFile.setText("Archivo");

        menuReports.setText("Reportes CSV");

        mniExportAllCsv.setText("Exportar Todos los Reportes");
        mniExportAllCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportAllCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportAllCsv);
        menuReports.add(sepReports);

        mniExportProductsCsv.setText("1. Reporte de Inventario y Productos");
        mniExportProductsCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportProductsCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportProductsCsv);

        mniExportStaffCsv.setText("2. Reporte de Empleados y Rol de Pagos");
        mniExportStaffCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportStaffCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportStaffCsv);

        mniExportCustomersCsv.setText("3. Reporte de Clientes Registrados");
        mniExportCustomersCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportCustomersCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportCustomersCsv);

        mniExportSalesCsv.setText("4. Reporte de Ventas y Facturas");
        mniExportSalesCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportSalesCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportSalesCsv);

        mniExportFinanceCsv.setText("5. Reporte de Resumen Financiero");
        mniExportFinanceCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportFinanceCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportFinanceCsv);

        mniExportPromosCsv.setText("6. Reporte de Promociones");
        mniExportPromosCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportPromosCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportPromosCsv);

        mniExportCatCsv.setText("7. Reporte de Categorias (CSV)");
        mniExportCatCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportCatCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportCatCsv);

        mniExportKardexCsv.setText("8. Reporte de Movimientos de Stock  (CSV)");
        mniExportKardexCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportKardexCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportKardexCsv);

        mniExportPayrollCsv.setText("9. Reporte de Historial de Rol de Pagos (CSV)");
        mniExportPayrollCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportPayrollCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportPayrollCsv);

        mniExportCashCsv.setText("10. Reporte de Movimientos de Caja (CSV)");
        mniExportCashCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportCashCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportCashCsv);

        mniExportAuditCsv.setText("11. Reporte de Auditoria del Sistema (CSV)");
        mniExportAuditCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportAuditCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportAuditCsv);

        mniExportReviewsCsv.setText("12. Reporte de Resenas de Clientes (CSV)");
        mniExportReviewsCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportReviewsCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportReviewsCsv);
        menuReports.add(sepReportsExt);

        menuFile.add(menuReports);

        menuReportsPdf.setText("Reportes PDF");

        mniPdfAll.setText("Exportar Todos los Reportes");
        mniPdfAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfAllActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfAll);
        menuReportsPdf.add(sepPdf);

        mniPdfInv.setText("1. PDF de Inventario");
        mniPdfInv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfInvActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfInv);

        mniPdfAdm.setText("2. PDF de Administradores");
        mniPdfAdm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfAdmActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfAdm);

        mniPdfSel.setText("3. PDF de Vendedores");
        mniPdfSel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfSelActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfSel);

        mniPdfCus.setText("4. PDF de Clientes");
        mniPdfCus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfCusActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfCus);

        mniPdfFac.setText("5. PDF de Facturas y Caja");
        mniPdfFac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfFacActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfFac);

        mniPdfPro.setText("6. PDF de Promociones");
        mniPdfPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfProActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfPro);

        mniPdfCat.setText("7. PDF de Categorias");
        mniPdfCat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfCatActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfCat);

        mniPdfKardex.setText("8. PDF de Movimientos de Stock");
        mniPdfKardex.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfKardexActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfKardex);

        mniPdfPayroll.setText("9. PDF de Historial de Rol de Pagos");
        mniPdfPayroll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfPayrollActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfPayroll);

        mniPdfCash.setText("10. PDF de Movimientos de Caja");
        mniPdfCash.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfCashActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfCash);

        mniPdfAudit.setText("11. PDF de Auditoria del Sistema");
        mniPdfAudit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfAuditActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfAudit);

        mniPdfReviews.setText("12. PDF de Resenas de Clientes");
        mniPdfReviews.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPdfReviewsActionPerformed(evt);
            }
        });
        menuReportsPdf.add(mniPdfReviews);
        menuReportsPdf.add(sepPdfExt);

        menuFile.add(menuReportsPdf);

        menuBar.add(menuFile);

        menuInventory.setText("Inventario");

        mniCatalog.setText("Catalogo y Stock de Productos");
        mniCatalog.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniCatalogActionPerformed(evt);
            }
        });
        menuInventory.add(mniCatalog);

        menuBar.add(menuInventory);

        menuStaff.setText("Personal");

        mniStaffList.setText("Empleados y Rol de Pagos");
        mniStaffList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniStaffListActionPerformed(evt);
            }
        });
        menuStaff.add(mniStaffList);

        menuBar.add(menuStaff);

        menuCustomers.setText("Clientes");

        mniCustList.setText("Directorio de Clientes Registrados");
        mniCustList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniCustListActionPerformed(evt);
            }
        });
        menuCustomers.add(mniCustList);

        menuBar.add(menuCustomers);

        menuOperations.setText("Ventas y Promociones");

        subSales.setText("Gestion Comercial");

        mniSalesBox.setText("Historial de Ventas y Caja");
        mniSalesBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniSalesBoxActionPerformed(evt);
            }
        });
        subSales.add(mniSalesBox);

        mniPromos.setText("Calendario de Promociones");
        mniPromos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPromosActionPerformed(evt);
            }
        });
        subSales.add(mniPromos);

        menuOperations.add(subSales);

        menuBar.add(menuOperations);

        menuSession.setText("Mi Cuenta y Sesion");

        mniProfile.setText("Ver Perfil / Cambiar Usuario y Contrasena");
        mniProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniProfileActionPerformed(evt);
            }
        });
        menuSession.add(mniProfile);
        menuSession.add(sepSession);

        mniExitSession.setText("Cerrar Sesion");
        mniExitSession.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExitSessionActionPerformed(evt);
            }
        });
        menuSession.add(mniExitSession);

        menuBar.add(menuSession);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlTop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabMain)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlTop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tabMain))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void btnAddProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddProductActionPerformed
        try {
            String prodId = JOptionPane.showInputDialog(this, "Codigo del producto (ej. P-101):");
            if (prodId == null || prodId.isBlank()) return;
            prodId = prodId.trim();
            if (controller.getInventory().findProduct(prodId) != null) {
                JOptionPane.showMessageDialog(this, "Ya existe un producto con ese codigo.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String name = JOptionPane.showInputDialog(this, "Nombre o modelo:");
            if (name == null || name.isBlank()) return;

            String[] sections = {"Hombres", "Mujeres", "Ninos", "Accesorios"};
            String section = (String) JOptionPane.showInputDialog(this, "Seleccione la seccion:", "Seccion", JOptionPane.QUESTION_MESSAGE, null, sections, sections[0]);
            if (section == null) return;

            String subCat = JOptionPane.showInputDialog(this, "Subcategoria (Formal / Deportivo / Botas / Casual):");
            if (subCat == null || subCat.isBlank()) subCat = "General";
            String color = JOptionPane.showInputDialog(this, "Color:");
            if (color == null || color.isBlank()) color = "Unico";
            int size = Integer.parseInt(JOptionPane.showInputDialog(this, "Talla (0 si es accesorio):").trim());
            float price = Float.parseFloat(JOptionPane.showInputDialog(this, "Precio unitario ($ USD):").trim().replace(",", "."));
            int stock = Integer.parseInt(JOptionPane.showInputDialog(this, "Stock inicial:").trim());

            Category cat = new Category(subCat.trim(), section);
            Product newProd = new Product(prodId, name.trim(), price, stock, cat, color.trim(), size);
            controller.getInventory().addProduct(newProd);
            controller.saveAll();
            loadProductsTable();
            JOptionPane.showMessageDialog(this, "Producto agregado correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar producto: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddProductActionPerformed

    private void btnEditProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditProductActionPerformed
        int row = tblProducts.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla.");
            return;
        }
        String prodId = String.valueOf(tblProducts.getValueAt(row, 0));
        Product p = controller.getInventory().findProduct(prodId);
        if (p == null) return;

        java.awt.Color wine = new java.awt.Color(109, 25, 36);
        java.awt.Color cream = new java.awt.Color(248, 245, 242);
        java.awt.Color dark = new java.awt.Color(58, 42, 40);

        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridLayout(3, 2, 10, 10));
        panel.setBackground(cream);
        panel.setBorder(new javax.swing.border.EmptyBorder(12, 12, 12, 12));

        java.awt.Font lblFont = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12);
        javax.swing.JLabel lName = new javax.swing.JLabel("Modelo / Nombre:"); lName.setFont(lblFont); lName.setForeground(dark);
        javax.swing.JLabel lSize = new javax.swing.JLabel("Talla:"); lSize.setFont(lblFont); lSize.setForeground(dark);
        javax.swing.JLabel lPrice = new javax.swing.JLabel("Precio Base ($):"); lPrice.setFont(lblFont); lPrice.setForeground(dark);

        javax.swing.JTextField txtName = new javax.swing.JTextField(p.getName(), 20);
        javax.swing.JTextField txtSize = new javax.swing.JTextField(String.valueOf(p.getSize()), 20);
        javax.swing.JTextField txtPrice = new javax.swing.JTextField(String.valueOf(p.getPrice()), 20);

        for (javax.swing.JTextField tf : new javax.swing.JTextField[]{txtName, txtSize, txtPrice}) {
            tf.setBorder(new javax.swing.border.LineBorder(wine, 1));
        }

        panel.add(lName); panel.add(txtName);
        panel.add(lSize); panel.add(txtSize);
        panel.add(lPrice); panel.add(txtPrice);

        int res = JOptionPane.showConfirmDialog(this, panel, "Editar Producto #" + p.getProductId(), JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res != JOptionPane.OK_OPTION) return;

        try {
            String newName = txtName.getText().trim();
            if (!newName.isBlank()) p.setName(newName);
            p.setSize(Integer.parseInt(txtSize.getText().trim()));
            p.setPrice(Float.parseFloat(txtPrice.getText().trim().replace(",", ".")));

            controller.saveAll();
            loadProductsTable();
            JOptionPane.showMessageDialog(this, "Producto actualizado correctamente.", "Inventario", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error editando producto: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEditProductActionPerformed

    private void btnDeleteProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteProductActionPerformed
        int row = tblProducts.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla.");
            return;
        }
        String prodId = String.valueOf(tblProducts.getValueAt(row, 0));
        int confirm = JOptionPane.showConfirmDialog(this, "Eliminar el producto " + prodId + " del inventario?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            controller.getInventory().removeProduct(prodId);
            controller.saveAll();
            loadProductsTable();
        }
    }//GEN-LAST:event_btnDeleteProductActionPerformed

    private void btnAuditStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAuditStockActionPerformed
        int row = tblProducts.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione el producto contado fisicamente en la tabla.");
            return;
        }
        String prodId = String.valueOf(tblProducts.getValueAt(row, 0));
        Product p = controller.getInventory().findProduct(prodId);
        if (p == null) return;
        try {
            String countStr = JOptionPane.showInputDialog(this, "Stock actual en sistema: " + p.getCurrentStock() + "\nIngrese cantidad real fisica:");
            if (countStr == null) return;
            int realCount = Integer.parseInt(countStr.trim());
            boolean adjusted = controller.getInventory().performAudit(prodId, realCount);
            if (adjusted) {
                controller.saveAll();
                loadProductsTable();
            }
            JOptionPane.showMessageDialog(this, "Auditoria registrada correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Cantidad invalida.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAuditStockActionPerformed


    private void mniCatalogActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniCatalogActionPerformed
        tabMain.setSelectedIndex(0);
    }//GEN-LAST:event_mniCatalogActionPerformed

    private void mniStaffListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniStaffListActionPerformed
        this.setVisible(false);
        new FrmAdminStaff(this, admin).setVisible(true);
    }//GEN-LAST:event_mniStaffListActionPerformed

    private void mniCustListActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniCustListActionPerformed
        this.setVisible(false);
        new FrmAdminCustomers(this).setVisible(true);
    }//GEN-LAST:event_mniCustListActionPerformed

    private void mniSalesBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniSalesBoxActionPerformed
        this.setVisible(false);
        new FrmAdminSales(this).setVisible(true);
    }//GEN-LAST:event_mniSalesBoxActionPerformed

    private void mniPromosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPromosActionPerformed
        this.setVisible(false);
        new FrmAdminPromotions(this).setVisible(true);
    }//GEN-LAST:event_mniPromosActionPerformed

    private void mniProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniProfileActionPerformed
        if (this.admin != null) {
            new FrmUserProfile(this, this.admin, this::updateWelcomeLabel).setVisible(true);
        }
    }//GEN-LAST:event_mniProfileActionPerformed

    private void mniExitSessionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExitSessionActionPerformed
        this.dispose();
        new FrmLogin().setVisible(true);
    }//GEN-LAST:event_mniExitSessionActionPerformed

    private void mniPdfAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfAllActionPerformed
        controller.exportAllPdf();
        JOptionPane.showMessageDialog(this, "Se generaron todos los reportes PDF en la carpeta del proyecto.", "Exportacion PDF", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_mniPdfAllActionPerformed

    private void mniPdfInvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfInvActionPerformed
        notifySinglePdfExported(controller.exportInventoryPdf());
    }//GEN-LAST:event_mniPdfInvActionPerformed

    private void mniPdfAdmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfAdmActionPerformed
        notifySinglePdfExported(controller.exportAdminsPdf());
    }//GEN-LAST:event_mniPdfAdmActionPerformed

    private void mniPdfSelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfSelActionPerformed
        notifySinglePdfExported(controller.exportSellersPdf());
    }//GEN-LAST:event_mniPdfSelActionPerformed

    private void mniPdfCusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfCusActionPerformed
        notifySinglePdfExported(controller.exportCustomersPdf());
    }//GEN-LAST:event_mniPdfCusActionPerformed

    private void mniPdfFacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfFacActionPerformed
        notifySinglePdfExported(controller.exportInvoicesPdf());
    }//GEN-LAST:event_mniPdfFacActionPerformed

    private void mniPdfProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfProActionPerformed
        notifySinglePdfExported(controller.exportPromotionsPdf());
    }//GEN-LAST:event_mniPdfProActionPerformed

    private void mniExportAllCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportAllCsvActionPerformed
        controller.exportAllCsv();
        JOptionPane.showMessageDialog(this, "Se generaron todos los reportes CSV en la carpeta del proyecto.", "Exportacion CSV", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_mniExportAllCsvActionPerformed

    private void mniExportProductsCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportProductsCsvActionPerformed
        notifySingleReportExported(controller.exportInventoryCsv());
    }//GEN-LAST:event_mniExportProductsCsvActionPerformed

    private void mniExportStaffCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportStaffCsvActionPerformed
        controller.exportAdminsCsv();
        notifySingleReportExported(controller.exportSellersCsv());
    }//GEN-LAST:event_mniExportStaffCsvActionPerformed

    private void mniExportCustomersCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportCustomersCsvActionPerformed
        notifySingleReportExported(controller.exportCustomersCsv());
    }//GEN-LAST:event_mniExportCustomersCsvActionPerformed

    private void mniExportSalesCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportSalesCsvActionPerformed
        notifySingleReportExported(controller.exportInvoicesCsv());
    }//GEN-LAST:event_mniExportSalesCsvActionPerformed

    private void mniExportFinanceCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportFinanceCsvActionPerformed
        notifySingleReportExported(controller.exportPayrollCsv());
    }//GEN-LAST:event_mniExportFinanceCsvActionPerformed

    private void mniExportPromosCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportPromosCsvActionPerformed
        notifySingleReportExported(controller.exportPromotionsCsv());
    }//GEN-LAST:event_mniExportPromosCsvActionPerformed

    private void mniExportCatCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportCatCsvActionPerformed
        notifySingleReportExported(controller.exportCategoriesCsv());
    }//GEN-LAST:event_mniExportCatCsvActionPerformed

    private void mniExportKardexCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportKardexCsvActionPerformed
        notifySingleReportExported(controller.exportStockMovementsCsv());
    }//GEN-LAST:event_mniExportKardexCsvActionPerformed

    private void mniExportPayrollCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportPayrollCsvActionPerformed
        notifySingleReportExported(controller.exportPayrollCsv());
    }//GEN-LAST:event_mniExportPayrollCsvActionPerformed

    private void mniExportCashCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportCashCsvActionPerformed
        notifySingleReportExported(controller.exportCashMovementsCsv());
    }//GEN-LAST:event_mniExportCashCsvActionPerformed

    private void mniPdfCatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfCatActionPerformed
        notifySinglePdfExported(controller.exportCategoriesPdf());
    }//GEN-LAST:event_mniPdfCatActionPerformed

    private void mniPdfKardexActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfKardexActionPerformed
        notifySinglePdfExported(controller.exportStockMovementsPdf());
    }//GEN-LAST:event_mniPdfKardexActionPerformed

    private void mniPdfPayrollActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfPayrollActionPerformed
        notifySinglePdfExported(controller.exportPayrollPdf());
    }//GEN-LAST:event_mniPdfPayrollActionPerformed

    private void mniPdfCashActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfCashActionPerformed
        notifySinglePdfExported(controller.exportCashMovementsPdf());
    }//GEN-LAST:event_mniPdfCashActionPerformed

    private void mniExportAuditCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportAuditCsvActionPerformed
        notifySingleReportExported(controller.exportAuditLogsCsv());
    }//GEN-LAST:event_mniExportAuditCsvActionPerformed

    private void mniExportReviewsCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportReviewsCsvActionPerformed
        notifySingleReportExported(controller.exportCustomerReviewsCsv());
    }//GEN-LAST:event_mniExportReviewsCsvActionPerformed

    private void mniPdfAuditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfAuditActionPerformed
        notifySinglePdfExported(controller.exportAuditLogsPdf());
    }//GEN-LAST:event_mniPdfAuditActionPerformed

    private void mniPdfReviewsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPdfReviewsActionPerformed
        notifySinglePdfExported(controller.exportCustomerReviewsPdf());
    }//GEN-LAST:event_mniPdfReviewsActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddProduct;
    private javax.swing.JButton btnAuditStock;
    private javax.swing.JButton btnDeleteProduct;
    private javax.swing.JButton btnEditProduct;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuCustomers;
    private javax.swing.JMenu menuFile;
    private javax.swing.JMenu menuInventory;
    private javax.swing.JMenu menuOperations;
    private javax.swing.JMenu menuReports;
    private javax.swing.JMenu menuReportsPdf;
    private javax.swing.JMenu menuSession;
    private javax.swing.JMenu menuStaff;
    private javax.swing.JMenuItem mniCatalog;
    private javax.swing.JMenuItem mniCustList;
    private javax.swing.JMenuItem mniExitSession;
    private javax.swing.JMenuItem mniExportAllCsv;
    private javax.swing.JMenuItem mniExportAuditCsv;
    private javax.swing.JMenuItem mniExportCashCsv;
    private javax.swing.JMenuItem mniExportCatCsv;
    private javax.swing.JMenuItem mniExportCustomersCsv;
    private javax.swing.JMenuItem mniExportFinanceCsv;
    private javax.swing.JMenuItem mniExportKardexCsv;
    private javax.swing.JMenuItem mniExportPayrollCsv;
    private javax.swing.JMenuItem mniExportProductsCsv;
    private javax.swing.JMenuItem mniExportPromosCsv;
    private javax.swing.JMenuItem mniExportReviewsCsv;
    private javax.swing.JMenuItem mniExportSalesCsv;
    private javax.swing.JMenuItem mniExportStaffCsv;
    private javax.swing.JMenuItem mniPdfAdm;
    private javax.swing.JMenuItem mniPdfAll;
    private javax.swing.JMenuItem mniPdfAudit;
    private javax.swing.JMenuItem mniPdfCash;
    private javax.swing.JMenuItem mniPdfCat;
    private javax.swing.JMenuItem mniPdfCus;
    private javax.swing.JMenuItem mniPdfFac;
    private javax.swing.JMenuItem mniPdfInv;
    private javax.swing.JMenuItem mniPdfKardex;
    private javax.swing.JMenuItem mniPdfPayroll;
    private javax.swing.JMenuItem mniPdfPro;
    private javax.swing.JMenuItem mniPdfReviews;
    private javax.swing.JMenuItem mniPdfSel;
    private javax.swing.JMenuItem mniProfile;
    private javax.swing.JMenuItem mniPromos;
    private javax.swing.JMenuItem mniSalesBox;
    private javax.swing.JMenuItem mniStaffList;
    private javax.swing.JPanel pnlInventory;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JPopupMenu.Separator sepPdf;
    private javax.swing.JPopupMenu.Separator sepPdfExt;
    private javax.swing.JPopupMenu.Separator sepReports;
    private javax.swing.JPopupMenu.Separator sepReportsExt;
    private javax.swing.JPopupMenu.Separator sepSession;
    private javax.swing.JMenu subSales;
    private javax.swing.JTabbedPane tabMain;
    private javax.swing.JTable tblProducts;
    // End of variables declaration//GEN-END:variables
}
