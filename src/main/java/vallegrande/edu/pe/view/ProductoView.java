package vallegrande.edu.pe.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProductoView extends JDialog {
    // Componentes del Formulario
    public JTextField txtId, txtNombre, txtPrecio, txtStock, txtBuscar;
    public JComboBox<String> cbxCategoria;
    public JTable tablaProductos;
    public DefaultTableModel modeloTabla;

    // Botones
    public JButton btnRegistrar, btnModificar, btnEliminar, btnLimpiar;

    public ProductoView(Frame parent) {
        super(parent, "ValleTech - Gestión de Productos", true);
        setSize(850, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        // --- PANEL IZQUIERDO: Formulario de Registro ---
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));
        panelForm.setPreferredSize(new Dimension(300, 500));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtId = new JTextField(); txtId.setEditable(false); // Autoincremental
        txtNombre = new JTextField();
        txtPrecio = new JTextField();
        txtStock = new JTextField();

        String[] categorias = {"Electrónica", "Lácteos", "Abarrotes", "Limpieza", "Otros"};
        cbxCategoria = new JComboBox<>(categorias);

        // Ubicando elementos en el formulario
        gbc.gridx = 0; gbc.gridy = 0; panelForm.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1; panelForm.add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; panelForm.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1; panelForm.add(txtNombre, gbc);

        gbc.gridx = 0; gbc.gridy = 2; panelForm.add(new JLabel("Categoría:"), gbc);
        gbc.gridx = 1; panelForm.add(cbxCategoria, gbc);

        gbc.gridx = 0; gbc.gridy = 3; panelForm.add(new JLabel("Precio:"), gbc);
        gbc.gridx = 1; panelForm.add(txtPrecio, gbc);

        gbc.gridx = 0; gbc.gridy = 4; panelForm.add(new JLabel("Stock:"), gbc);
        gbc.gridx = 1; panelForm.add(txtStock, gbc);

        // Botones de Acción dentro del Formulario
        JPanel panelBotones = new JPanel(new GridLayout(2, 2, 5, 5));
        btnRegistrar = new JButton("Registrar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnRegistrar); panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar); panelBotones.add(btnLimpiar);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 5, 5);
        panelForm.add(panelBotones, gbc);

        // --- PANEL CENTRAL/DERECHO: Buscador y JTable ---
        JPanel panelDerecho = new JPanel(new BorderLayout());

        // Buscador superior
        JPanel panelBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBuscar = new JTextField(20);
        panelBuscar.add(new JLabel("🔍 Buscar por Nombre:"));
        panelBuscar.add(txtBuscar);
        panelDerecho.add(panelBuscar, BorderLayout.NORTH);

        // Configuración de la Tabla
        String[] columnas = {"ID", "Nombre", "Categoría", "Precio", "Stock"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; } // Tabla no editable directo
        };
        tablaProductos = new JTable(modeloTabla);
        JScrollPane scrollTabla = new JScrollPane(tablaProductos);
        panelDerecho.add(scrollTabla, BorderLayout.CENTER);

        // Integrar los paneles principales a la vista
        add(panelForm, BorderLayout.WEST);
        add(panelDerecho, BorderLayout.CENTER);
    }
}