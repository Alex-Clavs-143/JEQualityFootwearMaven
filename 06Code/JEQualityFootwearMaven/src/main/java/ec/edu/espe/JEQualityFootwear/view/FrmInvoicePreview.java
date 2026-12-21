package ec.edu.espe.JEQualityFootwear.view;

import java.awt.Color;
import java.awt.print.PrinterException;
import java.text.MessageFormat;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class FrmInvoicePreview extends javax.swing.JFrame {

    private final String invoiceNumber;

    public FrmInvoicePreview(JFrame parent, String invoiceNumber, String formattedReceipt) {
        this(parent, invoiceNumber, formattedReceipt, true);
    }

    public FrmInvoicePreview(JFrame parent, String invoiceNumber, String formattedReceipt, boolean printable) {
        this.invoiceNumber = invoiceNumber;
        initComponents();
        getContentPane().setBackground(new Color(248, 245, 242));
        txtInvoicePreview.setBackground(Color.WHITE);
        txtInvoicePreview.setForeground(new Color(35, 31, 32));
        txtInvoicePreview.setBorder(new CompoundBorder(
                new LineBorder(new Color(109, 25, 36), 1),
                new EmptyBorder(16, 20, 16, 20)
        ));
        txtInvoicePreview.setText(formattedReceipt);
        txtInvoicePreview.setCaretPosition(0);
        if (printable) {
            setTitle("Vista Previa de Factura - Jorge Enriquez");
            lblHeader.setText("VISTA PREVIA DE FACTURA  |  Nro. " + invoiceNumber);
            lblSubtitle.setText("Documento listo para impresion (Verifique los datos antes de imprimir)");
        } else {
            setTitle("Detalle de Factura - Jorge Enriquez");
            lblHeader.setText("DETALLE DE FACTURA  |  Nro. " + invoiceNumber);
            lblSubtitle.setText("Consulta de comprobante emitido (solo lectura)");
            btnPrintInvoice.setVisible(false);
            mniPrint.setVisible(false);
        }
        setLocationRelativeTo(parent);
    }

    private void printDocument() {
        try {
            java.awt.print.PrinterJob job = java.awt.print.PrinterJob.getPrinterJob();
            job.setJobName("Factura_" + invoiceNumber + "_JorgeEnriquez");
            MessageFormat header = new MessageFormat("CALZADO JORGE ENRIQUEZ - Factura " + invoiceNumber);
            MessageFormat footer = new MessageFormat("Pagina {0,number,integer}");
            job.setPrintable(txtInvoicePreview.getPrintable(header, footer));
            if (job.printDialog()) {
                job.print();
                JOptionPane.showMessageDialog(this, "Documento enviado a impresion correctamente.",
                        "Impresion Exitosa", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (PrinterException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo iniciar la impresion: " + ex.getMessage(),
                    "Error de Impresion", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtInvoicePreview = new javax.swing.JTextArea();
        btnPrintInvoice = new javax.swing.JButton();
        btnClosePreview = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        menuFile = new javax.swing.JMenu();
        mniPrint = new javax.swing.JMenuItem();
        mniClose = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Vista Previa de Factura - Jorge Enriquez");

        pnlTop.setBackground(new java.awt.Color(107, 20, 26));

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("VISTA PREVIA DE FACTURA");

        javax.swing.GroupLayout pnlTopLayout = new javax.swing.GroupLayout(pnlTop);
        pnlTop.setLayout(pnlTopLayout);
        pnlTopLayout.setHorizontalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblHeader)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlTopLayout.setVerticalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblHeader)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(107, 20, 26));
        lblSubtitle.setText("Documento listo para impresion (Verifique los datos antes de imprimir)");

        txtInvoicePreview.setEditable(false);
        txtInvoicePreview.setColumns(20);
        txtInvoicePreview.setFont(new java.awt.Font("Consolas", 0, 13)); // NOI18N
        txtInvoicePreview.setRows(5);
        jScrollPane1.setViewportView(txtInvoicePreview);

        btnPrintInvoice.setBackground(new java.awt.Color(109, 25, 36));
        btnPrintInvoice.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPrintInvoice.setForeground(new java.awt.Color(255, 255, 255));
        btnPrintInvoice.setText("Imprimir Factura");
        btnPrintInvoice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintInvoiceActionPerformed(evt);
            }
        });

        btnClosePreview.setBackground(new java.awt.Color(248, 245, 242));
        btnClosePreview.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClosePreview.setForeground(new java.awt.Color(58, 42, 40));
        btnClosePreview.setText("Cerrar");
        btnClosePreview.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClosePreviewActionPerformed(evt);
            }
        });

        menuFile.setText("Archivo");

        mniPrint.setText("Imprimir Factura");
        mniPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniPrintActionPerformed(evt);
            }
        });
        menuFile.add(mniPrint);

        mniClose.setText("Cerrar Vista Previa");
        mniClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniCloseActionPerformed(evt);
            }
        });
        menuFile.add(mniClose);

        menuBar.add(menuFile);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlTop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSubtitle)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnClosePreview, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnPrintInvoice, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlTop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblSubtitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 430, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPrintInvoice, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClosePreview, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnPrintInvoiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintInvoiceActionPerformed
        printDocument();
    }//GEN-LAST:event_btnPrintInvoiceActionPerformed

    private void btnClosePreviewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClosePreviewActionPerformed
        dispose();
    }//GEN-LAST:event_btnClosePreviewActionPerformed

    private void mniPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniPrintActionPerformed
        printDocument();
    }//GEN-LAST:event_mniPrintActionPerformed

    private void mniCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniCloseActionPerformed
        dispose();
    }//GEN-LAST:event_mniCloseActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClosePreview;
    private javax.swing.JButton btnPrintInvoice;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuFile;
    private javax.swing.JMenuItem mniClose;
    private javax.swing.JMenuItem mniPrint;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JTextArea txtInvoicePreview;
    // End of variables declaration//GEN-END:variables
}