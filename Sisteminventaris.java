import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Sisteminventaris {

    private static final String URL = "jdbc:mysql://localhost:3306/sisteminventaris";
    private static final String USER = "root";
    private static final String PASSWORD = ""; 

    // HAPUS: private static Connection conn;

    // Method sekarang mengembalikan koneksi baru setiap kali dipanggil
    public static Connection getConnection() throws SQLException { // <--- Tambahkan throws SQLException
        // 1. Muat Driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver MySQL tidak ditemukan: " + e.getMessage());
        }

        // 2. Buat Koneksi Baru dan Kembalikan
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        // System.out.println("Koneksi berhasil!"); // Opsional
        return conn;
    }
}