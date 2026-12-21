package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Customer;
import ec.edu.espe.JEQualityFootwear.model.CustomerFeedback;
import ec.edu.espe.JEQualityFootwear.model.Product;
import ec.edu.espe.JEQualityFootwear.utils.UiThemeUtils;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmCustomerReviews extends javax.swing.JFrame {

    private final JFrame parentFrame;
    private final Customer customer;
    private final SystemController controller;
    private final List<CustomerFeedback> displayedReviews = new ArrayList<>();

    public FrmCustomerReviews(JFrame parentFrame, Customer customer) {
        this.parentFrame = parentFrame;
        this.customer = customer;
        this.controller = SystemController.getInstance();
        initComponents();
        setLocationRelativeTo(null);
        UiThemeUtils.styleComboBox(cmbProducts);
        UiThemeUtils.styleComboBox(cmbRating);
        UiThemeUtils.styleTableHeader(tblReviews);
        UiThemeUtils.applyMenuHoverStyle(menuBar);
        tblReviews.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openSelectedReviewDetail();
                }
            }
        });
        loadProductsCombo();
        loadReviewsTable();
    }

    private void loadProductsCombo() {
        cmbProducts.removeAllItems();
        for (Product p : controller.getInventory().getProducts()) {
            cmbProducts.addItem(p.getProductId() + " - " + p.getName());
        }
    }

    private void loadReviewsTable() {
        DefaultTableModel model = (DefaultTableModel) tblReviews.getModel();
        model.setRowCount(0);
        displayedReviews.clear();
        for (CustomerFeedback fb : controller.getCustomerFeedbacks()) {
            displayedReviews.add(fb);
            model.addRow(new Object[]{
                fb.getReviewDate(),
                fb.getProductId() + " - " + fb.getProductName(),
                fb.getCustomerName(),
                fb.getRating() + " / 5",
                fb.getComment()
            });
        }
    }

    private void openSelectedReviewDetail() {
        int row = tblReviews.getSelectedRow();
        if (row < 0 || row >= displayedReviews.size()) {
            UiThemeUtils.showStyledDialog(this,
                    "Seleccione una resena de la tabla para leerla completa.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        new FrmReviewDetail(this, true, displayedReviews.get(row)).setVisible(true);
    }

    private void goBack() {
        if (parentFrame != null) {
            parentFrame.setVisible(true);
        }
        dispose();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        pnlForm = new javax.swing.JPanel();
        lblProduct = new javax.swing.JLabel();
        cmbProducts = new javax.swing.JComboBox<>();
        lblRating = new javax.swing.JLabel();
        cmbRating = new javax.swing.JComboBox<>();
        lblComment = new javax.swing.JLabel();
        jScrollPaneComment = new javax.swing.JScrollPane();
        txtComment = new javax.swing.JTextArea();
        btnSubmitReview = new javax.swing.JButton();
        btnViewReview = new javax.swing.JButton();
        jScrollPaneTable = new javax.swing.JScrollPane();
        tblReviews = new javax.swing.JTable();
        menuBar = new javax.swing.JMenuBar();
        menuNav = new javax.swing.JMenu();
        mniBack = new javax.swing.JMenuItem();
        mniLogout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Resenas y Comentarios de Productos - Jorge Enriquez");

        pnlHeader.setBackground(new java.awt.Color(109, 25, 36));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Opiniones y Resenas de Calzado y Accesorios");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitle)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTitle)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pnlForm.setBackground(new java.awt.Color(255, 255, 255));

        lblProduct.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblProduct.setText("Seleccione el Producto o Accesorio:");

        lblRating.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblRating.setText("Calificacion (1 a 5 Estrellas):");

        cmbRating.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "5 - Excelente", "4 - Muy Bueno", "3 - Bueno", "2 - Regular", "1 - Malo" }));

        lblComment.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblComment.setText("Su Comentario sobre el Producto:");

        txtComment.setColumns(20);
        txtComment.setLineWrap(true);
        txtComment.setRows(3);
        txtComment.setWrapStyleWord(true);
        jScrollPaneComment.setViewportView(txtComment);

        btnSubmitReview.setBackground(new java.awt.Color(109, 25, 36));
        btnSubmitReview.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSubmitReview.setForeground(new java.awt.Color(255, 255, 255));
        btnSubmitReview.setText("Publicar Resena");
        btnSubmitReview.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitReviewActionPerformed(evt);
            }
        });

        btnViewReview.setBackground(new java.awt.Color(196, 152, 59));
        btnViewReview.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnViewReview.setForeground(new java.awt.Color(58, 42, 40));
        btnViewReview.setText("Ver Resena Seleccionada");
        btnViewReview.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewReviewActionPerformed(evt);
            }
        });

        tblReviews.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "Fecha", "Producto", "Cliente", "Calificacion", "Comentario"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneTable.setViewportView(tblReviews);

        javax.swing.GroupLayout pnlFormLayout = new javax.swing.GroupLayout(pnlForm);
        pnlForm.setLayout(pnlFormLayout);
        pnlFormLayout.setHorizontalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPaneTable, javax.swing.GroupLayout.DEFAULT_SIZE, 680, Short.MAX_VALUE)
                    .addComponent(jScrollPaneComment)
                    .addGroup(pnlFormLayout.createSequentialGroup()
                        .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblComment)
                            .addGroup(pnlFormLayout.createSequentialGroup()
                                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblProduct)
                                    .addComponent(cmbProducts, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(24, 24, 24)
                                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblRating)
                                    .addComponent(cmbRating, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlFormLayout.createSequentialGroup()
                        .addComponent(btnViewReview, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSubmitReview, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        pnlFormLayout.setVerticalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblProduct)
                    .addComponent(lblRating))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbProducts, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbRating, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(lblComment)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPaneComment, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSubmitReview, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnViewReview, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addComponent(jScrollPaneTable, javax.swing.GroupLayout.DEFAULT_SIZE, 210, Short.MAX_VALUE)
                .addGap(18, 18, 18))
        );

        menuNav.setText("Navegacion");

        mniBack.setText("Volver al Panel Principal");
        mniBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniBackActionPerformed(evt);
            }
        });
        menuNav.add(mniBack);

        mniLogout.setText("Cerrar Sesion");
        mniLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniLogoutActionPerformed(evt);
            }
        });
        menuNav.add(mniLogout);

        menuBar.add(menuNav);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(pnlForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSubmitReviewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitReviewActionPerformed
        if (cmbProducts.getSelectedItem() == null) {
            return;
        }
        String comment = txtComment.getText().trim();
        if (comment.isEmpty()) {
            UiThemeUtils.showStyledDialog(this, "Por favor escriba un comentario sobre el producto.", "Validacion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String selected = cmbProducts.getSelectedItem().toString();
        String prodId = selected.split(" - ", 2)[0];
        int rating = 5 - cmbRating.getSelectedIndex();

        String custName = customer != null ? customer.getName() : "Cliente";
        int custCode = customer != null ? customer.getCustomerCode() : 0;

        try {
            controller.getInventoryController().addCustomerFeedback(custCode, custName, prodId, rating, comment);
            txtComment.setText("");
            loadReviewsTable();
            UiThemeUtils.showStyledDialog(this, "Gracias por su resena. Se guardo en MongoDB correctamente.", "Resena Publicada", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            UiThemeUtils.showStyledDialog(this, ex.getMessage(), "Validacion", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnSubmitReviewActionPerformed

    private void btnViewReviewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewReviewActionPerformed
        openSelectedReviewDetail();
    }//GEN-LAST:event_btnViewReviewActionPerformed

    private void mniBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniBackActionPerformed
        goBack();
    }//GEN-LAST:event_mniBackActionPerformed

    private void mniLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLogoutActionPerformed
        new FrmLogin().setVisible(true);
        if (parentFrame != null) {
            parentFrame.dispose();
        }
        dispose();
    }//GEN-LAST:event_mniLogoutActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSubmitReview;
    private javax.swing.JButton btnViewReview;
    private javax.swing.JComboBox<String> cmbProducts;
    private javax.swing.JComboBox<String> cmbRating;
    private javax.swing.JScrollPane jScrollPaneComment;
    private javax.swing.JScrollPane jScrollPaneTable;
    private javax.swing.JLabel lblComment;
    private javax.swing.JLabel lblProduct;
    private javax.swing.JLabel lblRating;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuNav;
    private javax.swing.JMenuItem mniBack;
    private javax.swing.JMenuItem mniLogout;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JTable tblReviews;
    private javax.swing.JTextArea txtComment;
    // End of variables declaration//GEN-END:variables
}