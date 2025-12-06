import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JTextField;
import javax.swing.BorderFactory;

public class RoundedTextField extends JTextField {

    public RoundedTextField() {
        setOpaque(false); // Transparan agar kita bisa gambar bentuk sendiri
        // Memberi jarak teks dari pinggir (Padding: Atas, Kiri, Bawah, Kanan)
        setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15)); 
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Warna Background Putih
        g2.setColor(Color.WHITE);
        // Menggambar bentuk kapsul (sudut melengkung 30px)
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
        
        g2.dispose();
        super.paintComponent(g); // Gambar teksnya
    }
}