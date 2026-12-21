package ec.edu.espe.JEQualityFootwear.view;

import ec.edu.espe.JEQualityFootwear.model.CustomerFeedback;
import ec.edu.espe.JEQualityFootwear.utils.UiThemeUtils;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;

public class FrmReviewDetail extends javax.swing.JDialog {

    private static final String[] RATING_LABELS = {
        "Malo", "Regular", "Bueno", "Muy Bueno", "Excelente"
    };

    public FrmReviewDetail(java.awt.Frame parent, boolean modal, CustomerFeedback feedback) {
        super(parent, modal);
        initComponents();
        applyTheme();
        loadFeedback(feedback);
        pack();
        setLocationRelativeTo(parent);
    }

    private void applyTheme() {
        getContentPane().setBackground(UiThemeUtils.CREAM_BG);
        pnlMeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiThemeUtils.GOLD_MAIN, 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        pnlComment.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UiThemeUtils.WINE_MAIN, 1),
                " Comentario Completo ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                UiThemeUtils.WINE_MAIN
        ));
        txtFullComment.setBackground(Color.WHITE);
        txtFullComment.setForeground(UiThemeUtils.TEXT_DARK);
        txtFullComment.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
    }

    private void loadFeedback(CustomerFeedback feedback) {
        if (feedback == null) {
            return;
        }
        int rating = Math.max(1, Math.min(5, feedback.getRating()));
        String stars = "★".repeat(rating) + "☆".repeat(5 - rating);
        String label = RATING_LABELS[rating - 1];

        setTitle("Detalle de Resena - " + feedback.getProductName());
        lblProductTitle.setText("[" + feedback.getProductId() + "]  " + feedback.getProductName());
        lblStars.setText(stars + "   (" + rating + " / 5 - " + label + ")");
        lblCustomer.setText("Cliente: " + feedback.getCustomerName());
        lblDate.setText("Fecha: " + (feedback.getReviewDate() != null ? feedback.getReviewDate() : "N/A"));
        lblCode.setText("Ref.: " + (feedback.getReviewId() != null ? feedback.getReviewId() : "-"));
        txtFullComment.setText(feedback.getComment() != null ? feedback.getComment() : "");
        txtFullComment.setCaretPosition(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblProductTitle = new javax.swing.JLabel();
        pnlMeta = new javax.swing.JPanel();
        lblStars = new javax.swing.JLabel();
        lblCustomer = new javax.swing.JLabel();
        lblDate = new javax.swing.JLabel();
        lblCode = new javax.swing.JLabel();
        pnlComment = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtFullComment = new javax.swing.JTextArea();
        btnClose = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Detalle de Resena - Jorge Enriquez");
        setResizable(false);

        pnlHeader.setBackground(new java.awt.Color(109, 25, 36));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("RESENA DE CLIENTE");

        lblProductTitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblProductTitle.setForeground(new java.awt.Color(238, 221, 182));
        lblProductTitle.setText("[COD] Producto");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addComponent(lblProductTitle))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblTitle)
                .addGap(2, 2, 2)
                .addComponent(lblProductTitle)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlMeta.setBackground(new java.awt.Color(255, 255, 255));

        lblStars.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        lblStars.setForeground(new java.awt.Color(196, 152, 59));
        lblStars.setText("★★★★★  (5 / 5 - Excelente)");

        lblCustomer.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCustomer.setForeground(new java.awt.Color(58, 42, 40));
        lblCustomer.setText("Cliente:");

        lblDate.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblDate.setForeground(new java.awt.Color(58, 42, 40));
        lblDate.setText("Fecha:");

        lblCode.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblCode.setForeground(new java.awt.Color(109, 25, 36));
        lblCode.setText("Ref.:");

        javax.swing.GroupLayout pnlMetaLayout = new javax.swing.GroupLayout(pnlMeta);
        pnlMeta.setLayout(pnlMetaLayout);
        pnlMetaLayout.setHorizontalGroup(
            pnlMetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMetaLayout.createSequentialGroup()
                .addGroup(pnlMetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblStars, javax.swing.GroupLayout.DEFAULT_SIZE, 440, Short.MAX_VALUE)
                    .addGroup(pnlMetaLayout.createSequentialGroup()
                        .addComponent(lblCustomer)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblCode))
                    .addGroup(pnlMetaLayout.createSequentialGroup()
                        .addComponent(lblDate)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlMetaLayout.setVerticalGroup(
            pnlMetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMetaLayout.createSequentialGroup()
                .addComponent(lblStars)
                .addGap(8, 8, 8)
                .addGroup(pnlMetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCustomer)
                    .addComponent(lblCode))
                .addGap(4, 4, 4)
                .addComponent(lblDate))
        );

        pnlComment.setBackground(new java.awt.Color(255, 255, 255));

        txtFullComment.setEditable(false);
        txtFullComment.setColumns(20);
        txtFullComment.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtFullComment.setLineWrap(true);
        txtFullComment.setRows(6);
        txtFullComment.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtFullComment);

        javax.swing.GroupLayout pnlCommentLayout = new javax.swing.GroupLayout(pnlComment);
        pnlComment.setLayout(pnlCommentLayout);
        pnlCommentLayout.setHorizontalGroup(
            pnlCommentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCommentLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jScrollPane1)
                .addGap(10, 10, 10))
        );
        pnlCommentLayout.setVerticalGroup(
            pnlCommentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCommentLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE)
                .addGap(10, 10, 10))
        );

        btnClose.setBackground(new java.awt.Color(109, 25, 36));
        btnClose.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClose.setForeground(new java.awt.Color(255, 255, 255));
        btnClose.setText("Cerrar");
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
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
                    .addComponent(pnlMeta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlComment, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(pnlMeta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(pnlComment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        dispose();
    }//GEN-LAST:event_btnCloseActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClose;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCode;
    private javax.swing.JLabel lblCustomer;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblProductTitle;
    private javax.swing.JLabel lblStars;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlComment;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlMeta;
    private javax.swing.JTextArea txtFullComment;
    // End of variables declaration//GEN-END:variables
}
