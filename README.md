# ServiTech - Modulo de Usuarios

Evidencia: GA7-220501096-AA2-EV01 - Codificacion de modulos del software
Aprendiz: Daniel Steven Galvez Ramirez
Docente: Delia Mar Herazo
Programa: Tecnologia en Desarrollo de Software (ADSO) - 228118

Este repositorio contiene el modulo de gestion de usuarios del proyecto formativo ServiTech, codificado en Java usando JDBC para conectarse a la base de datos MySQL servitech. El modulo permite las cuatro operaciones basicas sobre la tabla Usuario: insertar, consultar, actualizar y eliminar.

Estructura del proyecto:
- src/modelo/Usuario.java: clase que representa la tabla Usuario
- - src/conexion/ConexionBD.java: abre y cierra la conexion JDBC
  - - src/dao/UsuarioDAO.java: consultas SQL insertar, consultar, actualizar, eliminar
    - - src/app/Principal.java: menu en consola para probar el modulo
