package clasesdao;

import clasesbd.Auto;
import clasesbd.Cliente;
import clasesbd.Factura;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import mysql.MySQLConnection;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.swing.JFileChooser;

public class FacturaDAO
{

    private static final String TABLA = "facturas";

    public FacturaDAO()
    {
    }

    // Operación CREATE (Insertar)
    public static boolean insertarFactura(Factura factura)
    {
        String sql = "INSERT INTO " + TABLA + " (idCliente, idAuto, fechaEmision, total, metodoPago, estado) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {

            stmt.setInt(1, factura.getIdCliente());
            stmt.setInt(2, factura.getIdAuto());
            stmt.setDate(3, new java.sql.Date(factura.getFechaEmision().getTime()));
            stmt.setDouble(4, factura.getTotal());
            stmt.setString(5, factura.getMetodoPago());
            stmt.setString(6, factura.getEstado());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas > 0)
            {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys())
                {
                    if (generatedKeys.next())
                    {
                        factura.setIdFactura(generatedKeys.getInt(1));
                        return true;
                    }
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al insertar factura: " + ex.getMessage());
        }
        return false;
    }

    // Operación READ (Obtener por ID)
    public static Factura obtenerPorId(int id)
    {
        String sql = "SELECT * FROM " + TABLA + " WHERE idFactura = ?";
        Factura factura = null;

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    factura = new Factura(
                            rs.getInt("idFactura"),
                            rs.getInt("idCliente"),
                            rs.getInt("idAuto"),
                            rs.getDate("fechaEmision"),
                            rs.getDouble("total"),
                            rs.getString("metodoPago"),
                            rs.getString("estado")
                    );
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener factura: " + ex.getMessage());
        }
        return factura;
    }

    // Operación READ (Obtener todas)
    public static List<Factura> obtenerTodas()
    {
        List<Factura> facturas = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLA;

        try (Connection conn = MySQLConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql))
        {

            while (rs.next())
            {
                Factura factura = new Factura(
                        rs.getInt("idFactura"),
                        rs.getInt("idCliente"),
                        rs.getInt("idAuto"),
                        rs.getDate("fechaEmision"),
                        rs.getDouble("total"),
                        rs.getString("metodoPago"),
                        rs.getString("estado")
                );
                facturas.add(factura);
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener facturas: " + ex.getMessage());
        }
        return facturas;
    }

    // Operación UPDATE (Actualizar)
    public static boolean actualizarFactura(Factura factura)
    {
        String sql = "UPDATE " + TABLA + " SET idCliente = ?, idAuto = ?, fechaEmision = ?, total = ?, metodoPago = ?, estado = ? WHERE idFactura = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, factura.getIdCliente());
            stmt.setInt(2, factura.getIdAuto());
            stmt.setDate(3, new java.sql.Date(factura.getFechaEmision().getTime()));
            stmt.setDouble(4, factura.getTotal());
            stmt.setString(5, factura.getMetodoPago());
            stmt.setString(6, factura.getEstado());
            stmt.setInt(7, factura.getIdFactura());

            return stmt.executeUpdate() > 0;
        } catch (SQLException ex)
        {
            System.err.println("Error al actualizar factura: " + ex.getMessage());
        }
        return false;
    }

    public static boolean actualizarFacturaPorID(int id, Factura factura)
    {
        String sql = "UPDATE facturas SET idCliente = ?, idAuto = ?, fechaEmision = ?, "
                + "total = ?, metodoPago = ?, estado = ? WHERE idFactura = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            // Establecer parámetros
            stmt.setInt(1, factura.getIdCliente());
            stmt.setInt(2, factura.getIdAuto());
            stmt.setDate(3, new java.sql.Date(factura.getFechaEmision().getTime())); // Conversión de Date a sql.Date
            stmt.setDouble(4, factura.getTotal());
            stmt.setString(5, factura.getMetodoPago());
            stmt.setString(6, factura.getEstado());
            stmt.setInt(7, id); // ID para WHERE

            return stmt.executeUpdate() > 0;

        } catch (SQLException ex)
        {
            System.err.println("Error al actualizar factura: " + ex.getMessage());
            return false;
        } catch (NullPointerException ex)
        {
            System.err.println("Error: La fecha de emisión no puede ser nula");
            return false;
        }
    }

    // Operación DELETE (Eliminar)
    public static boolean eliminarFactura(int id)
    {
        String sql = "DELETE FROM " + TABLA + " WHERE idFactura = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException ex)
        {
            System.err.println("Error al eliminar factura: " + ex.getMessage());
        }
        return false;
    }

    // Método para cargar facturas en un JComboBox
    public static void cargarFacturasEnComboBox(JComboBox<String> comboBox)
    {
        comboBox.removeAllItems();

        comboBox.addItem("Selecciona una opción");

        List<Factura> facturas = obtenerTodas();
        for (Factura factura : facturas)
        {
            comboBox.addItem("ID Factura: " + factura.getIdFactura() + " ID Cliente: " + factura.getIdCliente() + " ID Auto: " + factura.getIdAuto());
        }
    }

    public static void cargarFacturasEnComboBoxSoloID(JComboBox<String> comboBox)
    {
        comboBox.removeAllItems();

        comboBox.addItem("Selecciona una opción");

        List<Factura> facturas = obtenerTodas();
        for (Factura factura : facturas)
        {
            comboBox.addItem("ID Factura: " + factura.getIdFactura());
        }
    }

    // Método para obtener facturas por cliente
    public static List<Factura> obtenerPorCliente(int idCliente)
    {
        List<Factura> facturas = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLA + " WHERE idCliente = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, idCliente);
            try (ResultSet rs = stmt.executeQuery())
            {
                while (rs.next())
                {
                    Factura factura = new Factura(
                            rs.getInt("idFactura"),
                            rs.getInt("idCliente"),
                            rs.getInt("idAuto"),
                            rs.getDate("fechaEmision"),
                            rs.getDouble("total"),
                            rs.getString("metodoPago"),
                            rs.getString("estado")
                    );
                    facturas.add(factura);
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener facturas por cliente: " + ex.getMessage());
        }
        return facturas;
    }

    // Método para obtener facturas por estado
    public static List<Factura> obtenerPorEstado(String estado)
    {
        List<Factura> facturas = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLA + " WHERE estado = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, estado);
            try (ResultSet rs = stmt.executeQuery())
            {
                while (rs.next())
                {
                    Factura factura = new Factura(
                            rs.getInt("idFactura"),
                            rs.getInt("idCliente"),
                            rs.getInt("idAuto"),
                            rs.getDate("fechaEmision"),
                            rs.getDouble("total"),
                            rs.getString("metodoPago"),
                            rs.getString("estado")
                    );
                    facturas.add(factura);
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener facturas por estado: " + ex.getMessage());
        }
        return facturas;
    }

    // Método para obtener el último ID de factura
    public static int obtenerUltimoId()
    {
        String sql = "SELECT MAX(idFactura) FROM " + TABLA;

        try (Connection conn = MySQLConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql))
        {

            if (rs.next())
            {
                return rs.getInt(1);
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener último ID de factura: " + ex.getMessage());
        }
        return 0;
    }

    public static boolean generarFacturaPDF(int idFactura)
    {
        Factura factura = obtenerPorId(idFactura);
        if (factura == null)
        {
            System.err.println("Error: Factura no encontrada.");
            return false;
        }

        // Configurar JFileChooser
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar Factura");
        fileChooser.setSelectedFile(new File("Factura_" + idFactura + ".pdf"));

        if (fileChooser.showSaveDialog(null) != JFileChooser.APPROVE_OPTION)
        {
            return false;
        }

        File archivoDestino = fileChooser.getSelectedFile();
        Document documento = new Document();
        FileOutputStream fos = null;
        PdfWriter writer = null;

        try
        {
            // 1. Configurar flujo de salida
            fos = new FileOutputStream(archivoDestino);
            writer = PdfWriter.getInstance(documento, fos);

            // 2. Abrir documento
            documento.open();

            // ===== CONTENIDO DE LA FACTURA =====
            // Título
            Paragraph titulo = new Paragraph("FACTURA #" + idFactura,
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.DARK_GRAY));
            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);

            // Tabla de datos
            PdfPTable tablaDatos = new PdfPTable(2);
            tablaDatos.setWidthPercentage(90);
            tablaDatos.setSpacingBefore(20);

            Cliente cliente = ClienteDAO.obtenerPorId(factura.getIdCliente());
            Auto auto = AutoDAO.obtenerPorId(factura.getIdAuto());

            agregarCelda(tablaDatos, "Fecha:", factura.getFechaEmision().toString());
            agregarCelda(tablaDatos, "Cliente:", cliente != null ? cliente.getNombres() : "N/A");
            agregarCelda(tablaDatos, "Vehículo:", auto != null ? auto.getPlaca() : "N/A");
            agregarCelda(tablaDatos, "Método Pago:", factura.getMetodoPago());
            agregarCelda(tablaDatos, "Estado:", factura.getEstado());

            documento.add(tablaDatos);

            // Total
            Paragraph total = new Paragraph(
                    "TOTAL: $" + factura.getTotal(),
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.RED));
            total.setAlignment(Element.ALIGN_RIGHT);
            total.setSpacingBefore(30);
            documento.add(total);

            // Pie de página
            documento.add(new Paragraph("\n\nTaller Mecánico AUTOTECH GARAGE",
                    FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.GRAY)));

            System.out.println("Factura generada en: " + archivoDestino.getAbsolutePath());
            return true;

        } catch (Exception e)
        {
            System.err.println("Error al generar factura: " + e.getMessage());
            return false;
        } finally
        {
            // 3. Cerrar en orden correcto
            if (documento != null && documento.isOpen())
            {
                documento.close();
            }
            if (writer != null)
            {
                writer.close();
            }
            if (fos != null)
            {
                try
                {
                    fos.close();
                } catch (IOException e)
                {
                    /* Ignorar */ }
            }
        }
    }

    public static boolean generarTicketPagoPDF(int idFactura)
    {
        Factura factura = obtenerPorId(idFactura);
        if (factura == null)
        {
            System.err.println("Error: Factura no encontrada.");
            return false;
        }

        // Configurar JFileChooser
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar Ticket de Pago");
        fileChooser.setSelectedFile(new File("Ticket_Pago_" + idFactura + ".pdf"));

        if (fileChooser.showSaveDialog(null) != JFileChooser.APPROVE_OPTION)
        {
            return false;
        }

        File archivoDestino = fileChooser.getSelectedFile();
        Document documento = new Document(PageSize.A6); // Tamaño ticket
        FileOutputStream fos = null;
        PdfWriter writer = null;

        try
        {
            // 1. Configurar flujo de salida
            fos = new FileOutputStream(archivoDestino);
            writer = PdfWriter.getInstance(documento, fos);

            // 2. Abrir documento
            documento.open();

            // ===== CONTENIDO DEL TICKET =====
            // Encabezado
            Paragraph titulo = new Paragraph("TICKET DE PAGO",
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.BLACK));
            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);

            // Datos clave
            Font fontDatos = FontFactory.getFont(FontFactory.HELVETICA, 10);
            documento.add(new Paragraph("\nID Factura: " + idFactura, fontDatos));
            documento.add(new Paragraph("Fecha: " + factura.getFechaEmision().toString(), fontDatos));
            documento.add(new Paragraph("Método: " + factura.getMetodoPago(), fontDatos));

            // Total (destacado)
            Paragraph total = new Paragraph(
                    "\n$" + factura.getTotal(),
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 24, BaseColor.BLACK));
            total.setAlignment(Element.ALIGN_CENTER);
            documento.add(total);

            // Mensaje legal
            Paragraph aviso = new Paragraph(
                    "\nEste ticket acredita el pago realizado.\n"
                    + "No válido como factura fiscal.",
                    FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 8, BaseColor.GRAY));
            documento.add(aviso);

            System.out.println("Ticket generado en: " + archivoDestino.getAbsolutePath());
            return true;

        } catch (Exception e)
        {
            System.err.println("Error al generar ticket: " + e.getMessage());
            return false;
        } finally
        {
            // 3. Cerrar en orden correcto
            if (documento != null && documento.isOpen())
            {
                documento.close();
            }
            if (writer != null)
            {
                writer.close();
            }
            if (fos != null)
            {
                try
                {
                    fos.close();
                } catch (IOException e)
                {
                    /* Ignorar */ }
            }
        }
    }

    private static void agregarCelda(PdfPTable tabla, String titulo, String valor)
    {
        PdfPCell celdaTitulo = new PdfPCell(new Phrase(titulo));
        celdaTitulo.setBackgroundColor(BaseColor.LIGHT_GRAY);
        tabla.addCell(celdaTitulo);
        tabla.addCell(new Phrase(valor));
    }
}
