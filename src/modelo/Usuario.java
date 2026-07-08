package modelo;

/**
 * Clase Usuario
 * -------------
 * Esta clase representa a un usuario del proyecto ServiTech.
 * Es lo que se conoce como una clase "modelo" o "entidad", porque
 * cada objeto Usuario que se cree en Java va a representar una
 * fila de la tabla "Usuario" que está en la base de datos.
 *
 * Los nombres de los atributos van en formato camelCase, tal como
 * lo pide el estándar de codificación (primera palabra en minúscula
 * y las siguientes con la primera letra en mayúscula).
 *
 * Autor: Daniel Steven Galvez Ramirez
 * Evidencia: GA7-220501096-AA2-EV01
 */
public class Usuario {

    // Atributos de la clase, deben coincidir con las columnas de la tabla Usuario
    private int idUsuario;
    private String nombre;
    private String correoElectronico;
    private String contrasena;
    private String direccion;
    private String rol;

    // Constructor vacío, sirve para crear un objeto Usuario sin datos todavía
    public Usuario() {
    }

    // Constructor que se usa cuando ya tenemos el id (por ejemplo, al leer de la BD)
    public Usuario(int idUsuario, String nombre, String correoElectronico, String contrasena, String direccion, String rol) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.contrasena = contrasena;
        this.direccion = direccion;
        this.rol = rol;
    }

    // Constructor que se usa cuando vamos a insertar un usuario nuevo (todavía no tiene id)
    public Usuario(String nombre, String correoElectronico, String contrasena, String direccion, String rol) {
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.contrasena = contrasena;
        this.direccion = direccion;
        this.rol = rol;
    }

    // Metodos getters y setters, sirven para leer y modificar cada atributo

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    // Este metodo sirve para poder imprimir un usuario de forma legible en consola
    @Override
    public String toString() {
        return "Usuario [id=" + idUsuario
                + ", nombre=" + nombre
                + ", correo=" + correoElectronico
                + ", direccion=" + direccion
                + ", rol=" + rol + "]";
    }
}
