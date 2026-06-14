package vallegrande.edu.pe.controller;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;
import vallegrande.edu.pe.config.Conexion;

import javax.swing.*;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

public class ReporteController {

    // Código XML de la plantilla JasperReport incrustado de manera limpia
    private static final String REPORT_SRC =
            "<?xml version='1.0' encoding='UTF-8'?>\n" +
                    "<jasperReport xmlns='http://jasperreports.sourceforge.net/jasperreports' name='ReporteProductos' pageWidth='595' pageHeight='842' columnWidth='555' leftMargin='20' rightMargin='20' topMargin='20' bottomMargin='20'>\n" +
                    "    <queryString><![CDATA[SELECT * FROM productos]]></queryString>\n" +
                    "    <field name='id' class='java.lang.Integer'/>\n" +
                    "    <field name='nombre' class='java.lang.String'/>\n" +
                    "    <field name='categoria' class='java.lang.String'/>\n" +
                    "    <field name='precio' class='java.lang.Double'/>\n" +
                    "    <field name='stock' class='java.lang.Integer'/>\n" +
                    "    <title>\n" +
                    "        <band height='60'>\n" +
                    "            <staticText>\n" +
                    "                <reportElement x='0' y='10' width='555' height='30'/>\n" +
                    "                <textElement textAlignment='Center' verticalAlignment='Middle'>\n" +
                    "                    <font size='20' isBold='true'/>\n" +
                    "                </textElement>\n" +
                    "                <text><![CDATA[VALLETECH - REPORTE DE PRODUCTOS]]></text>\n" +
                    "            </staticText>\n" +
                    "        </band>\n" +
                    "    </title>\n" +
                    "    <columnHeader>\n" +
                    "        <band height='25'>\n" +
                    "            <staticText><reportElement x='0' y='0' width='50' height='20'/><textElement><font isBold='true'/></textElement><text><![CDATA[ID]]></text></staticText>\n" +
                    "            <staticText><reportElement x='50' y='0' width='180' height='20'/><textElement><font isBold='true'/></textElement><text><![CDATA[Nombre]]></text></staticText>\n" +
                    "            <staticText><reportElement x='230' y='0' width='120' height='20'/><textElement><font isBold='true'/></textElement><text><![CDATA[Categoría]]></text></staticText>\n" +
                    "            <staticText><reportElement x='350' y='0' width='100' height='20'/><textElement><font isBold='true'/></textElement><text><![CDATA[Precio]]></text></staticText>\n" +
                    "            <staticText><reportElement x='450' y='0' width='105' height='20'/><textElement><font isBold='true'/></textElement><text><![CDATA[Stock]]></text></staticText>\n" +
                    "        </band>\n" +
                    "    </columnHeader>\n" +
                    "    <detail>\n" +
                    "        <band height='20'>\n" +
                    "            <textField><reportElement x='0' y='0' width='50' height='20'/><textFieldExpression><![CDATA[$F{id}]]></textFieldExpression></textField>\n" +
                    "            <textField><reportElement x='50' y='0' width='180' height='20'/><textFieldExpression><![CDATA[$F{nombre}]]></textFieldExpression></textField>\n" +
                    "            <textField><reportElement x='230' y='0' width='120' height='20'/><textFieldExpression><![CDATA[$F{categoria}]]></textFieldExpression></textField>\n" +
                    "            <textField><reportElement x='350' y='0' width='100' height='20'/><textFieldExpression><![CDATA[\"S/. \" + $F{precio}]]></textFieldExpression></textField>\n" +
                    "            <textField><reportElement x='450' y='0' width='105' height='20'/><textFieldExpression><![CDATA[$F{stock}]]></textFieldExpression></textField>\n" +
                    "        </band>\n" +
                    "    </detail>\n" +
                    "</jasperReport>";

    // Generar el objeto JasperPrint uniendo el diseño con los datos de MySQL
    private static JasperPrint generarPrint() throws Exception {
        Connection cn = Conexion.getConexion();
        if (cn == null) throw new Exception("No se pudo establecer conexión con la Base de Datos.");

        // Cargar el diseño XML desde memoria
        JasperDesign jd = JRXmlLoader.load(new ByteArrayInputStream(REPORT_SRC.getBytes("UTF-8")));

        // Compilar el reporte en tiempo de ejecución
        JasperReport jr = JasperCompileManager.compileReport(jd);

        // Llenar el reporte con los datos reales de MySQL
        Map<String, Object> parametros = new HashMap<>();
        return JasperFillManager.fillReport(jr, parametros, cn);
    }

    // Requisito 4: Visualizar Reporte en la Aplicación
    public static void visualizarReporte(JFrame padre) {
        try {
            JasperPrint jp = generarPrint();
            // Abrir el visor nativo de JasperReports
            JasperViewer viewer = new JasperViewer(jp, false);
            viewer.setTitle("Visor de Reportes - ValleTech");
            viewer.setLocationRelativeTo(padre);
            viewer.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(padre, "Error al visualizar el reporte: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    // Requisito 5: Exportar directamente a formato PDF
    public static void exportarPDF(JFrame padre) {
        try {
            JasperPrint jp = generarPrint();

            // Cuadro de diálogo para elegir dónde guardar el PDF
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Guardar Reporte como PDF");
            fileChooser.setSelectedFile(new File("Reporte_Productos_ValleTech.pdf"));

            int seleccion = fileChooser.showSaveDialog(padre);
            if (seleccion == JFileChooser.APPROVE_OPTION) {
                File archivoDestino = fileChooser.getSelectedFile();

                // Asegurar la extensión .pdf
                String ruta = archivoDestino.getAbsolutePath();
                if (!ruta.toLowerCase().endsWith(".pdf")) {
                    ruta += ".pdf";
                }

                // Guardar físicamente el archivo utilizando la librería Jasper
                JasperExportManager.exportReportToPdfFile(jp, ruta);

                JOptionPane.showMessageDialog(padre, "¡Reporte exportado exitosamente a PDF!\nRuta: " + ruta, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(padre, "Error al exportar a PDF: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}