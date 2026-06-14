package vallegrande.edu.pe.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // Configuración de los parámetros de la BD
    private static final String URL = "jdbc:mysql://localhost:3306/valletech_db"; // ¡Asegúrate de que el puerto sea el tuyo (ej. 3306 o 3106)!
    private static final String USER = "root"; // Tu usuario de MySQL
    private static final String PASSWORD = "POO12"; // Tu contraseña de MySQL (déjalo vacío "" si no tienes)

    public static Connection getConexion() {
        Connection cn = null;
        try {
            // Registrar el driver de MySQL (Opcional en versiones modernas, pero buena práctica)
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establecer la conexión
            cn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el Driver de MySQL: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
        return cn;
    }
}