import javax.swing.border.AbstractBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

// Clase auxiliar que dibuja un borde con esquinas redondeadas.
// La usamos en los botones para darles ese aspecto más moderno
// en lugar del borde cuadrado que trae Swing por defecto.
public class RoundedBorder extends AbstractBorder {

    private final int radio;      // cuánto se redondean las esquinas
    private final Color color;    // color del fondo del botón

    public RoundedBorder(int radio, Color color) {
        this.radio = radio;
        this.color = color;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();
        // Antialiasing para que las esquinas se vean suaves
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        g2.fill(new RoundRectangle2D.Double(x, y, width - 1, height - 1, radio, radio));
        g2.dispose();
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(6, 16, 6, 16);
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
        insets.set(6, 16, 6, 16);
        return insets;
    }

    @Override
    public boolean isBorderOpaque() {
        return true;
    }
}
