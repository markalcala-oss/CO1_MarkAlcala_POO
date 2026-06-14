package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Producto;
import vallegrande.edu.pe.model.ProductoDAO;
import vallegrande.edu.pe.view.ProductoView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class ProductoController implements ActionListener {
    private final ProductoView vista;
    private final ProductoDAO dao;

    public ProductoController(ProductoView vista, ProductoDAO dao) {
        this.vista = vista;
        this.dao = dao;

        // Registrar los escuchadores de los botones
        this.vista.btnRegistrar.addActionListener(this);
        this.vista.btnModificar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnLimpiar.addActionListener(this);

        // Escuchar clics en la tabla para cargar el formulario
        this.vista.tablaProductos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cargarCamposDesdeTabla();
            }
        });

        // Escuchar cambios en el buscador en tiempo real (Requisito: Buscar productos)
        this.vista.txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { buscarProductos(); }
            @Override public void removeUpdate(DocumentEvent e) { buscarProductos(); }
            @Override public void changedUpdate(DocumentEvent e) { buscarProductos(); }
        });

        // Listar inicialmente al abrir la ventana
        listarProductos();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnRegistrar) {
            procesoRegistrar();
        } else if (e.getSource() == vista.btnModificar) {
            procesoModificar();
        } else if (e.getSource() == vista.btnEliminar) {
            procesoEliminar();
        } else if (e.getSource() == vista.btnLimpiar) {
            limpiarFormulario();
        }
    }

    // --- ACCIONES DEL CRUD ---

    private void listarProductos() {
        vista.modeloTabla.setRowCount(0); // Limpiar tabla
        List<Producto> lista = dao.listar();
        for (Producto p : lista) {
            vista.modeloTabla.addRow(new Object[]{p.getId(), p.getNombre(), p.getCategoria(), p.getPrecio(), p.getStock()});
        }
    }

    private void buscarProductos() {
        String criterio = vista.txtBuscar.getText().trim();
        vista.modeloTabla.setRowCount(0);
        List<Producto> lista = dao.buscar(criterio);
        for (Producto p : lista) {
            vista.modeloTabla.addRow(new Object[]{p.getId(), p.getNombre(), p.getCategoria(), p.getPrecio(), p.getStock()});
        }
    }

    private void procesoRegistrar() {
        if (validarCampos()) {
            Producto p = new Producto();
            p.setNombre(vista.txtNombre.getText().trim());
            p.setCategoria(vista.cbxCategoria.getSelectedItem().toString());
            p.setPrecio(Double.parseDouble(vista.txtPrecio.getText().trim()));
            p.setStock(Integer.parseInt(vista.txtStock.getText().trim()));

            if (dao.registrar(p)) {
                JOptionPane.showMessageDialog(vista, "Producto registrado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                listarProductos();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(vista, "Error al registrar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void procesoModificar() {
        if (vista.txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Seleccione un producto de la tabla para modificar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (validarCampos()) {
            Producto p = new Producto();
            p.setId(Integer.parseInt(vista.txtId.getText()));
            p.setNombre(vista.txtNombre.getText().trim());
            p.setCategoria(vista.cbxCategoria.getSelectedItem().toString());
            p.setPrecio(Double.parseDouble(vista.txtPrecio.getText().trim()));
            p.setStock(Integer.parseInt(vista.txtStock.getText().trim()));

            if (dao.modificar(p)) {
                JOptionPane.showMessageDialog(vista, "Producto actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                listarProductos();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(vista, "Error al actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void procesoEliminar() {
        if (vista.txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Seleccione un producto de la tabla para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(vista, "¿Seguro que desea eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(vista.txtId.getText());
            if (dao.eliminar(id)) {
                JOptionPane.showMessageDialog(vista, "Producto eliminado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                listarProductos();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(vista, "Error al eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // --- MÉTODOS AUXILIARES ---

    private void cargarCamposDesdeTabla() {
        int fila = vista.tablaProductos.getSelectedRow();
        if (fila >= 0) {
            vista.txtId.setText(vista.tablaProductos.getValueAt(fila, 0).toString());
            vista.txtNombre.setText(vista.tablaProductos.getValueAt(fila, 1).toString());
            vista.cbxCategoria.setSelectedItem(vista.tablaProductos.getValueAt(fila, 2).toString());
            vista.txtPrecio.setText(vista.tablaProductos.getValueAt(fila, 3).toString());
            vista.txtStock.setText(vista.tablaProductos.getValueAt(fila, 4).toString());
        }
    }

    private void limpiarFormulario() {
        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.cbxCategoria.setSelectedIndex(0);
        vista.txtPrecio.setText("");
        vista.txtStock.setText("");
        vista.tablaProductos.clearSelection();
    }

    private boolean validarCampos() {
        if (vista.txtNombre.getText().trim().isEmpty() ||
                vista.txtPrecio.getText().trim().isEmpty() ||
                vista.txtStock.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Todos los campos son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            Double.parseDouble(vista.txtPrecio.getText().trim());
            Integer.parseInt(vista.txtStock.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "Precio y Stock deben ser valores numéricos válidos.", "Validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
}