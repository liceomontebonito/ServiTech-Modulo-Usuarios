package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase ConexionBD
 * ----------------
 * Esta clase tiene una sola responsabilidad: abrir la conexión
 * entre el programa Java y la base de datos MySQL "servitech".
 *
 * Se usa JDBC (Java Database Connectivity), que es la forma que
 * tiene Java para "hablar" con una base de datos.
 *
 * Antes de correr el programa hay que:
 * 1. Tener MySQL Server instalado y encendido.
 * 2. Tener creada la base de datos "servitech" (con el script del
 *    proyecto, evidencia GA6-220501096-AA2-EV03).
 * 3. Cambiar el usuario y la contraseña de la conexión (más abajo)
 *    por los que yo tengo configurados en mi propio MySQL.
 * 4. Agregar el conector de MySQL (mysql-connector-j.jar) a las
 *    librerías del proyecto en el IDE (Eclipse/NetBeans/IntelliJ).
 *
 * Autor: Daniel Steven Galvez Ramirez
 * Evidencia: GA7-220501096-AA2-EV01
 */
public class ConexionBD {

    // Datos de conexión a la base de datos. Se dejan como constantes
    // porque no cambian mientras el programa está corriendo.
    private static final String URL = "jdbc:mysql://localhost:3306/servitech?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "TU_CONTRASENA_AQUI";

    // Este metodo abre y devuelve una conexión lista para usar
    public static Connection obtenerConexion() {
        Connection conexion = null;
        try {
            // Se registra el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Se abre la conexión con la URL, usuario y contraseña
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("Conexion exitosa con la base de datos servitech.");
        } catch (ClassNotFoundException e) {
            System.out.println("No se encontro el driver de MySQL: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos: " + e.getMessage());
        }
        return conexion;
    }

    // Este metodo cierra la conexión cuando ya no se necesita
    public static void cerrarConexion(Connection conexion) {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar la conexion: " + e.getMessage());
        }
    }
}
