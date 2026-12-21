package MansioZombi;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class PanelFondoAcciones extends JPanel {
    
    private final Image fondo;

    public PanelFondoAcciones(String ruta) { //El codigo que usa la ruta que yo le paso para encontrar y cargar la imagen
        fondo = new ImageIcon(getClass().getResource(ruta)).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(fondo, 0, 0, getWidth(), getHeight(), this);
    }
    
}