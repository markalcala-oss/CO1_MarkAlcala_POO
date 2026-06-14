package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.ProductoDAO;
import vallegrande.edu.pe.model.UsuarioDAO;
import vallegrande.edu.pe.view.DashboardView;
import vallegrande.edu.pe.view.LoginView;
import vallegrande.edu.pe.view.ProductoView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class DashboardController implements ActionListener {
    private DashboardView vista;

    public DashboardController(DashboardView vista) {
        this.vista = vista;

        // Escuchar opciones de la barra de menú superior
        this.vista.menuProductos.addActionListener(this);
        this.vista.menuReportes.addActionListener(this);
        this.vista.menuSalir.addActionListener(this);

        // Escuchar botones del panel central
        this.vista.btnProductos.addActionListener(this);
        this.vista.btnReportes.addActionListener(this);
        this.vista.btnCerrarSesion.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Opción: Cerrar sesión o Salir
        if (e.getSource() == vista.btnCerrarSesion || e.getSource() == vista.menuSalir) {
            int respuesta = JOptionPane.showConfirmDialog(vista,
                    "¿Está seguro de que desea cerrar la sesión actual?",
                    "Confirmar Cierre", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (respuesta == JOptionPane.YES_OPTION) {
                vista.dispose(); // Cierra el Dashboard

                // Redirigir de vuelta al Login
                LoginView loginVista = new LoginView();
                UsuarioDAO loginDao = new UsuarioDAO();
                new LoginController(loginVista, loginDao);
                loginVista.setVisible(true);
            }
        }

        // Opción: Gestión de Productos (¡AHORA IMPLEMENTADO!)
        if (e.getSource() == vista.btnProductos || e.getSource() == vista.menuProductos) {
            // Instanciar la vista enviando el frame actual (vista) para el modal JDialog
            ProductoView prodVista = new ProductoView(vista);
            ProductoDAO prodDao = new ProductoDAO();
            new ProductoController(prodVista, prodDao);

            prodVista.setVisible(true); // Abre la ventana modal del CRUD
        }

        // Opción: Reportes (¡AHORA IMPLEMENTADO CON JASPERREPORTS!)
        if (e.getSource() == vista.btnReportes || e.getSource() == vista.menuReportes) {

            // Cuadro de opciones rápido para el usuario
            String[] opciones = {"👁️ Visualizar Reporte", "📄 Exportar a PDF", "❌ Cancelar"};
            int seleccion = JOptionPane.showOptionDialog(
                    vista,
                    "¿Qué acción desea realizar con el reporte de productos?",
                    "Módulo de Reportes - ValleTech",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (seleccion == 0) {
                // Requisito 4
                ReporteController.visualizarReporte(vista);
            } else if (seleccion == 1) {
                // Requisito 5
                ReporteController.exportarPDF(vista);
            }
        }
    }
}