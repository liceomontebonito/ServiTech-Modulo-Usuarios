package app;

import dao.UsuarioDAO;
import modelo.Usuario;

import java.util.List;
import java.util.Scanner;

/**
 * Clase Principal
 * ---------------
 * Esta es la clase con el metodo main, es decir, por aquí empieza
 * a correr el programa. Se hizo un menú sencillo en consola para
 * poder probar que las cuatro operaciones (insertar, consultar,
 * actualizar y eliminar) funcionan bien contra la base de datos.
 *
 * Este módulo corresponde a la gestión de usuarios del proyecto
 * formativo ServiTech.
 *
 * Autor: Daniel Steven Galvez Ramirez
 * Evidencia: GA7-220501096-AA2-EV01
 */
public class Principal {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        int opcion;

        do {
            System.out.println("\n===== MODULO DE USUARIOS - SERVITECH =====");
            System.out.println("1. Insertar usuario");
            System.out.println("2. Consultar todos los usuarios");
            System.out.println("3. Consultar usuario por id");
            System.out.println("4. Actualizar usuario");
            System.out.println("5. Eliminar usuario");
            System.out.println("6. Salir");
            System.out.print("Elija una opcion: ");
            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = teclado.nextLine();
                    System.out.print("Correo electronico: ");
                    String correo = teclado.nextLine();
                    System.out.print("Contrasena: ");
                    String contrasena = teclado.nextLine();
                    System.out.print("Direccion: ");
                    String direccion = teclado.nextLine();
                    System.out.print("Rol (cliente/administrador): ");
                    String rol = teclado.nextLine();

                    Usuario nuevoUsuario = new Usuario(nombre, correo, contrasena, direccion, rol);
                    usuarioDAO.insertarUsuario(nuevoUsuario);
                    break;

                case 2:
                    List<Usuario> usuarios = usuarioDAO.consultarTodos();
                    System.out.println("Listado de usuarios registrados:");
                    for (Usuario u : usuarios) {
                        System.out.println(u);
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el id del usuario a consultar: ");
                    int idConsulta = Integer.parseInt(teclado.nextLine());
                    Usuario usuarioEncontrado = usuarioDAO.consultarPorId(idConsulta);
                    if (usuarioEncontrado != null) {
                        System.out.println(usuarioEncontrado);
                    } else {
                        System.out.println("No se encontro un usuario con ese id.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el id del usuario a actualizar: ");
                    int idActualizar = Integer.parseInt(teclado.nextLine());
                    Usuario usuarioActualizar = usuarioDAO.consultarPorId(idActualizar);

                    if (usuarioActualizar != null) {
                        System.out.print("Nuevo nombre: ");
                        usuarioActualizar.setNombre(teclado.nextLine());
                        System.out.print("Nuevo correo: ");
                        usuarioActualizar.setCorreoElectronico(teclado.nextLine());
                        System.out.print("Nueva contrasena: ");
                        usuarioActualizar.setContrasena(teclado.nextLine());
                        System.out.print("Nueva direccion: ");
                        usuarioActualizar.setDireccion(teclado.nextLine());
                        System.out.print("Nuevo rol: ");
                        usuarioActualizar.setRol(teclado.nextLine());

                        usuarioDAO.actualizarUsuario(usuarioActualizar);
                    } else {
                        System.out.println("No se encontro un usuario con ese id.");
                    }
                    break;

                case 5:
                    System.out.print("Ingrese el id del usuario a eliminar: ");
                    int idEliminar = Integer.parseInt(teclado.nextLine());
                    usuarioDAO.eliminarUsuario(idEliminar);
                    break;

                case 6:
                    System.out.println("Cerrando el programa...");
                    break;

                default:
                    System.out.println("Opcion no valida, intente de nuevo.");
            }

        } while (opcion != 6);

        teclado.close();
    }
}
