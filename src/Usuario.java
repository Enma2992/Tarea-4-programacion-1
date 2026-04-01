// Clase que representa a un usuario del sistema.
// Básicamente es el molde de cada persona que se registra —
// guarda su info y nos permite leerla o cambiarla cuando sea necesario.
public class Usuario {

    private String username;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private String contrasena;

    // Constructor principal — lo usamos cada vez que creamos un usuario nuevo,
    // ya sea al registrarse o al cargar el admin por defecto.
    public Usuario(String username, String nombre, String apellido,
                   String telefono, String correo, String contrasena) {
        this.username   = username;
        this.nombre     = nombre;
        this.apellido   = apellido;
        this.telefono   = telefono;
        this.correo     = correo;
        this.contrasena = contrasena;
    }

    // Getters — para leer los datos del usuario desde cualquier parte del sistema
    public String getUsername()   { return username; }
    public String getNombre()     { return nombre; }
    public String getApellido()   { return apellido; }
    public String getTelefono()   { return telefono; }
    public String getCorreo()     { return correo; }
    public String getContrasena() { return contrasena; }

    // Setters — útiles cuando actualizamos los datos desde ActualizarFrame
    public void setUsername(String u)   { this.username = u; }
    public void setNombre(String n)     { this.nombre = n; }
    public void setApellido(String a)   { this.apellido = a; }
    public void setTelefono(String t)   { this.telefono = t; }
    public void setCorreo(String c)     { this.correo = c; }
    public void setContrasena(String p) { this.contrasena = p; }
}
