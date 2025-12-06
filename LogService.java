// LogService.java

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LogService {
    
    // Method statis untuk mencatat log
    public static void catatLog(String username, String role, String aktivitas) {
        String sql = "INSERT INTO log_aktivitas (username, role, aktivitas) VALUES (?, ?, ?)";
        try (Connection conn = KoneksiLogin.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            
            pst.setString(1, username);
            pst.setString(2, role);
            pst.setString(3, aktivitas);
            pst.executeUpdate();
            
        } catch (SQLException e) {
            // Tulis ke konsol, bukan pop-up, karena ini adalah proses latar belakang
            System.err.println("Gagal mencatat log: " + e.getMessage());
        }
    }
}
        // jTableBarang.setEnabled(false); 
   