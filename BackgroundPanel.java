import java.awt.AlphaComposite; // PENTING: Untuk mengatur transparansi
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class BackgroundPanel extends JPanel {

    private Image imageAwan;

    public BackgroundPanel() {
        // Memuat gambar dari folder resources (PATH TETAP SESUAI PERMINTAAN)
        try {
            imageAwan = new ImageIcon(getClass().getResource("/cloud-with-ai-generated-free-png.png")).getImage();
        } catch (Exception e) {
            System.out.println("Gambar tidak ketemu: " + e.getMessage());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        // Agar gambar dan gradien lebih halus
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // 1. GAMBAR GRADIEN BIRU (LAPISAN PALING BAWAH)
        Color color1 = new Color(137, 207, 240); // Biru Langit
        Color color2 = new Color(50, 150, 220);  // Biru Laut
        GradientPaint gp = new GradientPaint(0, 0, color1, 0, height, color2);
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, width, height);

        // 2. GAMBAR 5 AWAN KECIL TRANSPARAN (LAPISAN ATAS)
        if (imageAwan != null) {
            
            // --- ATUR OPACITY (TRANSPARANSI) ---
            // Nilai 0.0f (hilang) sampai 1.0f (jelas). 
            // Kita pakai 0.4f (40% terlihat) biar samar.
            float opacity = 0.4f; 
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacity));

            // --- ATUR UKURAN AWAN KECIL ---
            int awanW = 180; // Lebar awan (diperkecil)
            int awanH = 100; // Tinggi awan (diperkecil)

            // --- GAMBAR 5 AWAN DI POSISI BERBEDA ---
            // Kita pakai hitungan matematika sedikit biar posisinya menyesuaikan layar
            
            // Awan 1: Kiri Atas
            g2d.drawImage(imageAwan, 50, 30, awanW, awanH, this);
            
            // Awan 2: Kanan Atas
            g2d.drawImage(imageAwan, width - 250, 50, awanW, awanH, this);
            
            // Awan 3: Tengah agak Kiri
            g2d.drawImage(imageAwan, 100, (height / 2) - 50, awanW, awanH, this);
            
            // Awan 4: Kanan Bawah
            g2d.drawImage(imageAwan, width - 200, height - 150, awanW, awanH, this);
            
            // Awan 5: Tengah Bawah (agak besar sedikit biar variasi)
            g2d.drawImage(imageAwan, (width / 2) - 90, height - 100, awanW + 50, awanH + 30, this);
            
            // Reset opacity kembali normal (agar komponen lain tidak ikut transparan jika ada)
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
        }
    }
}