package dao;

import conexion.ConexionBD;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase UsuarioDAO
 * ----------------
 * "DAO" significa Data Access Object (Objeto de Acceso a Datos).
 * Esta clase es la encargada de comunicarse con la tabla Usuario
 * de la base de datos: aquí van todas las consultas SQL.
 *
 * Se usan PreparedStatement en lugar de Statement normal porque
 * es más seguro (evita inyección SQL) y es el estándar que se
 * pide usar cuando se trabaja con JDBC.
 *
 * Funcionalidades que pide la guía de aprendizaje:
 * - Inserción  -> metodo insertarUsuario
 * - Consulta   -> metodos consultarTodos y consultarPorId
 * - Actualización -> metodo actualizarUsuario
 * - Eliminación -> metodo eliminarUsuario
 *
 * Autor: Daniel Steven Galvez Ramirez
 * Evidencia: GA7-220501096-AA2-EV01
 */
public class UsuarioDAO {

    // ---------- INSERTAR ----------
    public boolean insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO Usuario (nombre, correo_electronico, contrasena, direccion, rol) VALUES (?, ?, ?, ?, ?)";
        boolean seGuardo = false;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreoElectronico());
            ps.setString(3, usuario.getContrasena());
            ps.setString(4, usuario.getDireccion());
            ps.setString(5, usuario.getRol());

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                seGuardo = true;
                System.out.println("Usuario insertado correctamente.");
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar el usuario: " + e.getMessage());
        }
        return seGuardo;
    }

    // ---------- CONSULTAR TODOS ----------
    public List<Usuario> consultarTodos() {
        List<Usuario> listaUsuarios = new ArrayList<>();
        String sql = "SELECT * FROM Usuario";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario usuario = new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nombre"),
                        rs.getString("correo_electronico"),
                        rs.getString("contrasena"),
                        rs.getString("direccion"),
                        rs.getString("rol")
                );
                listaUsuarios.add(usuario);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los usuarios: " + e.getMessage());
        }
        return listaUsuarios;
    }

    // ---------- CONSULTAR POR ID ----------
    public Usuario consultarPorId(int idUsuario) {
        String sql = "SELECT * FROM Usuario WHERE id_usuario = ?";
        Usuario usuario = null;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario(
                            rs.getInt("id_usuario"),
                            rs.getString("nombre"),
                            rs.getString("correo_electronico"),
                            rs.getString("contrasena"),
                            rs.getString("direccion"),
                            rs.getString("rol")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar el usuario: " + e.getMessage());
        }
        return usuario;
    }

    // ---------- ACTUALIZAR ----------
    public boolean actualizarUsuario(Usuario usuario) {
        String sql = "UPDATE Usuario SET nombre = ?, correo_electronico = ?, contrasena = ?, direccion = ?, rol = ? WHERE id_usuario = ?";
        boolean seActualizo = false;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getCorreoElectronico());
            ps.setString(3, usuario.getContrasena());
            ps.setString(4, usuario.getDireccion());
            ps.setString(5, usuario.getRol());
            ps.setInt(6, usuario.getIdUsuario());

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                seActualizo = true;
                System.out.println("Usuario actualizado correctamente.");
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar el usuario: " + e.getMessage());
        }
        return seActualizo;
    }

    // ---------- ELIMINAR ----------
    public boolean eliminarUsuario(int idUsuario) {
        String sql = "DELETE FROM Usuario WHERE id_usuario = ?";
        boolean seElimino = false;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                seElimino = true;
                System.out.println("Usuario eliminado correctamente.");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar el usuario: " + e.getMessage());
        }
        return seElimino;
    }
}
