import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

// Panel principal del sistema — solo se llega aquí después de hacer login exitoso.
// Muestra la tabla con todos los usuarios registrados y permite actualizarlos o eliminarlos.
// El botón "Cerrar Sesión" regresa al Login.
public class PrincipalFrame extends JFrame {

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public PrincipalFrame() {
        setTitle("Panel Principal");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false); // ventana fija, sin posibilidad de maximizar

        getContentPane().setBackground(LoginFrame.FONDO);
        setLayout(new BorderLayout());

        // ---- Barra superior verde con el título ----
        JPanel panelTop = new JPanel(new BorderLayout());
        panelTop.setBackground(LoginFrame.VERDE);
        panelTop.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel titulo = new JLabel("Usuarios Registrados");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(LoginFrame.BLANCO);
        panelTop.add(titulo, BorderLayout.WEST);
        add(panelTop, BorderLayout.NORTH);

        // ---- Tabla de usuarios ----
        // Las columnas no son editables directamente — para eso está el botón Actualizar
        String[] columnas = {"Usuario", "Nombre", "Apellido", "Teléfono", "Correo"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int fila, int col) { return false; }
        };

        tabla = new JTable(modeloTabla);
        tabla.setBackground(LoginFrame.BLANCO);
        tabla.setForeground(LoginFrame.TEXTO_OSC);
        tabla.setGridColor(new Color(220, 220, 220));
        tabla.setRowHeight(30);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setSelectionBackground(LoginFrame.VERDE);
        tabla.setSelectionForeground(LoginFrame.BLANCO);
        tabla.setShowVerticalLines(false);

        // Encabezado de la tabla con el color verde oscuro del sistema
        JTableHeader header = tabla.getTableHeader();
        header.setBackground(LoginFrame.VERDE_OSC);
        header.setForeground(LoginFrame.BLANCO);
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 35));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(LoginFrame.BLANCO);
        scroll.setBorder(new EmptyBorder(15, 20, 5, 20));
        add(scroll, BorderLayout.CENTER);

        // ---- Botones inferiores ----
        // Los tres botones ocupan el mismo ancho dividiendo el espacio en partes iguales.
        // Todos son verdes, pequeños y con esquinas redondeadas para mantener coherencia visual.
        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 0, 0));
        panelBotones.setBackground(LoginFrame.FONDO);
        panelBotones.setBorder(new MatteBorder(1, 0, 0, 0, new Color(200, 200, 200)));
        panelBotones.setPreferredSize(new Dimension(800, 48));

        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar   = new JButton("Eliminar");
        JButton btnCerrar     = new JButton("Cerrar Sesión");

        // Todos verdes con esquinas redondeadas — misma apariencia para los tres
        LoginFrame.estilizarBotonPanel(btnActualizar);
        LoginFrame.estilizarBotonPanel(btnEliminar);
        LoginFrame.estilizarBotonPanel(btnCerrar);

        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnCerrar);
        add(panelBotones, BorderLayout.SOUTH);

        // Cargamos la tabla con los datos actuales al abrir la ventana
        cargarTabla();

        // ---- Lógica del botón Eliminar ----
        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                LoginFrame.mostrarError(this, "Selecciona un usuario de la tabla primero.");
                return;
            }
            String user = (String) modeloTabla.getValueAt(fila, 0);
            int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Seguro que quieres eliminar a '" + user + "'?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
            if (respuesta == JOptionPane.YES_OPTION) {
                GestorUsuarios.getInstancia().eliminar(user);
                cargarTabla(); // actualizamos la vista inmediatamente
            }
        });

        // ---- Lógica del botón Actualizar ----
        btnActualizar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                LoginFrame.mostrarError(this, "Selecciona un usuario de la tabla primero.");
                return;
            }
            String user = (String) modeloTabla.getValueAt(fila, 0);
            Usuario u   = buscarPorUsername(user);
            if (u != null) {
                // Abrimos la ventana de actualización con los datos del usuario seleccionado
                new ActualizarFrame(this, u).setVisible(true);
            }
        });

        // ---- Lógica del botón Cerrar Sesión ----
        // Cerramos esta ventana y regresamos al Login
        btnCerrar.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }

    // Busca un usuario por username en la lista del gestor
    private Usuario buscarPorUsername(String username) {
        for (Usuario u : GestorUsuarios.getInstancia().getLista()) {
            if (u.getUsername().equals(username)) return u;
        }
        return null; // no debería pasar, pero por seguridad
    }

    // Limpia y vuelve a llenar la tabla con los datos actuales.
    // Se llama después de cada actualización o eliminación para reflejar los cambios al instante.
    public void cargarTabla() {
        modeloTabla.setRowCount(0); // limpiamos filas anteriores
        for (Usuario u : GestorUsuarios.getInstancia().getLista()) {
            modeloTabla.addRow(new Object[]{
                u.getUsername(), u.getNombre(), u.getApellido(),
                u.getTelefono(), u.getCorreo()
            });
        }
    }
}
