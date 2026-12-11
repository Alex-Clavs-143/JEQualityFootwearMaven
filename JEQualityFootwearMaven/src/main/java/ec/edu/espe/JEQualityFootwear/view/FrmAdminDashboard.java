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
        setupExtendedReportsMenu();
        setLocationRelativeTo(null);
        styleTables();
        hideTabbedPaneHeaders(tabMain);
        lblWelcome.setText("JORGE ENRIQUEZ  |  Administrador: " + admin.getName() + " (Cod #" + admin.getEmployeeCode() + ")");
        loadAllTables();
    }

    
            private void setupExtendedReportsMenu() {
        if (menuFile == null) return;
        menuFile.setText("Archivo");
        if (menuInventory1 != null) {
            menuFile.setFont(menuInventory1.getFont());
            menuFile.setForeground(menuInventory1.getForeground());
        }
        menuFile.setVisible(true);

        if (menuReports != null) {
            javax.swing.JMenuItem mniExportAuditCsv = new javax.swing.JMenuItem("11. Reporte de Auditoria del Sistema (CSV)");
            mniExportAuditCsv.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    notifySingleReportExported(controller.exportAuditLogsCsv());
                }
            });
javax.swing.JMenuItem mniExportReviewsCsv = new javax.swing.JMenuItem("12. Reporte de Resenas de Clientes (CSV)");
            mniExportReviewsCsv.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    notifySingleReportExported(controller.exportCustomerReviewsCsv());
                }
            });
}

        if (menuReportsPdf != null) {
            javax.swing.JMenuItem mniPdfAudit = new javax.swing.JMenuItem("11. PDF de Auditoria del Sistema");
            mniPdfAudit.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    notifySinglePdfExported(controller.exportAuditLogsPdf());
                }
            });
javax.swing.JMenuItem mniPdfReviews = new javax.swing.JMenuItem("12. PDF de Resenas de Clientes");
            mniPdfReviews.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    notifySinglePdfExported(controller.exportCustomerReviewsPdf());
                }
            });
}
    }
    private void styleTables() {
        Color wine = new Color(109, 25, 36);
        Color white = Color.WHITE;
        tblProducts.getTableHeader().setBackground(wine);
        tblProducts.getTableHeader().setForeground(white);
        
        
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



    private void loadStaffTable() {
    }

    private void loadCustomersTable() {
    }

    private void loadSalesAndPromotions() {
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
            "Se generaron todos los reportes PDF en la carpeta del proyecto:\n"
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


    private void mniCatalogActionPerformed(java.awt.event.ActionEvent evt) {
        tabMain.setSelectedIndex(0);
    }

    private void mniStaffListActionPerformed(java.awt.event.ActionEvent evt) {
        this.setVisible(false); new FrmAdminStaff(this).setVisible(true);
    }

    private void mniCustListActionPerformed(java.awt.event.ActionEvent evt) {
        this.setVisible(false); new FrmAdminCustomers(this).setVisible(true);
    }

    private void mniSalesBoxActionPerformed(java.awt.event.ActionEvent evt) {
        this.setVisible(false); new FrmAdminSales(this).setVisible(true);
    }

    private void mniPromosActionPerformed(java.awt.event.ActionEvent evt) {
        this.setVisible(false); new FrmAdminPromotions(this).setVisible(true);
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

    private void mniPdfAllActionPerformed(java.awt.event.ActionEvent evt) {
        controller.exportAllPdf();
        javax.swing.JOptionPane.showMessageDialog(this, "Se generaron todos los reportes PDF en la carpeta del proyecto.", "Exportacion PDF", javax.swing.JOptionPane.INFORMATION_MESSAGE);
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
    private void mniExportAllCsvActionPerformed(java.awt.event.ActionEvent evt) {
        controller.exportAllCsv();
        javax.swing.JOptionPane.showMessageDialog(this, "Se generaron todos los reportes CSV en la carpeta del proyecto.", "Exportacion CSV", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void mniExportProductsCsvActionPerformed(java.awt.event.ActionEvent evt) {
        notifySingleReportExported(controller.exportInventoryCsv());
    }

    private void mniExportStaffCsvActionPerformed(java.awt.event.ActionEvent evt) {
        controller.exportAdminsCsv();
        notifySingleReportExported(controller.exportSellersCsv());
    }

    private void mniExportCustomersCsvActionPerformed(java.awt.event.ActionEvent evt) {
        notifySingleReportExported(controller.exportCustomersCsv());
    }

    private void mniExportSalesCsvActionPerformed(java.awt.event.ActionEvent evt) {
        notifySingleReportExported(controller.exportInvoicesCsv());
    }

    private void mniExportFinanceCsvActionPerformed(java.awt.event.ActionEvent evt) {
        notifySingleReportExported(controller.exportPayrollCsv());
    }

    private void mniExportPromosCsvActionPerformed(java.awt.event.ActionEvent evt) {
        notifySingleReportExported(controller.exportPromotionsCsv());
    }

    private void mniExportCatCsvActionPerformed(java.awt.event.ActionEvent evt) {
        controller.exportCategoriesCsv();
        javax.swing.JOptionPane.showMessageDialog(this, "Reporte CSV de Categorias generado en la carpeta del proyecto.", "Exportacion CSV", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void mniExportKardexCsvActionPerformed(java.awt.event.ActionEvent evt) {
        controller.exportStockMovementsCsv();
        javax.swing.JOptionPane.showMessageDialog(this, "Reporte CSV de Movimientos de Stock / Kardex generado en la carpeta del proyecto.", "Exportacion CSV", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void mniExportPayrollCsvActionPerformed(java.awt.event.ActionEvent evt) {
        controller.exportPayrollCsv();
        javax.swing.JOptionPane.showMessageDialog(this, "Reporte CSV de Rol de Pagos generado en la carpeta del proyecto.", "Exportacion CSV", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void mniExportCashCsvActionPerformed(java.awt.event.ActionEvent evt) {
        controller.exportCashMovementsCsv();
        javax.swing.JOptionPane.showMessageDialog(this, "Reporte CSV de Movimientos de Caja generado en la carpeta del proyecto.", "Exportacion CSV", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    private void mniPdfCatActionPerformed(java.awt.event.ActionEvent evt) {
        notifySinglePdfExported(controller.exportCategoriesPdf());
    }

    private void mniPdfKardexActionPerformed(java.awt.event.ActionEvent evt) {
        notifySinglePdfExported(controller.exportStockMovementsPdf());
    }

    private void mniPdfPayrollActionPerformed(java.awt.event.ActionEvent evt) {
        notifySinglePdfExported(controller.exportPayrollPdf());
    }

    private void mniPdfCashActionPerformed(java.awt.event.ActionEvent evt) {
        notifySinglePdfExported(controller.exportCashMovementsPdf());
    }

    private void mniExportAuditCsvActionPerformed(java.awt.event.ActionEvent evt) {
        notifySingleReportExported(controller.exportAuditLogsCsv());
    }

    private void mniExportReviewsCsvActionPerformed(java.awt.event.ActionEvent evt) {
        notifySingleReportExported(controller.exportCustomerReviewsCsv());
    }

    private void mniPdfAuditActionPerformed(java.awt.event.ActionEvent evt) {
        notifySinglePdfExported(controller.exportAuditLogsPdf());
    }

    private void mniPdfReviewsActionPerformed(java.awt.event.ActionEvent evt) {
        notifySinglePdfExported(controller.exportCustomerReviewsPdf());
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddProduct;
    private javax.swing.JButton btnAuditStock;
    private javax.swing.JButton btnDeleteProduct;
    private javax.swing.JButton btnEditProduct;
    private javax.swing.JScrollPane jScrollPane1;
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
    private javax.swing.JMenuItem mniProfile1;
    private javax.swing.JMenuItem mniPromos;
    private javax.swing.JMenuItem mniPromos1;
    private javax.swing.JMenuItem mniSalesBox;
    private javax.swing.JMenuItem mniSalesBox1;
    private javax.swing.JMenuItem mniStaffList;
    private javax.swing.JMenuItem mniStaffList1;
    private javax.swing.JPanel pnlInventory;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JPopupMenu.Separator sepPdf;
    private javax.swing.JPopupMenu.Separator sepPdfExt;
    private javax.swing.JPopupMenu.Separator sepReports;
    private javax.swing.JPopupMenu.Separator sepReportsExt;
    private javax.swing.JPopupMenu.Separator sepSession;
    private javax.swing.JMenu subSales;
    private javax.swing.JMenu subSales1;
    private javax.swing.JTabbedPane tabMain;
    private javax.swing.JTable tblProducts;
    // End of variables declaration//GEN-END:variables
}
