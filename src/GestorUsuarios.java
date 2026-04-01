import java.util.ArrayList;

// Esta clase maneja la lista de usuarios registrados en memoria.
// Usamos el patrón Singleton para que haya una sola instancia compartida
// en toda la aplicación — así todos los frames leen y escriben el mismo listado.
public class GestorUsuarios {

    private static GestorUsuarios instancia;
    private ArrayList<Usuario> lista;

    // Constructor privado: nadie puede crear una instancia desde afuera.
    // Aquí cargamos el usuario admin por defecto para tener algo con qué probar.
    private GestorUsuarios() {
        lista = new ArrayList<>();
        lista.add(new Usuario("admin", "Samuel", "Lizardo", "8091234567", "admin@correo.com", "1234"));
    }

    // Punto de acceso global. Si no existe la instancia, la creamos;
    // si ya existe, devolvemos la misma de siempre.
    public static GestorUsuarios getInstancia() {
        if (instancia == null) {
            instancia = new GestorUsuarios();
        }
        return instancia;
    }

    // Verifica si el usuario y contraseña coinciden con algún registro.
    // Lo usamos en el login para saber si dejamos pasar o no.
    public boolean verificarLogin(String username, String pass) {
        for (Usuario u : lista) {
            if (u.getUsername().equals(username) && u.getContrasena().equals(pass)) {
                return true;
            }
        }
        return false;
    }

    // Comprueba si un nombre de usuario ya está tomado.
    // Útil al registrar para evitar duplicados.
    public boolean existeUsername(String username) {
        for (Usuario u : lista) {
            if (u.getUsername().equals(username)) return true;
        }
        return false;
    }

    // Agrega un usuario nuevo a la lista
    public void agregar(Usuario u) {
        lista.add(u);
    }

    // Elimina al usuario que tenga ese username.
    // removeIf es limpio y hace el trabajo en una sola línea.
    public void eliminar(String username) {
        lista.removeIf(u -> u.getUsername().equals(username));
    }

    // Reemplaza los datos de un usuario existente por los nuevos.
    // Buscamos por username viejo por si acaso cambió el nombre de usuario.
    public void actualizar(String usernameViejo, Usuario nuevo) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getUsername().equals(usernameViejo)) {
                lista.set(i, nuevo);
                break;
            }
        }
    }

    // Devuelve toda la lista — la usamos en PrincipalFrame para llenar la tabla
    public ArrayList<Usuario> getLista() {
        return lista;
    }
}
