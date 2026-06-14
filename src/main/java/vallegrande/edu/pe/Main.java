package vallegrande.edu.pe;

import vallegrande.edu.pe.controller.LoginController;
import vallegrande.edu.pe.model.UsuarioDAO;
import vallegrande.edu.pe.view.LoginView;

public class Main {
    public static void main(String[] args) {
        // Ejecutamos la interfaz gráfica de forma segura en el hilo de Swing
        javax.swing.SwingUtilities.invokeLater(() -> {
            LoginView vista = new LoginView();
            UsuarioDAO dao = new UsuarioDAO();
            new LoginController(vista, dao);

            vista.setVisible(true); // Hace visible el Login
        });
    }
}