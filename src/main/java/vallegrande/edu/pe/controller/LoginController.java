package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Usuario;
import vallegrande.edu.pe.model.UsuarioDAO;
import vallegrande.edu.pe.view.DashboardView;
import vallegrande.edu.pe.view.LoginView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginController implements ActionListener {
    private LoginView vista;
    private UsuarioDAO dao;

    public LoginController(LoginView vista, UsuarioDAO dao) {
        this.vista = vista;
        this.dao = dao;

        // Ponemos el botón a escuchar eventos
        this.vista.btnIngresar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnIngresar) {
            String user = vista.txtUsuario.getText().trim();
            String pass = new String(vista.txtPassword.getPassword()).trim();

            // Validación de campos vacíos
            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Por favor, complete todos los campos.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Consultar a la base de datos a través del DAO
            Usuario u = dao.login(user, pass);

            if (u != null) {
                JOptionPane.showMessageDialog(vista, "¡Acceso Correcto! Bienvenido " + u.getUsuario(), "Éxito", JOptionPane.INFORMATION_MESSAGE);
                vista.dispose(); // Cierra la ventana de Login

                // --- NUEVO: Instanciar y abrir el Dashboard ---
                DashboardView dashVista = new DashboardView();
                new DashboardController(dashVista);
                dashVista.setVisible(true); // Muestra la ventana principal

            } else {
                JOptionPane.showMessageDialog(vista, "Usuario o contraseña incorrectos.", "Error de Acceso", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}