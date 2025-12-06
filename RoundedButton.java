import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JButton;

public class RoundedButton extends JButton {

    public RoundedButton() {
        setContentAreaFilled(false);
        setFocusPainted(false); // Hilangkan garis fokus jelek
        setBorderPainted(false); // Hilangkan border default
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Ambil warna dari settingan background tombol
        g2.setColor(getBackground());
        // Gambar tombol bulat
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
        
        g2.dispose();
        super.paintComponent(g); // Gambar tulisan "Login"
    }
}