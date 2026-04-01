import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

// Ventana para editar los datos de un usuario existente.
// Se abre desde PrincipalFrame cuando el admin selecciona un usuario y presiona "Actualizar".
// Los campos vienen pre-llenados con la información actual del usuario.
public class ActualizarFrame extends JFrame {

    private JTextField txtNombre, txtApellido, txtTelefono, txtCorreo;
    private JPasswordField txtPass;
    private PrincipalFrame ventanaPadre; // referencia para actualizar la tabla al guardar
    private String usernameOriginal;     // lo guardamos para encontrar al usuario en la lista

    public ActualizarFrame(PrincipalFrame ventanaPadre, Usuario u) {
        this.ventanaPadre     = ventanaPadre;
        this.usernameOriginal = u.getUsername();

        setTitle("Actualizar Usuario");
        setSize(750, 460);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel contenedor = new JPanel(new GridBagLayout());
        contenedor.setBackground(LoginFrame.FONDO);

        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(660, 390));
        card.setBorder(new LineBorder(new Color(210, 210, 210), 1, true));

        // ---- Formulario izquierdo ----
        // Los campos ya vienen con los datos actuales del usuario para facilitar la edición
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(LoginFrame.BLANCO);
        formPanel.setBorder(new EmptyBorder(30, 45, 30, 35));

        GridBagConstraints g = new GridBagConstraints();
        g.fill  = GridBagConstraints.HORIZONTAL;
        g.gridx = 0;

        JLabel titulo = new JLabel("Actualizar Usuario");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(LoginFrame.TEXTO_OSC);
        g.gridy  = 0;
        g.insets = new Insets(0, 0, 20, 0);
        formPanel.add(titulo, g);

        // Llenamos los campos con los datos actuales — el usuario solo edita lo que quiere cambiar
        String[]     etiquetas = {"Nombre",        "Apellido",        "Teléfono",        "Correo"};
        String[]     valores   = {u.getNombre(),    u.getApellido(),   u.getTelefono(),   u.getCorreo()};
        JTextField[] campos    = new JTextField[4];

        for (int i = 0; i < etiquetas.length; i++) {
            campos[i] = new JTextField(valores[i]);
            campos[i].setFont(new Font("Segoe UI", Font.PLAIN, 13));
            campos[i].setForeground(LoginFrame.TEXTO_OSC);
            campos[i].setBackground(LoginFrame.BLANCO);
            campos[i].setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(LoginFrame.BORDE_CAMPO, 1, true),
                new EmptyBorder(8, 12, 8, 12)
            ));
            campos[i].setPreferredSize(new Dimension(260, 40));
            g.gridy  = i + 1;
            g.insets = new Insets(0, 0, 10, 0);
            formPanel.add(campos[i], g);
        }

        txtNombre   = campos[0];
        txtApellido = campos[1];
        txtTelefono = campos[2];
        txtCorreo   = campos[3];

        // Campo de nueva contraseña — opcional, solo si quiere cambiarla
        // Lo dejamos vacío para que quede claro que es opcional
        txtPass = new JPasswordField();
        txtPass.setEchoChar('•');
        txtPass.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPass.setForeground(LoginFrame.TEXTO_OSC);
        txtPass.setBackground(LoginFrame.BLANCO);
        txtPass.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(LoginFrame.BORDE_CAMPO, 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        txtPass.setPreferredSize(new Dimension(260, 40));

        // Placeholder para el campo de contraseña
        txtPass.setEchoChar((char) 0);
        txtPass.setText("Nueva contraseña (opcional)");
        txtPass.setForeground(LoginFrame.TEXTO_GRIS);
        txtPass.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (new String(txtPass.getPassword()).equals("Nueva contraseña (opcional)")) {
                    txtPass.setText("");
                    txtPass.setForeground(LoginFrame.TEXTO_OSC);
                    txtPass.setEchoChar('•');
                }
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                if (new String(txtPass.getPassword()).isEmpty()) {
                    txtPass.setEchoChar((char) 0);
                    txtPass.setText("Nueva contraseña (opcional)");
                    txtPass.setForeground(LoginFrame.TEXTO_GRIS);
                }
            }
        });

        g.gridy  = 5;
        g.insets = new Insets(0, 0, 20, 0);
        formPanel.add(txtPass, g);

        JButton btnGuardar = new JButton("Guardar Cambios");
        LoginFrame.estilizarBoton(btnGuardar);
        g.gridy  = 6;
        g.insets = new Insets(0, 0, 0, 0);
        formPanel.add(btnGuardar, g);

        card.add(formPanel, BorderLayout.CENTER);

        // ---- Franja verde derecha ----
        // Muestra el nombre del usuario que se está editando
        JPanel franjaVerde = new JPanel(new GridBagLayout());
        franjaVerde.setBackground(LoginFrame.VERDE);
        franjaVerde.setPreferredSize(new Dimension(200, 390));

        GridBagConstraints gv = new GridBagConstraints();
        gv.gridx = 0;
        gv.fill  = GridBagConstraints.HORIZONTAL;
        gv.insets = new Insets(10, 20, 10, 20);

        JLabel nombreLabel = new JLabel(u.getNombre(), SwingConstants.CENTER);
        nombreLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        nombreLabel.setForeground(LoginFrame.BLANCO);
        gv.gridy = 0;
        franjaVerde.add(nombreLabel, gv);

        JLabel infoLabel = new JLabel("<html><center>Edita los datos<br>del usuario</center></html>", SwingConstants.CENTER);
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        infoLabel.setForeground(new Color(220, 255, 220));
        gv.gridy  = 1;
        gv.insets = new Insets(8, 20, 20, 20);
        franjaVerde.add(infoLabel, gv);

        card.add(franjaVerde, BorderLayout.EAST);

        contenedor.add(card);
        add(contenedor);

        btnGuardar.addActionListener(e -> guardar(u));
    }

    // Recoge los datos del formulario, valida y guarda los cambios.
    // Si la contraseña se dejó vacía, mantenemos la contraseña original.
    private void guardar(Usuario original) {
        String nombre   = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo   = txtCorreo.getText().trim();
        String pass     = new String(txtPass.getPassword()).trim();

        // Si el campo de contraseña tiene el placeholder o está vacío, no la cambiamos
        if (pass.equals("Nueva contraseña (opcional)") || pass.isEmpty()) {
            pass = "";
        }

        // Todos los campos visibles son obligatorios — la contraseña es la única excepción
        if (nombre.isEmpty() || apellido.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            LoginFrame.mostrarError(this, "Todos los campos son obligatorios.");
            return;
        }

        // Si no escribió nueva contraseña, conservamos la actual
        String passFinal = pass.isEmpty() ? original.getContrasena() : pass;

        Usuario actualizado = new Usuario(usernameOriginal, nombre, apellido, telefono, correo, passFinal);
        GestorUsuarios.getInstancia().actualizar(usernameOriginal, actualizado);

        // Actualizamos la tabla del PrincipalFrame inmediatamente
        ventanaPadre.cargarTabla();

        LoginFrame.mostrarInfo(this, "Datos actualizados correctamente.");
        dispose();
    }
}
