package vallegrande.edu.pe.model;

import vallegrande.edu.pe.config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    // Método para validar las credenciales en la BD
    public Usuario login(String user, String pass) {
        Usuario usr = null;
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND password = ?";

        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            // Pasamos los parámetros de forma segura (? , ?)
            ps.setString(1, user);
            ps.setString(2, pass);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usr = new Usuario();
                    usr.setId(rs.getInt("id"));
                    usr.setUsuario(rs.getString("usuario"));
                    usr.setPassword(rs.getString("password"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en el login DAO: " + e.getMessage());
        }
        return usr; // Si es null, las credenciales son incorrectas
    }
}