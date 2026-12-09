package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.*;
import java.awt.Color;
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
        styleTables();
        hideTabbedPaneHeaders(tabMain);
        lblWelcome.setText("JORGE ENRIQUEZ  |  Administrador: " + admin.getName() + " (Cod #" + admin.getEmployeeCode() + ")");
        loadAllTables();
    
    // === SINCRONIZACION DE MENUS SUPERIORES ===
    if (menuInventory == null) menuInventory = new javax.swing.JMenu();
    if (mniCatalog == null) mniCatalog = new javax.swing.JMenuItem();
    if (menuStaff == null) menuStaff = new javax.swing.JMenu();
    if (mniStaffList == null) mniStaffList = new javax.swing.JMenuItem();
    if (menuCustomers == null) menuCustomers = new javax.swing.JMenu();
    if (mniCustList == null) mniCustList = new javax.swing.JMenuItem();
    if (menuOperations == null) menuOperations = new javax.swing.JMenu();
    if (subSales == null) subSales = new javax.swing.JMenu();
    if (mniSalesBox == null) mniSalesBox = new javax.swing.JMenuItem();
    if (mniPromos == null) mniPromos = new javax.swing.JMenuItem();
    if (menuSession == null) menuSession = new javax.swing.JMenu();
    if (mniProfile == null) mniProfile = new javax.swing.JMenuItem();
        if (mniExitSession == null) mniExitSession = new javax.swing.JMenuItem();

    javax.swing.JMenuBar activeBar = getJMenuBar() != null ? getJMenuBar() : menuBar;
    if (activeBar != null && activeBar.getMenuCount() <= 1) {
        menuInventory.setText("Inventario");
        mniCatalog.setText("Catalogo y Stock de Productos");
        for (java.awt.event.ActionListener al : mniCatalog.getActionListeners()) mniCatalog.removeActionListener(al);
        mniCatalog.addActionListener(evt -> mniCatalogActionPerformed(evt));
        menuInventory.removeAll();
        menuInventory.add(mniCatalog);
        activeBar.add(menuInventory);

        menuStaff.setText("Personal");
        mniStaffList.setText("Empleados y Rol de Pagos");
        for (java.awt.event.ActionListener al : mniStaffList.getActionListeners()) mniStaffList.removeActionListener(al);
        mniStaffList.addActionListener(evt -> mniStaffListActionPerformed(evt));
        menuStaff.removeAll();
        menuStaff.add(mniStaffList);
        activeBar.add(menuStaff);

        menuCustomers.setText("Clientes");
        mniCustList.setText("Directorio de Clientes Registrados");
        for (java.awt.event.ActionListener al : mniCustList.getActionListeners()) mniCustList.removeActionListener(al);
        mniCustList.addActionListener(evt -> mniCustListActionPerformed(evt));
        menuCustomers.removeAll();
        menuCustomers.add(mniCustList);
        activeBar.add(menuCustomers);

        menuOperations.setText("Ventas y Promociones");
        subSales.setText("Gestion Comercial");
        mniSalesBox.setText("Historial de Ventas y Caja");
        for (java.awt.event.ActionListener al : mniSalesBox.getActionListeners()) mniSalesBox.removeActionListener(al);
        mniSalesBox.addActionListener(evt -> mniSalesBoxActionPerformed(evt));
        mniPromos.setText("Calendario de Promociones");
        for (java.awt.event.ActionListener al : mniPromos.getActionListeners()) mniPromos.removeActionListener(al);
        mniPromos.addActionListener(evt -> mniPromosActionPerformed(evt));
        subSales.removeAll();
        subSales.add(mniSalesBox);
        subSales.add(mniPromos);
        menuOperations.removeAll();
        menuOperations.add(subSales);
        activeBar.add(menuOperations);

        menuSession.setText("Mi Cuenta y Sesion");
        mniProfile.setText("Ver Perfil / Cambiar Usuario y Contrasena");
        for (java.awt.event.ActionListener al : mniProfile.getActionListeners()) mniProfile.removeActionListener(al);
        mniProfile.addActionListener(evt -> mniProfileActionPerformed(evt));
        mniExitSession.setText("Cerrar Sesion");
        for (java.awt.event.ActionListener al : mniExitSession.getActionListeners()) mniExitSession.removeActionListener(al);
        mniExitSession.addActionListener(evt -> mniExitSessionActionPerformed(evt));
        menuSession.removeAll();
        menuSession.add(mniProfile);
        menuSession.addSeparator();
        menuSession.add(mniExitSession);
        activeBar.add(menuSession);

        activeBar.revalidate();
        activeBar.repaint();
    }
    }

    private void styleTables() {
        Color wine = new Color(109, 25, 36);
        Color white = Color.WHITE;
        tblProducts.getTableHeader().setBackground(wine);
        tblProducts.getTableHeader().setForeground(white);
        tblStaff.getTableHeader().setBackground(wine);
        tblStaff.getTableHeader().setForeground(white);
        tblCustomers.getTableHeader().setBackground(wine);
        tblCustomers.getTableHeader().setForeground(white);
        tblInvoices.getTableHeader().setBackground(wine);
        tblInvoices.getTableHeader().setForeground(white);
        tblPromotions.getTableHeader().setBackground(wine);
        tblPromotions.getTableHeader().setForeground(white);
    }

    private void loadAllTables() {
        loadProductsTable();
        loadStaffTable();
        loadCustomersTable();
        loadSalesAndPromotions();
    }

    private void loadProductsTable() {
        DefaultTableModel model = (DefaultTableModel) tblProducts.getModel();
        model.setRowCount(0);
        for (Product p : controller.getInventory().getProducts()) {
            String sec = p.getCategory() != null ? p.getCategory().getGender() : "";
            String sub = p.getCategory() != null ? p.getCategory().getCategoryName() : "";
            model.addRow(new Object[]{p.getProductId(), p.getName(), sec, sub, p.getSize(), p.getColor(), p.getPrice(), p.getCurrentStock(), p.getUnitsSold()});
        }
    }

    private void loadStaffTable() {
        DefaultTableModel model = (DefaultTableModel) tblStaff.getModel();
        model.setRowCount(0);
        for (StaffMember s : controller.getSalesManagement().getStaffList()) {
            String role = (s instanceof Admin) ? "Administrador" : "Vendedor";
            float comm = (s instanceof Seller sel) ? sel.getAccumulatedCommission() : 0.0f;
            int sales = (s instanceof Seller sel) ? sel.getCompletedSalesCount() : 0;
            model.addRow(new Object[]{s.getEmployeeCode(), role, s.getId(), s.getName(), s.getPhoneNumber(), s.getUsername(), s.getSalary(), comm, s.calculateSalary(), sales});
        }
    }

    private void loadCustomersTable() {
        DefaultTableModel model = (DefaultTableModel) tblCustomers.getModel();
        model.setRowCount(0);
        for (Customer c : controller.getSalesManagement().getCustomerDirectory()) {
            int purchases = c.getPurchaseHistory() != null ? c.getPurchaseHistory().size() : 0;
            model.addRow(new Object[]{c.getCustomerCode(), c.getId(), c.getName(), c.getPhoneNumber(), c.getEmail(), c.getUsername(), purchases});
        }
    }

    private void loadSalesAndPromotions() {
        lblCashRegister.setText(String.format("Saldo en Caja Registradora: $%.2f USD", controller.getSalesManagement().getCashRegisterBalance()));
        DefaultTableModel invModel = (DefaultTableModel) tblInvoices.getModel();
        invModel.setRowCount(0);
        for (Invoice inv : controller.getSalesManagement().getSalesRegistry()) {
            invModel.addRow(new Object[]{
                inv.getInvoiceNumber(),
                inv.getCustomer() != null ? inv.getCustomer().getName() : "N/A",
                inv.getSeller() != null ? inv.getSeller().getName() : "N/A",
                String.format("%.2f", inv.getSubtotal()),
                String.format("%.2f", inv.getVatAmount()),
                String.format("%.2f", inv.getTotalAmount()),
                inv.getIssuanceChannel()
            });
        }

        DefaultTableModel promoModel = (DefaultTableModel) tblPromotions.getModel();
        promoModel.setRowCount(0);
        for (String entry : controller.getPromotionCalendar().getScheduledPromotions()) {
            String[] parsed = PromotionCalendar.parsePromotionEntry(entry);
            promoModel.addRow(new Object[]{parsed[0], parsed[1], parsed[2], parsed[3]});
        }
    }

        private void notifySinglePdfExported(String fileName) {
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Archivo PDF generado exitosamente en la carpeta del proyecto:\n- " + fileName,
            "Exportacion Individual PDF",
            javax.swing.JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void exportAllPdfAction() {
        controller.exportAllPdf();
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Se generaron los 6 reportes PDF en la carpeta del proyecto:\n"
            + "- reporte_inventario.pdf\n"
            + "- reporte_administradores.pdf\n"
            + "- reporte_vendedores.pdf\n"
            + "- reporte_clientes.pdf\n"
            + "- reporte_facturas.pdf\n"
            + "- reporte_promociones.pdf",
            "Exportacion Completa PDF",
            javax.swing.JOptionPane.INFORMATION_MESSAGE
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

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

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
        mniExitSession = new javax.swing.JMenuItem();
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
        pnlStaff = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblStaff = new javax.swing.JTable();
        btnAddStaff = new javax.swing.JButton();
        btnEditStaff = new javax.swing.JButton();
        btnDeleteStaff = new javax.swing.JButton();
        btnResetStaffPass = new javax.swing.JButton();
        btnEditStaffData = new javax.swing.JButton();
        pnlCustomers = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblCustomers = new javax.swing.JTable();
        btnResetPass = new javax.swing.JButton();
        btnDeleteCustomer = new javax.swing.JButton();
        btnEditCustomerData = new javax.swing.JButton();
        pnlSales = new javax.swing.JPanel();
        lblCashRegister = new javax.swing.JLabel();
        btnExportPdf = new javax.swing.JButton();
        btnExportCsv = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblInvoices = new javax.swing.JTable();
        pnlPromotions = new javax.swing.JPanel();
        lblPromoHeader = new javax.swing.JLabel();
        btnAddPromo = new javax.swing.JButton();
        btnEditPromo = new javax.swing.JButton();
        btnDeletePromo = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblPromotions = new javax.swing.JTable();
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
        menuReportsPdf = new javax.swing.JMenu();
        mniPdfAll = new javax.swing.JMenuItem();
        sepPdf = new javax.swing.JPopupMenu.Separator();
        mniPdfInv = new javax.swing.JMenuItem();
        mniPdfAdm = new javax.swing.JMenuItem();
        mniPdfSel = new javax.swing.JMenuItem();
        mniPdfCus = new javax.swing.JMenuItem();
        mniPdfFac = new javax.swing.JMenuItem();
        mniPdfPro = new javax.swing.JMenuItem();
        menuInventory1 = new javax.swing.JMenu();
        mniCatalog1 = new javax.swing.JMenuItem();
        menuStaff1 = new javax.swing.JMenu();
        mniStaffList1 = new javax.swing.JMenuItem();
        menuCustomers1 = new javax.swing.JMenu();
        mniCustList1 = new javax.swing.JMenuItem();
        menuOperations1 = new javax.swing.JMenu();
        subSales1 = new javax.swing.JMenu();
        mniSalesBox1 = new javax.swing.JMenuItem();
        mniPromos1 = new javax.swing.JMenuItem();
        menuSession1 = new javax.swing.JMenu();
        mniProfile1 = new javax.swing.JMenuItem();
        sepSession = new javax.swing.JPopupMenu.Separator();
        mniExitSession1 = new javax.swing.JMenuItem();

        menuInventory.setText("Inventario");

        mniCatalog.setText("Catalogo y Stock de Productos");
        mniCatalog.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniCatalogActionPerformed(evt);
            }
        });
        menuInventory.add(mniCatalog);

        menuStaff.setText("Personal");

        mniStaffList.setText("Empleados y Rol de Pagos");
        mniStaffList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniStaffListActionPerformed(evt);
            }
        });
        menuStaff.add(mniStaffList);

        menuCustomers.setText("Clientes");

        mniCustList.setText("Directorio de Clientes Registrados");
        mniCustList.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniCustListActionPerformed(evt);
            }
        });
        menuCustomers.add(mniCustList);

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

        menuSession.setText("Mi Cuenta y Sesion");

        mniProfile.setText("Ver Perfil / Cambiar Usuario y Contrasena");
        mniProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniProfileActionPerformed(evt);
            }
        });
        menuSession.add(mniProfile);

        mniExitSession.setText("Cerrar Sesion");
        mniExitSession.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExitSessionActionPerformed(evt);
            }
        });
        menuSession.add(mniExitSession);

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
                "Codigo", "Modelo", "Seccion", "Subcategoria", "Talla", "Color", "Precio ($)", "Stock", "Vendidos"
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

        pnlStaff.setBackground(new java.awt.Color(255, 255, 255));

        tblStaff.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cod.", "Rol", "Cedula/RUC", "Nombre", "Telefono", "Usuario", "Sueldo Base ($)", "Comisiones ($)", "Total Pagar ($)", "Ventas"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblStaff);

        btnAddStaff.setBackground(new java.awt.Color(109, 25, 36));
        btnAddStaff.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddStaff.setForeground(new java.awt.Color(255, 255, 255));
        btnAddStaff.setText("+ Agregar Empleado");
        btnAddStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddStaffActionPerformed(evt);
            }
        });

        btnEditStaff.setBackground(new java.awt.Color(248, 245, 242));
        btnEditStaff.setText("Editar Sueldo");
        btnEditStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditStaffActionPerformed(evt);
            }
        });

        btnDeleteStaff.setBackground(new java.awt.Color(248, 245, 242));
        btnDeleteStaff.setText("Dar de Baja Empleado");
        btnDeleteStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteStaffActionPerformed(evt);
            }
        });

        btnResetStaffPass.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnResetStaffPass.setForeground(new java.awt.Color(109, 25, 36));
        btnResetStaffPass.setText("Restablecer Clave");
        btnResetStaffPass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetStaffPassActionPerformed(evt);
            }
        });

        btnEditStaffData.setBackground(new java.awt.Color(109, 25, 36));
        btnEditStaffData.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEditStaffData.setForeground(new java.awt.Color(255, 255, 255));
        btnEditStaffData.setText("Editar Datos y Usuario");
        btnEditStaffData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditStaffDataActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlStaffLayout = new javax.swing.GroupLayout(pnlStaff);
        pnlStaff.setLayout(pnlStaffLayout);
        pnlStaffLayout.setHorizontalGroup(
            pnlStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStaffLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 948, Short.MAX_VALUE)
                    .addGroup(pnlStaffLayout.createSequentialGroup()
                        .addComponent(btnAddStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEditStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnDeleteStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnResetStaffPass, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEditStaffData, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlStaffLayout.setVerticalGroup(
            pnlStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlStaffLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAddStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnResetStaffPass, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditStaffData, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        tabMain.addTab("Empleados y Rol de Pagos", pnlStaff);

        pnlCustomers.setBackground(new java.awt.Color(255, 255, 255));

        tblCustomers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cod. Cliente", "Cedula/RUC", "Nombre Completo", "Telefono", "Correo", "Usuario", "Facturas"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblCustomers);

        btnResetPass.setBackground(new java.awt.Color(196, 152, 59));
        btnResetPass.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnResetPass.setForeground(new java.awt.Color(58, 42, 40));
        btnResetPass.setText("Restablecer Contraseña");
        btnResetPass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetPassActionPerformed(evt);
            }
        });

        btnDeleteCustomer.setBackground(new java.awt.Color(248, 245, 242));
        btnDeleteCustomer.setText("Eliminar Cuenta Cliente");
        btnDeleteCustomer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteCustomerActionPerformed(evt);
            }
        });

        btnEditCustomerData.setBackground(new java.awt.Color(109, 25, 36));
        btnEditCustomerData.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEditCustomerData.setForeground(new java.awt.Color(255, 255, 255));
        btnEditCustomerData.setText("Editar Datos y Usuario");
        btnEditCustomerData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditCustomerDataActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlCustomersLayout = new javax.swing.GroupLayout(pnlCustomers);
        pnlCustomers.setLayout(pnlCustomersLayout);
        pnlCustomersLayout.setHorizontalGroup(
            pnlCustomersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCustomersLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlCustomersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 948, Short.MAX_VALUE)
                    .addGroup(pnlCustomersLayout.createSequentialGroup()
                        .addComponent(btnResetPass, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnDeleteCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEditCustomerData, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlCustomersLayout.setVerticalGroup(
            pnlCustomersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCustomersLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlCustomersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnResetPass, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditCustomerData, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        tabMain.addTab("Clientes Registrados", pnlCustomers);

        pnlSales.setBackground(new java.awt.Color(255, 255, 255));

        lblCashRegister.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblCashRegister.setForeground(new java.awt.Color(109, 25, 36));
        lblCashRegister.setText("Saldo en Caja Registradora: $200.00 USD");

        btnExportPdf.setBackground(new java.awt.Color(196, 152, 59));
        btnExportPdf.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnExportPdf.setForeground(new java.awt.Color(58, 42, 40));
        btnExportPdf.setText("Exportar 6 Reportes PDF");
        btnExportPdf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportPdfActionPerformed(evt);
            }
        });

        btnExportCsv.setBackground(new java.awt.Color(109, 25, 36));
        btnExportCsv.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnExportCsv.setForeground(new java.awt.Color(255, 255, 255));
        btnExportCsv.setText("Exportar 6 Reportes CSV");
        btnExportCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportCsvActionPerformed(evt);
            }
        });

        tblInvoices.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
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
        jScrollPane4.setViewportView(tblInvoices);

        javax.swing.GroupLayout pnlSalesLayout = new javax.swing.GroupLayout(pnlSales);
        pnlSales.setLayout(pnlSalesLayout);
        pnlSalesLayout.setHorizontalGroup(
            pnlSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSalesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSalesLayout.createSequentialGroup()
                        .addComponent(lblCashRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnExportPdf, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnExportCsv, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 980, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlSalesLayout.setVerticalGroup(
            pnlSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSalesLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(pnlSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCashRegister)
                    .addComponent(btnExportPdf, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExportCsv, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        tabMain.addTab("Historial de Ventas y Caja", pnlSales);

        pnlPromotions.setBackground(new java.awt.Color(255, 255, 255));

        lblPromoHeader.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblPromoHeader.setForeground(new java.awt.Color(109, 25, 36));
        lblPromoHeader.setText("Calendario de Promociones Vigentes");

        btnAddPromo.setBackground(new java.awt.Color(196, 152, 59));
        btnAddPromo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddPromo.setForeground(new java.awt.Color(58, 42, 40));
        btnAddPromo.setText("+ Agregar Promocion");
        btnAddPromo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddPromoActionPerformed(evt);
            }
        });

        btnEditPromo.setBackground(new java.awt.Color(248, 245, 242));
        btnEditPromo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEditPromo.setForeground(new java.awt.Color(109, 25, 36));
        btnEditPromo.setText("Editar Promocion");
        btnEditPromo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditPromoActionPerformed(evt);
            }
        });

        btnDeletePromo.setBackground(new java.awt.Color(248, 245, 242));
        btnDeletePromo.setText("Eliminar Promocion");
        btnDeletePromo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeletePromoActionPerformed(evt);
            }
        });

        tblPromotions.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Fecha Inicio", "Fecha Fin", "Promocion", "Modelos Aplicables"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane5.setViewportView(tblPromotions);

        javax.swing.GroupLayout pnlPromotionsLayout = new javax.swing.GroupLayout(pnlPromotions);
        pnlPromotions.setLayout(pnlPromotionsLayout);
        pnlPromotionsLayout.setHorizontalGroup(
            pnlPromotionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPromotionsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPromotionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlPromotionsLayout.createSequentialGroup()
                        .addComponent(lblPromoHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAddPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEditPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnDeletePromo, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 980, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlPromotionsLayout.setVerticalGroup(
            pnlPromotionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPromotionsLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(pnlPromotionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPromoHeader)
                    .addComponent(btnAddPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeletePromo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        tabMain.addTab("Calendario de Promociones", pnlPromotions);

        menuFile.setText("Archivo");

        menuReports.setText("Reportes CSV");

        mniExportAllCsv.setText("Exportar Todos (6 Reportes CSV)");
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

        menuFile.add(menuReports);

        menuReportsPdf.setText("Reportes PDF");

        mniPdfAll.setText("Exportar Todos (6 Reportes PDF)");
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

        menuFile.add(menuReportsPdf);

        menuBar.add(menuFile);

        menuInventory1.setText("Inventario");

        mniCatalog1.setText("Catalogo y Stock de Productos");
        mniCatalog1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniCatalogActionPerformed(evt);
            }
        });
        menuInventory1.add(mniCatalog1);

        menuBar.add(menuInventory1);

        menuStaff1.setText("Personal");

        mniStaffList1.setText("Empleados y Rol de Pagos");
        mniStaffList1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniStaffListActionPerformed(evt);
            }
        });
        menuStaff1.add(mniStaffList1);

        menuBar.add(menuStaff1);

        menuCustomers1.setText("Clientes");

        mniCustList1.setText("Directorio de Clientes Registrados");
        mniCustList1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniCustListActionPerformed(evt);
            }
        });
        menuCustomers1.add(mniCustList1);

        menuBar.add(menuCustomers1);

        menuOperations1.setText("Ventas y Promociones");

        subSales1.setText("Gestion Comercial");

        mniSalesBox1.setText("Historial de Ventas y Caja");
        mniSalesBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniSalesBoxActionPerformed(evt);
            }
        });
        subSales1.add(mniSalesBox1);

        mniPromos1.setText("Calendario de Promociones");
        mniPromos1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPromosActionPerformed(evt);
            }
        });
        subSales1.add(mniPromos1);

        menuOperations1.add(subSales1);

        menuBar.add(menuOperations1);

        menuSession1.setText("Mi Cuenta y Sesion");

        mniProfile1.setText("Ver Perfil / Cambiar Usuario y Contrasena");
        mniProfile1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniProfileActionPerformed(evt);
            }
        });
        menuSession1.add(mniProfile1);
        menuSession1.add(sepSession);

        mniExitSession1.setText("Cerrar Sesion");
        mniExitSession1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExitSessionActionPerformed(evt);
            }
        });
        menuSession1.add(mniExitSession1);

        menuBar.add(menuSession1);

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
            String code = JOptionPane.showInputDialog(this, "Codigo del producto (ej. ZAP-010):");
            if (code == null || code.isBlank()) return;
            code = code.trim().toUpperCase();
            if (controller.getInventory().findProduct(code) != null) {
                JOptionPane.showMessageDialog(this, "Ya existe un producto con ese codigo.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String name = JOptionPane.showInputDialog(this, "Nombre o modelo:");
            if (name == null || name.isBlank()) return;

            String[] sections = {"Hombres", "Mujeres", "Ninos", "Accesorios"};
            String section = (String) JOptionPane.showInputDialog(this, "Seleccione la seccion:", "Seccion", JOptionPane.QUESTION_MESSAGE, null, sections, sections[0]);
            if (section == null) return;

            String subCat = JOptionPane.showInputDialog(this, "Subcategoria (Formal / Deportivo / Botas / Casual):");
            String color = JOptionPane.showInputDialog(this, "Color:");
            int size = Integer.parseInt(JOptionPane.showInputDialog(this, "Talla (0 si es accesorio):"));
            float price = Float.parseFloat(JOptionPane.showInputDialog(this, "Precio unitario ($ USD):").replace(",", "."));
            int stock = Integer.parseInt(JOptionPane.showInputDialog(this, "Stock inicial:"));

            Product newProd = new Product(code, name, price, stock, new Category(subCat, section), color, size);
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
        String code = tblProducts.getValueAt(row, 0).toString();
        Product p = controller.getInventory().findProduct(code);
        if (p == null) return;

        try {
            String newName = JOptionPane.showInputDialog(this, "Nuevo nombre:", p.getName());
            if (newName != null && !newName.isBlank()) p.setName(newName);

            String priceStr = JOptionPane.showInputDialog(this, "Nuevo precio ($):", p.getPrice());
            if (priceStr != null && !priceStr.isBlank()) p.setPrice(Float.parseFloat(priceStr.replace(",", ".")));

            String stockStr = JOptionPane.showInputDialog(this, "Nuevo stock:", p.getCurrentStock());
            if (stockStr != null && !stockStr.isBlank()) p.setCurrentStock(Integer.parseInt(stockStr));

            controller.saveAll();
            loadProductsTable();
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
        String code = tblProducts.getValueAt(row, 0).toString();
        if (JOptionPane.showConfirmDialog(this, "Eliminar el producto " + code + "?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            controller.getInventory().removeProduct(code);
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
        String code = tblProducts.getValueAt(row, 0).toString();
        Product p = controller.getInventory().findProduct(code);
        try {
            String countStr = JOptionPane.showInputDialog(this, "Stock actual en sistema: " + p.getCurrentStock() + "\nIngrese cantidad real fisica:");
            if (countStr == null) return;
            int realCount = Integer.parseInt(countStr);
            if (controller.getInventory().performAudit(code, realCount)) {
                controller.saveAll();
                loadProductsTable();
                JOptionPane.showMessageDialog(this, "Auditoria registrada correctamente.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Cantidad invalida.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAuditStockActionPerformed

    private void btnAddStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddStaffActionPerformed
        try {
            String codeInput = showStyledInput("Codigo numerico de empleado (ej. 205):", "");
            if (codeInput == null || codeInput.isBlank()) return;
            int empCode = Integer.parseInt(codeInput.trim());
            if (controller.getSalesManagement().findStaffByCode(empCode) != null) {
                showStyledDialog("Ya existe un empleado con el codigo #" + empCode + ".", "Codigo Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String id = showStyledInput("Cedula de identidad (exactamente 10 digitos):", "");
            if (id == null) return;
            id = id.trim();
            if (!id.matches("\\d{10}")) {
                showStyledDialog("La cedula debe contener exactamente 10 digitos numericos.", "Validacion de Cedula", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (controller.getSalesManagement().isIdTaken(id, null)) {
                showStyledDialog("La cedula " + id + " ya pertenece a otro empleado o cliente.", "Cedula Duplicada", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String name = showStyledInput("Nombre completo:", "");
            if (name == null || name.isBlank()) return;

            String phone = showStyledInput("Telefono celular (exactamente 10 digitos):", "");
            if (phone == null) return;
            phone = phone.trim();
            if (!phone.matches("\\d{10}")) {
                showStyledDialog("El telefono debe contener exactamente 10 digitos numericos.", "Validacion de Telefono", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (controller.getSalesManagement().isPhoneTaken(phone, null)) {
                showStyledDialog("El telefono " + phone + " ya esta registrado en otro usuario.", "Telefono Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String email = showStyledInput("Correo electronico:", "");
            if (email == null || email.isBlank()) return;

            String salInput = showStyledInput("Sueldo base mensual ($):", "460.00");
            if (salInput == null || salInput.isBlank()) return;
            float salary = Float.parseFloat(salInput.trim().replace(",", "."));

            String user = showStyledInput("Usuario de acceso:", "");
            if (user == null || user.isBlank()) return;
            if (controller.getSalesManagement().findPersonByIdOrUsername(user.trim()) != null) {
                showStyledDialog("El nombre de usuario '" + user.trim() + "' ya esta en uso.", "Usuario Duplicado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String pass = showStyledInput("Contrasena:", "");
            if (pass == null || pass.isBlank()) return;

            String[] roles = {"Vendedor", "Administrador"};
            applyWineOptionPaneTheme();
            String role = (String) JOptionPane.showInputDialog(this, "Seleccione Rol:", "Rol de Personal", JOptionPane.QUESTION_MESSAGE, null, roles, roles[0]);
            if (role == null) return;

            StaffMember staff = role.equals("Administrador")
                    ? new Admin(empCode, salary, id, name.trim(), phone, email.trim(), user.trim(), pass.trim())
                    : new Seller(empCode, salary, id, name.trim(), phone, email.trim(), user.trim(), pass.trim());

            controller.getSalesManagement().getStaffList().add(staff);
            admin.manageUser(staff);
            controller.saveAll();
            loadStaffTable();
            showStyledDialog("Empleado registrado y guardado en MongoDB correctamente.", "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            showStyledDialog("Ingrese un valor numerico valido en codigo o sueldo.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            showStyledDialog(ex.getMessage(), "Datos Invalidos", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddStaffActionPerformed

        private void btnEditStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditStaffActionPerformed
    editSelectedStaffSalaryAction();
}//GEN-LAST:event_btnEditStaffActionPerformed

    private void btnDeleteStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteStaffActionPerformed
        int row = tblStaff.getSelectedRow();
        if (row < 0) return;
        int code = Integer.parseInt(tblStaff.getValueAt(row, 0).toString());
        if (code == admin.getEmployeeCode()) {
            JOptionPane.showMessageDialog(this, "No puede eliminar su propio usuario en sesion.");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Dar de baja al empleado #" + code + "?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            controller.getSalesManagement().removeStaffByCode(code);
            controller.saveAll();
            loadStaffTable();
        }
    }//GEN-LAST:event_btnDeleteStaffActionPerformed

    private void btnResetPassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetPassActionPerformed
        int row = tblCustomers.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla.");
            return;
        }
        String cedula = tblCustomers.getValueAt(row, 1).toString();
        Customer c = controller.getSalesManagement().findCustomerById(cedula);
        if (c == null) return;

        String newPass = JOptionPane.showInputDialog(this, "Nueva contrasena para " + c.getName() + ":");
        if (newPass != null && !newPass.isBlank()) {
            c.setPassword(newPass);
            controller.saveAll();
            JOptionPane.showMessageDialog(this, "Contrasena actualizada.");
        }
    }//GEN-LAST:event_btnResetPassActionPerformed

    private void btnDeleteCustomerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteCustomerActionPerformed
        int row = tblCustomers.getSelectedRow();
        if (row < 0) return;
        String cedula = tblCustomers.getValueAt(row, 1).toString();
        Customer c = controller.getSalesManagement().findCustomerById(cedula);
        if (c != null && JOptionPane.showConfirmDialog(this, "Eliminar cuenta de " + c.getName() + "?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            controller.getSalesManagement().removeCustomerAccount(c);
            controller.saveAll();
            loadCustomersTable();
        }
    }//GEN-LAST:event_btnDeleteCustomerActionPerformed

    private void btnAddPromoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddPromoActionPerformed
        try {
            String startDate = JOptionPane.showInputDialog(this, "Fecha de INICIO (formato dia/mes/anio, ej. 01/12/2026):");
            if (startDate == null || startDate.isBlank()) return;
            PromotionCalendar.parseStrictDate(startDate);

            String endDate = JOptionPane.showInputDialog(this, "Fecha de FIN (formato dia/mes/anio, ej. 15/12/2026):");
            if (endDate == null || endDate.isBlank()) return;
            PromotionCalendar.formatRange(startDate, endDate);

            String desc = JOptionPane.showInputDialog(this, "Descripcion de la promocion:");
            if (desc == null || desc.isBlank()) return;

            String models = JOptionPane.showInputDialog(this, "Modelos participantes:");
            if (models == null || models.isBlank()) return;

            controller.getPromotionCalendar().addPromotion(startDate, endDate, desc, models);
            controller.saveAll();
            loadSalesAndPromotions();
            JOptionPane.showMessageDialog(this, "Promocion agregada y guardada en promotions.json.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Fecha Invalida", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddPromoActionPerformed

    private void btnEditPromoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditPromoActionPerformed
        int row = tblPromotions.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una promocion de la tabla derecha para editarla.");
            return;
        }
        String currentStart = tblPromotions.getValueAt(row, 0).toString();
        String currentEnd = tblPromotions.getValueAt(row, 1).toString();
        String currentDesc = tblPromotions.getValueAt(row, 2).toString();
        String currentModels = tblPromotions.getValueAt(row, 3).toString();

        try {
            String newStart = JOptionPane.showInputDialog(this, "Fecha de INICIO (dia/mes/anio):", currentStart);
            if (newStart == null || newStart.isBlank()) return;
            PromotionCalendar.parseStrictDate(newStart);

            String newEnd = JOptionPane.showInputDialog(this, "Fecha de FIN (dia/mes/anio):", currentEnd);
            if (newEnd == null || newEnd.isBlank()) return;
            PromotionCalendar.formatRange(newStart, newEnd);

            String newDesc = JOptionPane.showInputDialog(this, "Descripcion de la promocion:", currentDesc);
            if (newDesc == null || newDesc.isBlank()) return;

            String newModels = JOptionPane.showInputDialog(this, "Modelos participantes:", currentModels);
            if (newModels == null || newModels.isBlank()) return;

            controller.getPromotionCalendar().updatePromotion(row, newStart, newEnd, newDesc, newModels);
            controller.saveAll();
            loadSalesAndPromotions();
            JOptionPane.showMessageDialog(this, "Promocion actualizada correctamente.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Fecha Invalida", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEditPromoActionPerformed

    private void btnDeletePromoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeletePromoActionPerformed
        int row = tblPromotions.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una promocion de la tabla derecha para eliminarla.");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Eliminar la promocion seleccionada?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            controller.getPromotionCalendar().removePromotion(row);
            controller.saveAll();
            loadSalesAndPromotions();
        }
    }//GEN-LAST:event_btnDeletePromoActionPerformed

    private void btnExportCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportCsvActionPerformed
        controller.exportAllCsv();
        JOptionPane.showMessageDialog(
                this,
                "Los 6 reportes CSV fueron generados en la carpeta raiz del proyecto:\n"
                + "- reporte_productos.csv\n"
                + "- reporte_empleados.csv\n"
                + "- reporte_clientes.csv\n"
                + "- reporte_ventas.csv\n"
                + "- reporte_resumen_financiero.csv\n"
                + "- reporte_promociones.csv",
                "Exportacion Completa Exitosa",
                JOptionPane.INFORMATION_MESSAGE
        );
    }//GEN-LAST:event_btnExportCsvActionPerformed

    private void mniExportAllCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportAllCsvActionPerformed
        btnExportCsvActionPerformed(evt);
    }//GEN-LAST:event_mniExportAllCsvActionPerformed

    private void mniExportProductsCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportProductsCsvActionPerformed
        notifySingleReportExported(controller.exportInventoryCsv());
    }//GEN-LAST:event_mniExportProductsCsvActionPerformed

    private void mniExportStaffCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportStaffCsvActionPerformed
        notifySingleReportExported(controller.exportAdminsCsv());
    }//GEN-LAST:event_mniExportStaffCsvActionPerformed

    private void mniExportCustomersCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportCustomersCsvActionPerformed
        notifySingleReportExported(controller.exportSellersCsv());
    }//GEN-LAST:event_mniExportCustomersCsvActionPerformed

    private void mniExportSalesCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportSalesCsvActionPerformed
        notifySingleReportExported(controller.exportCustomersCsv());
    }//GEN-LAST:event_mniExportSalesCsvActionPerformed

    private void mniExportFinanceCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportFinanceCsvActionPerformed
        notifySingleReportExported(controller.exportInvoicesCsv());
    }//GEN-LAST:event_mniExportFinanceCsvActionPerformed

    private void mniExportPromosCsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniExportPromosCsvActionPerformed
        notifySingleReportExported(controller.exportPromotionsCsv());
    }//GEN-LAST:event_mniExportPromosCsvActionPerformed

        private void mniCatalogActionPerformed(java.awt.event.ActionEvent evt) {
        tabMain.setSelectedIndex(0);
    }

    private void mniStaffListActionPerformed(java.awt.event.ActionEvent evt) {
        tabMain.setSelectedIndex(1);
    }

    private void mniCustListActionPerformed(java.awt.event.ActionEvent evt) {
        tabMain.setSelectedIndex(2);
    }

    private void mniSalesBoxActionPerformed(java.awt.event.ActionEvent evt) {
        tabMain.setSelectedIndex(3);
    }

    private void mniPromosActionPerformed(java.awt.event.ActionEvent evt) {
        tabMain.setSelectedIndex(4);
    }

    private void mniProfileActionPerformed(java.awt.event.ActionEvent evt) {
        ec.edu.espe.JEQualityFootwear.model.Person activeAdmin = null;
        for (ec.edu.espe.JEQualityFootwear.model.StaffMember sm : ec.edu.espe.JEQualityFootwear.controller.SystemController.getInstance().getSalesManagement().getStaffList()) {
            if (sm instanceof ec.edu.espe.JEQualityFootwear.model.Admin) {
                activeAdmin = sm;
                break;
            }
        }
        if (activeAdmin != null) {
            new FrmUserProfile(this, activeAdmin, null).setVisible(true);
        }
    }

    private void mniExitSessionActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
        new FrmLogin().setVisible(true);
    }

        private ec.edu.espe.JEQualityFootwear.model.StaffMember getSelectedStaffMember() {
        for (java.awt.Component comp : pnlStaff.getComponents()) {
            if (comp instanceof javax.swing.JScrollPane) {
                java.awt.Component view = ((javax.swing.JScrollPane) comp).getViewport().getView();
                if (view instanceof javax.swing.JTable) {
                    javax.swing.JTable t = (javax.swing.JTable) view;
                    if (t.getSelectedRow() < 0) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Seleccione un empleado de la tabla primero.", "Seleccione Fila", javax.swing.JOptionPane.WARNING_MESSAGE);
                        return null;
                    }
                    int code = Integer.parseInt(t.getValueAt(t.getSelectedRow(), 0).toString());
                    for (ec.edu.espe.JEQualityFootwear.model.StaffMember sm : controller.getSalesManagement().getStaffList()) {
                        if (sm.getEmployeeCode() == code) {
                            return sm;
                        }
                    }
                }
            }
        }
        return null;
    }

    private void editSelectedStaffSalaryAction() {
        ec.edu.espe.JEQualityFootwear.model.StaffMember sm = getSelectedStaffMember();
        if (sm == null) return;

        String input = javax.swing.JOptionPane.showInputDialog(
                this,
                "Ingrese el nuevo sueldo base ($) para " + sm.getName() + " (Cod #" + sm.getEmployeeCode() + "):",
                String.valueOf(sm.getSalary())
        );
        if (input == null) return;

        try {
            float newSalary = Float.parseFloat(input.trim());
            if (newSalary < 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "El sueldo no puede ser negativo.", "Validacion", javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }
            sm.setSalary(newSalary);
            controller.saveAll();
            try {
                java.lang.reflect.Method refresh = this.getClass().getDeclaredMethod("loadAllTables");
                refresh.setAccessible(true);
                refresh.invoke(this);
            } catch (Exception ignored) {}
            javax.swing.JOptionPane.showMessageDialog(this, "Sueldo base actualizado correctamente a $" + String.format("%.2f", newSalary), "Exito", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Ingrese un valor numerico valido.", "Error de Formato", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetSelectedStaffPasswordAction() {
        ec.edu.espe.JEQualityFootwear.model.StaffMember sm = getSelectedStaffMember();
        if (sm == null) return;

        javax.swing.JPasswordField txtNewPass = new javax.swing.JPasswordField();
        javax.swing.JPasswordField txtConfirmPass = new javax.swing.JPasswordField();
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridLayout(0, 1, 4, 4));
        panel.add(new javax.swing.JLabel("Empleado: " + sm.getName() + " (Usuario: " + sm.getUsername() + ")"));
        panel.add(new javax.swing.JLabel("Nueva Contrasena (minimo 4 caracteres):"));
        panel.add(txtNewPass);
        panel.add(new javax.swing.JLabel("Confirmar Nueva Contrasena:"));
        panel.add(txtConfirmPass);

        int res = javax.swing.JOptionPane.showConfirmDialog(this, panel, "Restablecer Clave de Acceso", javax.swing.JOptionPane.OK_CANCEL_OPTION, javax.swing.JOptionPane.PLAIN_MESSAGE);
        if (res != javax.swing.JOptionPane.OK_OPTION) return;

        String p1 = new String(txtNewPass.getPassword()).trim();
        String p2 = new String(txtConfirmPass.getPassword()).trim();

        if (p1.length() < 4) {
            javax.swing.JOptionPane.showMessageDialog(this, "La contrasena debe tener al menos 4 caracteres.", "Validacion", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!p1.equals(p2)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Las contrasenas no coinciden.", "Validacion", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        sm.setPassword(p1);
        controller.saveAll();
        javax.swing.JOptionPane.showMessageDialog(this, "Clave restablecida y guardada en MongoDB correctamente.", "Exito", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

        private void btnResetStaffPassActionPerformed(java.awt.event.ActionEvent evt) {
        resetSelectedStaffPasswordAction();
    }

    private void btnEditStaffDataActionPerformed(java.awt.event.ActionEvent evt) {
        editSelectedStaffAction();
    }

    private void btnEditCustomerDataActionPerformed(java.awt.event.ActionEvent evt) {
        editSelectedCustomerAction();
    }

        private void mniPdfAllActionPerformed(java.awt.event.ActionEvent evt) {
        controller.exportAllPdf();
        javax.swing.JOptionPane.showMessageDialog(this, "Se generaron los 6 reportes PDF en la carpeta del proyecto.", "Exportacion PDF", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void mniPdfInvActionPerformed(java.awt.event.ActionEvent evt) {
        javax.swing.JOptionPane.showMessageDialog(this, "PDF generado: " + controller.exportInventoryPdf(), "Exportacion PDF", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void mniPdfAdmActionPerformed(java.awt.event.ActionEvent evt) {
        javax.swing.JOptionPane.showMessageDialog(this, "PDF generado: " + controller.exportAdminsPdf(), "Exportacion PDF", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void mniPdfSelActionPerformed(java.awt.event.ActionEvent evt) {
        javax.swing.JOptionPane.showMessageDialog(this, "PDF generado: " + controller.exportSellersPdf(), "Exportacion PDF", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void mniPdfCusActionPerformed(java.awt.event.ActionEvent evt) {
        javax.swing.JOptionPane.showMessageDialog(this, "PDF generado: " + controller.exportCustomersPdf(), "Exportacion PDF", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void mniPdfFacActionPerformed(java.awt.event.ActionEvent evt) {
        javax.swing.JOptionPane.showMessageDialog(this, "PDF generado: " + controller.exportInvoicesPdf(), "Exportacion PDF", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void mniPdfProActionPerformed(java.awt.event.ActionEvent evt) {
        javax.swing.JOptionPane.showMessageDialog(this, "PDF generado: " + controller.exportPromotionsPdf(), "Exportacion PDF", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

        private void applyWineOptionPaneTheme() {
        javax.swing.UIManager.put("OptionPane.background", new java.awt.Color(248, 245, 242));
        javax.swing.UIManager.put("Panel.background", new java.awt.Color(248, 245, 242));
        javax.swing.UIManager.put("OptionPane.messageForeground", new java.awt.Color(58, 42, 40));
        javax.swing.UIManager.put("Button.background", new java.awt.Color(109, 25, 36));
        javax.swing.UIManager.put("Button.foreground", java.awt.Color.WHITE);
    }

    private void showStyledDialog(String message, String title, int messageType) {
        applyWineOptionPaneTheme();
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }

    private String showStyledInput(String message, String initialValue) {
        applyWineOptionPaneTheme();
        Object res = JOptionPane.showInputDialog(this, message, "Calzado Jorge Enriquez", JOptionPane.PLAIN_MESSAGE, null, null, initialValue);
        return res != null ? res.toString() : null;
    }

    private void openEditPersonDialog(ec.edu.espe.JEQualityFootwear.model.Person person, String roleTitle) {
        java.awt.Color darkText = new java.awt.Color(58, 42, 40);
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridBagLayout());
        panel.setBackground(new java.awt.Color(248, 245, 242));
        panel.setPreferredSize(new java.awt.Dimension(430, 235));
        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.insets = new java.awt.Insets(5, 6, 5, 6);
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;

        javax.swing.JTextField txtId = new javax.swing.JTextField(person.getId());
        javax.swing.JTextField txtName = new javax.swing.JTextField(person.getName());
        javax.swing.JTextField txtPhone = new javax.swing.JTextField(person.getPhoneNumber());
        javax.swing.JTextField txtEmail = new javax.swing.JTextField(person.getEmail());
        javax.swing.JTextField txtUser = new javax.swing.JTextField(person.getUsername());

        String[] labels = {"Cedula (10 digitos):", "Nombre Completo:", "Telefono (10 digitos):", "Correo Electronico:", "Nombre de Usuario:"};
        javax.swing.JTextField[] fields = {txtId, txtName, txtPhone, txtEmail, txtUser};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; gbc.weightx = 0.38;
            javax.swing.JLabel lbl = new javax.swing.JLabel(labels[i]);
            lbl.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
            lbl.setForeground(darkText);
            panel.add(lbl, gbc);

            gbc.gridx = 1; gbc.weightx = 0.62;
            fields[i].setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
            panel.add(fields[i], gbc);
        }

        applyWineOptionPaneTheme();
        if (javax.swing.JOptionPane.showConfirmDialog(this, panel, "Editar Datos de " + roleTitle, javax.swing.JOptionPane.OK_CANCEL_OPTION, javax.swing.JOptionPane.PLAIN_MESSAGE) != javax.swing.JOptionPane.OK_OPTION) {
            return;
        }

        String newId = txtId.getText().trim();
        String newName = txtName.getText().trim();
        String newPhone = txtPhone.getText().trim();
        String newEmail = txtEmail.getText().trim();
        String newUser = txtUser.getText().trim();

        if (!newId.matches("\\d{10}")) {
            showStyledDialog("La cedula debe tener exactamente 10 digitos numericos.", "Validacion de Cedula", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (controller.getSalesManagement().isIdTaken(newId, person)) {
            showStyledDialog("La cedula " + newId + " ya esta registrada en otro empleado o cliente.", "Cedula Duplicada", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!newPhone.matches("\\d{10}")) {
            showStyledDialog("El telefono debe tener exactamente 10 digitos numericos.", "Validacion de Telefono", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (controller.getSalesManagement().isPhoneTaken(newPhone, person)) {
            showStyledDialog("El telefono " + newPhone + " ya esta registrado en otro usuario.", "Telefono Duplicado", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (newName.isEmpty() || newEmail.isEmpty() || newUser.length() < 4) {
            showStyledDialog("Complete todos los campos correctamente (usuario minimo 4 caracteres).", "Validacion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Person existingUser = controller.getSalesManagement().findPersonByIdOrUsername(newUser);
        if (existingUser != null && existingUser != person) {
            showStyledDialog("El nombre de usuario '" + newUser + "' ya esta en uso.", "Usuario Duplicado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            person.setId(newId);
            person.setName(newName);
            person.setPhoneNumber(newPhone);
            person.setEmail(newEmail);
            person.setUsername(newUser);
            controller.saveAll();
            loadAllTables();
            showStyledDialog("Datos actualizados correctamente en MongoDB.", "Exito", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            showStyledDialog(ex.getMessage(), "Error de Validacion", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editSelectedCustomerAction() {
        int row = tblCustomers.getSelectedRow();
        if (row < 0) {
            showStyledDialog("Seleccione un cliente de la tabla primero.", "Seleccione Fila", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int code = Integer.parseInt(tblCustomers.getValueAt(row, 0).toString());
        for (Customer c : controller.getSalesManagement().getCustomerDirectory()) {
            if (c.getCustomerCode() == code) {
                openEditPersonDialog(c, "Cliente #" + code);
                return;
            }
        }
    }

    private void editSelectedStaffAction() {
        StaffMember sm = getSelectedStaffMember();
        if (sm != null) {
            openEditPersonDialog(sm, "Empleado #" + sm.getEmployeeCode());
        }
    }

        private void btnExportPdfActionPerformed(java.awt.event.ActionEvent evt) {
        exportAllPdfAction();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddProduct;
    private javax.swing.JButton btnAddPromo;
    private javax.swing.JButton btnAddStaff;
    private javax.swing.JButton btnAuditStock;
    private javax.swing.JButton btnDeleteCustomer;
    private javax.swing.JButton btnDeleteProduct;
    private javax.swing.JButton btnDeletePromo;
    private javax.swing.JButton btnDeleteStaff;
    private javax.swing.JButton btnEditCustomerData;
    private javax.swing.JButton btnEditProduct;
    private javax.swing.JButton btnEditPromo;
    private javax.swing.JButton btnEditStaff;
    private javax.swing.JButton btnEditStaffData;
    private javax.swing.JButton btnExportCsv;
    private javax.swing.JButton btnExportPdf;
    private javax.swing.JButton btnResetPass;
    private javax.swing.JButton btnResetStaffPass;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JLabel lblCashRegister;
    private javax.swing.JLabel lblPromoHeader;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuCustomers;
    private javax.swing.JMenu menuCustomers1;
    private javax.swing.JMenu menuFile;
    private javax.swing.JMenu menuInventory;
    private javax.swing.JMenu menuInventory1;
    private javax.swing.JMenu menuOperations;
    private javax.swing.JMenu menuOperations1;
    private javax.swing.JMenu menuReports;
    private javax.swing.JMenu menuReportsPdf;
    private javax.swing.JMenu menuSession;
    private javax.swing.JMenu menuSession1;
    private javax.swing.JMenu menuStaff;
    private javax.swing.JMenu menuStaff1;
    private javax.swing.JMenuItem mniCatalog;
    private javax.swing.JMenuItem mniCatalog1;
    private javax.swing.JMenuItem mniCustList;
    private javax.swing.JMenuItem mniCustList1;
    private javax.swing.JMenuItem mniExitSession;
    private javax.swing.JMenuItem mniExitSession1;
    private javax.swing.JMenuItem mniExportAllCsv;
    private javax.swing.JMenuItem mniExportCustomersCsv;
    private javax.swing.JMenuItem mniExportFinanceCsv;
    private javax.swing.JMenuItem mniExportProductsCsv;
    private javax.swing.JMenuItem mniExportPromosCsv;
    private javax.swing.JMenuItem mniExportSalesCsv;
    private javax.swing.JMenuItem mniExportStaffCsv;
    private javax.swing.JMenuItem mniPdfAdm;
    private javax.swing.JMenuItem mniPdfAll;
    private javax.swing.JMenuItem mniPdfCus;
    private javax.swing.JMenuItem mniPdfFac;
    private javax.swing.JMenuItem mniPdfInv;
    private javax.swing.JMenuItem mniPdfPro;
    private javax.swing.JMenuItem mniPdfSel;
    private javax.swing.JMenuItem mniProfile;
    private javax.swing.JMenuItem mniProfile1;
    private javax.swing.JMenuItem mniPromos;
    private javax.swing.JMenuItem mniPromos1;
    private javax.swing.JMenuItem mniSalesBox;
    private javax.swing.JMenuItem mniSalesBox1;
    private javax.swing.JMenuItem mniStaffList;
    private javax.swing.JMenuItem mniStaffList1;
    private javax.swing.JPanel pnlCustomers;
    private javax.swing.JPanel pnlInventory;
    private javax.swing.JPanel pnlPromotions;
    private javax.swing.JPanel pnlSales;
    private javax.swing.JPanel pnlStaff;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JPopupMenu.Separator sepPdf;
    private javax.swing.JPopupMenu.Separator sepReports;
    private javax.swing.JPopupMenu.Separator sepSession;
    private javax.swing.JMenu subSales;
    private javax.swing.JMenu subSales1;
    private javax.swing.JTabbedPane tabMain;
    private javax.swing.JTable tblCustomers;
    private javax.swing.JTable tblInvoices;
    private javax.swing.JTable tblProducts;
    private javax.swing.JTable tblPromotions;
    private javax.swing.JTable tblStaff;
    // End of variables declaration//GEN-END:variables
}