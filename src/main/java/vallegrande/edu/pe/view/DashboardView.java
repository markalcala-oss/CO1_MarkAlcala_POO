package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;

public class DashboardView extends JFrame {
    // Componentes del menú expuestos para el controlador
    public JMenuItem menuProductos;
    public JMenuItem menuReportes;
    public JMenuItem menuSalir;

    // Botones de acceso rápido en el panel central
    public JButton btnProductos;
    public JButton btnReportes;
    public JButton btnCerrarSesion;

    public DashboardView() {
        // Configuración de la ventana principal
        setTitle("ValleTech - Sistema de Gestión (Dashboard)");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla

        // 1. CREACIÓN DE LA BARRA DE MENÚ (Top)
        JMenuBar menuBar = new JMenuBar();
        JMenu menuMenu = new JMenu("Menú");
        JMenu menuAyuda = new JMenu("Ayuda");

        menuProductos = new JMenuItem("Gestión de Productos");
        menuReportes = new JMenuItem("Generar Reportes");
        menuSalir = new JMenuItem("Salir del Sistema");

        menuMenu.add(menuProductos);
        menuMenu.add(menuReportes);
        menuMenu.addSeparator(); // Línea divisoria
        menuMenu.add(menuSalir);
        menuBar.add(menuMenu);
        menuBar.add(menuAyuda);
        setJMenuBar(menuBar);

        // 2. PANEL SUPERIOR (Encabezado de bienvenida)
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(41, 128, 185)); // Azul corporativo
        JLabel lblBienvenida = new JLabel("PANEL PRINCIPAL - VALLETECH");
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 22));
        lblBienvenida.setForeground(Color.WHITE);
        panelHeader.add(lblBienvenida);

        // 3. PANEL CENTRAL (Botones de acceso rápido con Grid y diseño limpio)
        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setBackground(new Color(236, 240, 241)); // Gris claro
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.BOTH;

        // Estilo común para los botones grandes
        Font fuenteBotones = new Font("Arial", Font.BOLD, 14);

        btnProductos = new JButton("📦 Gestión de Productos");
        btnProductos.setFont(fuenteBotones);
        btnProductos.setBackground(Color.WHITE);
        btnProductos.setFocusPainted(false);

        btnReportes = new JButton("📊 Reportes y PDF");
        btnReportes.setFont(fuenteBotones);
        btnReportes.setBackground(Color.WHITE);
        btnReportes.setFocusPainted(false);

        btnCerrarSesion = new JButton("🚪 Cerrar Sesión");
        btnCerrarSesion.setFont(fuenteBotones);
        btnCerrarSesion.setBackground(new Color(231, 76, 60)); // Rojo suave
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setFocusPainted(false);

        // Ubicar botones en el Grid
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 1; gbc.weighty = 1;
        panelCentral.add(btnProductos, gbc);

        gbc.gridx = 1;
        panelCentral.add(btnReportes, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2; gbc.weighty = 0.5;
        panelCentral.add(btnCerrarSesion, gbc);

        // Agregar los paneles al marco general
        setLayout(new BorderLayout());
        add(panelHeader, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
    }
}