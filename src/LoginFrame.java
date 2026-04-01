import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

// Ventana de inicio de sesión — es la primera pantalla que ve el usuario.
// Desde aquí puede ingresar al sistema o ir a registrarse si aún no tiene cuenta.
public class LoginFrame extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;

    // Paleta de colores del sistema — la centralizamos aquí para que todos los
    // frames la usen y el diseño sea consistente en toda la aplicación.
    static final Color VERDE       = new Color(76, 175, 80);
    static final Color VERDE_OSC   = new Color(56, 142, 60);
    static final Color FONDO       = new Color(236, 240, 241);
    static final Color BLANCO      = Color.WHITE;
    static final Color TEXTO_OSC   = new Color(80, 80, 80);
    static final Color TEXTO_GRIS  = new Color(150, 150, 150);
    static final Color BORDE_CAMPO = new Color(200, 200, 200);

    public LoginFrame() {
        setTitle("Login");
        setSize(750, 460);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centrar en pantalla
        setResizable(false);

        // Contenedor principal con fondo gris claro
        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBackground(FONDO);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(FONDO);

        // La "tarjeta" blanca con borde sutil que contiene todo
        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(660, 390));
        card.setBorder(new LineBorder(new Color(210, 210, 210), 1, true));

        // ---- Franja verde izquierda ----
        // Solo muestra "Bienvenido" y el botón para ir a registrarse
        JPanel franjaVerde = new JPanel(new GridBagLayout());
        franjaVerde.setBackground(VERDE);
        franjaVerde.setPreferredSize(new Dimension(230, 390));

        GridBagConstraints gv = new GridBagConstraints();
        gv.gridx = 0;
        gv.fill  = GridBagConstraints.HORIZONTAL;

        JLabel lblBienvenido = new JLabel("Bienvenido", SwingConstants.CENTER);
        lblBienvenido.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblBienvenido.setForeground(BLANCO);
        gv.gridy  = 0;
        gv.insets = new Insets(0, 20, 30, 20);
        franjaVerde.add(lblBienvenido, gv);

        JButton btnRegistrarse = new JButton("Registrarse");
        btnRegistrarse.setBackground(BLANCO);
        btnRegistrarse.setForeground(VERDE_OSC);
        btnRegistrarse.setFocusPainted(false);
        btnRegistrarse.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRegistrarse.setBorder(new LineBorder(BLANCO, 2, true));
        btnRegistrarse.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRegistrarse.setPreferredSize(new Dimension(140, 38));
        gv.gridy  = 1;
        gv.insets = new Insets(10, 30, 10, 30);
        franjaVerde.add(btnRegistrarse, gv);

        card.add(franjaVerde, BorderLayout.WEST);

        // ---- Formulario derecho ----
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(BLANCO);
        formPanel.setBorder(new EmptyBorder(40, 45, 40, 45));

        GridBagConstraints g = new GridBagConstraints();
        g.fill  = GridBagConstraints.HORIZONTAL;
        g.gridx = 0;

        JLabel titulo = new JLabel("Login");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titulo.setForeground(TEXTO_OSC);
        g.gridy  = 0;
        g.insets = new Insets(0, 0, 25, 0);
        formPanel.add(titulo, g);

        // Campo de usuario con placeholder visual
        txtUser = new JTextField();
        estilizarCampo(txtUser, "Usuario");
        g.gridy  = 1;
        g.insets = new Insets(0, 0, 14, 0);
        formPanel.add(txtUser, g);

        // Campo de contraseña — el texto queda oculto gracias a JPasswordField
        txtPass = new JPasswordField();
        estilizarCampo(txtPass, "Contraseña");
        g.gridy  = 2;
        g.insets = new Insets(0, 0, 22, 0);
        formPanel.add(txtPass, g);

        JButton btnEntrar = new JButton("Iniciar Sesión");
        estilizarBoton(btnEntrar);
        g.gridy  = 3;
        g.insets = new Insets(0, 0, 14, 0);
        formPanel.add(btnEntrar, g);

        card.add(formPanel, BorderLayout.CENTER);
        wrapper.add(card);
        contenedor.add(wrapper, BorderLayout.CENTER);
        add(contenedor);

        // ---- Lógica del botón Iniciar Sesión ----
        btnEntrar.addActionListener(e -> {
            String user = txtUser.getText().trim();
            String pass = new String(txtPass.getPassword()).trim();

            // Si algún campo sigue vacío o con el placeholder, avisamos
            boolean userVacio = user.isEmpty() || user.equals("Usuario");
            boolean passVacio = pass.isEmpty() || pass.equals("Contraseña");

            if (userVacio || passVacio) {
                mostrarError(this, "Debe ingresar su usuario y contraseña.\nSi no está registrado debe registrarse.");
                return;
            }

            // Verificamos credenciales contra la lista en memoria
            if (GestorUsuarios.getInstancia().verificarLogin(user, pass)) {
                dispose();
                new PrincipalFrame().setVisible(true);
            } else {
                mostrarError(this, "Usuario o contraseña incorrectos.");
            }
        });

        // Al hacer clic en "Registrarse", ocultamos el login y abrimos el registro
        btnRegistrarse.addActionListener(e -> {
            setVisible(false);
            new RegistroFrame(this).setVisible(true);
        });
    }

    // ---- Métodos de utilidad compartidos por todos los frames ----

    // Muestra un diálogo de error estándar
    static void mostrarError(JFrame padre, String msg) {
        JOptionPane.showMessageDialog(padre, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // Muestra un diálogo informativo (éxito, confirmación, etc.)
    static void mostrarInfo(JFrame padre, String msg) {
        JOptionPane.showMessageDialog(padre, msg, "Listo", JOptionPane.INFORMATION_MESSAGE);
    }

    // Aplica el estilo visual a cualquier campo de texto o contraseña.
    // También maneja el comportamiento del placeholder: aparece gris cuando está vacío
    // y desaparece cuando el usuario hace foco en el campo.
    static void estilizarCampo(JTextField campo, String placeholder) {
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setForeground(TEXTO_OSC);
        campo.setBackground(BLANCO);
        campo.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDE_CAMPO, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        campo.setPreferredSize(new Dimension(260, 40));

        // Mostramos el placeholder en gris al inicio
        campo.setText(placeholder);
        campo.setForeground(TEXTO_GRIS);

        campo.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                // Si el contenido es el placeholder, lo borramos para que el usuario escriba
                if (campo.getText().equals(placeholder)) {
                    campo.setText("");
                    campo.setForeground(TEXTO_OSC);
                    if (campo instanceof JPasswordField) {
                        ((JPasswordField) campo).setEchoChar('•'); // activar ocultamiento
                    }
                }
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                // Si el campo quedó vacío, volvemos a poner el placeholder
                if (campo.getText().isEmpty()) {
                    campo.setText(placeholder);
                    campo.setForeground(TEXTO_GRIS);
                    if (campo instanceof JPasswordField) {
                        ((JPasswordField) campo).setEchoChar((char) 0); // mostrar el placeholder visible
                    }
                }
            }
        });

        // Mientras muestra el placeholder, la contraseña no se oculta (es texto normal)
        if (campo instanceof JPasswordField) {
            ((JPasswordField) campo).setEchoChar((char) 0);
        }
    }

    // Aplica el estilo verde estándar a los botones del sistema
    static void estilizarBoton(JButton btn) {
        btn.setBackground(VERDE);
        btn.setForeground(BLANCO);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(260, 38));
    }

    // Versión del estilizado para botones que van en GridLayout (sin tamaño fijo).
    // Simple y directo — fondo verde, texto blanco, sin bordes que tapen el texto.
    static void estilizarBotonPanel(JButton btn) {
        btn.setBackground(VERDE);
        btn.setForeground(BLANCO);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }
}
