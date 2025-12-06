import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;//sql
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement; 
import java.sql.ResultSet; 
import javax.swing.JOptionPane; // pop up feedback ke user

// jendela utama yang dijalan (gui yang mu ncul)
public class Barang extends JFrame {

  

        public static void main(String[] args) { // <-- Main method di dalam inner class
         try {
            
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Barang.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
 
        SwingUtilities.invokeLater(() -> {
            new Barang();
        });
        }
   

   public Barang() {
        // 1. Bangun komponen GUI di memori
        initComponents();
        
        // 2. Tampilkan jendela GUI ke layar
        this.setVisible(true); 
        this.setLocationRelativeTo(null); 
        
        // 3. BARU muat data dari database
        load_table();
        
        // 4. Kosongkan form setelah semua siap
        kosongkan();

        // 5. Tambahkan listener
        tb_barang.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tb_barangMouseClicked(evt);
            }
        });
        
        aturStatusTombol(false); 
    }

    
    private void load_table() {
    DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Kode Barang");
        model.addColumn("Nama Barang");
        model.addColumn("Harga");
        model.addColumn("Stok");
        model.addColumn("Keterangan");

        String sql = "SELECT * FROM barang";

       
        // Semua yang ada di dalam () akan ditutup otomatis
        try (Connection conn = Sisteminventaris.getConnection();
             Statement stm = conn.createStatement();
             ResultSet res = stm.executeQuery(sql)) {

            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("kode_barang"),
                    res.getString("nama_barang"),
                    res.getInt("harga"),
                    res.getInt("stok"),
                    res.getString("keterangan")
                });
            }
            tb_barang.setModel(model);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error load table: " + e.getMessage());
        }
}

    private void kosongkan() {
    System.out.println("KOSONGKAN JALAN!");
    kode_barang.setText("");
    nama_barang.setText("");
    harga.setText("");
    stok.setText("");
    keterangan.setText("");
}


    
private void aturStatusTombol(boolean dataDipilih) {
    if (dataDipilih) {
        // Logika saat baris tabel di-klik
        bt_tambah.setEnabled(false); // Matikan tombol Tambah
        bt_simpanperubahan.setEnabled(true); // Nyalakan tombol Simpan
        bt_hapus.setEnabled(true); // Nyalakan tombol Hapus
    } else {
        // Logika saat form kosong (awal atau setelah 'Bersihkan')
        bt_tambah.setEnabled(true);
        bt_simpanperubahan.setEnabled(false);
        bt_hapus.setEnabled(false);
    }
    
    // Tombol ini selalu aktif
    bt_bersihkan.setEnabled(true);
    bt_logout.setEnabled(true);
}

// Di Barang.java
// Method baru di dalam class Barang
    public void cekAkses() {
    // Ambil peran (role) pengguna yang sedang login
    String role = SessionManager.getRole(); 
    
    // Default: Asumsikan admin atau role tidak valid (aktifkan semua)
    bt_tambah.setVisible(true); // Tampilkan/Aktifkan semua CRUD
    bt_simpanperubahan.setVisible(true);
    bt_hapus.setVisible(true);
    jButton2.setVisible(true); // Tombol Request User
    
    // Jika role adalah "user", SEMBUNYIKAN atau nonaktifkan tombol CRUD dan tombol Admin
    if (role != null && role.equalsIgnoreCase("user")) {
        
        // Sembunyikan tombol CRUD (ini lebih baik daripada hanya menonaktifkan)
        bt_tambah.setVisible(false);
        bt_simpanperubahan.setVisible(false);
        bt_hapus.setVisible(false);
        
        // Sembunyikan Tombol Admin (Request User)
        jButton2.setVisible(false); 
        
        // Opsional: Nonaktifkan field input data barang agar user tidak bisa mengubah data
        kode_barang.setEditable(false);
        nama_barang.setEditable(false);
        harga.setEditable(false);
        stok.setEditable(false);
        keterangan.setEditable(false);
        
    } else if (role != null && role.equalsIgnoreCase("admin")) {
        // Jika Admin, pastikan semua input bisa diedit
        kode_barang.setEditable(true);
        nama_barang.setEditable(true);
        harga.setEditable(true);
        stok.setEditable(true);
        keterangan.setEditable(true);
        // jButton2 (Request User) tetap terlihat
    }
}

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        keterangan = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        kode_barang = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        bt_tambah = new javax.swing.JButton();
        bt_simpanperubahan = new javax.swing.JButton();
        bt_hapus = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        bt_logout = new javax.swing.JButton();
        nama_barang = new javax.swing.JTextField();
        bt_bersihkan = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        harga = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        stok = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tb_barang = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        keterangan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                keteranganActionPerformed(evt);
            }
        });

        jLabel7.setText("Stok Barang");

        kode_barang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kode_barangActionPerformed(evt);
            }
        });

        jLabel8.setText("Keterangan");

        bt_tambah.setText("Tambah");
        bt_tambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_tambahActionPerformed(evt);
            }
        });

        bt_simpanperubahan.setBackground(new java.awt.Color(255, 255, 255));
        bt_simpanperubahan.setText("Simpan Perubahan");
        bt_simpanperubahan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_simpanperubahanActionPerformed(evt);
            }
        });

        bt_hapus.setText("Hapus");
        bt_hapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_hapusActionPerformed(evt);
            }
        });

        jLabel1.setText("INVENTARIS PT- L2 BERCAHAYA ABADI");

        bt_logout.setBackground(new java.awt.Color(255, 0, 0));
        bt_logout.setForeground(new java.awt.Color(255, 0, 0));
        bt_logout.setText("Exit");
        bt_logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_logoutActionPerformed(evt);
            }
        });

        nama_barang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nama_barangActionPerformed(evt);
            }
        });

        bt_bersihkan.setText("Bersihkan");
        bt_bersihkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_bersihkanActionPerformed(evt);
            }
        });

        jLabel3.setText("Nama Barang");

        harga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hargaActionPerformed(evt);
            }
        });

        jLabel2.setText("Kode Barang");

        stok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                stokActionPerformed(evt);
            }
        });

        jLabel4.setText("Harga Barang");

        tb_barang.setModel(new javax.swing.table.DefaultTableModel(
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
        tb_barang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tb_barangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tb_barang);

        jButton2.setText("Request User");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(290, 290, 290)
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(bt_logout, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel3)
                                .addComponent(jLabel2)
                                .addComponent(jLabel4)
                                .addComponent(bt_tambah)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel7))))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(bt_bersihkan, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(bt_simpanperubahan, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                    .addGap(21, 21, 21)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(kode_barang, javax.swing.GroupLayout.DEFAULT_SIZE, 152, Short.MAX_VALUE)
                                        .addComponent(nama_barang)
                                        .addComponent(harga)
                                        .addComponent(stok)
                                        .addComponent(keterangan))))))
                    .addComponent(bt_hapus))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 609, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(80, 80, 80)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(kode_barang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(nama_barang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(harga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(stok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(19, 19, 19)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(keterangan, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(bt_tambah)
                            .addComponent(bt_simpanperubahan))
                        .addGap(18, 18, 18)
                        .addComponent(bt_hapus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 13, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bt_logout)
                    .addComponent(bt_bersihkan)
                    .addComponent(jButton2))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_tambahActionPerformed
        // TODO add your handling code here:
        try {
        // SQL untuk INSERT data
        String sql = "INSERT INTO barang (kode_barang, nama_barang, harga, stok, keterangan) VALUES (?,?,?,?,?)";
        
        Connection conn = Sisteminventaris.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        
        // Set nilai parameter dari JTextFields
        pstmt.setString(1, kode_barang.getText());
        pstmt.setString(2, nama_barang.getText());
        pstmt.setInt(3, Integer.parseInt(harga.getText())); // Konversi harga ke integer
        pstmt.setInt(4, Integer.parseInt(stok.getText()));    // Konversi stok ke integer
        pstmt.setString(5, keterangan.getText());
        
        // Eksekusi query
        pstmt.executeUpdate();
        
        JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan!");
        
        // Muat ulang data tabel dan kosongkan form
        load_table();
        kosongkan();
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error saat menambahkan data: " + e.getMessage());
    } catch (NumberFormatException e) {
        // Tangani jika input harga atau stok bukan angka
        JOptionPane.showMessageDialog(null, "Error: Harga dan Stok harus berupa angka!");
    }
    }//GEN-LAST:event_bt_tambahActionPerformed

    private void bt_simpanperubahanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_simpanperubahanActionPerformed
        // TODO add your handling code here:
        try {
        // SQL untuk UPDATE data berdasarkan kode_barang
        String sql = "UPDATE barang SET nama_barang = ?, harga = ?, stok = ?, keterangan = ? WHERE kode_barang = ?";
        
        Connection conn = Sisteminventaris.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        
        // Set nilai parameter
        pstmt.setString(1, nama_barang.getText());
        pstmt.setInt(2, Integer.parseInt(harga.getText()));
        pstmt.setInt(3, Integer.parseInt(stok.getText()));
        pstmt.setString(4, keterangan.getText());
        pstmt.setString(5, kode_barang.getText()); // Ini untuk klausa WHERE
        
        // Eksekusi query
        pstmt.executeUpdate();
        
        JOptionPane.showMessageDialog(null, "Data berhasil diperbarui!");
        
        load_table();
        kosongkan();
        aturStatusTombol(false); // Kembalikan status tombol ke awal
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error saat memperbarui data: " + e.getMessage());
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Error: Harga dan Stok harus berupa angka!");
    }
    }//GEN-LAST:event_bt_simpanperubahanActionPerformed

    private void bt_hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_hapusActionPerformed
        // TODO add your handling code here:
        try {
        // Konfirmasi sebelum menghapus
        int confirm = JOptionPane.showConfirmDialog(null, 
            "Apakah Anda yakin ingin menghapus data ini?", "Konfirmasi Hapus", 
            JOptionPane.YES_NO_OPTION);

        // Jika pengguna mengklik "Yes"
        if (confirm == JOptionPane.YES_OPTION) {
            // SQL untuk DELETE data berdasarkan kode_barang
            String sql = "DELETE FROM barang WHERE kode_barang = ?";
            
            Connection conn = Sisteminventaris.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            // Set parameter untuk klausa WHERE
            pstmt.setString(1, kode_barang.getText());
            
            // Eksekusi query
            pstmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
            
            load_table();
            kosongkan();
            aturStatusTombol(false); // Kembalikan status tombol ke awal
        }
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error saat menghapus data: " + e.getMessage());
    }
    }//GEN-LAST:event_bt_hapusActionPerformed

    private void bt_bersihkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_bersihkanActionPerformed
        // TODO add your handling code here:
        kosongkan();
    aturStatusTombol(false); // Reset tombol Tambah jadi aktif, Simpan/Hapus jadi mati
    }//GEN-LAST:event_bt_bersihkanActionPerformed

    private void bt_logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_logoutActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin logout?", "Logout", JOptionPane.YES_NO_OPTION);
    if(confirm == JOptionPane.YES_OPTION){
        // Jika Anda punya form login, buka kembali di sini
        new FormLogin().setVisible(true);
        this.dispose(); // Tutup form barang
    }//GEN-LAST:event_bt_logoutActionPerformed

    private void kode_barangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kode_barangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_kode_barangActionPerformed

    private void nama_barangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nama_barangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nama_barangActionPerformed

    private void hargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hargaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_hargaActionPerformed

    private void stokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stokActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_stokActionPerformed

    private void keteranganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_keteranganActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_keteranganActionPerformed

    private void tb_barangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tb_barangMouseClicked
        // TODO add your handling code here:
        // Ambil baris yang diklik
        int row = tb_barang.getSelectedRow();
        
        // Pastikan ada baris yang dipilih
        if (row != -1) {
            // Ambil data dari tabel (kolom 0 s/d 4) dan masukkan ke Text Field
            kode_barang.setText(tb_barang.getValueAt(row, 0).toString());
            nama_barang.setText(tb_barang.getValueAt(row, 1).toString());
            harga.setText(tb_barang.getValueAt(row, 2).toString());
            stok.setText(tb_barang.getValueAt(row, 3).toString());
            keterangan.setText(tb_barang.getValueAt(row, 4).toString());
            
            // Aktifkan tombol edit/hapus
            aturStatusTombol(true); 
        }
    }//GEN-LAST:event_tb_barangMouseClicked


   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_bersihkan;
    private javax.swing.JButton bt_hapus;
    private javax.swing.JButton bt_logout;
    private javax.swing.JButton bt_simpanperubahan;
    private javax.swing.JButton bt_tambah;
    private javax.swing.JTextField harga;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField keterangan;
    private javax.swing.JTextField kode_barang;
    private javax.swing.JTextField nama_barang;
    private javax.swing.JTextField stok;
    private javax.swing.JTable tb_barang;
    // End of variables declaration//GEN-END:variables

