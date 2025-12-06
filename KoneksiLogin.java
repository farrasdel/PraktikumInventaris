import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiLogin {

    private static final String URL = "jdbc:mysql://localhost:3306/login"; // Database Login
    private static final String USER = "root";
    private static final String PASS = "";

    // HAPUS BARIS INI: private static Connection conn;

    // Method ini sekarang selalu membuat koneksi baru
    public static Connection getConnection() throws SQLException { // <-- Tambahkan throws SQLException
        
        // Cek Driver (Opsional di JDBC 4.0 ke atas, tapi bagus untuk keamanan)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver MySQL tidak ditemukan!");
            // Anda bisa melempar RuntimeException di sini jika driver benar-benar hilang
        }

        // BUAT KONEKSI BARU SETIAP SAAT
        Connection conn = DriverManager.getConnection(URL, USER, PASS);
        return conn;
    }
}