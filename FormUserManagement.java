
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Farras
 */
public final class FormUserManagement extends javax.swing.JFrame {
  
    /**
     * Creates new form FormUserManagement
     */
   
   public FormUserManagement() {
    initComponents();
    load_tb_user(); 
}

/**
 * Memuat data user ke dalam tb_user, dengan filter opsional.
 */
public void load_tb_user() {
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("Username"); 
    model.addColumn("Role");
    model.addColumn("Status");

    // Hanya ambil user dengan status 'pending' (sesuai ENUM database Anda)
    String sql = "SELECT username, role, status FROM users WHERE status = 'pending'";
    
    try (Connection conn = KoneksiLogin.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet res = stmt.executeQuery(sql)) {

        while (res.next()) {
            model.addRow(new Object[]{
                res.getString("username"),
                res.getString("role"),
                res.getString("status")
            });
        }
        tb_akun.setModel(model);

    } catch (SQLException e) {
        // Ganti dengan class koneksi Anda jika bukan KoneksiLogin
        JOptionPane.showMessageDialog(null, "Error load data user: " + e.getMessage());
    }
}

// Tambahkan listener untuk ComboBox (misal namanya filterStatus)

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tb_akun = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        bt_setujui_akun = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tb_akun.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tb_akun.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tb_akunMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tb_akun);

        jLabel1.setText("Request Pembuatan Akun");

        bt_setujui_akun.setText("Setujui Permintaan");
        bt_setujui_akun.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_setujui_akunActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(134, 134, 134))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(bt_setujui_akun))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(bt_setujui_akun)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tb_akunMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tb_akunMouseClicked
        // TODO add your handling code here:
 
    }//GEN-LAST:event_tb_akunMouseClicked

    private void bt_setujui_akunActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_setujui_akunActionPerformed
       int row = 0;
        // TODO add your handling code here:
        
    
    
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Pilih akun yang ingin disetujui dari tabel.");
        return;
    }
    
    // Ambil Username dari kolom pertama (indeks 0)
    String usernameTarget = tb_akun.getValueAt(row, 0).toString(); 
    
    // Query UPDATE: pastikan menggunakan 'status' dan nilai 'approved' (huruf kecil)
    String sql = "UPDATE users SET status = 'approved' WHERE username = ?";

    try (Connection conn = KoneksiLogin.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, usernameTarget);
        int rowsAffected = pstmt.executeUpdate();
        
        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Akun '" + usernameTarget + "' berhasil disetujui.");
            load_tb_user(); // Muat ulang tabel
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyetujui akun.");
        }
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_bt_setujui_akunActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormUserManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormUserManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormUserManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormUserManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormUserManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_setujui_akun;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tb_akun;
    // End of variables declaration//GEN-END:variables
}
