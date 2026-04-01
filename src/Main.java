import javax.swing.SwingUtilities;

// Punto de entrada de la aplicación.
// Solo abrimos el LoginFrame en el hilo de la interfaz gráfica (EDT).
// Nada más, nada menos — simple y directo.
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
