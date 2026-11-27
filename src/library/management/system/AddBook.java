package library.management.system;

import javax.swing.JOptionPane;
import java.sql.*;

public class AddBook extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger
            = java.util.logging.Logger.getLogger(AddBook.class.getName());

    private Home home;

    public AddBook(Home home) {
        initComponents();

        this.home = home;

        txtid.setEditable(false);
        loadNextBookId();
    }

    private void loadNextBookId() {
        String sql = "SELECT COALESCE(MAX(id), 0) + 1 AS next_id FROM book";

        try (Connection con = Connect.Connection(); PreparedStatement pat = con.prepareStatement(sql); ResultSet rs = pat.executeQuery()) {

            if (rs.next()) {
                txtid.setText(String.valueOf(rs.getInt("next_id")));
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Unable to load Book ID: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtid = new javax.swing.JTextField();
        txtname = new javax.swing.JTextField();
        txtpublisher = new javax.swing.JTextField();
        txtprice = new javax.swing.JTextField();
        txtyear = new javax.swing.JTextField();
        txtsave = new javax.swing.JButton();
        btnclose = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/bookicon.png"))); // NOI18N
        jLabel1.setText("  Add Book Details");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, 467, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Book ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 250, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Book name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 310, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Publisher");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 370, -1, 24));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Price");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 430, 65, 24));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Publisher Year");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 490, -1, -1));

        txtid.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        getContentPane().add(txtid, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 250, 220, 30));

        txtname.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtname.addActionListener(this::txtnameActionPerformed);
        getContentPane().add(txtname, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 310, 220, 30));

        txtpublisher.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        getContentPane().add(txtpublisher, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 370, 220, 30));

        txtprice.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        getContentPane().add(txtprice, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 430, 220, 30));

        txtyear.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtyear.addActionListener(this::txtyearActionPerformed);
        getContentPane().add(txtyear, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 490, 220, 30));

        txtsave.setBackground(new java.awt.Color(255, 102, 102));
        txtsave.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtsave.setForeground(new java.awt.Color(255, 255, 255));
        txtsave.setText("Save");
        txtsave.addActionListener(this::txtsaveActionPerformed);
        getContentPane().add(txtsave, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 570, 100, 40));

        btnclose.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/close icon.png"))); // NOI18N
        btnclose.addActionListener(this::btncloseActionPerformed);
        getContentPane().add(btnclose, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 0, 50, 50));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/img1.png"))); // NOI18N
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-170, -40, 1110, 760));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtyearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtyearActionPerformed

    }//GEN-LAST:event_txtyearActionPerformed

    private void txtnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnameActionPerformed

    private void txtsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsaveActionPerformed
        if (txtname.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required");
            txtname.requestFocus();

        } else if (txtpublisher.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required");
            txtpublisher.requestFocus();

        } else if (txtprice.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required");
            txtprice.requestFocus();

        } else if (txtyear.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required");
            txtyear.requestFocus();

        } else {

            String sql = "INSERT INTO book "
                    + "(name, publisher, price, year, status) "
                    + "VALUES (?, ?, ?, ?, ?)";

            try (Connection con = Connect.Connection(); PreparedStatement pat = con.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS)) {

                pat.setString(1, txtname.getText().trim());
                pat.setString(2, txtpublisher.getText().trim());
                pat.setString(3, txtprice.getText().trim());
                pat.setString(4, txtyear.getText().trim());
                pat.setString(5, "Available");

                pat.executeUpdate();

                int bookId;

                try (ResultSet rs = pat.getGeneratedKeys()) {
                    if (rs.next()) {
                        bookId = rs.getInt(1);
                    } else {
                        throw new SQLException("Book ID generation failed.");
                    }
                }

                // Refresh Home dashboard
                if (home != null) {
                    home.loadDashboardData();
                }

                JOptionPane.showMessageDialog(this,
                        "Book Added Successfully!\n"
                        + "Book ID: " + bookId);

                txtname.setText("");
                txtpublisher.setText("");
                txtprice.setText("");
                txtyear.setText("");

                loadNextBookId();

            } catch (SQLException ex) {

                JOptionPane.showMessageDialog(this,
                        "Error saving book: " + ex.getMessage());
            }
        }


    }//GEN-LAST:event_txtsaveActionPerformed

    private void btncloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncloseActionPerformed
        dispose();
    }//GEN-LAST:event_btncloseActionPerformed

    public static void main(String args[]) {

        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold> /
        java.awt.EventQueue.invokeLater(()
                -> new AddBook(null).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnclose;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtname;
    private javax.swing.JTextField txtprice;
    private javax.swing.JTextField txtpublisher;
    private javax.swing.JButton txtsave;
    private javax.swing.JTextField txtyear;
    // End of variables declaration//GEN-END:variables
}
