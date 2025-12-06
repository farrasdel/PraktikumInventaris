
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

/* Ini panel kustom untuk kotak tengah: sudut membulat dan agak transparan */
public class RoundedPanel extends JPanel {

    public RoundedPanel() {
        // Membuat panel ini transparan agar warna background di baliknya terlihat
        setOpaque(false); 
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        // Agar sudut membulatnya halus (tidak bergerigi)
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Warna Putih dengan Transparansi (Alpha 150 dari 255)
        g2d.setColor(new Color(255, 255, 255, 150)); 
        
        // Menggambar kotak dengan sudut membulat (kurang lebih 30 pixel lengkungannya)
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
    }
}