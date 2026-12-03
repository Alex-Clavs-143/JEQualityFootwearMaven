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
        lblWelcome.setText("JORGE ENRIQUEZ  |  Administrador: " + admin.getName() + " (Cod #" + admin.getEmployeeCode() + ")");
        loadAllTables();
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

    private void notifySingleReportExported(String fileName) {
        JOptionPane.showMessageDialog(
                this,
                "Reporte generado exitosamente en la carpeta raiz:\n" + fileName,
                "Exportacion Individual CSV",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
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
        pnlCustomers = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblCustomers = new javax.swing.JTable();
        btnResetPass = new javax.swing.JButton();
        btnDeleteCustomer = new javax.swing.JButton();
        pnlSalesPromos = new javax.swing.JPanel();
        lblCashRegister = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblInvoices = new javax.swing.JTable();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblPromotions = new javax.swing.JTable();
        btnAddPromo = new javax.swing.JButton();
        btnEditPromo = new javax.swing.JButton();
        btnDeletePromo = new javax.swing.JButton();
        btnExportCsv = new javax.swing.JButton();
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
        sepFile = new javax.swing.JPopupMenu.Separator();
        mniLogout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Panel de Administracion - Jorge Enriquez");

        pnlTop.setBackground(new java.awt.Color(109, 25, 36));
        pnlTop.setForeground(new java.awt.Color(255, 255, 255));

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblWelcome.setForeground(new java.awt.Color(255, 255, 255));
        lblWelcome.setText("Panel Administrador");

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
                .addGap(16, 16, 16)
                .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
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

        pnlInventory.setBackground(new java.awt.Color(255, 255, 255));
        pnlInventory.setForeground(new java.awt.Color(58, 42, 40));

        tblProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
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
        btnAddProduct.setForeground(new java.awt.Color(255, 255, 255));
        btnAddProduct.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddProduct.setForeground(new java.awt.Color(255, 255, 255));
        btnAddProduct.setText("+ Nuevo Producto");
        btnAddProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddProductActionPerformed(evt);
            }
        });

        btnEditProduct.setBackground(new java.awt.Color(248, 245, 242));
        btnEditProduct.setForeground(new java.awt.Color(58, 42, 40));
        btnEditProduct.setText("Editar Seleccionado");
        btnEditProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditProductActionPerformed(evt);
            }
        });

        btnDeleteProduct.setBackground(new java.awt.Color(248, 245, 242));
        btnDeleteProduct.setForeground(new java.awt.Color(58, 42, 40));
        btnDeleteProduct.setText("Eliminar Producto");
        btnDeleteProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteProductActionPerformed(evt);
            }
        });

        btnAuditStock.setBackground(new java.awt.Color(196, 152, 59));
        btnAuditStock.setForeground(new java.awt.Color(58, 42, 40));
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
        pnlStaff.setForeground(new java.awt.Color(58, 42, 40));

        tblStaff.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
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
        btnAddStaff.setForeground(new java.awt.Color(255, 255, 255));
        btnAddStaff.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddStaff.setForeground(new java.awt.Color(255, 255, 255));
        btnAddStaff.setText("+ Agregar Empleado");
        btnAddStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddStaffActionPerformed(evt);
            }
        });

        btnEditStaff.setBackground(new java.awt.Color(248, 245, 242));
        btnEditStaff.setForeground(new java.awt.Color(58, 42, 40));
        btnEditStaff.setText("Editar Sueldo / Clave");
        btnEditStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditStaffActionPerformed(evt);
            }
        });

        btnDeleteStaff.setBackground(new java.awt.Color(248, 245, 242));
        btnDeleteStaff.setForeground(new java.awt.Color(58, 42, 40));
        btnDeleteStaff.setText("Dar de Baja Empleado");
        btnDeleteStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteStaffActionPerformed(evt);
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
                    .addComponent(btnDeleteStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        tabMain.addTab("Empleados y Rol de Pagos", pnlStaff);

        pnlCustomers.setBackground(new java.awt.Color(255, 255, 255));
        pnlCustomers.setForeground(new java.awt.Color(58, 42, 40));

        tblCustomers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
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
        btnResetPass.setForeground(new java.awt.Color(58, 42, 40));
        btnResetPass.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnResetPass.setForeground(new java.awt.Color(58, 42, 40));
        btnResetPass.setText("Restablecer Contrasena");
        btnResetPass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetPassActionPerformed(evt);
            }
        });

        btnDeleteCustomer.setBackground(new java.awt.Color(248, 245, 242));
        btnDeleteCustomer.setForeground(new java.awt.Color(58, 42, 40));
        btnDeleteCustomer.setText("Eliminar Cuenta Cliente");
        btnDeleteCustomer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteCustomerActionPerformed(evt);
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
                    .addComponent(btnDeleteCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        tabMain.addTab("Clientes Registrados", pnlCustomers);

        pnlSalesPromos.setBackground(new java.awt.Color(255, 255, 255));
        pnlSalesPromos.setForeground(new java.awt.Color(58, 42, 40));

        lblCashRegister.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblCashRegister.setForeground(new java.awt.Color(109, 25, 36));
        lblCashRegister.setText("Saldo en Caja Registradora: $200.00 USD");

        tblInvoices.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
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

        tblPromotions.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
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

        btnAddPromo.setBackground(new java.awt.Color(196, 152, 59));
        btnAddPromo.setForeground(new java.awt.Color(58, 42, 40));
        btnAddPromo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddPromo.setForeground(new java.awt.Color(58, 42, 40));
        btnAddPromo.setText("+ Agregar Promocion");
        btnAddPromo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddPromoActionPerformed(evt);
            }
        });

        btnEditPromo.setBackground(new java.awt.Color(248, 245, 242));
        btnEditPromo.setForeground(new java.awt.Color(58, 42, 40));
        btnEditPromo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEditPromo.setForeground(new java.awt.Color(109, 25, 36));
        btnEditPromo.setText("Editar Promocion");
        btnEditPromo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditPromoActionPerformed(evt);
            }
        });

        btnDeletePromo.setBackground(new java.awt.Color(248, 245, 242));
        btnDeletePromo.setForeground(new java.awt.Color(58, 42, 40));
        btnDeletePromo.setText("Eliminar Promocion");
        btnDeletePromo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeletePromoActionPerformed(evt);
            }
        });

        btnExportCsv.setBackground(new java.awt.Color(109, 25, 36));
        btnExportCsv.setForeground(new java.awt.Color(255, 255, 255));
        btnExportCsv.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnExportCsv.setForeground(new java.awt.Color(255, 255, 255));
        btnExportCsv.setText("Exportar 6 Reportes CSV");
        btnExportCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportCsvActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlSalesPromosLayout = new javax.swing.GroupLayout(pnlSalesPromos);
        pnlSalesPromos.setLayout(pnlSalesPromosLayout);
        pnlSalesPromosLayout.setHorizontalGroup(
            pnlSalesPromosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSalesPromosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlSalesPromosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSalesPromosLayout.createSequentialGroup()
                        .addComponent(lblCashRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAddPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEditPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnDeletePromo, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnExportCsv, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSalesPromosLayout.createSequentialGroup()
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 490, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 446, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlSalesPromosLayout.setVerticalGroup(
            pnlSalesPromosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSalesPromosLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlSalesPromosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCashRegister)
                    .addComponent(btnAddPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditPromo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeletePromo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExportCsv, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlSalesPromosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(12, 12, 12))
        );

        tabMain.addTab("Ventas, Caja y Promociones", pnlSalesPromos);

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

        mniExportProductsCsv.setText("1. Reporte de Inventario");
        mniExportProductsCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportProductsCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportProductsCsv);

        mniExportStaffCsv.setText("2. Reporte de Administradores");
        mniExportStaffCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportStaffCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportStaffCsv);

        mniExportCustomersCsv.setText("3. Reporte de Vendedores");
        mniExportCustomersCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportCustomersCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportCustomersCsv);

        mniExportSalesCsv.setText("4. Reporte de Clientes");
        mniExportSalesCsv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniExportSalesCsvActionPerformed(evt);
            }
        });
        menuReports.add(mniExportSalesCsv);

        mniExportFinanceCsv.setText("5. Reporte de Facturas");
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
        menuFile.add(sepFile);

        mniLogout.setText("Cerrar Sesion");
        mniLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniLogoutActionPerformed(evt);
            }
        });
        menuFile.add(mniLogout);

        menuBar.add(menuFile);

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

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        controller.saveAll();
        this.dispose();
        new FrmLogin().setVisible(true);
    }//GEN-LAST:event_btnLogoutActionPerformed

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
            int empCode = Integer.parseInt(JOptionPane.showInputDialog(this, "Codigo numerico de empleado (ej. 205):"));
            if (controller.getSalesManagement().findStaffByCode(empCode) != null) {
                JOptionPane.showMessageDialog(this, "Codigo de empleado ya existe.");
                return;
            }
            String id = JOptionPane.showInputDialog(this, "Cedula (10 digitos) o RUC (13 digitos):");
            if (!SystemController.isValidEcuadorIdOrRuc(id)) {
                JOptionPane.showMessageDialog(this, "Cedula o RUC invalido.");
                return;
            }
            String name = JOptionPane.showInputDialog(this, "Nombre completo:");
            String phone = JOptionPane.showInputDialog(this, "Telefono (10 digitos):");
            if (!SystemController.isValidPhone(phone)) {
                JOptionPane.showMessageDialog(this, "Telefono invalido.");
                return;
            }
            String email = JOptionPane.showInputDialog(this, "Correo electronico:");
            float salary = Float.parseFloat(JOptionPane.showInputDialog(this, "Sueldo base mensual ($):").replace(",", "."));
            String user = JOptionPane.showInputDialog(this, "Usuario de acceso:");
            String pass = JOptionPane.showInputDialog(this, "Contrasena:");

            String[] roles = {"Vendedor", "Administrador"};
            String role = (String) JOptionPane.showInputDialog(this, "Seleccione Rol:", "Rol", JOptionPane.QUESTION_MESSAGE, null, roles, roles[0]);
            if (role == null) return;

            StaffMember staff = role.equals("Administrador")
                    ? new Admin(empCode, salary, id, name, phone, email, user, pass)
                    : new Seller(empCode, salary, id, name, phone, email, user, pass);

            controller.getSalesManagement().getStaffList().add(staff);
            admin.manageUser(staff);
            controller.saveAll();
            loadStaffTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error registrando empleado: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddStaffActionPerformed

    private void btnEditStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditStaffActionPerformed
        int row = tblStaff.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado de la tabla.");
            return;
        }
        int code = Integer.parseInt(tblStaff.getValueAt(row, 0).toString());
        StaffMember staff = controller.getSalesManagement().findStaffByCode(code);
        if (staff == null) return;

        try {
            String salStr = JOptionPane.showInputDialog(this, "Nuevo sueldo base ($):", staff.getSalary());
            if (salStr != null && !salStr.isBlank()) staff.setSalary(Float.parseFloat(salStr.replace(",", ".")));

            String passStr = JOptionPane.showInputDialog(this, "Nueva contrasena (dejar vacio para mantener):");
            if (passStr != null && !passStr.isBlank()) staff.setPassword(passStr);

            controller.saveAll();
            loadStaffTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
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

    private void mniLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLogoutActionPerformed
        btnLogoutActionPerformed(evt);
    }//GEN-LAST:event_mniLogoutActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddProduct;
    private javax.swing.JButton btnAddPromo;
    private javax.swing.JButton btnAddStaff;
    private javax.swing.JButton btnAuditStock;
    private javax.swing.JButton btnDeleteCustomer;
    private javax.swing.JButton btnDeleteProduct;
    private javax.swing.JButton btnDeletePromo;
    private javax.swing.JButton btnDeleteStaff;
    private javax.swing.JButton btnEditProduct;
    private javax.swing.JButton btnEditPromo;
    private javax.swing.JButton btnEditStaff;
    private javax.swing.JButton btnExportCsv;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnResetPass;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JLabel lblCashRegister;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuFile;
    private javax.swing.JMenu menuReports;
    private javax.swing.JMenuItem mniExportAllCsv;
    private javax.swing.JMenuItem mniExportCustomersCsv;
    private javax.swing.JMenuItem mniExportFinanceCsv;
    private javax.swing.JMenuItem mniExportProductsCsv;
    private javax.swing.JMenuItem mniExportPromosCsv;
    private javax.swing.JMenuItem mniExportSalesCsv;
    private javax.swing.JMenuItem mniExportStaffCsv;
    private javax.swing.JMenuItem mniLogout;
    private javax.swing.JPanel pnlCustomers;
    private javax.swing.JPanel pnlInventory;
    private javax.swing.JPanel pnlSalesPromos;
    private javax.swing.JPanel pnlStaff;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JPopupMenu.Separator sepFile;
    private javax.swing.JPopupMenu.Separator sepReports;
    private javax.swing.JTabbedPane tabMain;
    private javax.swing.JTable tblCustomers;
    private javax.swing.JTable tblInvoices;
    private javax.swing.JTable tblProducts;
    private javax.swing.JTable tblPromotions;
    private javax.swing.JTable tblStaff;
    // End of variables declaration//GEN-END:variables
}