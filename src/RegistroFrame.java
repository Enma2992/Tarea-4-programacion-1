import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

// Ventana de registro. El usuario llega aquí desde el Login cuando no tiene cuenta.
// Todos los campos son obligatorios — si falta alguno, avisamos cuál es.
// Al registrarse con éxito volvemos al Login automáticamente.
public class RegistroFrame extends JFrame {

    private JTextField txtNombre, txtApellido, txtUsername, txtTelefono, txtCorreo;
    private JPasswordField txtPass, txtConfirm;
    private JFrame ventanaAnterior; // guardamos referencia para volver al Login

    public RegistroFrame(JFrame ventanaAnterior) {
        this.ventanaAnterior = ventanaAnterior;

        setTitle("Registro de Usuario");
        setSize(820, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel contenedor = new JPanel(new GridBagLayout());
        contenedor.setBackground(LoginFrame.FONDO);

        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(740, 530));
        card.setBorder(new LineBorder(new Color(210, 210, 210), 1, true));

        // ---- Formulario izquierdo ----
        // Cada campo tiene su etiqueta encima para que quede claro qué va en cada uno
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(LoginFrame.BLANCO);
        formPanel.setBorder(new EmptyBorder(25, 35, 25, 25));

        GridBagConstraints g = new GridBagConstraints();
        g.fill   = GridBagConstraints.HORIZONTAL;
        g.gridx  = 0;
        g.anchor = GridBagConstraints.WEST;

        JLabel titulo = new JLabel("Registro");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(LoginFrame.TEXTO_OSC);
        g.gridy  = 0;
        g.insets = new Insets(0, 0, 18, 0);
        formPanel.add(titulo, g);

        // Creamos los campos con su etiqueta encima usando un método auxiliar
        String[] etiquetas = {"Nombre", "Apellido", "Usuario", "Teléfono", "Correo"};
        JTextField[] campos = new JTextField[5];
        int fila = 1;

        for (int i = 0; i < etiquetas.length; i++) {
            // Etiqueta encima del campo
            g.gridy  = fila++;
            g.insets = new Insets(6, 0, 2, 0);
            formPanel.add(crearEtiqueta(etiquetas[i]), g);

            // Campo de texto
            campos[i] = new JTextField();
            estilizarCampoSimple(campos[i]);
            g.gridy  = fila++;
            g.insets = new Insets(0, 0, 0, 0);
            formPanel.add(campos[i], g);
        }

        txtNombre   = campos[0];
        txtApellido = campos[1];
        txtUsername = campos[2];
        txtTelefono = campos[3];
        txtCorreo   = campos[4];

        // Campo contraseña — oculto desde el inicio con el carácter •
        g.gridy  = fila++;
        g.insets = new Insets(6, 0, 2, 0);
        formPanel.add(crearEtiqueta("Contraseña"), g);

        txtPass = new JPasswordField();
        txtPass.setEchoChar('•');
        estilizarCampoSimple(txtPass);
        g.gridy  = fila++;
        g.insets = new Insets(0, 0, 0, 0);
        formPanel.add(txtPass, g);

        // Confirmación de contraseña — también oculta
        g.gridy  = fila++;
        g.insets = new Insets(6, 0, 2, 0);
        formPanel.add(crearEtiqueta("Confirmar contraseña"), g);

        txtConfirm = new JPasswordField();
        txtConfirm.setEchoChar('•');
        estilizarCampoSimple(txtConfirm);
        g.gridy  = fila++;
        g.insets = new Insets(0, 0, 0, 0);
        formPanel.add(txtConfirm, g);

        // Botón de registrar
        JButton btnRegistrar = new JButton("Registrar");
        LoginFrame.estilizarBoton(btnRegistrar);
        btnRegistrar.setPreferredSize(new Dimension(200, 36));
        g.gridy  = fila++;
        g.insets = new Insets(18, 0, 0, 0);
        formPanel.add(btnRegistrar, g);

        card.add(formPanel, BorderLayout.CENTER);

        // ---- Franja verde derecha ----
        // Solo mostramos un mensaje breve y el botón para volver al Login
        JPanel franjaVerde = new JPanel(new GridBagLayout());
        franjaVerde.setBackground(LoginFrame.VERDE);
        franjaVerde.setPreferredSize(new Dimension(210, 530));

        GridBagConstraints gv = new GridBagConstraints();
        gv.gridx = 0;
        gv.fill  = GridBagConstraints.HORIZONTAL;

        JLabel sub = new JLabel("<html><center>¿Ya tienes cuenta?<br>Inicia sesión</center></html>", SwingConstants.CENTER);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(new Color(220, 255, 220));
        gv.gridy  = 0;
        gv.insets = new Insets(30, 20, 20, 20);
        franjaVerde.add(sub, gv);

        JButton btnVolver = new JButton("← Volver");
        btnVolver.setBackground(LoginFrame.BLANCO);
        btnVolver.setForeground(LoginFrame.VERDE_OSC);
        btnVolver.setFocusPainted(false);
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnVolver.setBorder(new LineBorder(LoginFrame.BLANCO, 2, true));
        btnVolver.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnVolver.setPreferredSize(new Dimension(130, 36));
        gv.gridy  = 1;
        gv.insets = new Insets(10, 30, 10, 30);
        franjaVerde.add(btnVolver, gv);

        card.add(franjaVerde, BorderLayout.EAST);
        contenedor.add(card);
        add(contenedor);

        // ---- Acciones ----
        btnRegistrar.addActionListener(e -> intentarRegistro());

        // Volver al Login y cerrar esta ventana
        btnVolver.addActionListener(e -> {
            ventanaAnterior.setVisible(true);
            dispose();
        });

        // Si el usuario cierra la ventana con la X, también volvemos al Login
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent we) {
                ventanaAnterior.setVisible(true);
            }
        });
    }

    // Crea una etiqueta pequeña para poner encima de cada campo
    private JLabel crearEtiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl.setForeground(LoginFrame.TEXTO_OSC);
        return lbl;
    }

    // Aplica el estilo visual a los campos del formulario de registro.
    // Sin placeholder — la etiqueta encima ya indica qué va en cada campo.
    private void estilizarCampoSimple(JTextField campo) {
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setForeground(LoginFrame.TEXTO_OSC);
        campo.setBackground(LoginFrame.BLANCO);
        campo.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(LoginFrame.BORDE_CAMPO, 1, true),
            new EmptyBorder(7, 10, 7, 10)
        ));
        campo.setPreferredSize(new Dimension(340, 36));
    }

    // Valida y procesa el formulario de registro.
    // Revisamos campo por campo — si falta alguno, mostramos cuál es antes de continuar.
    private void intentarRegistro() {
        String nombre   = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String username = txtUsername.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo   = txtCorreo.getText().trim();
        String pass     = new String(txtPass.getPassword()).trim();
        String confirm  = new String(txtConfirm.getPassword()).trim();

        // Verificación campo por campo — así el mensaje es preciso
        if (nombre.isEmpty())   { LoginFrame.mostrarError(this, "Falta el campo: Nombre");             return; }
        if (apellido.isEmpty()) { LoginFrame.mostrarError(this, "Falta el campo: Apellido");           return; }
        if (username.isEmpty()) { LoginFrame.mostrarError(this, "Falta el campo: Usuario");            return; }
        if (telefono.isEmpty()) { LoginFrame.mostrarError(this, "Falta el campo: Teléfono");           return; }
        if (correo.isEmpty())   { LoginFrame.mostrarError(this, "Falta el campo: Correo");             return; }
        if (pass.isEmpty())     { LoginFrame.mostrarError(this, "Falta el campo: Contraseña");         return; }
        if (confirm.isEmpty())  { LoginFrame.mostrarError(this, "Falta el campo: Confirmar contraseña"); return; }

        // Las contraseñas deben coincidir exactamente
        if (!pass.equals(confirm)) {
            LoginFrame.mostrarError(this, "Las contraseñas no coinciden. Verifícalas.");
            return;
        }

        // El nombre de usuario debe ser único
        if (GestorUsuarios.getInstancia().existeUsername(username)) {
            LoginFrame.mostrarError(this, "Ese nombre de usuario ya está en uso. Elige otro.");
            return;
        }

        // Todo bien — agregamos el usuario y volvemos al Login
        GestorUsuarios.getInstancia().agregar(
            new Usuario(username, nombre, apellido, telefono, correo, pass)
        );

        LoginFrame.mostrarInfo(this, "¡Usuario registrado con éxito!");
        ventanaAnterior.setVisible(true);
        dispose();
    }
}
