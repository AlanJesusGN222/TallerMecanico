/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frames;

import clases.ProblemasTaller;
import clasesbd.Administrador;
import clasesbd.Auto;
import clasesbd.Cliente;
import clasesbd.Empleado;
import clasesbd.Factura;
import clasesdao.AdministradorDAO;
import clasesdao.AutoDAO;
import clasesdao.ClienteDAO;
import clasesdao.EmpleadoDAO;
import clasesdao.FacturaDAO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import librerias.MensajeJOP;

/**
 *
 * @author alanG
 */
public class PantallaAdministrador extends javax.swing.JFrame
{

    MensajeJOP mensajes = new MensajeJOP();

    /**
     * Creates new form PantallaAdmin
     */
    public PantallaAdministrador()
    {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    private void vaciarCampo(JTextField campo)
    {
        if (campo.getText().equals("LLena el campo"))
        {
            campo.setText("");
            campo.setForeground(new Color(0, 0, 0));
        }
    }

    private void ponerFocoJTF(JTextField campo)
    {
        campo.requestFocusInWindow();
        campo.setForeground(new Color(0, 0, 0));
        campo.setText("");
    }

    private void ponerFocoJCB(JComboBox campo)
    {
        campo.requestFocusInWindow();
        campo.setForeground(new Color(0, 0, 0));
    }

    public void Gris(JPanel panel)
    {
        panel.setBackground(new Color(220, 220, 220));
    }

    public void GrisOpaco(JPanel panel)
    {
        panel.setBackground(new Color(170, 170, 170));
    }

    public int MensajePregunta(String texto)
    {
        return JOptionPane.showConfirmDialog(null, texto, "Pregunta", 0, JOptionPane.QUESTION_MESSAGE);
    }

    public void ComboBoxPersonalizado(JComboBox comboBox)
    {
        // Personalizar el renderizado del JComboBox
        comboBox.setBackground(new Color(220, 220, 220));
        // Deshabilitar el borde de foco
        comboBox.setBorder(new LineBorder(Color.GRAY, 2)); // Borde gris
        UIManager.put("ComboBox.focus", new Color(0, 0, 0, 0)); // Eliminar el borde de foco
        comboBox.setRenderer(new DefaultListCellRenderer()
        {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus)
            {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                // Color de fondo por defecto
                label.setBackground(new Color(255, 255, 255)); // Color de fondo: [220, 220, 220]

                // Cambiar el color de fondo al pasar el mouse
                if (isSelected)
                {
                    label.setBackground(new Color(170, 170, 170)); // Color al pasar el mouse: [170, 170, 170]
                }

                // Color del texto
                label.setForeground(Color.BLACK); // Color del texto: Negro

                return label;
            }
        });
    }

    private void iniciarCBP()
    {
        ComboBoxPersonalizado(null);
    }

    private boolean verificarCampo(JTextField jtext)
    {
        return (!jtext.getText().equals("LLenar el campo"));
    }

    public static int extraerIdConRegex(String texto)
    {
        Pattern pattern = Pattern.compile("ID: (\\d+)$"); // Busca "ID: " seguido de números al final
        Matcher matcher = pattern.matcher(texto);
        if (matcher.find())
        {
            return Integer.parseInt(matcher.group(1));
        }
        return -1;
    }

    /**
     * Extrae el ID del auto de un texto con formato "Placa: XXX ID Auto: Y ID
     * Cliente: Z"
     *
     * @param texto El texto del ítem seleccionado en el JComboBox
     * @return El ID del auto o -1 si no se encuentra
     */
    public static int extraerIdAuto(String texto)
    {
        Pattern pattern = Pattern.compile("ID Auto: (\\d+)");
        Matcher matcher = pattern.matcher(texto);
        if (matcher.find())
        {
            try
            {
                return Integer.parseInt(matcher.group(1));
            } catch (NumberFormatException e)
            {
                System.err.println("Error al convertir ID Auto: " + e.getMessage());
            }
        }
        return -1;
    }

    public static int extraerIdFactura(String texto)
    {
        Pattern pattern = Pattern.compile("ID Factura: (\\d+)");
        Matcher matcher = pattern.matcher(texto);
        if (matcher.find())
        {
            try
            {
                return Integer.parseInt(matcher.group(1));
            } catch (NumberFormatException e)
            {
                System.err.println("Error al convertir ID factura: " + e.getMessage());
            }
        }
        return -1;
    }

    /**
     * Extrae el ID del cliente de un texto con formato "Placa: XXX ID Auto: Y
     * ID Cliente: Z"
     *
     * @param texto El texto del ítem seleccionado en el JComboBox
     * @return El ID del cliente o -1 si no se encuentra
     */
    public static int extraerIdCliente(String texto)
    {
        Pattern pattern = Pattern.compile("ID Cliente: (\\d+)$");
        Matcher matcher = pattern.matcher(texto);
        if (matcher.find())
        {
            try
            {
                return Integer.parseInt(matcher.group(1));
            } catch (NumberFormatException e)
            {
                System.err.println("Error al convertir ID Cliente: " + e.getMessage());
            }
        }
        return -1;
    }

    public static int extraerIdClienteFactura(String texto)
    {
        Pattern pattern = Pattern.compile("ID Cliente: (\\d+)");
        Matcher matcher = pattern.matcher(texto);
        if (matcher.find())
        {
            try
            {
                return Integer.parseInt(matcher.group(1));
            } catch (NumberFormatException e)
            {
                System.err.println("Error al convertir ID Cliente: " + e.getMessage());
            }
        }
        return -1;
    }

    public static boolean seleccionarEnComboPorID(int id, JComboBox comboBox)
    {
        Pattern patron = Pattern.compile("ID: " + id + "$"); // Regex para buscar al final

        for (int i = 0; i < comboBox.getItemCount(); i++)
        {
            String item = comboBox.getItemAt(i).toString();
            if (item != null && patron.matcher(item.trim()).find())
            {
                System.out.println("entre");
                comboBox.setSelectedIndex(i);
                return true;
            }
        }
        return false;
    }

    public static void cargarEmpleadosEnTabla(JTable tabla)
    {
        // Obtener lista de empleados
        List<Empleado> empleados = EmpleadoDAO.obtenerTodos();

        // Modelo de tabla no editable
        DefaultTableModel model = new DefaultTableModel()
        {
            @Override
            public boolean isCellEditable(int row, int column)
            {
                return false;
            }
        };

        String[] columnas =
        {
            "ID", "Nombre", "Apellidos", "Usuario", "Puesto", "Teléfono", "Estado", "Sueldo"
        };
        model.setColumnIdentifiers(columnas);

        // Llenar datos (ocultando contraseña)
        for (Empleado emp : empleados)
        {
            model.addRow(new Object[]
            {
                emp.getIdEmpleado(),
                emp.getNombre(),
                emp.getApellidos(),
                emp.getUsuario(),
                emp.getPuesto(),
                emp.getTelefono(),
                emp.getEstado(),
                String.format("$%,.2f", emp.getSueldo())
            });
        }

        tabla.setModel(model);

        // Configuración de autoajuste inteligente
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        ajustarAnchoColumnas(tabla);

        // Ajuste final al contenedor
        ajustarAnchoTablaAlContenedor(tabla);
    }

    public static void cargarClientesEnTabla(JTable tabla)
    {
        // Obtener lista de clientes
        List<Cliente> clientes = ClienteDAO.obtenerTodos();

        // Modelo de tabla no editable
        DefaultTableModel model = new DefaultTableModel()
        {
            @Override
            public boolean isCellEditable(int row, int column)
            {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex)
            {
                return columnIndex == 0 ? Integer.class : String.class;
            }
        };

        // Columnas a mostrar
        String[] columnas =
        {
            "ID", "Nombres", "Apellidos", "Teléfono", "Correo", "Dirección"
        };
        model.setColumnIdentifiers(columnas);

        // Llenar datos con formato
        for (Cliente cli : clientes)
        {
            model.addRow(new Object[]
            {
                cli.getIdCliente(),
                cli.getNombres(),
                cli.getApellidos(),
                formatTelefono(cli.getTelefono()),
                cli.getCorreo(),
                cli.getDireccion()
            });
        }

        tabla.setModel(model);

        // Configuración de autoajuste
        configurarAutoAjusteClientes(tabla);
    }

    private static void configurarAutoAjusteClientes(JTable tabla)
    {
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // Ajustar columnas individuales
        int[] minWidths =
        {
            50, 120, 120, 100, 180, 200
        }; // Anchos mínimos
        int[] maxWidths =
        {
            80, 200, 200, 120, 250, 300
        }; // Anchos máximos

        for (int i = 0; i < tabla.getColumnCount(); i++)
        {
            TableColumn column = tabla.getColumnModel().getColumn(i);
            int preferredWidth = calcularAnchoColumna(tabla, i);
            column.setPreferredWidth(Math.min(maxWidths[i], Math.max(minWidths[i], preferredWidth)));
        }

        // Ajustar al contenedor
        ajustarTablaClientesAlContenedor(tabla);

        // Mejoras visuales
        tabla.setRowHeight(25);
        tabla.getTableHeader().setReorderingAllowed(false);

        // Centrar ID
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tabla.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);

        // Formatear teléfono
        DefaultTableCellRenderer phoneRenderer = new DefaultTableCellRenderer()
        {
            @Override
            public void setValue(Object value)
            {
                setText(formatTelefono((String) value));
            }
        };
        tabla.getColumnModel().getColumn(3).setCellRenderer(phoneRenderer);
    }

    private static String formatTelefono(String telefono)
    {
        if (telefono == null || telefono.trim().isEmpty())
        {
            return "";
        }
        // Formato: (XXX) XXX-XXXX para números de 10 dígitos
        return telefono.replaceFirst("(\\d{3})(\\d{3})(\\d{4})", "($1) $2-$3");
    }

    private static int calcularAnchoColumna(JTable tabla, int col)
    {
        TableColumn column = tabla.getColumnModel().getColumn(col);
        int width = 0;

        // Ancho del encabezado
        TableCellRenderer headerRenderer = column.getHeaderRenderer();
        if (headerRenderer == null)
        {
            headerRenderer = tabla.getTableHeader().getDefaultRenderer();
        }
        Component header = headerRenderer.getTableCellRendererComponent(
                tabla, column.getHeaderValue(), false, false, 0, col);
        width = header.getPreferredSize().width + 15;

        // Ancho del contenido
        for (int row = 0; row < tabla.getRowCount(); row++)
        {
            TableCellRenderer renderer = tabla.getCellRenderer(row, col);
            Component comp = renderer.getTableCellRendererComponent(
                    tabla, tabla.getValueAt(row, col), false, false, row, col);
            width = Math.max(width, comp.getPreferredSize().width + 15);
        }

        return width;
    }

    private static void ajustarTablaClientesAlContenedor(JTable tabla)
    {
        Container parent = tabla.getParent();
        if (parent instanceof JScrollPane)
        {
            JScrollPane scrollPane = (JScrollPane) parent;
            int viewportWidth = scrollPane.getViewport().getWidth();
            int totalWidth = 0;

            for (int i = 0; i < tabla.getColumnCount(); i++)
            {
                totalWidth += tabla.getColumnModel().getColumn(i).getPreferredWidth();
            }

            if (totalWidth < viewportWidth)
            {
                int extraWidth = viewportWidth - totalWidth;
                int extraPerColumn = extraWidth / tabla.getColumnCount();

                for (int i = 0; i < tabla.getColumnCount(); i++)
                {
                    TableColumn col = tabla.getColumnModel().getColumn(i);
                    int newWidth = col.getPreferredWidth() + extraPerColumn;
                    int[] maxWidths = null;

                    // Limitar expansión al máximo permitido
                    int maxAllowed = maxWidths[i] + 50; // Permitir un poco más que el máximo original
                    col.setPreferredWidth(Math.min(newWidth, maxAllowed));
                }
            }
        }
    }

    public static void cargarAutosEnTabla(JTable tabla)
    {
        // Obtener lista de autos
        List<Auto> autos = AutoDAO.obtenerTodos();

        // Modelo de tabla no editable
        DefaultTableModel model = new DefaultTableModel()
        {
            @Override
            public boolean isCellEditable(int row, int column)
            {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex)
            {
                // Definir tipos de datos por columna
                switch (columnIndex)
                {
                    case 0: // ID Auto
                    case 2: // Año
                    case 6: // ID Cliente
                    case 7: // ID Empleado
                        return Integer.class;
                    default:
                        return String.class;
                }
            }
        };

        // Columnas a mostrar
        String[] columnas =
        {
            "ID Auto", "Marca", "Modelo", "Año", "Placa", "Problema", "Estado", "ID Cliente", "ID Empleado"
        };
        model.setColumnIdentifiers(columnas);

        // Llenar datos
        for (Auto auto : autos)
        {
            model.addRow(new Object[]
            {
                auto.getIdAuto(),
                auto.getMarca(),
                auto.getModelo(),
                auto.getAnio(),
                auto.getPlaca(),
                auto.getProblema(),
                auto.getEstado(),
                auto.getIdCliente(),
                auto.getIdEmpleado()
            });
        }

        tabla.setModel(model);

        // Configuración de autoajuste
        configurarAutoAjusteAutos(tabla);
    }

    private static void configurarAutoAjusteAutos(JTable tabla)
    {
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // Definir anchos preferidos para cada columna
        int[] minWidths =
        {
            60, 100, 100, 60, 80, 150, 100, 80, 80
        };
        int[] maxWidths =
        {
            80, 150, 150, 80, 100, 300, 120, 100, 100
        };

        // Ajustar cada columna
        for (int i = 0; i < tabla.getColumnCount(); i++)
        {
            TableColumn column = tabla.getColumnModel().getColumn(i);
            int preferredWidth = calcularAnchoColumna(tabla, i);
            column.setPreferredWidth(Math.min(maxWidths[i], Math.max(minWidths[i], preferredWidth)));
        }

        // Ajustar al contenedor padre
        ajustarTablaAlContenedor(tabla);

        // Mejoras visuales
        mejorarAparienciaTabla(tabla);
    }

    private static void ajustarTablaAlContenedor(JTable tabla)
    {
        Container parent = tabla.getParent();
        if (parent instanceof JScrollPane)
        {
            JScrollPane scrollPane = (JScrollPane) parent;
            int viewportWidth = scrollPane.getViewport().getWidth();
            int totalWidth = 0;

            // Calcular ancho total actual
            for (int i = 0; i < tabla.getColumnCount(); i++)
            {
                totalWidth += tabla.getColumnModel().getColumn(i).getPreferredWidth();
            }

            // Distribuir espacio extra si hay disponible
            if (totalWidth < viewportWidth)
            {
                int extraWidth = viewportWidth - totalWidth;
                int extraPerColumn = extraWidth / tabla.getColumnCount();

                for (int i = 0; i < tabla.getColumnCount(); i++)
                {
                    TableColumn col = tabla.getColumnModel().getColumn(i);
                    col.setPreferredWidth(col.getPreferredWidth() + extraPerColumn);
                }
            }
        }
    }

    private static void mejorarAparienciaTabla(JTable tabla)
    {
        // Configuración visual básica
        tabla.setRowHeight(25);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setIntercellSpacing(new Dimension(0, 0));
        tabla.setShowGrid(false);

        // Centrar columnas numéricas
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tabla.getColumnCount(); i++)
        {
            if (tabla.getColumnClass(i) == Integer.class)
            {
                tabla.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }
        }

        // Renderer especial para columna de Problema (texto más largo)
        DefaultTableCellRenderer problemaRenderer = new DefaultTableCellRenderer();
        problemaRenderer.setToolTipText("Descripción del problema");
        tabla.getColumnModel().getColumn(5).setCellRenderer(problemaRenderer);
    }

    private static void ajustarAnchoColumnas(JTable tabla)
    {
        tabla.setRowHeight(25); // Altura uniforme

        for (int i = 0; i < tabla.getColumnCount(); i++)
        {
            TableColumn column = tabla.getColumnModel().getColumn(i);
            int maxWidth = 0;

            // Ancho del encabezado
            TableCellRenderer headerRenderer = column.getHeaderRenderer();
            if (headerRenderer == null)
            {
                headerRenderer = tabla.getTableHeader().getDefaultRenderer();
            }
            Component headerComp = headerRenderer.getTableCellRendererComponent(
                    tabla, column.getHeaderValue(), false, false, 0, i);
            maxWidth = headerComp.getPreferredSize().width + 15;

            // Ancho del contenido
            for (int row = 0; row < tabla.getRowCount(); row++)
            {
                TableCellRenderer cellRenderer = tabla.getCellRenderer(row, i);
                Component cellComp = cellRenderer.getTableCellRendererComponent(
                        tabla, tabla.getValueAt(row, i), false, false, row, i);
                maxWidth = Math.max(maxWidth, cellComp.getPreferredSize().width + 15);
            }

            // Límites razonables
            column.setPreferredWidth(Math.min(400, Math.max(30, maxWidth)));
        }
    }

    private static void ajustarAnchoTablaAlContenedor(JTable tabla)
    {
        // Obtener el contenedor padre (JScrollPane)
        Container parent = tabla.getParent();
        if (parent instanceof JScrollPane)
        {
            JScrollPane scrollPane = (JScrollPane) parent;

            // Calcular ancho total requerido
            int totalWidth = 0;
            for (int i = 0; i < tabla.getColumnCount(); i++)
            {
                totalWidth += tabla.getColumnModel().getColumn(i).getPreferredWidth();
            }

            // Ajustar al viewport del scroll
            int viewportWidth = scrollPane.getViewport().getWidth();

            if (totalWidth < viewportWidth)
            {
                // Si sobra espacio, expandir proporcionalmente
                int extraWidth = viewportWidth - totalWidth;
                int extraPerColumn = extraWidth / tabla.getColumnCount();

                for (int i = 0; i < tabla.getColumnCount(); i++)
                {
                    TableColumn column = tabla.getColumnModel().getColumn(i);
                    column.setPreferredWidth(column.getPreferredWidth() + extraPerColumn);
                }
            } else
            {
                // Si no cabe, activar scroll horizontal
                tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
            }
        }
    }

    public static void cargarFacturasEnTabla(JTable tabla)
    {
        // Obtener lista de facturas
        List<Factura> facturas = FacturaDAO.obtenerTodas();

        // Modelo de tabla no editable
        DefaultTableModel model = new DefaultTableModel()
        {
            @Override
            public boolean isCellEditable(int row, int column)
            {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex)
            {
                return columnIndex == 0 || columnIndex == 1 || columnIndex == 2
                        ? Integer.class : (columnIndex == 3 ? Date.class : (columnIndex == 4 ? Double.class : String.class));
            }
        };

        // Columnas a mostrar
        String[] columnas =
        {
            "ID Factura", "ID Cliente", "ID Auto", "Fecha Emisión", "Total", "Método Pago", "Estado"
        };
        model.setColumnIdentifiers(columnas);

        // Llenar datos con formato
        for (Factura fac : facturas)
        {
            model.addRow(new Object[]
            {
                fac.getIdFactura(),
                fac.getIdCliente(),
                fac.getIdAuto(),
                fac.getFechaEmision(),
                fac.getTotal(),
                fac.getMetodoPago(),
                fac.getEstado()
            });
        }

        tabla.setModel(model);

        // Configuración de autoajuste
        configurarAutoAjusteFacturas(tabla);
    }

    private static void configurarAutoAjusteFacturas(JTable tabla)
    {
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // Ajustar columnas individuales
        int[] minWidths =
        {
            80, 80, 80, 100, 90, 120, 100
        }; // Anchos mínimos
        int[] maxWidths =
        {
            100, 100, 100, 120, 120, 150, 120
        }; // Anchos máximos

        for (int i = 0; i < tabla.getColumnCount(); i++)
        {
            TableColumn column = tabla.getColumnModel().getColumn(i);
            int preferredWidth = calcularAnchoColumna(tabla, i);
            column.setPreferredWidth(Math.min(maxWidths[i], Math.max(minWidths[i], preferredWidth)));
        }

        // Ajustar al contenedor
        ajustarTablaFacturasAlContenedor(tabla);

        // Mejoras visuales
        tabla.setRowHeight(25);
        tabla.getTableHeader().setReorderingAllowed(false);

        // Centrar IDs
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < 3; i++)
        { // Aplica a las primeras 3 columnas (IDs)
            tabla.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        // Formato moneda para total
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        tabla.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);
    }

    private static void ajustarTablaFacturasAlContenedor(JTable tabla)
    {
        Container parent = tabla.getParent();
        if (parent instanceof JScrollPane)
        {
            JScrollPane scrollPane = (JScrollPane) parent;
            int viewportWidth = scrollPane.getViewport().getWidth();
            int totalWidth = 0;

            for (int i = 0; i < tabla.getColumnCount(); i++)
            {
                totalWidth += tabla.getColumnModel().getColumn(i).getPreferredWidth();
            }

            if (totalWidth < viewportWidth)
            {
                int extraWidth = viewportWidth - totalWidth;
                int extraPerColumn = extraWidth / tabla.getColumnCount();

                // Distribuir espacio extra manteniendo proporciones
                for (int i = 0; i < tabla.getColumnCount(); i++)
                {
                    TableColumn col = tabla.getColumnModel().getColumn(i);
                    int newWidth = col.getPreferredWidth() + extraPerColumn;

                    // Aplicar límites máximos dinámicos
                    int maxAllowed = (int) (col.getPreferredWidth() * 1.5); // +50% del ancho original
                    col.setPreferredWidth(Math.min(newWidth, maxAllowed));
                }
            }
        }
    }

    private void BotonEmpleados()
    {
        jTPPantallaAdmin.setSelectedIndex(2);
    }

    private void BotonClientes()
    {
        jTPPantallaAdmin.setSelectedIndex(3);
    }

    private void BotonAutos()
    {
        jTPPantallaAdmin.setSelectedIndex(4);
    }

    private void BotonFacturas()
    {
        jTPPantallaAdmin.setSelectedIndex(5);
    }

    private void BotonAdministradores()
    {
        jTPPantallaAdmin.setSelectedIndex(24);
    }

    private void BotonConsultarEmpleados()
    {
        jTPPantallaAdmin.setSelectedIndex(20);
        cargarEmpleadosEnTabla(jTConsultarE);
    }

    private void BotonConsultarClientes()
    {
        jTPPantallaAdmin.setSelectedIndex(21);
        cargarClientesEnTabla(jTConsultarC);
    }

    private void BotonConsultarAutos()
    {
        jTPPantallaAdmin.setSelectedIndex(22);
        cargarAutosEnTabla(jTConsultarA);
    }

    private void BotonConsultarFacturas()
    {
        jTPPantallaAdmin.setSelectedIndex(23);
        cargarFacturasEnTabla(jTConsultarF);
    }

    private void jTFNombreYApellidos(java.awt.event.KeyEvent evt)
    {
        char c = evt.getKeyChar();
        JTextField textField = (JTextField) evt.getSource();
        String currentText = textField.getText();

        // Permite: letras, espacios, BACKSPACE, DELETE
        if (!(Character.isLetter(c) || Character.isWhitespace(c)
                || c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
            return;
        }

        // Limita a 15 caracteres (sin contar teclas de borrado)
        if (currentText.length() >= 35 && !(c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
        }
    }

    private void jTFMarcaYModelo(java.awt.event.KeyEvent evt)
    {
        char c = evt.getKeyChar();
        JTextField textField = (JTextField) evt.getSource();
        String currentText = textField.getText();

        // Permite: letras, espacios, BACKSPACE, DELETE
        if (!(Character.isLetter(c) || Character.isWhitespace(c)
                || c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
            return;
        }

        // Limita a 15 caracteres (sin contar teclas de borrado)
        if (currentText.length() >= 15 && !(c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
        }
    }

    private void jTFAnio(java.awt.event.KeyEvent evt)
    {
        char c = evt.getKeyChar();
        JTextField field = (JTextField) evt.getSource();
        String currentText = field.getText();
        String newText = currentText + (Character.isDigit(c) ? c : ""); // Texto potencial

        // Solo permite dígitos, BACKSPACE y DELETE
        if (!(Character.isDigit(c) || c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
            return;
        }

        // Evita que empiece con 0
        if (currentText.isEmpty() && c == '0')
        {
            evt.consume();
            return;
        }

        // Limita a 4 dígitos
        if (currentText.length() >= 4 && Character.isDigit(c))
        {
            evt.consume();
            return;
        }

        // Validación del rango 1900-3000 (solo si ya tiene 4 dígitos)
        if (newText.length() == 4)
        {
            try
            {
                int year = Integer.parseInt(newText);
                if (year < 1900 || year > 3000)
                {
                    evt.consume();
                    JOptionPane.showMessageDialog(null,
                            "El año debe estar entre 1900 y 3000",
                            "Año inválido",
                            JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException e)
            {
                evt.consume();
            }
        }
    }

    private void jTFPlaca(java.awt.event.KeyEvent evt)
    {
        JTextField field = (JTextField) evt.getSource();
        String currentText = field.getText();
        char c = evt.getKeyChar();
        int length = currentText.length();

        // Permitir BACKSPACE y DELETE siempre
        if (c == evt.VK_BACK_SPACE || c == evt.VK_DELETE)
        {
            return;
        }

        // Según la posición del cursor, validar qué caracteres se permiten
        if (length <= 2)
        {
            // Primeros 3 caracteres: solo letras mayúsculas
            if (!Character.isLetter(c) || !Character.isUpperCase(c))
            {
                evt.consume();
            }
        } else if (length == 3)
        {
            // Cuarto carácter: debe ser guión
            if (c != '-')
            {
                evt.consume();
            }
        } else if (length >= 4 && length <= 5)
        {
            // Posiciones 5-6: solo números
            if (!Character.isDigit(c))
            {
                evt.consume();
            }
        } else if (length == 6)
        {
            // Séptimo carácter: debe ser guión
            if (c != '-')
            {
                evt.consume();
            }
        } else if (length >= 7 && length <= 8)
        {
            // Posiciones 8-9: solo números
            if (!Character.isDigit(c))
            {
                evt.consume();
            }
        } else
        {
            // No permitir más de 9 caracteres (HHY-22-11)
            evt.consume();
        }

        // Convertir automáticamente letras a mayúsculas
        if (Character.isLetter(c))
        {
            evt.setKeyChar(Character.toUpperCase(c));
        }
    }

    private void jTFProblema(java.awt.event.KeyEvent evt)
    {
        char c = evt.getKeyChar();
        JTextField field = (JTextField) evt.getSource();
        String currentText = field.getText();

        // Caracteres permitidos: letras, espacios, ñ, vocales acentuadas y teclas de control
        boolean isValidChar = Character.isLetter(c)
                || Character.isWhitespace(c)
                || c == 'ñ' || c == 'Ñ'
                || c == 'á' || c == 'é' || c == 'í' || c == 'ó' || c == 'ú'
                || c == 'Á' || c == 'É' || c == 'Í' || c == 'Ó' || c == 'Ú'
                || c == evt.VK_BACK_SPACE || c == evt.VK_DELETE;

        if (!isValidChar)
        {
            evt.consume();
            return;
        }

        // Limitar a 35 caracteres (excepto para teclas de borrado)
        if (currentText.length() >= 35 && !(c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
        }

        // Opcional: Convertir a mayúsculas automáticamente
        if (Character.isLetter(c))
        {
            evt.setKeyChar(Character.toUpperCase(c));
        }
    }

    private void jTFNumeros(java.awt.event.KeyEvent evt)
    {
        char c = evt.getKeyChar();
        JTextField field = (JTextField) evt.getSource();
        String currentText = field.getText();

        // Permite: dígitos (0-9), BACKSPACE (borrar), DELETE (suprimir)
        if (!(Character.isDigit(c) || c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume(); // Cancela el carácter si no es válido
            return;
        }

        // Limita a 15 dígitos (excepto para teclas de borrado)
        if (currentText.length() >= 15 && Character.isDigit(c))
        {
            evt.consume();
        }
    }

    private void jTFSueldo(java.awt.event.KeyEvent evt)
    {
        char c = evt.getKeyChar();
        JTextField field = (JTextField) evt.getSource();
        String currentText = field.getText();

        // Permite: dígitos, un punto, BACKSPACE y DELETE
        if (!(Character.isDigit(c) || c == '.' || c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
            return;
        }

        // Validación del punto decimal
        if (c == '.')
        {
            // No permitir más de un punto
            if (currentText.contains("."))
            {
                evt.consume();
                return;
            }
            // No permitir punto al inicio
            if (currentText.isEmpty())
            {
                evt.consume();
                return;
            }
        }

        // No permitir que empiece con 0
        if (currentText.isEmpty() && c == '0')
        {
            evt.consume();
            return;
        }

        // Limitar longitud total a 10 caracteres
        if (currentText.length() >= 10 && !(c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
        }
    }

    private void jTFTelefono(java.awt.event.KeyEvent evt)
    {
        char c = evt.getKeyChar();
        JTextField source = (JTextField) evt.getSource();
        String currentText = source.getText();

        // Permite: dígitos (1-9), BACKSPACE, DELETE
        if (!(Character.isDigit(c) || c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
            return;
        }

        // Validaciones específicas para números de teléfono
        if (Character.isDigit(c))
        {
            // No permitir que empiece con 0
            if (currentText.isEmpty() && c == '0')
            {
                evt.consume();
                return;
            }

            // No permitir más de 10 dígitos
            if (currentText.length() >= 10)
            {
                evt.consume();
                return;
            }
        }
    }

    private void jTFUsuario(java.awt.event.KeyEvent evt)
    {
        char c = evt.getKeyChar();
        JTextField field = (JTextField) evt.getSource();
        String currentText = field.getText();

        // Permite: letras, números, caracteres especiales en español, BACKSPACE, DELETE
        if (!(Character.isLetterOrDigit(c)
                || c == 'ñ' || c == 'Ñ'
                || c == 'á' || c == 'é' || c == 'í' || c == 'ó' || c == 'ú'
                || c == 'Á' || c == 'É' || c == 'Í' || c == 'Ó' || c == 'Ú'
                || c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
            return;
        }

        // Limita a 15 caracteres (excepto para teclas de borrado)
        if (currentText.length() >= 15 && !(c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
        }
    }

    private void jTFContrasenia(java.awt.event.KeyEvent evt)
    {
        char c = evt.getKeyChar();
        JTextField field = (JTextField) evt.getSource();
        String currentText = field.getText();

        // Permite: letras, números, caracteres especiales en español, BACKSPACE, DELETE
        if (!(Character.isLetterOrDigit(c)
                || c == 'ñ' || c == 'Ñ'
                || c == 'á' || c == 'é' || c == 'í' || c == 'ó' || c == 'ú'
                || c == 'Á' || c == 'É' || c == 'Í' || c == 'Ó' || c == 'Ú'
                || c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
            return;
        }

        // Limita a 15 caracteres (excepto para teclas de borrado)
        if (currentText.length() >= 15 && !(c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
        }
    }

    private void jTFCorreo(java.awt.event.KeyEvent evt)
    {
        char c = evt.getKeyChar();
        JTextField field = (JTextField) evt.getSource();
        String currentText = field.getText();

        // Caracteres permitidos en emails (según RFC 5322)
        boolean isValidChar = Character.isLetterOrDigit(c)
                || c == '.' || c == '-' || c == '_' || c == '@' || c == '+'
                || c == '!' || c == '#' || c == '$' || c == '%' || c == '&'
                || c == '\'' || c == '*' || c == '/' || c == '=' || c == '?'
                || c == '^' || c == '`' || c == '{' || c == '|' || c == '}'
                || c == '~' || c == evt.VK_BACK_SPACE || c == evt.VK_DELETE;

        if (!isValidChar)
        {
            evt.consume();
            return;
        }

        // Limitar longitud máxima (254 es el máximo según RFC)
        if (currentText.length() >= 35 && !(c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
        }

        // Validación adicional para evitar múltiples @
        if (c == '@' && currentText.contains("@"))
        {
            evt.consume();
        }
    }

    private void jTFDireccion(java.awt.event.KeyEvent evt)
    {
        char c = evt.getKeyChar();
        JTextField field = (JTextField) evt.getSource();
        String currentText = field.getText();

        // Caracteres permitidos en direcciones:
        boolean isValidChar = Character.isLetterOrDigit(c)
                || Character.isWhitespace(c)
                || c == '.' || c == ',' || c == '#' || c == '-' || c == '/'
                || c == 'á' || c == 'é' || c == 'í' || c == 'ó' || c == 'ú'
                || c == 'Á' || c == 'É' || c == 'Í' || c == 'Ó' || c == 'Ú'
                || c == 'ñ' || c == 'Ñ'
                || c == evt.VK_BACK_SPACE || c == evt.VK_DELETE;

        if (!isValidChar)
        {
            evt.consume();
            return;
        }

        // Limitar longitud máxima (ej. 150 caracteres)
        if (currentText.length() >= 150 && !(c == evt.VK_BACK_SPACE || c == evt.VK_DELETE))
        {
            evt.consume();
        }
    }

    private void ponerColorNegroJTF(JTextField campo)
    {
        campo.setForeground(new Color(0, 0, 0));
    }

    private void jTFTextoPordefecto(JTextField campo)
    {
        campo.setForeground(new Color(170, 170, 170));
        campo.setText("LLena el campo");
    }

    private void jTFTextoPorDefectoFoco(java.awt.event.FocusEvent evt)
    {
        JTextField field = (JTextField) evt.getSource();
        if (field.getText().trim().isEmpty())
        {
            field.setText("LLena el campo");
            field.setForeground(new Color(170, 170, 170)); // Opcional: cambiar color a gris
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        jPFondoPA = new javax.swing.JPanel();
        jPBarraLAteral = new javax.swing.JPanel();
        jPIconoTaller = new javax.swing.JPanel();
        panelRIconoTaller = new librerias.PanelRound();
        jLabel5 = new javax.swing.JLabel();
        jPBPantallaInicial = new javax.swing.JPanel();
        jPIInicio = new javax.swing.JPanel();
        jLIconoI = new javax.swing.JLabel();
        jLInicio = new javax.swing.JLabel();
        jPBotonGestionar = new javax.swing.JPanel();
        jPIconoGestionar = new javax.swing.JPanel();
        jLIconoG = new javax.swing.JLabel();
        jLGestionar = new javax.swing.JLabel();
        jPBotonReportes = new javax.swing.JPanel();
        jPIconoConsultar = new javax.swing.JPanel();
        jLIconoR = new javax.swing.JLabel();
        jLConsultar = new javax.swing.JLabel();
        jPBotonoModificar = new javax.swing.JPanel();
        jPIconoModificar = new javax.swing.JPanel();
        jLIconoM = new javax.swing.JLabel();
        jLModificar = new javax.swing.JLabel();
        jPBotonSalir = new javax.swing.JPanel();
        jLSalir = new javax.swing.JLabel();
        jTPPantallaAdmin = new javax.swing.JTabbedPane();
        jPPrincipal = new javax.swing.JPanel();
        panelRPA = new librerias.PanelRound();
        jLPA = new javax.swing.JLabel();
        panelRB = new librerias.PanelRound();
        jLB = new javax.swing.JLabel();
        jLIconoEmpresa = new javax.swing.JLabel();
        jPGestionar = new javax.swing.JPanel();
        panelRPG = new librerias.PanelRound();
        jLPA1 = new javax.swing.JLabel();
        panelRSOG = new librerias.PanelRound();
        jLabel9 = new javax.swing.JLabel();
        panelRBGE = new librerias.PanelRound();
        jLGAC2 = new javax.swing.JLabel();
        jLICAGA2 = new javax.swing.JLabel();
        panelRBGC = new librerias.PanelRound();
        jLGAC3 = new javax.swing.JLabel();
        jLICAGA3 = new javax.swing.JLabel();
        panelRBGA = new librerias.PanelRound();
        jLGAC4 = new javax.swing.JLabel();
        jLICAGA4 = new javax.swing.JLabel();
        panelRBGF = new librerias.PanelRound();
        jLGAC5 = new javax.swing.JLabel();
        jLICAGA5 = new javax.swing.JLabel();
        panelRBGAd = new librerias.PanelRound();
        jLGAC1 = new javax.swing.JLabel();
        jLICAGA6 = new javax.swing.JLabel();
        jPGestionarEmpleados = new javax.swing.JPanel();
        panelRGEmpleados = new librerias.PanelRound();
        jLPGE = new javax.swing.JLabel();
        panelRBAE = new librerias.PanelRound();
        jLGEA = new javax.swing.JLabel();
        jLIGEA = new javax.swing.JLabel();
        panelRBME = new librerias.PanelRound();
        jLGEM = new javax.swing.JLabel();
        jLIGEM = new javax.swing.JLabel();
        panelRBEE = new librerias.PanelRound();
        jLGEE = new javax.swing.JLabel();
        jLIGEE = new javax.swing.JLabel();
        panelRSOE = new librerias.PanelRound();
        jLabel21 = new javax.swing.JLabel();
        jPGestionarClientes = new javax.swing.JPanel();
        panelRGClientes = new librerias.PanelRound();
        jLPA4 = new javax.swing.JLabel();
        panelRBAC = new librerias.PanelRound();
        jLGAC = new javax.swing.JLabel();
        jLIGAC = new javax.swing.JLabel();
        panelRBMC = new librerias.PanelRound();
        jLGMC = new javax.swing.JLabel();
        jLIGMC = new javax.swing.JLabel();
        panelRBEC = new librerias.PanelRound();
        jLGEC = new javax.swing.JLabel();
        jLIGEC = new javax.swing.JLabel();
        panelRSOC = new librerias.PanelRound();
        jLabel14 = new javax.swing.JLabel();
        jPGestionarAutos = new javax.swing.JPanel();
        panelRGAutos = new librerias.PanelRound();
        jLPA3 = new javax.swing.JLabel();
        panelRBAA = new librerias.PanelRound();
        jLGAA = new javax.swing.JLabel();
        jLICAGA = new javax.swing.JLabel();
        panelRBMA = new librerias.PanelRound();
        jLGAM = new javax.swing.JLabel();
        jLIGAM = new javax.swing.JLabel();
        panelRBEA = new librerias.PanelRound();
        jLGAE = new javax.swing.JLabel();
        jLIGAE = new javax.swing.JLabel();
        panelRSOA = new librerias.PanelRound();
        jLabel7 = new javax.swing.JLabel();
        jPGestionarFacturas = new javax.swing.JPanel();
        panelRGFacturas = new librerias.PanelRound();
        jLPA5 = new javax.swing.JLabel();
        panelRBAF = new librerias.PanelRound();
        jLGAA1 = new javax.swing.JLabel();
        jLICAGA1 = new javax.swing.JLabel();
        panelRBMF = new librerias.PanelRound();
        jLGAM1 = new javax.swing.JLabel();
        jLIGAM1 = new javax.swing.JLabel();
        panelRBEF = new librerias.PanelRound();
        jLGAE1 = new javax.swing.JLabel();
        jLIGAE1 = new javax.swing.JLabel();
        panelRSOF = new librerias.PanelRound();
        jLabel8 = new javax.swing.JLabel();
        jPConsultar = new javax.swing.JPanel();
        panelRPA5 = new librerias.PanelRound();
        jLPA6 = new javax.swing.JLabel();
        panelRBCE = new librerias.PanelRound();
        jLGAC6 = new javax.swing.JLabel();
        jLICAGA7 = new javax.swing.JLabel();
        panelRBCC = new librerias.PanelRound();
        jLGAC7 = new javax.swing.JLabel();
        jLICAGA8 = new javax.swing.JLabel();
        panelRBCA = new librerias.PanelRound();
        jLGAC8 = new javax.swing.JLabel();
        jLICAGA9 = new javax.swing.JLabel();
        panelRBCF = new librerias.PanelRound();
        jLGAC9 = new javax.swing.JLabel();
        jLICAGA10 = new javax.swing.JLabel();
        jPGenerar = new javax.swing.JPanel();
        panelRPM = new librerias.PanelRound();
        jLPM = new javax.swing.JLabel();
        jCBGenerarTF = new javax.swing.JComboBox<>();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTGenerarTF = new javax.swing.JTable();
        pRBotonGenerarT = new librerias.PanelRound();
        jLAceptarAE6 = new javax.swing.JLabel();
        pRBotonGenerarF = new librerias.PanelRound();
        jLAceptarAE7 = new javax.swing.JLabel();
        jPAgregarEmpleados = new javax.swing.JPanel();
        panelRPAAE = new librerias.PanelRound();
        jLPAAE = new javax.swing.JLabel();
        panelRound2 = new librerias.PanelRound();
        jLNombreAE = new javax.swing.JLabel();
        jTFNombreAE = new javax.swing.JTextField();
        panelRound3 = new librerias.PanelRound();
        jLApellidosAE = new javax.swing.JLabel();
        jTFApellidosAE = new javax.swing.JTextField();
        panelRound4 = new librerias.PanelRound();
        jLUsuarioAE = new javax.swing.JLabel();
        jTFUsuarioAE = new javax.swing.JTextField();
        panelRound5 = new librerias.PanelRound();
        jLContraseniaAE = new javax.swing.JLabel();
        jTFContraseniaAE = new javax.swing.JTextField();
        panelRound6 = new librerias.PanelRound();
        jLPuestoAE = new javax.swing.JLabel();
        jCBPuesto = new javax.swing.JComboBox<>();
        panelRound7 = new librerias.PanelRound();
        jLTelefonoAE = new javax.swing.JLabel();
        jTFTelefonoAE = new javax.swing.JTextField();
        panelRound8 = new librerias.PanelRound();
        jLEstadoAE = new javax.swing.JLabel();
        jCBEstado = new javax.swing.JComboBox<>();
        panelRound9 = new librerias.PanelRound();
        jTFSueldoAE = new javax.swing.JTextField();
        jLSueldoAE1 = new javax.swing.JLabel();
        pRBotonAceptarAE = new librerias.PanelRound();
        jLAceptarAE = new javax.swing.JLabel();
        jPModificarEmpleados = new javax.swing.JPanel();
        panelRPAAE4 = new librerias.PanelRound();
        jLPAAE3 = new javax.swing.JLabel();
        panelRound23 = new librerias.PanelRound();
        jLNombreME = new javax.swing.JLabel();
        jTFNombreME = new javax.swing.JTextField();
        panelRound25 = new librerias.PanelRound();
        jLApellidosME = new javax.swing.JLabel();
        jTFApellidosME = new javax.swing.JTextField();
        panelRound26 = new librerias.PanelRound();
        jLUsuarioME = new javax.swing.JLabel();
        jTFUsuarioME = new javax.swing.JTextField();
        panelRound28 = new librerias.PanelRound();
        jLContraseniaME = new javax.swing.JLabel();
        jTFContraseniaME = new javax.swing.JTextField();
        panelRound29 = new librerias.PanelRound();
        jLPuestoME = new javax.swing.JLabel();
        jCBPuestoME = new javax.swing.JComboBox<>();
        panelRound30 = new librerias.PanelRound();
        jLTelefonoME = new javax.swing.JLabel();
        jTFTelefonoME = new javax.swing.JTextField();
        panelRound33 = new librerias.PanelRound();
        jLEmpleadoME = new javax.swing.JLabel();
        jCBEmpleadoME = new javax.swing.JComboBox<>();
        panelRound34 = new librerias.PanelRound();
        jTFSueldoME = new javax.swing.JTextField();
        jLSueldoME = new javax.swing.JLabel();
        pRBotonAceptarME = new librerias.PanelRound();
        jLAceptarAE2 = new javax.swing.JLabel();
        panelRound35 = new librerias.PanelRound();
        jLEstadoME = new javax.swing.JLabel();
        jCBEstadoME = new javax.swing.JComboBox<>();
        jPEliminarEmpleados = new javax.swing.JPanel();
        panelRPAEE = new librerias.PanelRound();
        jLPAEE = new javax.swing.JLabel();
        panelRound55 = new librerias.PanelRound();
        jLEmpleadoEE = new javax.swing.JLabel();
        jCBEmpleadoEE = new javax.swing.JComboBox<>();
        pRBotonEliminarE = new librerias.PanelRound();
        jLAceptarAA4 = new javax.swing.JLabel();
        jPAgregarCliente = new javax.swing.JPanel();
        panelRPAAE1 = new librerias.PanelRound();
        jPAgregarClientes = new javax.swing.JLabel();
        panelRound10 = new librerias.PanelRound();
        jLNombreAC = new javax.swing.JLabel();
        jTFNombreAC = new javax.swing.JTextField();
        panelRound11 = new librerias.PanelRound();
        jLApellidosAC = new javax.swing.JLabel();
        jTFApellidosAC = new javax.swing.JTextField();
        panelRound12 = new librerias.PanelRound();
        jLTelefonoAC = new javax.swing.JLabel();
        jTFTelefonoAC = new javax.swing.JTextField();
        panelRound13 = new librerias.PanelRound();
        jLCorreoAC = new javax.swing.JLabel();
        jTFCorreoAC = new javax.swing.JTextField();
        panelRound15 = new librerias.PanelRound();
        jLDireccionAC = new javax.swing.JLabel();
        jTFDireccionAC = new javax.swing.JTextField();
        pRBotonAceptarAC = new librerias.PanelRound();
        jLAceptarAE1 = new javax.swing.JLabel();
        jPModificarClientes = new javax.swing.JPanel();
        pRBotonAceptarMC = new librerias.PanelRound();
        jLAceptarAE3 = new javax.swing.JLabel();
        jPModificarCliente = new javax.swing.JPanel();
        panelRPAAE6 = new librerias.PanelRound();
        jPAgregarClientes1 = new javax.swing.JLabel();
        panelRound45 = new librerias.PanelRound();
        jLNombreMC = new javax.swing.JLabel();
        jTFNombreMC = new javax.swing.JTextField();
        panelRound46 = new librerias.PanelRound();
        jLApellidosMC = new javax.swing.JLabel();
        jTFApellidosMC = new javax.swing.JTextField();
        panelRound47 = new librerias.PanelRound();
        jLTelefonoMC = new javax.swing.JLabel();
        jTFTelefonoMC = new javax.swing.JTextField();
        panelRound48 = new librerias.PanelRound();
        jLCorreoMC = new javax.swing.JLabel();
        jTFCorreoMC = new javax.swing.JTextField();
        panelRound49 = new librerias.PanelRound();
        jLDireccionMC = new javax.swing.JLabel();
        jTFDireccionMC = new javax.swing.JTextField();
        panelRound42 = new librerias.PanelRound();
        jLClienteMC = new javax.swing.JLabel();
        jCBClienteMC = new javax.swing.JComboBox<>();
        jPEliminarClientes = new javax.swing.JPanel();
        panelRPAEC = new librerias.PanelRound();
        jLPAEC = new javax.swing.JLabel();
        panelRound56 = new librerias.PanelRound();
        jLClienteEC = new javax.swing.JLabel();
        jCBClienteEC = new javax.swing.JComboBox<>();
        pRBotonEliminarC = new librerias.PanelRound();
        jLAceptarAA5 = new javax.swing.JLabel();
        jPAgregarAutos = new javax.swing.JPanel();
        panelRPAAE2 = new librerias.PanelRound();
        jLPAAE1 = new javax.swing.JLabel();
        panelRound14 = new librerias.PanelRound();
        jLMarcaAA = new javax.swing.JLabel();
        jTFMarcaAA = new javax.swing.JTextField();
        panelRound16 = new librerias.PanelRound();
        jLModeloAA = new javax.swing.JLabel();
        jTFModeloAA = new javax.swing.JTextField();
        panelRound17 = new librerias.PanelRound();
        jLAnioAA = new javax.swing.JLabel();
        jTFAnioAA = new javax.swing.JTextField();
        panelRound18 = new librerias.PanelRound();
        jLPlacaAA = new javax.swing.JLabel();
        jTFPlacaAA = new javax.swing.JTextField();
        panelRound19 = new librerias.PanelRound();
        jLEmpleadosAA = new javax.swing.JLabel();
        jCBEmpleadosAA = new javax.swing.JComboBox<>();
        panelRound20 = new librerias.PanelRound();
        jLOtroAA = new javax.swing.JLabel();
        jTFOtroAA = new javax.swing.JTextField();
        panelRound21 = new librerias.PanelRound();
        jLClienteAA = new javax.swing.JLabel();
        jCBClienteAA = new javax.swing.JComboBox<>();
        panelRound22 = new librerias.PanelRound();
        jLEstadoAA = new javax.swing.JLabel();
        jCBEstadoAA = new javax.swing.JComboBox<>();
        pRBotonAceptarAA = new librerias.PanelRound();
        jLAceptarAA = new javax.swing.JLabel();
        panelRound64 = new librerias.PanelRound();
        jLProblemaAA1 = new javax.swing.JLabel();
        jCBProblemaAA = new javax.swing.JComboBox<>();
        jPModificarAutos = new javax.swing.JPanel();
        panelRPAAE7 = new librerias.PanelRound();
        jLPAAE5 = new javax.swing.JLabel();
        panelRound36 = new librerias.PanelRound();
        jLMarcaMA = new javax.swing.JLabel();
        jTFMarcaMA = new javax.swing.JTextField();
        panelRound37 = new librerias.PanelRound();
        jLModeloMA = new javax.swing.JLabel();
        jTFModeloMA = new javax.swing.JTextField();
        panelRound38 = new librerias.PanelRound();
        jLAnioMA = new javax.swing.JLabel();
        jTFAnioMA = new javax.swing.JTextField();
        panelRound39 = new librerias.PanelRound();
        jLPlacaMA = new javax.swing.JLabel();
        jTFPlacaMA = new javax.swing.JTextField();
        panelRound40 = new librerias.PanelRound();
        jLEmpleadosMA = new javax.swing.JLabel();
        jCBEmpleadosMA = new javax.swing.JComboBox<>();
        panelRound41 = new librerias.PanelRound();
        jLOtroMA = new javax.swing.JLabel();
        jTFOtroMA = new javax.swing.JTextField();
        panelRound43 = new librerias.PanelRound();
        jLAutosMA = new javax.swing.JLabel();
        jCBCAutosMA = new javax.swing.JComboBox<>();
        panelRound44 = new librerias.PanelRound();
        jLEstadoMA = new javax.swing.JLabel();
        jCBEstadoMA = new javax.swing.JComboBox<>();
        pRBotonAceptarMA = new librerias.PanelRound();
        jLAceptarAA2 = new javax.swing.JLabel();
        panelRound50 = new librerias.PanelRound();
        jLClienteMA = new javax.swing.JLabel();
        jCBClienteMA = new javax.swing.JComboBox<>();
        panelRound65 = new librerias.PanelRound();
        jLProblemaMA = new javax.swing.JLabel();
        jCBProblemaMA = new javax.swing.JComboBox<>();
        jPEliminarAutos = new javax.swing.JPanel();
        panelRPAEA = new librerias.PanelRound();
        jLPAEA = new javax.swing.JLabel();
        panelRound57 = new librerias.PanelRound();
        jLAutoEA = new javax.swing.JLabel();
        jCBAutoEA = new javax.swing.JComboBox<>();
        pRBotonEliminarA = new librerias.PanelRound();
        jLAceptarAA6 = new javax.swing.JLabel();
        jPAgregarFactura = new javax.swing.JPanel();
        panelRPAAE3 = new librerias.PanelRound();
        jLPAAE2 = new javax.swing.JLabel();
        panelRound24 = new librerias.PanelRound();
        jLTotalAF = new javax.swing.JLabel();
        jTFTotalAF = new javax.swing.JTextField();
        panelRound27 = new librerias.PanelRound();
        jLAutoAF = new javax.swing.JLabel();
        jCBAutoAF = new javax.swing.JComboBox<>();
        pRBotonAceptarAF = new librerias.PanelRound();
        jLAceptarAA1 = new javax.swing.JLabel();
        panelRound31 = new librerias.PanelRound();
        jLEstadoAF = new javax.swing.JLabel();
        jCBEstadoAF = new javax.swing.JComboBox<>();
        panelRound32 = new librerias.PanelRound();
        jLMPagoAF = new javax.swing.JLabel();
        jCBMPagoAF = new javax.swing.JComboBox<>();
        jPModificarFactura = new javax.swing.JPanel();
        panelRPAAE8 = new librerias.PanelRound();
        jLPAAE6 = new javax.swing.JLabel();
        panelRound51 = new librerias.PanelRound();
        jLTotalMF = new javax.swing.JLabel();
        jTFTotalMF = new javax.swing.JTextField();
        panelRound52 = new librerias.PanelRound();
        jLFacturaMF = new javax.swing.JLabel();
        jCBFacturaMF = new javax.swing.JComboBox<>();
        pRBotonAceptarMF = new librerias.PanelRound();
        jLAceptarAA3 = new javax.swing.JLabel();
        panelRound53 = new librerias.PanelRound();
        jLEstadoMF = new javax.swing.JLabel();
        jCBEstadoMF = new javax.swing.JComboBox<>();
        panelRound54 = new librerias.PanelRound();
        jLMPagoMF = new javax.swing.JLabel();
        jCBMPagoMF = new javax.swing.JComboBox<>();
        jPEliminarFactura = new javax.swing.JPanel();
        panelRPA13 = new librerias.PanelRound();
        jLPAEF = new javax.swing.JLabel();
        panelRound58 = new librerias.PanelRound();
        jLFacturaEF = new javax.swing.JLabel();
        jCBFacturaEF = new javax.swing.JComboBox<>();
        pRBotonEliminarF = new librerias.PanelRound();
        jLAceptarAA7 = new javax.swing.JLabel();
        jPConsultarE = new javax.swing.JPanel();
        panelRPB1 = new librerias.PanelRound();
        jLPA7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTConsultarE = new javax.swing.JTable();
        jPConsultarC = new javax.swing.JPanel();
        panelRPB2 = new librerias.PanelRound();
        jLPA8 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTConsultarC = new javax.swing.JTable();
        jPConsultarA = new javax.swing.JPanel();
        panelRPB3 = new librerias.PanelRound();
        jLPA9 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTConsultarA = new javax.swing.JTable();
        jPConsultarF = new javax.swing.JPanel();
        panelRPB4 = new librerias.PanelRound();
        jLPA10 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTConsultarF = new javax.swing.JTable();
        jPGestionarAdministradores = new javax.swing.JPanel();
        panelRGEmpleados1 = new librerias.PanelRound();
        jLPGE1 = new javax.swing.JLabel();
        panelRBAAd = new librerias.PanelRound();
        jLGEA1 = new javax.swing.JLabel();
        jLIGEA1 = new javax.swing.JLabel();
        panelRBEAd = new librerias.PanelRound();
        jLGEE1 = new javax.swing.JLabel();
        jLIGEE1 = new javax.swing.JLabel();
        panelRSOE1 = new librerias.PanelRound();
        jLabel22 = new javax.swing.JLabel();
        jPAgregarAdministrador = new javax.swing.JPanel();
        panelRPAAE9 = new librerias.PanelRound();
        jPAgregarClientes2 = new javax.swing.JLabel();
        panelRound59 = new librerias.PanelRound();
        jLNombreAAd = new javax.swing.JLabel();
        jTFNombreAAd = new javax.swing.JTextField();
        panelRound60 = new librerias.PanelRound();
        jLApellidosAAd = new javax.swing.JLabel();
        jTFApellidosAAd = new javax.swing.JTextField();
        panelRound61 = new librerias.PanelRound();
        jLUsuarioAAd = new javax.swing.JLabel();
        jTFUsuarioAAd = new javax.swing.JTextField();
        panelRound62 = new librerias.PanelRound();
        jLContraseniaAAd = new javax.swing.JLabel();
        jTFContraseniaAAd = new javax.swing.JTextField();
        pRBotonAceptarAAd = new librerias.PanelRound();
        jLAceptarAAd = new javax.swing.JLabel();
        jPEliminarAdministrador = new javax.swing.JPanel();
        panelRPA14 = new librerias.PanelRound();
        jLPAEF1 = new javax.swing.JLabel();
        panelRound63 = new librerias.PanelRound();
        jLAdministradorEAd = new javax.swing.JLabel();
        jCBAdministradorEAd = new javax.swing.JComboBox<>();
        pRBotonEliminarAd = new librerias.PanelRound();
        jLBEliminarAd = new javax.swing.JLabel();
        jPBase = new javax.swing.JPanel();
        panelRPB = new librerias.PanelRound();
        jLPA2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1000, 700));
        setResizable(false);
        setSize(new java.awt.Dimension(1000, 700));

        jPFondoPA.setBackground(new java.awt.Color(255, 255, 255));
        jPFondoPA.setMaximumSize(new java.awt.Dimension(1000, 700));
        jPFondoPA.setMinimumSize(new java.awt.Dimension(100, 700));
        jPFondoPA.setLayout(null);

        jPBarraLAteral.setBackground(new java.awt.Color(237, 41, 57));
        jPBarraLAteral.setMaximumSize(new java.awt.Dimension(250, 700));
        jPBarraLAteral.setMinimumSize(new java.awt.Dimension(250, 700));
        jPBarraLAteral.setPreferredSize(new java.awt.Dimension(250, 700));
        jPBarraLAteral.setLayout(null);

        jPIconoTaller.setBackground(new java.awt.Color(237, 41, 57));
        jPIconoTaller.setMaximumSize(new java.awt.Dimension(250, 250));
        jPIconoTaller.setLayout(null);

        panelRIconoTaller.setBackground(new java.awt.Color(255, 255, 255));
        panelRIconoTaller.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRIconoTaller.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRIconoTaller.setPreferredSize(new java.awt.Dimension(150, 150));
        panelRIconoTaller.setRoundBottomLeft(150);
        panelRIconoTaller.setRoundBottomRight(150);
        panelRIconoTaller.setRoundTopLeft(150);
        panelRIconoTaller.setRoundTopRight(150);
        panelRIconoTaller.setLayout(null);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Auto.png"))); // NOI18N
        panelRIconoTaller.add(jLabel5);
        jLabel5.setBounds(10, 10, 128, 128);

        jPIconoTaller.add(panelRIconoTaller);
        panelRIconoTaller.setBounds(50, 50, 150, 150);

        jPBarraLAteral.add(jPIconoTaller);
        jPIconoTaller.setBounds(0, 0, 250, 260);

        jPBPantallaInicial.setBackground(new java.awt.Color(220, 220, 220));
        jPBPantallaInicial.setMaximumSize(new java.awt.Dimension(250, 50));
        jPBPantallaInicial.setMinimumSize(new java.awt.Dimension(250, 50));
        jPBPantallaInicial.setPreferredSize(new java.awt.Dimension(250, 50));
        jPBPantallaInicial.setLayout(null);

        jPIInicio.setBackground(new java.awt.Color(255, 255, 255));
        jPIInicio.setMaximumSize(new java.awt.Dimension(50, 50));
        jPIInicio.setMinimumSize(new java.awt.Dimension(50, 50));
        jPIInicio.setLayout(null);

        jLIconoI.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIconoI.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Inicio.png"))); // NOI18N
        jPIInicio.add(jLIconoI);
        jLIconoI.setBounds(-5, 0, 60, 50);

        jPBPantallaInicial.add(jPIInicio);
        jPIInicio.setBounds(0, 0, 50, 50);

        jLInicio.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLInicio.setText(" Inicio");
        jLInicio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLInicio.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLInicioMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLInicioMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLInicioMouseExited(evt);
            }
        });
        jPBPantallaInicial.add(jLInicio);
        jLInicio.setBounds(50, 0, 200, 50);

        jPBarraLAteral.add(jPBPantallaInicial);
        jPBPantallaInicial.setBounds(0, 270, 250, 50);

        jPBotonGestionar.setBackground(new java.awt.Color(220, 220, 220));
        jPBotonGestionar.setMaximumSize(new java.awt.Dimension(250, 50));
        jPBotonGestionar.setMinimumSize(new java.awt.Dimension(250, 50));
        jPBotonGestionar.setPreferredSize(new java.awt.Dimension(250, 50));
        jPBotonGestionar.setLayout(null);

        jPIconoGestionar.setBackground(new java.awt.Color(255, 255, 255));
        jPIconoGestionar.setMaximumSize(new java.awt.Dimension(50, 50));
        jPIconoGestionar.setMinimumSize(new java.awt.Dimension(50, 50));
        jPIconoGestionar.setLayout(null);

        jLIconoG.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIconoG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Gestionar.png"))); // NOI18N
        jPIconoGestionar.add(jLIconoG);
        jLIconoG.setBounds(-2, 0, 60, 50);

        jPBotonGestionar.add(jPIconoGestionar);
        jPIconoGestionar.setBounds(0, 0, 50, 50);

        jLGestionar.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGestionar.setText(" Gestionar");
        jLGestionar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGestionar.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGestionarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGestionarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGestionarMouseExited(evt);
            }
        });
        jPBotonGestionar.add(jLGestionar);
        jLGestionar.setBounds(50, 0, 200, 50);

        jPBarraLAteral.add(jPBotonGestionar);
        jPBotonGestionar.setBounds(0, 340, 250, 50);

        jPBotonReportes.setBackground(new java.awt.Color(220, 220, 220));
        jPBotonReportes.setMaximumSize(new java.awt.Dimension(250, 50));
        jPBotonReportes.setMinimumSize(new java.awt.Dimension(250, 50));
        jPBotonReportes.setLayout(null);

        jPIconoConsultar.setBackground(new java.awt.Color(255, 255, 255));
        jPIconoConsultar.setMaximumSize(new java.awt.Dimension(50, 50));
        jPIconoConsultar.setMinimumSize(new java.awt.Dimension(50, 50));
        jPIconoConsultar.setPreferredSize(new java.awt.Dimension(50, 50));
        jPIconoConsultar.setLayout(null);

        jLIconoR.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIconoR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Reporte.png"))); // NOI18N
        jPIconoConsultar.add(jLIconoR);
        jLIconoR.setBounds(-2, 0, 50, 50);

        jPBotonReportes.add(jPIconoConsultar);
        jPIconoConsultar.setBounds(0, 0, 50, 50);

        jLConsultar.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLConsultar.setText(" Consultar");
        jLConsultar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLConsultar.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLConsultarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLConsultarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLConsultarMouseExited(evt);
            }
        });
        jPBotonReportes.add(jLConsultar);
        jLConsultar.setBounds(50, 0, 200, 50);

        jPBarraLAteral.add(jPBotonReportes);
        jPBotonReportes.setBounds(0, 410, 250, 50);

        jPBotonoModificar.setBackground(new java.awt.Color(220, 220, 220));
        jPBotonoModificar.setMaximumSize(new java.awt.Dimension(250, 50));
        jPBotonoModificar.setMinimumSize(new java.awt.Dimension(250, 50));
        jPBotonoModificar.setLayout(null);

        jPIconoModificar.setBackground(new java.awt.Color(255, 255, 255));
        jPIconoModificar.setMaximumSize(new java.awt.Dimension(50, 50));
        jPIconoModificar.setMinimumSize(new java.awt.Dimension(50, 50));
        jPIconoModificar.setPreferredSize(new java.awt.Dimension(50, 50));
        jPIconoModificar.setLayout(null);

        jLIconoM.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIconoM.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Modificar.png"))); // NOI18N
        jPIconoModificar.add(jLIconoM);
        jLIconoM.setBounds(0, 0, 50, 50);

        jPBotonoModificar.add(jPIconoModificar);
        jPIconoModificar.setBounds(0, 0, 50, 50);

        jLModificar.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLModificar.setText(" Generar ticket/factura");
        jLModificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLModificar.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLModificarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLModificarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLModificarMouseExited(evt);
            }
        });
        jPBotonoModificar.add(jLModificar);
        jLModificar.setBounds(50, 0, 200, 50);

        jPBarraLAteral.add(jPBotonoModificar);
        jPBotonoModificar.setBounds(0, 480, 250, 50);

        jPBotonSalir.setBackground(new java.awt.Color(220, 220, 220));
        jPBotonSalir.setMaximumSize(new java.awt.Dimension(125, 50));
        jPBotonSalir.setMinimumSize(new java.awt.Dimension(125, 50));
        jPBotonSalir.setPreferredSize(new java.awt.Dimension(125, 50));
        jPBotonSalir.setLayout(new java.awt.BorderLayout());

        jLSalir.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLSalir.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLSalir.setText("Salir");
        jLSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLSalir.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLSalirMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLSalirMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLSalirMouseExited(evt);
            }
        });
        jPBotonSalir.add(jLSalir, java.awt.BorderLayout.CENTER);

        jPBarraLAteral.add(jPBotonSalir);
        jPBotonSalir.setBounds(60, 560, 125, 50);

        jPFondoPA.add(jPBarraLAteral);
        jPBarraLAteral.setBounds(0, 0, 250, 700);

        jTPPantallaAdmin.setMaximumSize(new java.awt.Dimension(750, 740));

        jPPrincipal.setBackground(new java.awt.Color(255, 255, 255));
        jPPrincipal.setMaximumSize(new java.awt.Dimension(750, 705));
        jPPrincipal.setMinimumSize(new java.awt.Dimension(750, 705));
        jPPrincipal.setLayout(null);

        panelRPA.setBackground(new java.awt.Color(220, 220, 220));
        panelRPA.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPA.setRoundBottomLeft(50);
        panelRPA.setRoundBottomRight(50);
        panelRPA.setRoundTopLeft(50);
        panelRPA.setRoundTopRight(50);
        panelRPA.setLayout(new java.awt.BorderLayout());

        jLPA.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPA.setText("Administrador");
        panelRPA.add(jLPA, java.awt.BorderLayout.CENTER);

        jPPrincipal.add(panelRPA);
        panelRPA.setBounds(55, 49, 680, 100);

        panelRB.setBackground(new java.awt.Color(220, 220, 220));
        panelRB.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRB.setRoundBottomLeft(50);
        panelRB.setRoundBottomRight(50);
        panelRB.setRoundTopLeft(50);
        panelRB.setRoundTopRight(50);
        panelRB.setLayout(new java.awt.BorderLayout());

        jLB.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLB.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLB.setText("Bienvenid@");
        panelRB.add(jLB, java.awt.BorderLayout.CENTER);

        jPPrincipal.add(panelRB);
        panelRB.setBounds(55, 540, 680, 100);

        jLIconoEmpresa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/IconoEmpresa.png"))); // NOI18N
        jPPrincipal.add(jLIconoEmpresa);
        jLIconoEmpresa.setBounds(220, 170, 350, 350);

        jTPPantallaAdmin.addTab("tab1", jPPrincipal);

        jPGestionar.setBackground(new java.awt.Color(255, 255, 255));
        jPGestionar.setMaximumSize(new java.awt.Dimension(750, 705));
        jPGestionar.setMinimumSize(new java.awt.Dimension(750, 705));
        jPGestionar.setLayout(null);

        panelRPG.setBackground(new java.awt.Color(220, 220, 220));
        panelRPG.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPG.setRoundBottomLeft(50);
        panelRPG.setRoundBottomRight(50);
        panelRPG.setRoundTopLeft(50);
        panelRPG.setRoundTopRight(50);
        panelRPG.setLayout(new java.awt.BorderLayout());

        jLPA1.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPA1.setText("Gestionar");
        panelRPG.add(jLPA1, java.awt.BorderLayout.CENTER);

        jPGestionar.add(panelRPG);
        panelRPG.setBounds(55, 49, 680, 100);

        panelRSOG.setBackground(new java.awt.Color(237, 41, 57));
        panelRSOG.setMaximumSize(new java.awt.Dimension(350, 35));
        panelRSOG.setMinimumSize(new java.awt.Dimension(350, 35));
        panelRSOG.setPreferredSize(new java.awt.Dimension(350, 35));
        panelRSOG.setRoundBottomLeft(15);
        panelRSOG.setRoundBottomRight(15);
        panelRSOG.setRoundTopLeft(15);
        panelRSOG.setRoundTopRight(15);
        panelRSOG.setLayout(new java.awt.BorderLayout());

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Selecciona una opción");
        panelRSOG.add(jLabel9, java.awt.BorderLayout.CENTER);

        jPGestionar.add(panelRSOG);
        panelRSOG.setBounds(220, 200, 350, 35);

        panelRBGE.setBackground(new java.awt.Color(220, 220, 220));
        panelRBGE.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBGE.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBGE.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBGE.setLayout(null);

        jLGAC2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAC2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAC2.setText("Empleados");
        jLGAC2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAC2.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAC2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAC2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAC2MouseExited(evt);
            }
        });
        panelRBGE.add(jLGAC2);
        jLGAC2.setBounds(0, 126, 150, 24);

        jLICAGA2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLICAGA2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLICAGA2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/GestionarEmpleados.png"))); // NOI18N
        jLICAGA2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLICAGA2.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLICAGA2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLICAGA2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLICAGA2MouseExited(evt);
            }
        });
        panelRBGE.add(jLICAGA2);
        jLICAGA2.setBounds(0, 0, 150, 126);

        jPGestionar.add(panelRBGE);
        panelRBGE.setBounds(50, 310, 150, 150);

        panelRBGC.setBackground(new java.awt.Color(220, 220, 220));
        panelRBGC.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBGC.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBGC.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBGC.setLayout(null);

        jLGAC3.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAC3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAC3.setText("Clientes");
        jLGAC3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAC3.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAC3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAC3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAC3MouseExited(evt);
            }
        });
        panelRBGC.add(jLGAC3);
        jLGAC3.setBounds(0, 126, 150, 24);

        jLICAGA3.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLICAGA3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLICAGA3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/GestionarClientes.png"))); // NOI18N
        jLICAGA3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLICAGA3.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLICAGA3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLICAGA3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLICAGA3MouseExited(evt);
            }
        });
        panelRBGC.add(jLICAGA3);
        jLICAGA3.setBounds(0, 0, 150, 126);

        jPGestionar.add(panelRBGC);
        panelRBGC.setBounds(310, 310, 150, 150);

        panelRBGA.setBackground(new java.awt.Color(220, 220, 220));
        panelRBGA.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBGA.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBGA.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBGA.setLayout(null);

        jLGAC4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAC4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAC4.setText("Autos");
        jLGAC4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAC4.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAC4MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAC4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAC4MouseExited(evt);
            }
        });
        panelRBGA.add(jLGAC4);
        jLGAC4.setBounds(0, 126, 150, 24);

        jLICAGA4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLICAGA4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLICAGA4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/GestionarAutos.png"))); // NOI18N
        jLICAGA4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLICAGA4.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLICAGA4MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLICAGA4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLICAGA4MouseExited(evt);
            }
        });
        panelRBGA.add(jLICAGA4);
        jLICAGA4.setBounds(0, 0, 150, 126);

        jPGestionar.add(panelRBGA);
        panelRBGA.setBounds(570, 310, 150, 150);

        panelRBGF.setBackground(new java.awt.Color(220, 220, 220));
        panelRBGF.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBGF.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBGF.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBGF.setLayout(null);

        jLGAC5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAC5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAC5.setText("Facturas");
        jLGAC5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAC5.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAC5MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAC5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAC5MouseExited(evt);
            }
        });
        panelRBGF.add(jLGAC5);
        jLGAC5.setBounds(0, 126, 150, 24);

        jLICAGA5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLICAGA5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLICAGA5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/GestionarFacturas.png"))); // NOI18N
        jLICAGA5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLICAGA5.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLICAGA5MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLICAGA5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLICAGA5MouseExited(evt);
            }
        });
        panelRBGF.add(jLICAGA5);
        jLICAGA5.setBounds(0, 0, 150, 126);

        jPGestionar.add(panelRBGF);
        panelRBGF.setBounds(180, 490, 150, 150);

        panelRBGAd.setBackground(new java.awt.Color(220, 220, 220));
        panelRBGAd.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBGAd.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBGAd.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBGAd.setLayout(null);

        jLGAC1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAC1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAC1.setText("Administradores");
        jLGAC1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAC1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAC1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAC1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAC1MouseExited(evt);
            }
        });
        panelRBGAd.add(jLGAC1);
        jLGAC1.setBounds(0, 126, 150, 24);

        jLICAGA6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLICAGA6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLICAGA6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/GestionarAdministradores.png"))); // NOI18N
        jLICAGA6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLICAGA6.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLICAGA6MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLICAGA6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLICAGA6MouseExited(evt);
            }
        });
        panelRBGAd.add(jLICAGA6);
        jLICAGA6.setBounds(0, 0, 150, 126);

        jPGestionar.add(panelRBGAd);
        panelRBGAd.setBounds(450, 490, 150, 150);

        jTPPantallaAdmin.addTab("tab1", jPGestionar);

        jPGestionarEmpleados.setBackground(new java.awt.Color(255, 255, 255));
        jPGestionarEmpleados.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPGestionarEmpleados.setMaximumSize(new java.awt.Dimension(750, 705));
        jPGestionarEmpleados.setMinimumSize(new java.awt.Dimension(750, 705));
        jPGestionarEmpleados.setLayout(null);

        panelRGEmpleados.setBackground(new java.awt.Color(220, 220, 220));
        panelRGEmpleados.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRGEmpleados.setRoundBottomLeft(50);
        panelRGEmpleados.setRoundBottomRight(50);
        panelRGEmpleados.setRoundTopLeft(50);
        panelRGEmpleados.setRoundTopRight(50);
        panelRGEmpleados.setLayout(new java.awt.BorderLayout());

        jLPGE.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPGE.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPGE.setText("Gestionar empleados");
        panelRGEmpleados.add(jLPGE, java.awt.BorderLayout.CENTER);

        jPGestionarEmpleados.add(panelRGEmpleados);
        panelRGEmpleados.setBounds(55, 49, 680, 100);

        panelRBAE.setBackground(new java.awt.Color(220, 220, 220));
        panelRBAE.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBAE.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBAE.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBAE.setLayout(null);

        jLGEA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGEA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGEA.setText("Agregar");
        jLGEA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGEA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGEAMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGEAMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGEAMouseExited(evt);
            }
        });
        panelRBAE.add(jLGEA);
        jLGEA.setBounds(0, 126, 150, 24);

        jLIGEA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGEA.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLIGEA.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/AgregarEmpleado.png"))); // NOI18N
        jLIGEA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGEA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGEAMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGEAMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGEAMouseExited(evt);
            }
        });
        panelRBAE.add(jLIGEA);
        jLIGEA.setBounds(0, 0, 150, 126);

        jPGestionarEmpleados.add(panelRBAE);
        panelRBAE.setBounds(55, 352, 150, 150);

        panelRBME.setBackground(new java.awt.Color(220, 220, 220));
        panelRBME.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBME.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBME.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBME.setLayout(null);

        jLGEM.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGEM.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGEM.setText("Modificar");
        jLGEM.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGEM.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGEMMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGEMMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGEMMouseExited(evt);
            }
        });
        panelRBME.add(jLGEM);
        jLGEM.setBounds(0, 126, 150, 24);

        jLIGEM.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGEM.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLIGEM.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/ModificarT.png"))); // NOI18N
        jLIGEM.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGEM.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGEMMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGEMMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGEMMouseExited(evt);
            }
        });
        panelRBME.add(jLIGEM);
        jLIGEM.setBounds(0, 0, 150, 126);

        jPGestionarEmpleados.add(panelRBME);
        panelRBME.setBounds(315, 352, 150, 150);

        panelRBEE.setBackground(new java.awt.Color(220, 220, 220));
        panelRBEE.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBEE.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBEE.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBEE.setLayout(null);

        jLGEE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGEE.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGEE.setText("Eliminar");
        jLGEE.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGEE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGEEMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGEEMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGEEMouseExited(evt);
            }
        });
        panelRBEE.add(jLGEE);
        jLGEE.setBounds(0, 126, 150, 24);

        jLIGEE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGEE.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLIGEE.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/EliminarEmpleado.png"))); // NOI18N
        jLIGEE.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGEE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGEEMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGEEMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGEEMouseExited(evt);
            }
        });
        panelRBEE.add(jLIGEE);
        jLIGEE.setBounds(0, 0, 150, 126);

        jPGestionarEmpleados.add(panelRBEE);
        panelRBEE.setBounds(584, 352, 150, 150);

        panelRSOE.setBackground(new java.awt.Color(237, 41, 57));
        panelRSOE.setMaximumSize(new java.awt.Dimension(350, 35));
        panelRSOE.setMinimumSize(new java.awt.Dimension(350, 35));
        panelRSOE.setPreferredSize(new java.awt.Dimension(350, 35));
        panelRSOE.setRoundBottomLeft(15);
        panelRSOE.setRoundBottomRight(15);
        panelRSOE.setRoundTopLeft(15);
        panelRSOE.setRoundTopRight(15);
        panelRSOE.setLayout(null);

        jLabel21.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("Selecciona una opción");
        panelRSOE.add(jLabel21);
        jLabel21.setBounds(0, 0, 350, 35);

        jPGestionarEmpleados.add(panelRSOE);
        panelRSOE.setBounds(220, 260, 350, 35);

        jTPPantallaAdmin.addTab("tab1", jPGestionarEmpleados);

        jPGestionarClientes.setBackground(new java.awt.Color(255, 255, 255));
        jPGestionarClientes.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPGestionarClientes.setMaximumSize(new java.awt.Dimension(750, 705));
        jPGestionarClientes.setMinimumSize(new java.awt.Dimension(750, 705));
        jPGestionarClientes.setLayout(null);

        panelRGClientes.setBackground(new java.awt.Color(220, 220, 220));
        panelRGClientes.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRGClientes.setRoundBottomLeft(50);
        panelRGClientes.setRoundBottomRight(50);
        panelRGClientes.setRoundTopLeft(50);
        panelRGClientes.setRoundTopRight(50);
        panelRGClientes.setLayout(new java.awt.BorderLayout());

        jLPA4.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPA4.setText("Gestionar clientes");
        panelRGClientes.add(jLPA4, java.awt.BorderLayout.CENTER);

        jPGestionarClientes.add(panelRGClientes);
        panelRGClientes.setBounds(55, 49, 680, 100);

        panelRBAC.setBackground(new java.awt.Color(220, 220, 220));
        panelRBAC.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBAC.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBAC.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBAC.setLayout(null);

        jLGAC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAC.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAC.setText("Agregar");
        jLGAC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGACMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGACMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGACMouseExited(evt);
            }
        });
        panelRBAC.add(jLGAC);
        jLGAC.setBounds(0, 126, 150, 24);

        jLIGAC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGAC.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIGAC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/AgregarCliente.png"))); // NOI18N
        jLIGAC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGAC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGACMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGACMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGACMouseExited(evt);
            }
        });
        panelRBAC.add(jLIGAC);
        jLIGAC.setBounds(0, 0, 150, 126);

        jPGestionarClientes.add(panelRBAC);
        panelRBAC.setBounds(55, 352, 150, 150);

        panelRBMC.setBackground(new java.awt.Color(220, 220, 220));
        panelRBMC.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBMC.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBMC.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBMC.setLayout(null);

        jLGMC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGMC.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGMC.setText("Modificar");
        jLGMC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGMC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGMCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGMCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGMCMouseExited(evt);
            }
        });
        panelRBMC.add(jLGMC);
        jLGMC.setBounds(0, 126, 150, 24);

        jLIGMC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGMC.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLIGMC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/ModificarT.png"))); // NOI18N
        jLIGMC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGMC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGMCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGMCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGMCMouseExited(evt);
            }
        });
        panelRBMC.add(jLIGMC);
        jLIGMC.setBounds(-2, 0, 150, 126);

        jPGestionarClientes.add(panelRBMC);
        panelRBMC.setBounds(315, 352, 150, 150);

        panelRBEC.setBackground(new java.awt.Color(220, 220, 220));
        panelRBEC.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBEC.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBEC.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBEC.setLayout(null);

        jLGEC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGEC.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGEC.setText("Eliminar");
        jLGEC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGEC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGECMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGECMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGECMouseExited(evt);
            }
        });
        panelRBEC.add(jLGEC);
        jLGEC.setBounds(0, 126, 150, 24);

        jLIGEC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGEC.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLIGEC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/EliminarCliente.png"))); // NOI18N
        jLIGEC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGEC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGECMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGECMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGECMouseExited(evt);
            }
        });
        panelRBEC.add(jLIGEC);
        jLIGEC.setBounds(0, 0, 150, 126);

        jPGestionarClientes.add(panelRBEC);
        panelRBEC.setBounds(584, 352, 150, 150);

        panelRSOC.setBackground(new java.awt.Color(237, 41, 57));
        panelRSOC.setMaximumSize(new java.awt.Dimension(350, 35));
        panelRSOC.setMinimumSize(new java.awt.Dimension(350, 35));
        panelRSOC.setPreferredSize(new java.awt.Dimension(350, 35));
        panelRSOC.setRoundBottomLeft(15);
        panelRSOC.setRoundBottomRight(15);
        panelRSOC.setRoundTopLeft(15);
        panelRSOC.setRoundTopRight(15);
        panelRSOC.setLayout(new java.awt.BorderLayout());

        jLabel14.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("Selecciona una opción");
        panelRSOC.add(jLabel14, java.awt.BorderLayout.CENTER);

        jPGestionarClientes.add(panelRSOC);
        panelRSOC.setBounds(220, 260, 350, 35);

        jTPPantallaAdmin.addTab("tab1", jPGestionarClientes);

        jPGestionarAutos.setBackground(new java.awt.Color(255, 255, 255));
        jPGestionarAutos.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPGestionarAutos.setMaximumSize(new java.awt.Dimension(750, 705));
        jPGestionarAutos.setMinimumSize(new java.awt.Dimension(750, 705));
        jPGestionarAutos.setLayout(null);

        panelRGAutos.setBackground(new java.awt.Color(220, 220, 220));
        panelRGAutos.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRGAutos.setRoundBottomLeft(50);
        panelRGAutos.setRoundBottomRight(50);
        panelRGAutos.setRoundTopLeft(50);
        panelRGAutos.setRoundTopRight(50);
        panelRGAutos.setLayout(new java.awt.BorderLayout());

        jLPA3.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPA3.setText("Gestionar autos");
        panelRGAutos.add(jLPA3, java.awt.BorderLayout.CENTER);

        jPGestionarAutos.add(panelRGAutos);
        panelRGAutos.setBounds(55, 49, 680, 100);

        panelRBAA.setBackground(new java.awt.Color(220, 220, 220));
        panelRBAA.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBAA.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBAA.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBAA.setLayout(null);

        jLGAA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAA.setText("Agregar");
        jLGAA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAAMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAAMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAAMouseExited(evt);
            }
        });
        panelRBAA.add(jLGAA);
        jLGAA.setBounds(0, 126, 150, 24);

        jLICAGA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLICAGA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLICAGA.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/AgregarAuto.png"))); // NOI18N
        jLICAGA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLICAGA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLICAGAMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLICAGAMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLICAGAMouseExited(evt);
            }
        });
        panelRBAA.add(jLICAGA);
        jLICAGA.setBounds(0, 0, 150, 126);

        jPGestionarAutos.add(panelRBAA);
        panelRBAA.setBounds(55, 352, 150, 150);

        panelRBMA.setBackground(new java.awt.Color(220, 220, 220));
        panelRBMA.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBMA.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBMA.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBMA.setLayout(null);

        jLGAM.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAM.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAM.setText("Modificar");
        jLGAM.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAM.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAMMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAMMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAMMouseExited(evt);
            }
        });
        panelRBMA.add(jLGAM);
        jLGAM.setBounds(0, 126, 150, 24);

        jLIGAM.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGAM.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIGAM.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/ModificarAuto.png"))); // NOI18N
        jLIGAM.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGAM.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGAMMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGAMMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGAMMouseExited(evt);
            }
        });
        panelRBMA.add(jLIGAM);
        jLIGAM.setBounds(0, 0, 150, 126);

        jPGestionarAutos.add(panelRBMA);
        panelRBMA.setBounds(315, 352, 150, 150);

        panelRBEA.setBackground(new java.awt.Color(220, 220, 220));
        panelRBEA.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBEA.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBEA.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBEA.setLayout(null);

        jLGAE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAE.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAE.setText("Eliminar");
        jLGAE.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAEMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAEMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAEMouseExited(evt);
            }
        });
        panelRBEA.add(jLGAE);
        jLGAE.setBounds(0, 126, 150, 24);

        jLIGAE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGAE.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIGAE.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/EliminarAuto.png"))); // NOI18N
        jLIGAE.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGAE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGAEMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGAEMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGAEMouseExited(evt);
            }
        });
        panelRBEA.add(jLIGAE);
        jLIGAE.setBounds(0, 0, 150, 126);

        jPGestionarAutos.add(panelRBEA);
        panelRBEA.setBounds(584, 352, 150, 150);

        panelRSOA.setBackground(new java.awt.Color(237, 41, 57));
        panelRSOA.setMaximumSize(new java.awt.Dimension(350, 35));
        panelRSOA.setMinimumSize(new java.awt.Dimension(350, 35));
        panelRSOA.setPreferredSize(new java.awt.Dimension(350, 35));
        panelRSOA.setRoundBottomLeft(15);
        panelRSOA.setRoundBottomRight(15);
        panelRSOA.setRoundTopLeft(15);
        panelRSOA.setRoundTopRight(15);
        panelRSOA.setLayout(new java.awt.BorderLayout());

        jLabel7.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Selecciona una opción");
        panelRSOA.add(jLabel7, java.awt.BorderLayout.CENTER);

        jPGestionarAutos.add(panelRSOA);
        panelRSOA.setBounds(220, 260, 350, 35);

        jTPPantallaAdmin.addTab("tab1", jPGestionarAutos);

        jPGestionarFacturas.setBackground(new java.awt.Color(255, 255, 255));
        jPGestionarFacturas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPGestionarFacturas.setMaximumSize(new java.awt.Dimension(750, 705));
        jPGestionarFacturas.setMinimumSize(new java.awt.Dimension(750, 705));
        jPGestionarFacturas.setLayout(null);

        panelRGFacturas.setBackground(new java.awt.Color(220, 220, 220));
        panelRGFacturas.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRGFacturas.setRoundBottomLeft(50);
        panelRGFacturas.setRoundBottomRight(50);
        panelRGFacturas.setRoundTopLeft(50);
        panelRGFacturas.setRoundTopRight(50);
        panelRGFacturas.setLayout(new java.awt.BorderLayout());

        jLPA5.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPA5.setText("Gestionar facturas");
        panelRGFacturas.add(jLPA5, java.awt.BorderLayout.CENTER);

        jPGestionarFacturas.add(panelRGFacturas);
        panelRGFacturas.setBounds(55, 49, 680, 100);

        panelRBAF.setBackground(new java.awt.Color(220, 220, 220));
        panelRBAF.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBAF.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBAF.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBAF.setLayout(null);

        jLGAA1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAA1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAA1.setText("Agregar");
        jLGAA1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAA1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAA1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAA1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAA1MouseExited(evt);
            }
        });
        panelRBAF.add(jLGAA1);
        jLGAA1.setBounds(0, 126, 150, 24);

        jLICAGA1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLICAGA1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLICAGA1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/AgregarFactura.png"))); // NOI18N
        jLICAGA1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLICAGA1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLICAGA1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLICAGA1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLICAGA1MouseExited(evt);
            }
        });
        panelRBAF.add(jLICAGA1);
        jLICAGA1.setBounds(0, 0, 150, 126);

        jPGestionarFacturas.add(panelRBAF);
        panelRBAF.setBounds(55, 352, 150, 150);

        panelRBMF.setBackground(new java.awt.Color(220, 220, 220));
        panelRBMF.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBMF.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBMF.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBMF.setLayout(null);

        jLGAM1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAM1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAM1.setText("Modificar");
        jLGAM1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAM1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAM1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAM1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAM1MouseExited(evt);
            }
        });
        panelRBMF.add(jLGAM1);
        jLGAM1.setBounds(0, 126, 150, 24);

        jLIGAM1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGAM1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIGAM1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/ModificarFactura.png"))); // NOI18N
        jLIGAM1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGAM1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGAM1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGAM1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGAM1MouseExited(evt);
            }
        });
        panelRBMF.add(jLIGAM1);
        jLIGAM1.setBounds(0, 0, 150, 126);

        jPGestionarFacturas.add(panelRBMF);
        panelRBMF.setBounds(315, 352, 150, 150);

        panelRBEF.setBackground(new java.awt.Color(220, 220, 220));
        panelRBEF.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBEF.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBEF.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBEF.setLayout(null);

        jLGAE1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAE1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAE1.setText("Eliminar");
        jLGAE1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAE1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAE1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAE1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAE1MouseExited(evt);
            }
        });
        panelRBEF.add(jLGAE1);
        jLGAE1.setBounds(0, 126, 150, 24);

        jLIGAE1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGAE1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIGAE1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/EliminarFactura.png"))); // NOI18N
        jLIGAE1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGAE1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGAE1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGAE1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGAE1MouseExited(evt);
            }
        });
        panelRBEF.add(jLIGAE1);
        jLIGAE1.setBounds(0, 0, 150, 126);

        jPGestionarFacturas.add(panelRBEF);
        panelRBEF.setBounds(584, 352, 150, 150);

        panelRSOF.setBackground(new java.awt.Color(237, 41, 57));
        panelRSOF.setMaximumSize(new java.awt.Dimension(350, 35));
        panelRSOF.setMinimumSize(new java.awt.Dimension(350, 35));
        panelRSOF.setPreferredSize(new java.awt.Dimension(350, 35));
        panelRSOF.setRoundBottomLeft(15);
        panelRSOF.setRoundBottomRight(15);
        panelRSOF.setRoundTopLeft(15);
        panelRSOF.setRoundTopRight(15);
        panelRSOF.setLayout(new java.awt.BorderLayout());

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Selecciona una opción");
        panelRSOF.add(jLabel8, java.awt.BorderLayout.CENTER);

        jPGestionarFacturas.add(panelRSOF);
        panelRSOF.setBounds(220, 260, 350, 35);

        jTPPantallaAdmin.addTab("tab1", jPGestionarFacturas);

        jPConsultar.setBackground(new java.awt.Color(255, 255, 255));
        jPConsultar.setMaximumSize(new java.awt.Dimension(750, 705));
        jPConsultar.setMinimumSize(new java.awt.Dimension(750, 705));
        jPConsultar.setLayout(null);

        panelRPA5.setBackground(new java.awt.Color(220, 220, 220));
        panelRPA5.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPA5.setRoundBottomLeft(50);
        panelRPA5.setRoundBottomRight(50);
        panelRPA5.setRoundTopLeft(50);
        panelRPA5.setRoundTopRight(50);
        panelRPA5.setLayout(new java.awt.BorderLayout());

        jLPA6.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPA6.setText("Consultar");
        panelRPA5.add(jLPA6, java.awt.BorderLayout.CENTER);

        jPConsultar.add(panelRPA5);
        panelRPA5.setBounds(55, 49, 680, 100);

        panelRBCE.setBackground(new java.awt.Color(220, 220, 220));
        panelRBCE.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBCE.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBCE.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBCE.setLayout(null);

        jLGAC6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAC6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAC6.setText("Empleados");
        jLGAC6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAC6.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAC6MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAC6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAC6MouseExited(evt);
            }
        });
        panelRBCE.add(jLGAC6);
        jLGAC6.setBounds(0, 126, 150, 24);

        jLICAGA7.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLICAGA7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLICAGA7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/GestionarEmpleados.png"))); // NOI18N
        jLICAGA7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLICAGA7.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLICAGA7MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLICAGA7MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLICAGA7MouseExited(evt);
            }
        });
        panelRBCE.add(jLICAGA7);
        jLICAGA7.setBounds(0, 0, 150, 126);

        jPConsultar.add(panelRBCE);
        panelRBCE.setBounds(55, 352, 150, 150);

        panelRBCC.setBackground(new java.awt.Color(220, 220, 220));
        panelRBCC.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBCC.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBCC.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBCC.setLayout(null);

        jLGAC7.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAC7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAC7.setText("Clientes");
        jLGAC7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAC7.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAC7MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAC7MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAC7MouseExited(evt);
            }
        });
        panelRBCC.add(jLGAC7);
        jLGAC7.setBounds(0, 126, 150, 24);

        jLICAGA8.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLICAGA8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLICAGA8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/GestionarClientes.png"))); // NOI18N
        jLICAGA8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLICAGA8.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLICAGA8MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLICAGA8MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLICAGA8MouseExited(evt);
            }
        });
        panelRBCC.add(jLICAGA8);
        jLICAGA8.setBounds(0, 0, 150, 126);

        jPConsultar.add(panelRBCC);
        panelRBCC.setBounds(230, 352, 150, 150);

        panelRBCA.setBackground(new java.awt.Color(220, 220, 220));
        panelRBCA.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBCA.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBCA.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBCA.setLayout(null);

        jLGAC8.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAC8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAC8.setText("Autos");
        jLGAC8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAC8.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAC8MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAC8MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAC8MouseExited(evt);
            }
        });
        panelRBCA.add(jLGAC8);
        jLGAC8.setBounds(0, 126, 150, 24);

        jLICAGA9.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLICAGA9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLICAGA9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/GestionarAutos.png"))); // NOI18N
        jLICAGA9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLICAGA9.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLICAGA9MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLICAGA9MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLICAGA9MouseExited(evt);
            }
        });
        panelRBCA.add(jLICAGA9);
        jLICAGA9.setBounds(0, 0, 150, 126);

        jPConsultar.add(panelRBCA);
        panelRBCA.setBounds(410, 352, 150, 150);

        panelRBCF.setBackground(new java.awt.Color(220, 220, 220));
        panelRBCF.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBCF.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBCF.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBCF.setLayout(null);

        jLGAC9.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGAC9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLGAC9.setText("Facturas");
        jLGAC9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGAC9.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGAC9MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGAC9MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGAC9MouseExited(evt);
            }
        });
        panelRBCF.add(jLGAC9);
        jLGAC9.setBounds(0, 126, 150, 24);

        jLICAGA10.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLICAGA10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLICAGA10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/GestionarFacturas.png"))); // NOI18N
        jLICAGA10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLICAGA10.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLICAGA10MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLICAGA10MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLICAGA10MouseExited(evt);
            }
        });
        panelRBCF.add(jLICAGA10);
        jLICAGA10.setBounds(0, 0, 150, 126);

        jPConsultar.add(panelRBCF);
        panelRBCF.setBounds(584, 352, 150, 150);

        jTPPantallaAdmin.addTab("tab1", jPConsultar);

        jPGenerar.setBackground(new java.awt.Color(255, 255, 255));
        jPGenerar.setMaximumSize(new java.awt.Dimension(750, 705));
        jPGenerar.setMinimumSize(new java.awt.Dimension(750, 705));
        jPGenerar.setLayout(null);

        panelRPM.setBackground(new java.awt.Color(220, 220, 220));
        panelRPM.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPM.setRoundBottomLeft(50);
        panelRPM.setRoundBottomRight(50);
        panelRPM.setRoundTopLeft(50);
        panelRPM.setRoundTopRight(50);
        panelRPM.setLayout(new java.awt.BorderLayout());

        jLPM.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPM.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPM.setText("Generar ticket o factura");
        panelRPM.add(jLPM, java.awt.BorderLayout.CENTER);

        jPGenerar.add(panelRPM);
        panelRPM.setBounds(55, 49, 680, 100);

        jCBGenerarTF.setBackground(new java.awt.Color(204, 204, 204));
        jCBGenerarTF.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jCBGenerarTF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una factura" }));
        jCBGenerarTF.setBorder(null);
        jCBGenerarTF.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBGenerarTF.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBGenerarTF.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBGenerarTF.setPreferredSize(new java.awt.Dimension(500, 50));
        jPGenerar.add(jCBGenerarTF);
        jCBGenerarTF.setBounds(55, 180, 680, 50);

        jScrollPane5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jTGenerarTF.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][]
            {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String []
            {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane5.setViewportView(jTGenerarTF);

        jPGenerar.add(jScrollPane5);
        jScrollPane5.setBounds(55, 260, 680, 335);

        pRBotonGenerarT.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonGenerarT.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonGenerarT.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonGenerarT.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonGenerarT.setRoundBottomLeft(10);
        pRBotonGenerarT.setRoundBottomRight(10);
        pRBotonGenerarT.setRoundTopLeft(10);
        pRBotonGenerarT.setRoundTopRight(10);
        pRBotonGenerarT.setLayout(new java.awt.BorderLayout());

        jLAceptarAE6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAE6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAE6.setText("Ticket");
        jLAceptarAE6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAE6.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE6MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE6MouseExited(evt);
            }
        });
        pRBotonGenerarT.add(jLAceptarAE6, java.awt.BorderLayout.CENTER);

        jPGenerar.add(pRBotonGenerarT);
        pRBotonGenerarT.setBounds(55, 620, 100, 40);

        pRBotonGenerarF.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonGenerarF.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonGenerarF.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonGenerarF.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonGenerarF.setRoundBottomLeft(10);
        pRBotonGenerarF.setRoundBottomRight(10);
        pRBotonGenerarF.setRoundTopLeft(10);
        pRBotonGenerarF.setRoundTopRight(10);
        pRBotonGenerarF.setLayout(new java.awt.BorderLayout());

        jLAceptarAE7.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAE7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAE7.setText("Factura");
        jLAceptarAE7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAE7.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE7MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE7MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE7MouseExited(evt);
            }
        });
        pRBotonGenerarF.add(jLAceptarAE7, java.awt.BorderLayout.CENTER);

        jPGenerar.add(pRBotonGenerarF);
        pRBotonGenerarF.setBounds(635, 620, 100, 40);

        jTPPantallaAdmin.addTab("tab1", jPGenerar);

        jPAgregarEmpleados.setBackground(new java.awt.Color(255, 255, 255));
        jPAgregarEmpleados.setMaximumSize(new java.awt.Dimension(750, 705));
        jPAgregarEmpleados.setMinimumSize(new java.awt.Dimension(750, 705));
        jPAgregarEmpleados.setLayout(null);

        panelRPAAE.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAAE.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAAE.setRoundBottomLeft(50);
        panelRPAAE.setRoundBottomRight(50);
        panelRPAAE.setRoundTopLeft(50);
        panelRPAAE.setRoundTopRight(50);
        panelRPAAE.setLayout(new java.awt.BorderLayout());

        jLPAAE.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPAAE.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPAAE.setText(" Agregar empleado");
        panelRPAAE.add(jLPAAE, java.awt.BorderLayout.CENTER);

        jPAgregarEmpleados.add(panelRPAAE);
        panelRPAAE.setBounds(55, 49, 680, 100);

        panelRound2.setBackground(new java.awt.Color(220, 220, 220));
        panelRound2.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound2.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound2.setRoundBottomLeft(20);
        panelRound2.setRoundBottomRight(20);
        panelRound2.setRoundTopLeft(20);
        panelRound2.setRoundTopRight(20);
        panelRound2.setLayout(null);

        jLNombreAE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLNombreAE.setText("Nombre/Nombres");
        panelRound2.add(jLNombreAE);
        jLNombreAE.setBounds(10, 0, 170, 40);

        jTFNombreAE.setBackground(new java.awt.Color(220, 220, 220));
        jTFNombreAE.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFNombreAE.setForeground(new java.awt.Color(170, 170, 170));
        jTFNombreAE.setText("LLena el campo");
        jTFNombreAE.setBorder(null);
        jTFNombreAE.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFNombreAE.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFNombreAEFocusLost(evt);
            }
        });
        jTFNombreAE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFNombreAEMousePressed(evt);
            }
        });
        jTFNombreAE.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFNombreAEActionPerformed(evt);
            }
        });
        jTFNombreAE.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFNombreAEKeyTyped(evt);
            }
        });
        panelRound2.add(jTFNombreAE);
        jTFNombreAE.setBounds(170, 0, 500, 40);

        jPAgregarEmpleados.add(panelRound2);
        panelRound2.setBounds(55, 170, 680, 40);

        panelRound3.setBackground(new java.awt.Color(220, 220, 220));
        panelRound3.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound3.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound3.setRoundBottomLeft(20);
        panelRound3.setRoundBottomRight(20);
        panelRound3.setRoundTopLeft(20);
        panelRound3.setRoundTopRight(20);
        panelRound3.setLayout(null);

        jLApellidosAE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLApellidosAE.setText("Apellidos");
        panelRound3.add(jLApellidosAE);
        jLApellidosAE.setBounds(10, 0, 120, 40);

        jTFApellidosAE.setBackground(new java.awt.Color(220, 220, 220));
        jTFApellidosAE.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFApellidosAE.setForeground(new java.awt.Color(170, 170, 170));
        jTFApellidosAE.setText("LLena el campo");
        jTFApellidosAE.setBorder(null);
        jTFApellidosAE.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFApellidosAE.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFApellidosAEFocusLost(evt);
            }
        });
        jTFApellidosAE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFApellidosAEMousePressed(evt);
            }
        });
        jTFApellidosAE.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFApellidosAEActionPerformed(evt);
            }
        });
        jTFApellidosAE.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFApellidosAEKeyTyped(evt);
            }
        });
        panelRound3.add(jTFApellidosAE);
        jTFApellidosAE.setBounds(170, 0, 500, 40);

        jPAgregarEmpleados.add(panelRound3);
        panelRound3.setBounds(55, 220, 680, 40);

        panelRound4.setBackground(new java.awt.Color(220, 220, 220));
        panelRound4.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound4.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound4.setRoundBottomLeft(20);
        panelRound4.setRoundBottomRight(20);
        panelRound4.setRoundTopLeft(20);
        panelRound4.setRoundTopRight(20);
        panelRound4.setLayout(null);

        jLUsuarioAE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLUsuarioAE.setText("Usuario");
        panelRound4.add(jLUsuarioAE);
        jLUsuarioAE.setBounds(10, 0, 120, 40);

        jTFUsuarioAE.setBackground(new java.awt.Color(220, 220, 220));
        jTFUsuarioAE.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFUsuarioAE.setForeground(new java.awt.Color(170, 170, 170));
        jTFUsuarioAE.setText("LLena el campo");
        jTFUsuarioAE.setBorder(null);
        jTFUsuarioAE.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFUsuarioAE.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFUsuarioAEFocusLost(evt);
            }
        });
        jTFUsuarioAE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFUsuarioAEMousePressed(evt);
            }
        });
        jTFUsuarioAE.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFUsuarioAEActionPerformed(evt);
            }
        });
        jTFUsuarioAE.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFUsuarioAEKeyTyped(evt);
            }
        });
        panelRound4.add(jTFUsuarioAE);
        jTFUsuarioAE.setBounds(170, 0, 500, 40);

        jPAgregarEmpleados.add(panelRound4);
        panelRound4.setBounds(55, 270, 680, 40);

        panelRound5.setBackground(new java.awt.Color(220, 220, 220));
        panelRound5.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound5.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound5.setRoundBottomLeft(20);
        panelRound5.setRoundBottomRight(20);
        panelRound5.setRoundTopLeft(20);
        panelRound5.setRoundTopRight(20);
        panelRound5.setLayout(null);

        jLContraseniaAE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLContraseniaAE.setText("Contraseña");
        panelRound5.add(jLContraseniaAE);
        jLContraseniaAE.setBounds(10, 0, 120, 40);

        jTFContraseniaAE.setBackground(new java.awt.Color(220, 220, 220));
        jTFContraseniaAE.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFContraseniaAE.setForeground(new java.awt.Color(170, 170, 170));
        jTFContraseniaAE.setText("LLena el campo");
        jTFContraseniaAE.setBorder(null);
        jTFContraseniaAE.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFContraseniaAE.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFContraseniaAEFocusLost(evt);
            }
        });
        jTFContraseniaAE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFContraseniaAEMousePressed(evt);
            }
        });
        jTFContraseniaAE.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFContraseniaAEActionPerformed(evt);
            }
        });
        jTFContraseniaAE.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFContraseniaAEKeyTyped(evt);
            }
        });
        panelRound5.add(jTFContraseniaAE);
        jTFContraseniaAE.setBounds(170, 0, 500, 40);

        jPAgregarEmpleados.add(panelRound5);
        panelRound5.setBounds(55, 320, 680, 40);

        panelRound6.setBackground(new java.awt.Color(220, 220, 220));
        panelRound6.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound6.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound6.setRoundBottomLeft(20);
        panelRound6.setRoundBottomRight(20);
        panelRound6.setRoundTopLeft(20);
        panelRound6.setRoundTopRight(20);
        panelRound6.setLayout(null);

        jLPuestoAE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLPuestoAE.setText("Puesto");
        panelRound6.add(jLPuestoAE);
        jLPuestoAE.setBounds(10, 0, 120, 40);

        jCBPuesto.setBackground(new java.awt.Color(220, 220, 220));
        jCBPuesto.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBPuesto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "Mecanico", "Administrativo" }));
        jCBPuesto.setBorder(null);
        jCBPuesto.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBPuesto.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBPuesto.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBPuesto.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound6.add(jCBPuesto);
        jCBPuesto.setBounds(170, 0, 500, 40);

        jPAgregarEmpleados.add(panelRound6);
        panelRound6.setBounds(55, 520, 680, 40);

        panelRound7.setBackground(new java.awt.Color(220, 220, 220));
        panelRound7.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound7.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound7.setRoundBottomLeft(20);
        panelRound7.setRoundBottomRight(20);
        panelRound7.setRoundTopLeft(20);
        panelRound7.setRoundTopRight(20);
        panelRound7.setLayout(null);

        jLTelefonoAE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLTelefonoAE.setText("Telefono");
        panelRound7.add(jLTelefonoAE);
        jLTelefonoAE.setBounds(10, 0, 120, 40);

        jTFTelefonoAE.setBackground(new java.awt.Color(220, 220, 220));
        jTFTelefonoAE.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFTelefonoAE.setForeground(new java.awt.Color(170, 170, 170));
        jTFTelefonoAE.setText("LLena el campo");
        jTFTelefonoAE.setBorder(null);
        jTFTelefonoAE.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFTelefonoAE.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFTelefonoAEFocusLost(evt);
            }
        });
        jTFTelefonoAE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFTelefonoAEMousePressed(evt);
            }
        });
        jTFTelefonoAE.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFTelefonoAEActionPerformed(evt);
            }
        });
        jTFTelefonoAE.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFTelefonoAEKeyTyped(evt);
            }
        });
        panelRound7.add(jTFTelefonoAE);
        jTFTelefonoAE.setBounds(170, 0, 500, 40);

        jPAgregarEmpleados.add(panelRound7);
        panelRound7.setBounds(55, 370, 680, 40);

        panelRound8.setBackground(new java.awt.Color(220, 220, 220));
        panelRound8.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound8.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound8.setRoundBottomLeft(20);
        panelRound8.setRoundBottomRight(20);
        panelRound8.setRoundTopLeft(20);
        panelRound8.setRoundTopRight(20);
        panelRound8.setLayout(null);

        jLEstadoAE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLEstadoAE.setText("Estado");
        panelRound8.add(jLEstadoAE);
        jLEstadoAE.setBounds(10, 0, 120, 40);

        jCBEstado.setBackground(new java.awt.Color(220, 220, 220));
        jCBEstado.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "Activo", "Inactivo" }));
        jCBEstado.setBorder(null);
        jCBEstado.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBEstado.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBEstado.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBEstado.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound8.add(jCBEstado);
        jCBEstado.setBounds(170, 0, 500, 40);

        jPAgregarEmpleados.add(panelRound8);
        panelRound8.setBounds(55, 470, 680, 40);

        panelRound9.setBackground(new java.awt.Color(220, 220, 220));
        panelRound9.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound9.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound9.setRoundBottomLeft(20);
        panelRound9.setRoundBottomRight(20);
        panelRound9.setRoundTopLeft(20);
        panelRound9.setRoundTopRight(20);
        panelRound9.setLayout(null);

        jTFSueldoAE.setBackground(new java.awt.Color(220, 220, 220));
        jTFSueldoAE.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFSueldoAE.setForeground(new java.awt.Color(170, 170, 170));
        jTFSueldoAE.setText("LLena el campo");
        jTFSueldoAE.setBorder(null);
        jTFSueldoAE.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFSueldoAE.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFSueldoAEFocusLost(evt);
            }
        });
        jTFSueldoAE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFSueldoAEMousePressed(evt);
            }
        });
        jTFSueldoAE.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFSueldoAEActionPerformed(evt);
            }
        });
        jTFSueldoAE.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFSueldoAEKeyTyped(evt);
            }
        });
        panelRound9.add(jTFSueldoAE);
        jTFSueldoAE.setBounds(170, 0, 500, 40);

        jLSueldoAE1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLSueldoAE1.setText("Sueldo");
        panelRound9.add(jLSueldoAE1);
        jLSueldoAE1.setBounds(10, 0, 120, 40);

        jPAgregarEmpleados.add(panelRound9);
        panelRound9.setBounds(55, 420, 680, 40);

        pRBotonAceptarAE.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarAE.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAE.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAE.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAE.setRoundBottomLeft(10);
        pRBotonAceptarAE.setRoundBottomRight(10);
        pRBotonAceptarAE.setRoundTopLeft(10);
        pRBotonAceptarAE.setRoundTopRight(10);
        pRBotonAceptarAE.setLayout(new java.awt.BorderLayout());

        jLAceptarAE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAE.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAE.setText("Aceptar");
        jLAceptarAE.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAEMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAEMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAEMouseExited(evt);
            }
        });
        pRBotonAceptarAE.add(jLAceptarAE, java.awt.BorderLayout.CENTER);

        jPAgregarEmpleados.add(pRBotonAceptarAE);
        pRBotonAceptarAE.setBounds(635, 630, 100, 40);

        jTPPantallaAdmin.addTab("tab1", jPAgregarEmpleados);

        jPModificarEmpleados.setBackground(new java.awt.Color(255, 255, 255));
        jPModificarEmpleados.setMaximumSize(new java.awt.Dimension(750, 705));
        jPModificarEmpleados.setMinimumSize(new java.awt.Dimension(750, 705));
        jPModificarEmpleados.setLayout(null);

        panelRPAAE4.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAAE4.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAAE4.setRoundBottomLeft(50);
        panelRPAAE4.setRoundBottomRight(50);
        panelRPAAE4.setRoundTopLeft(50);
        panelRPAAE4.setRoundTopRight(50);
        panelRPAAE4.setLayout(new java.awt.BorderLayout());

        jLPAAE3.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPAAE3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPAAE3.setText("Modificar empleado");
        panelRPAAE4.add(jLPAAE3, java.awt.BorderLayout.CENTER);

        jPModificarEmpleados.add(panelRPAAE4);
        panelRPAAE4.setBounds(55, 49, 680, 100);

        panelRound23.setBackground(new java.awt.Color(220, 220, 220));
        panelRound23.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound23.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound23.setRoundBottomLeft(20);
        panelRound23.setRoundBottomRight(20);
        panelRound23.setRoundTopLeft(20);
        panelRound23.setRoundTopRight(20);
        panelRound23.setLayout(null);

        jLNombreME.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLNombreME.setText("Nombre/Nombres");
        panelRound23.add(jLNombreME);
        jLNombreME.setBounds(10, 0, 170, 40);

        jTFNombreME.setBackground(new java.awt.Color(220, 220, 220));
        jTFNombreME.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFNombreME.setForeground(new java.awt.Color(170, 170, 170));
        jTFNombreME.setText("LLena el campo");
        jTFNombreME.setBorder(null);
        jTFNombreME.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFNombreME.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFNombreMEFocusLost(evt);
            }
        });
        jTFNombreME.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFNombreMEMousePressed(evt);
            }
        });
        jTFNombreME.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFNombreMEActionPerformed(evt);
            }
        });
        jTFNombreME.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFNombreMEKeyTyped(evt);
            }
        });
        panelRound23.add(jTFNombreME);
        jTFNombreME.setBounds(170, 0, 500, 40);

        jPModificarEmpleados.add(panelRound23);
        panelRound23.setBounds(55, 230, 680, 40);

        panelRound25.setBackground(new java.awt.Color(220, 220, 220));
        panelRound25.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound25.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound25.setRoundBottomLeft(20);
        panelRound25.setRoundBottomRight(20);
        panelRound25.setRoundTopLeft(20);
        panelRound25.setRoundTopRight(20);
        panelRound25.setLayout(null);

        jLApellidosME.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLApellidosME.setText("Apellidos");
        panelRound25.add(jLApellidosME);
        jLApellidosME.setBounds(10, 0, 120, 40);

        jTFApellidosME.setBackground(new java.awt.Color(220, 220, 220));
        jTFApellidosME.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFApellidosME.setForeground(new java.awt.Color(170, 170, 170));
        jTFApellidosME.setText("LLena el campo");
        jTFApellidosME.setBorder(null);
        jTFApellidosME.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFApellidosME.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFApellidosMEFocusLost(evt);
            }
        });
        jTFApellidosME.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFApellidosMEMousePressed(evt);
            }
        });
        jTFApellidosME.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFApellidosMEActionPerformed(evt);
            }
        });
        jTFApellidosME.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFApellidosMEKeyTyped(evt);
            }
        });
        panelRound25.add(jTFApellidosME);
        jTFApellidosME.setBounds(170, 0, 500, 40);

        jPModificarEmpleados.add(panelRound25);
        panelRound25.setBounds(55, 280, 680, 40);

        panelRound26.setBackground(new java.awt.Color(220, 220, 220));
        panelRound26.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound26.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound26.setRoundBottomLeft(20);
        panelRound26.setRoundBottomRight(20);
        panelRound26.setRoundTopLeft(20);
        panelRound26.setRoundTopRight(20);
        panelRound26.setLayout(null);

        jLUsuarioME.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLUsuarioME.setText("Usuario");
        panelRound26.add(jLUsuarioME);
        jLUsuarioME.setBounds(10, 0, 120, 40);

        jTFUsuarioME.setBackground(new java.awt.Color(220, 220, 220));
        jTFUsuarioME.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFUsuarioME.setForeground(new java.awt.Color(170, 170, 170));
        jTFUsuarioME.setText("LLena el campo");
        jTFUsuarioME.setBorder(null);
        jTFUsuarioME.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFUsuarioME.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFUsuarioMEFocusLost(evt);
            }
        });
        jTFUsuarioME.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFUsuarioMEMousePressed(evt);
            }
        });
        jTFUsuarioME.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFUsuarioMEActionPerformed(evt);
            }
        });
        jTFUsuarioME.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFUsuarioMEKeyTyped(evt);
            }
        });
        panelRound26.add(jTFUsuarioME);
        jTFUsuarioME.setBounds(170, 0, 500, 40);

        jPModificarEmpleados.add(panelRound26);
        panelRound26.setBounds(55, 330, 680, 40);

        panelRound28.setBackground(new java.awt.Color(220, 220, 220));
        panelRound28.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound28.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound28.setRoundBottomLeft(20);
        panelRound28.setRoundBottomRight(20);
        panelRound28.setRoundTopLeft(20);
        panelRound28.setRoundTopRight(20);
        panelRound28.setLayout(null);

        jLContraseniaME.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLContraseniaME.setText("Contraseña");
        panelRound28.add(jLContraseniaME);
        jLContraseniaME.setBounds(10, 0, 120, 40);

        jTFContraseniaME.setBackground(new java.awt.Color(220, 220, 220));
        jTFContraseniaME.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFContraseniaME.setForeground(new java.awt.Color(170, 170, 170));
        jTFContraseniaME.setText("LLena el campo");
        jTFContraseniaME.setBorder(null);
        jTFContraseniaME.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFContraseniaME.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFContraseniaMEFocusLost(evt);
            }
        });
        jTFContraseniaME.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFContraseniaMEMousePressed(evt);
            }
        });
        jTFContraseniaME.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFContraseniaMEActionPerformed(evt);
            }
        });
        jTFContraseniaME.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFContraseniaMEKeyTyped(evt);
            }
        });
        panelRound28.add(jTFContraseniaME);
        jTFContraseniaME.setBounds(170, 0, 500, 40);

        jPModificarEmpleados.add(panelRound28);
        panelRound28.setBounds(55, 380, 680, 40);

        panelRound29.setBackground(new java.awt.Color(220, 220, 220));
        panelRound29.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound29.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound29.setRoundBottomLeft(20);
        panelRound29.setRoundBottomRight(20);
        panelRound29.setRoundTopLeft(20);
        panelRound29.setRoundTopRight(20);
        panelRound29.setLayout(null);

        jLPuestoME.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLPuestoME.setText("Puesto");
        panelRound29.add(jLPuestoME);
        jLPuestoME.setBounds(10, 0, 120, 40);

        jCBPuestoME.setBackground(new java.awt.Color(220, 220, 220));
        jCBPuestoME.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBPuestoME.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "Mecanico", "Administrativo" }));
        jCBPuestoME.setBorder(null);
        jCBPuestoME.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBPuestoME.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBPuestoME.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBPuestoME.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound29.add(jCBPuestoME);
        jCBPuestoME.setBounds(170, 0, 500, 40);

        jPModificarEmpleados.add(panelRound29);
        panelRound29.setBounds(55, 580, 680, 40);

        panelRound30.setBackground(new java.awt.Color(220, 220, 220));
        panelRound30.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound30.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound30.setRoundBottomLeft(20);
        panelRound30.setRoundBottomRight(20);
        panelRound30.setRoundTopLeft(20);
        panelRound30.setRoundTopRight(20);
        panelRound30.setLayout(null);

        jLTelefonoME.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLTelefonoME.setText("Telefono");
        panelRound30.add(jLTelefonoME);
        jLTelefonoME.setBounds(10, 0, 120, 40);

        jTFTelefonoME.setBackground(new java.awt.Color(220, 220, 220));
        jTFTelefonoME.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFTelefonoME.setForeground(new java.awt.Color(170, 170, 170));
        jTFTelefonoME.setText("LLena el campo");
        jTFTelefonoME.setBorder(null);
        jTFTelefonoME.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFTelefonoME.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFTelefonoMEFocusLost(evt);
            }
        });
        jTFTelefonoME.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFTelefonoMEMousePressed(evt);
            }
        });
        jTFTelefonoME.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFTelefonoMEActionPerformed(evt);
            }
        });
        jTFTelefonoME.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFTelefonoMEKeyTyped(evt);
            }
        });
        panelRound30.add(jTFTelefonoME);
        jTFTelefonoME.setBounds(170, 0, 500, 40);

        jPModificarEmpleados.add(panelRound30);
        panelRound30.setBounds(55, 430, 680, 40);

        panelRound33.setBackground(new java.awt.Color(220, 220, 220));
        panelRound33.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound33.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound33.setRoundBottomLeft(20);
        panelRound33.setRoundBottomRight(20);
        panelRound33.setRoundTopLeft(20);
        panelRound33.setRoundTopRight(20);
        panelRound33.setLayout(null);

        jLEmpleadoME.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLEmpleadoME.setText("Empleado");
        panelRound33.add(jLEmpleadoME);
        jLEmpleadoME.setBounds(10, 0, 120, 40);

        jCBEmpleadoME.setBackground(new java.awt.Color(220, 220, 220));
        jCBEmpleadoME.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBEmpleadoME.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBEmpleadoME.setBorder(null);
        jCBEmpleadoME.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBEmpleadoME.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBEmpleadoME.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBEmpleadoME.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBEmpleadoME.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBEmpleadoMEActionPerformed(evt);
            }
        });
        panelRound33.add(jCBEmpleadoME);
        jCBEmpleadoME.setBounds(170, 0, 500, 40);

        jPModificarEmpleados.add(panelRound33);
        panelRound33.setBounds(55, 180, 680, 40);

        panelRound34.setBackground(new java.awt.Color(220, 220, 220));
        panelRound34.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound34.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound34.setRoundBottomLeft(20);
        panelRound34.setRoundBottomRight(20);
        panelRound34.setRoundTopLeft(20);
        panelRound34.setRoundTopRight(20);
        panelRound34.setLayout(null);

        jTFSueldoME.setBackground(new java.awt.Color(220, 220, 220));
        jTFSueldoME.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFSueldoME.setForeground(new java.awt.Color(170, 170, 170));
        jTFSueldoME.setText("LLena el campo");
        jTFSueldoME.setBorder(null);
        jTFSueldoME.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFSueldoME.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFSueldoMEFocusLost(evt);
            }
        });
        jTFSueldoME.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFSueldoMEMousePressed(evt);
            }
        });
        jTFSueldoME.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFSueldoMEActionPerformed(evt);
            }
        });
        jTFSueldoME.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFSueldoMEKeyTyped(evt);
            }
        });
        panelRound34.add(jTFSueldoME);
        jTFSueldoME.setBounds(170, 0, 500, 40);

        jLSueldoME.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLSueldoME.setText("Sueldo");
        panelRound34.add(jLSueldoME);
        jLSueldoME.setBounds(10, 0, 120, 40);

        jPModificarEmpleados.add(panelRound34);
        panelRound34.setBounds(55, 480, 680, 40);

        pRBotonAceptarME.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarME.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarME.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarME.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarME.setRoundBottomLeft(10);
        pRBotonAceptarME.setRoundBottomRight(10);
        pRBotonAceptarME.setRoundTopLeft(10);
        pRBotonAceptarME.setRoundTopRight(10);
        pRBotonAceptarME.setLayout(new java.awt.BorderLayout());

        jLAceptarAE2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAE2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAE2.setText("Aceptar");
        jLAceptarAE2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAE2.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE2MouseExited(evt);
            }
        });
        pRBotonAceptarME.add(jLAceptarAE2, java.awt.BorderLayout.CENTER);

        jPModificarEmpleados.add(pRBotonAceptarME);
        pRBotonAceptarME.setBounds(635, 630, 100, 40);

        panelRound35.setBackground(new java.awt.Color(220, 220, 220));
        panelRound35.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound35.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound35.setRoundBottomLeft(20);
        panelRound35.setRoundBottomRight(20);
        panelRound35.setRoundTopLeft(20);
        panelRound35.setRoundTopRight(20);
        panelRound35.setLayout(null);

        jLEstadoME.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLEstadoME.setText("Estado");
        panelRound35.add(jLEstadoME);
        jLEstadoME.setBounds(10, 0, 120, 40);

        jCBEstadoME.setBackground(new java.awt.Color(220, 220, 220));
        jCBEstadoME.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBEstadoME.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "Activo", "Inactivo" }));
        jCBEstadoME.setBorder(null);
        jCBEstadoME.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBEstadoME.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBEstadoME.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBEstadoME.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound35.add(jCBEstadoME);
        jCBEstadoME.setBounds(170, 0, 500, 40);

        jPModificarEmpleados.add(panelRound35);
        panelRound35.setBounds(55, 530, 680, 40);

        jTPPantallaAdmin.addTab("tab1", jPModificarEmpleados);

        jPEliminarEmpleados.setBackground(new java.awt.Color(255, 255, 255));
        jPEliminarEmpleados.setMaximumSize(new java.awt.Dimension(750, 705));
        jPEliminarEmpleados.setMinimumSize(new java.awt.Dimension(750, 705));
        jPEliminarEmpleados.setLayout(null);

        panelRPAEE.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAEE.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAEE.setRoundBottomLeft(50);
        panelRPAEE.setRoundBottomRight(50);
        panelRPAEE.setRoundTopLeft(50);
        panelRPAEE.setRoundTopRight(50);
        panelRPAEE.setLayout(new java.awt.BorderLayout());

        jLPAEE.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPAEE.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPAEE.setText("Eliminar empleado");
        panelRPAEE.add(jLPAEE, java.awt.BorderLayout.CENTER);

        jPEliminarEmpleados.add(panelRPAEE);
        panelRPAEE.setBounds(55, 49, 680, 100);

        panelRound55.setBackground(new java.awt.Color(220, 220, 220));
        panelRound55.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound55.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound55.setRoundBottomLeft(20);
        panelRound55.setRoundBottomRight(20);
        panelRound55.setRoundTopLeft(20);
        panelRound55.setRoundTopRight(20);
        panelRound55.setLayout(null);

        jLEmpleadoEE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLEmpleadoEE.setText("Empleado");
        panelRound55.add(jLEmpleadoEE);
        jLEmpleadoEE.setBounds(10, 0, 120, 40);

        jCBEmpleadoEE.setBackground(new java.awt.Color(220, 220, 220));
        jCBEmpleadoEE.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBEmpleadoEE.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBEmpleadoEE.setBorder(null);
        jCBEmpleadoEE.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBEmpleadoEE.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBEmpleadoEE.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBEmpleadoEE.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBEmpleadoEE.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBEmpleadoEEActionPerformed(evt);
            }
        });
        panelRound55.add(jCBEmpleadoEE);
        jCBEmpleadoEE.setBounds(170, 0, 500, 40);

        jPEliminarEmpleados.add(panelRound55);
        panelRound55.setBounds(55, 352, 680, 40);

        pRBotonEliminarE.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonEliminarE.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarE.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarE.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarE.setRoundBottomLeft(10);
        pRBotonEliminarE.setRoundBottomRight(10);
        pRBotonEliminarE.setRoundTopLeft(10);
        pRBotonEliminarE.setRoundTopRight(10);
        pRBotonEliminarE.setLayout(new java.awt.BorderLayout());

        jLAceptarAA4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAA4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAA4.setText("Eliminar");
        jLAceptarAA4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAA4.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA4MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA4MouseExited(evt);
            }
        });
        pRBotonEliminarE.add(jLAceptarAA4, java.awt.BorderLayout.CENTER);

        jPEliminarEmpleados.add(pRBotonEliminarE);
        pRBotonEliminarE.setBounds(635, 630, 100, 40);

        jTPPantallaAdmin.addTab("tab1", jPEliminarEmpleados);

        jPAgregarCliente.setBackground(new java.awt.Color(255, 255, 255));
        jPAgregarCliente.setMaximumSize(new java.awt.Dimension(750, 705));
        jPAgregarCliente.setMinimumSize(new java.awt.Dimension(750, 705));
        jPAgregarCliente.setLayout(null);

        panelRPAAE1.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAAE1.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAAE1.setRoundBottomLeft(50);
        panelRPAAE1.setRoundBottomRight(50);
        panelRPAAE1.setRoundTopLeft(50);
        panelRPAAE1.setRoundTopRight(50);
        panelRPAAE1.setLayout(new java.awt.BorderLayout());

        jPAgregarClientes.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jPAgregarClientes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPAgregarClientes.setText("Agregar cliente");
        panelRPAAE1.add(jPAgregarClientes, java.awt.BorderLayout.CENTER);

        jPAgregarCliente.add(panelRPAAE1);
        panelRPAAE1.setBounds(55, 49, 680, 100);

        panelRound10.setBackground(new java.awt.Color(220, 220, 220));
        panelRound10.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound10.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound10.setRoundBottomLeft(20);
        panelRound10.setRoundBottomRight(20);
        panelRound10.setRoundTopLeft(20);
        panelRound10.setRoundTopRight(20);
        panelRound10.setLayout(null);

        jLNombreAC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLNombreAC.setText("Nombre/Nombres");
        panelRound10.add(jLNombreAC);
        jLNombreAC.setBounds(10, 0, 153, 40);

        jTFNombreAC.setBackground(new java.awt.Color(220, 220, 220));
        jTFNombreAC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFNombreAC.setForeground(new java.awt.Color(170, 170, 170));
        jTFNombreAC.setText("LLena el campo");
        jTFNombreAC.setBorder(null);
        jTFNombreAC.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFNombreAC.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFNombreACFocusLost(evt);
            }
        });
        jTFNombreAC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFNombreACMousePressed(evt);
            }
        });
        jTFNombreAC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFNombreACActionPerformed(evt);
            }
        });
        jTFNombreAC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFNombreACKeyTyped(evt);
            }
        });
        panelRound10.add(jTFNombreAC);
        jTFNombreAC.setBounds(170, 0, 500, 40);

        jPAgregarCliente.add(panelRound10);
        panelRound10.setBounds(55, 170, 680, 40);

        panelRound11.setBackground(new java.awt.Color(220, 220, 220));
        panelRound11.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound11.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound11.setRoundBottomLeft(20);
        panelRound11.setRoundBottomRight(20);
        panelRound11.setRoundTopLeft(20);
        panelRound11.setRoundTopRight(20);
        panelRound11.setLayout(null);

        jLApellidosAC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLApellidosAC.setText("Apellidos");
        panelRound11.add(jLApellidosAC);
        jLApellidosAC.setBounds(10, 0, 120, 40);

        jTFApellidosAC.setBackground(new java.awt.Color(220, 220, 220));
        jTFApellidosAC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFApellidosAC.setForeground(new java.awt.Color(170, 170, 170));
        jTFApellidosAC.setText("LLena el campo");
        jTFApellidosAC.setBorder(null);
        jTFApellidosAC.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFApellidosAC.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFApellidosACFocusLost(evt);
            }
        });
        jTFApellidosAC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFApellidosACMousePressed(evt);
            }
        });
        jTFApellidosAC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFApellidosACActionPerformed(evt);
            }
        });
        jTFApellidosAC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFApellidosACKeyTyped(evt);
            }
        });
        panelRound11.add(jTFApellidosAC);
        jTFApellidosAC.setBounds(170, 0, 500, 40);

        jPAgregarCliente.add(panelRound11);
        panelRound11.setBounds(55, 220, 680, 40);

        panelRound12.setBackground(new java.awt.Color(220, 220, 220));
        panelRound12.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound12.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound12.setRoundBottomLeft(20);
        panelRound12.setRoundBottomRight(20);
        panelRound12.setRoundTopLeft(20);
        panelRound12.setRoundTopRight(20);
        panelRound12.setLayout(null);

        jLTelefonoAC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLTelefonoAC.setText("Telefono");
        panelRound12.add(jLTelefonoAC);
        jLTelefonoAC.setBounds(10, 0, 120, 40);

        jTFTelefonoAC.setBackground(new java.awt.Color(220, 220, 220));
        jTFTelefonoAC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFTelefonoAC.setForeground(new java.awt.Color(170, 170, 170));
        jTFTelefonoAC.setText("LLena el campo");
        jTFTelefonoAC.setBorder(null);
        jTFTelefonoAC.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFTelefonoAC.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFTelefonoACFocusLost(evt);
            }
        });
        jTFTelefonoAC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jTFTelefonoACMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFTelefonoACMousePressed(evt);
            }
        });
        jTFTelefonoAC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFTelefonoACActionPerformed(evt);
            }
        });
        jTFTelefonoAC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFTelefonoACKeyTyped(evt);
            }
        });
        panelRound12.add(jTFTelefonoAC);
        jTFTelefonoAC.setBounds(170, 0, 500, 40);

        jPAgregarCliente.add(panelRound12);
        panelRound12.setBounds(55, 270, 680, 40);

        panelRound13.setBackground(new java.awt.Color(220, 220, 220));
        panelRound13.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound13.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound13.setRoundBottomLeft(20);
        panelRound13.setRoundBottomRight(20);
        panelRound13.setRoundTopLeft(20);
        panelRound13.setRoundTopRight(20);
        panelRound13.setLayout(null);

        jLCorreoAC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLCorreoAC.setText("Correo");
        panelRound13.add(jLCorreoAC);
        jLCorreoAC.setBounds(10, 0, 120, 40);

        jTFCorreoAC.setBackground(new java.awt.Color(220, 220, 220));
        jTFCorreoAC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFCorreoAC.setForeground(new java.awt.Color(170, 170, 170));
        jTFCorreoAC.setText("LLena el campo");
        jTFCorreoAC.setBorder(null);
        jTFCorreoAC.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFCorreoAC.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFCorreoACFocusLost(evt);
            }
        });
        jTFCorreoAC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFCorreoACMousePressed(evt);
            }
        });
        jTFCorreoAC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFCorreoACActionPerformed(evt);
            }
        });
        jTFCorreoAC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFCorreoACKeyTyped(evt);
            }
        });
        panelRound13.add(jTFCorreoAC);
        jTFCorreoAC.setBounds(170, 0, 500, 40);

        jPAgregarCliente.add(panelRound13);
        panelRound13.setBounds(55, 320, 680, 40);

        panelRound15.setBackground(new java.awt.Color(220, 220, 220));
        panelRound15.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound15.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound15.setRoundBottomLeft(20);
        panelRound15.setRoundBottomRight(20);
        panelRound15.setRoundTopLeft(20);
        panelRound15.setRoundTopRight(20);
        panelRound15.setLayout(null);

        jLDireccionAC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLDireccionAC.setText("Direccion");
        panelRound15.add(jLDireccionAC);
        jLDireccionAC.setBounds(10, 0, 120, 40);

        jTFDireccionAC.setBackground(new java.awt.Color(220, 220, 220));
        jTFDireccionAC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFDireccionAC.setForeground(new java.awt.Color(170, 170, 170));
        jTFDireccionAC.setText("LLena el campo");
        jTFDireccionAC.setBorder(null);
        jTFDireccionAC.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFDireccionAC.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFDireccionACFocusLost(evt);
            }
        });
        jTFDireccionAC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFDireccionACMousePressed(evt);
            }
        });
        jTFDireccionAC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFDireccionACActionPerformed(evt);
            }
        });
        jTFDireccionAC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFDireccionACKeyTyped(evt);
            }
        });
        panelRound15.add(jTFDireccionAC);
        jTFDireccionAC.setBounds(170, 0, 500, 40);

        jPAgregarCliente.add(panelRound15);
        panelRound15.setBounds(55, 370, 680, 40);

        pRBotonAceptarAC.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarAC.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAC.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAC.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAC.setRoundBottomLeft(10);
        pRBotonAceptarAC.setRoundBottomRight(10);
        pRBotonAceptarAC.setRoundTopLeft(10);
        pRBotonAceptarAC.setRoundTopRight(10);
        pRBotonAceptarAC.setLayout(new java.awt.BorderLayout());

        jLAceptarAE1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAE1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAE1.setText("Aceptar");
        jLAceptarAE1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAE1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE1MouseExited(evt);
            }
        });
        pRBotonAceptarAC.add(jLAceptarAE1, java.awt.BorderLayout.CENTER);

        jPAgregarCliente.add(pRBotonAceptarAC);
        pRBotonAceptarAC.setBounds(635, 630, 100, 40);

        jTPPantallaAdmin.addTab("tab1", jPAgregarCliente);

        jPModificarClientes.setBackground(new java.awt.Color(255, 255, 255));
        jPModificarClientes.setMaximumSize(new java.awt.Dimension(750, 705));
        jPModificarClientes.setMinimumSize(new java.awt.Dimension(750, 705));
        jPModificarClientes.setLayout(null);

        pRBotonAceptarMC.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarMC.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarMC.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarMC.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarMC.setRoundBottomLeft(10);
        pRBotonAceptarMC.setRoundBottomRight(10);
        pRBotonAceptarMC.setRoundTopLeft(10);
        pRBotonAceptarMC.setRoundTopRight(10);
        pRBotonAceptarMC.setLayout(new java.awt.BorderLayout());

        jLAceptarAE3.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAE3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAE3.setText("Aceptar");
        jLAceptarAE3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAE3.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAE3MouseExited(evt);
            }
        });
        pRBotonAceptarMC.add(jLAceptarAE3, java.awt.BorderLayout.CENTER);

        jPModificarClientes.add(pRBotonAceptarMC);
        pRBotonAceptarMC.setBounds(635, 630, 100, 40);

        jPModificarCliente.setBackground(new java.awt.Color(255, 255, 255));
        jPModificarCliente.setMaximumSize(new java.awt.Dimension(750, 705));
        jPModificarCliente.setMinimumSize(new java.awt.Dimension(750, 705));
        jPModificarCliente.setLayout(null);

        panelRPAAE6.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAAE6.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAAE6.setRoundBottomLeft(50);
        panelRPAAE6.setRoundBottomRight(50);
        panelRPAAE6.setRoundTopLeft(50);
        panelRPAAE6.setRoundTopRight(50);
        panelRPAAE6.setLayout(new java.awt.BorderLayout());

        jPAgregarClientes1.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jPAgregarClientes1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPAgregarClientes1.setText("Modificar cliente");
        panelRPAAE6.add(jPAgregarClientes1, java.awt.BorderLayout.CENTER);

        jPModificarCliente.add(panelRPAAE6);
        panelRPAAE6.setBounds(55, 49, 680, 100);

        panelRound45.setBackground(new java.awt.Color(220, 220, 220));
        panelRound45.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound45.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound45.setRoundBottomLeft(20);
        panelRound45.setRoundBottomRight(20);
        panelRound45.setRoundTopLeft(20);
        panelRound45.setRoundTopRight(20);
        panelRound45.setLayout(null);

        jLNombreMC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLNombreMC.setText("Nombre/Nombres");
        panelRound45.add(jLNombreMC);
        jLNombreMC.setBounds(10, 0, 153, 40);

        jTFNombreMC.setBackground(new java.awt.Color(220, 220, 220));
        jTFNombreMC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFNombreMC.setForeground(new java.awt.Color(170, 170, 170));
        jTFNombreMC.setText("LLena el campo");
        jTFNombreMC.setBorder(null);
        jTFNombreMC.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFNombreMC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFNombreMCMousePressed(evt);
            }
        });
        jTFNombreMC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFNombreMCActionPerformed(evt);
            }
        });
        jTFNombreMC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFNombreMCKeyTyped(evt);
            }
        });
        panelRound45.add(jTFNombreMC);
        jTFNombreMC.setBounds(170, 0, 500, 40);

        jPModificarCliente.add(panelRound45);
        panelRound45.setBounds(55, 240, 680, 40);

        panelRound46.setBackground(new java.awt.Color(220, 220, 220));
        panelRound46.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound46.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound46.setRoundBottomLeft(20);
        panelRound46.setRoundBottomRight(20);
        panelRound46.setRoundTopLeft(20);
        panelRound46.setRoundTopRight(20);
        panelRound46.setLayout(null);

        jLApellidosMC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLApellidosMC.setText("Apellidos");
        panelRound46.add(jLApellidosMC);
        jLApellidosMC.setBounds(10, 0, 120, 40);

        jTFApellidosMC.setBackground(new java.awt.Color(220, 220, 220));
        jTFApellidosMC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFApellidosMC.setForeground(new java.awt.Color(170, 170, 170));
        jTFApellidosMC.setText("LLena el campo");
        jTFApellidosMC.setBorder(null);
        jTFApellidosMC.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFApellidosMC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFApellidosMCMousePressed(evt);
            }
        });
        jTFApellidosMC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFApellidosMCActionPerformed(evt);
            }
        });
        jTFApellidosMC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFApellidosMCKeyTyped(evt);
            }
        });
        panelRound46.add(jTFApellidosMC);
        jTFApellidosMC.setBounds(170, 0, 500, 40);

        jPModificarCliente.add(panelRound46);
        panelRound46.setBounds(55, 290, 680, 40);

        panelRound47.setBackground(new java.awt.Color(220, 220, 220));
        panelRound47.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound47.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound47.setRoundBottomLeft(20);
        panelRound47.setRoundBottomRight(20);
        panelRound47.setRoundTopLeft(20);
        panelRound47.setRoundTopRight(20);
        panelRound47.setLayout(null);

        jLTelefonoMC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLTelefonoMC.setText("Telefono");
        panelRound47.add(jLTelefonoMC);
        jLTelefonoMC.setBounds(10, 0, 120, 40);

        jTFTelefonoMC.setBackground(new java.awt.Color(220, 220, 220));
        jTFTelefonoMC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFTelefonoMC.setForeground(new java.awt.Color(170, 170, 170));
        jTFTelefonoMC.setText("LLena el campo");
        jTFTelefonoMC.setBorder(null);
        jTFTelefonoMC.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFTelefonoMC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jTFTelefonoMCMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFTelefonoMCMousePressed(evt);
            }
        });
        jTFTelefonoMC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFTelefonoMCActionPerformed(evt);
            }
        });
        jTFTelefonoMC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFTelefonoMCKeyTyped(evt);
            }
        });
        panelRound47.add(jTFTelefonoMC);
        jTFTelefonoMC.setBounds(170, 0, 500, 40);

        jPModificarCliente.add(panelRound47);
        panelRound47.setBounds(55, 340, 680, 40);

        panelRound48.setBackground(new java.awt.Color(220, 220, 220));
        panelRound48.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound48.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound48.setRoundBottomLeft(20);
        panelRound48.setRoundBottomRight(20);
        panelRound48.setRoundTopLeft(20);
        panelRound48.setRoundTopRight(20);
        panelRound48.setLayout(null);

        jLCorreoMC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLCorreoMC.setText("Correo");
        panelRound48.add(jLCorreoMC);
        jLCorreoMC.setBounds(10, 0, 120, 40);

        jTFCorreoMC.setBackground(new java.awt.Color(220, 220, 220));
        jTFCorreoMC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFCorreoMC.setForeground(new java.awt.Color(170, 170, 170));
        jTFCorreoMC.setText("LLena el campo");
        jTFCorreoMC.setBorder(null);
        jTFCorreoMC.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFCorreoMC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFCorreoMCMousePressed(evt);
            }
        });
        jTFCorreoMC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFCorreoMCActionPerformed(evt);
            }
        });
        jTFCorreoMC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFCorreoMCKeyTyped(evt);
            }
        });
        panelRound48.add(jTFCorreoMC);
        jTFCorreoMC.setBounds(170, 0, 500, 40);

        jPModificarCliente.add(panelRound48);
        panelRound48.setBounds(55, 390, 680, 40);

        panelRound49.setBackground(new java.awt.Color(220, 220, 220));
        panelRound49.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound49.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound49.setRoundBottomLeft(20);
        panelRound49.setRoundBottomRight(20);
        panelRound49.setRoundTopLeft(20);
        panelRound49.setRoundTopRight(20);
        panelRound49.setLayout(null);

        jLDireccionMC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLDireccionMC.setText("Direccion");
        panelRound49.add(jLDireccionMC);
        jLDireccionMC.setBounds(10, 0, 120, 40);

        jTFDireccionMC.setBackground(new java.awt.Color(220, 220, 220));
        jTFDireccionMC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFDireccionMC.setForeground(new java.awt.Color(170, 170, 170));
        jTFDireccionMC.setText("LLena el campo");
        jTFDireccionMC.setBorder(null);
        jTFDireccionMC.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFDireccionMC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFDireccionMCMousePressed(evt);
            }
        });
        jTFDireccionMC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFDireccionMCActionPerformed(evt);
            }
        });
        jTFDireccionMC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFDireccionMCKeyTyped(evt);
            }
        });
        panelRound49.add(jTFDireccionMC);
        jTFDireccionMC.setBounds(170, 0, 500, 40);

        jPModificarCliente.add(panelRound49);
        panelRound49.setBounds(55, 440, 680, 40);

        panelRound42.setBackground(new java.awt.Color(220, 220, 220));
        panelRound42.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound42.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound42.setRoundBottomLeft(20);
        panelRound42.setRoundBottomRight(20);
        panelRound42.setRoundTopLeft(20);
        panelRound42.setRoundTopRight(20);
        panelRound42.setLayout(null);

        jLClienteMC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLClienteMC.setText("Cliente");
        panelRound42.add(jLClienteMC);
        jLClienteMC.setBounds(10, 0, 120, 40);

        jCBClienteMC.setBackground(new java.awt.Color(220, 220, 220));
        jCBClienteMC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBClienteMC.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBClienteMC.setBorder(null);
        jCBClienteMC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBClienteMC.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBClienteMC.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBClienteMC.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBClienteMC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBClienteMCActionPerformed(evt);
            }
        });
        panelRound42.add(jCBClienteMC);
        jCBClienteMC.setBounds(170, 0, 500, 40);

        jPModificarCliente.add(panelRound42);
        panelRound42.setBounds(55, 190, 680, 40);

        jPModificarClientes.add(jPModificarCliente);
        jPModificarCliente.setBounds(0, 0, 750, 705);

        jTPPantallaAdmin.addTab("tab1", jPModificarClientes);

        jPEliminarClientes.setBackground(new java.awt.Color(255, 255, 255));
        jPEliminarClientes.setMaximumSize(new java.awt.Dimension(750, 705));
        jPEliminarClientes.setMinimumSize(new java.awt.Dimension(750, 705));
        jPEliminarClientes.setLayout(null);

        panelRPAEC.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAEC.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAEC.setRoundBottomLeft(50);
        panelRPAEC.setRoundBottomRight(50);
        panelRPAEC.setRoundTopLeft(50);
        panelRPAEC.setRoundTopRight(50);
        panelRPAEC.setLayout(new java.awt.BorderLayout());

        jLPAEC.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPAEC.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPAEC.setText("Eliminar cliente");
        panelRPAEC.add(jLPAEC, java.awt.BorderLayout.CENTER);

        jPEliminarClientes.add(panelRPAEC);
        panelRPAEC.setBounds(55, 49, 680, 100);

        panelRound56.setBackground(new java.awt.Color(220, 220, 220));
        panelRound56.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound56.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound56.setRoundBottomLeft(20);
        panelRound56.setRoundBottomRight(20);
        panelRound56.setRoundTopLeft(20);
        panelRound56.setRoundTopRight(20);
        panelRound56.setLayout(null);

        jLClienteEC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLClienteEC.setText("Cliente");
        panelRound56.add(jLClienteEC);
        jLClienteEC.setBounds(10, 0, 120, 40);

        jCBClienteEC.setBackground(new java.awt.Color(220, 220, 220));
        jCBClienteEC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBClienteEC.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBClienteEC.setBorder(null);
        jCBClienteEC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBClienteEC.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBClienteEC.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBClienteEC.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBClienteEC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBClienteECActionPerformed(evt);
            }
        });
        panelRound56.add(jCBClienteEC);
        jCBClienteEC.setBounds(170, 0, 500, 40);

        jPEliminarClientes.add(panelRound56);
        panelRound56.setBounds(55, 352, 680, 40);

        pRBotonEliminarC.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonEliminarC.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarC.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarC.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarC.setRoundBottomLeft(10);
        pRBotonEliminarC.setRoundBottomRight(10);
        pRBotonEliminarC.setRoundTopLeft(10);
        pRBotonEliminarC.setRoundTopRight(10);
        pRBotonEliminarC.setLayout(new java.awt.BorderLayout());

        jLAceptarAA5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAA5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAA5.setText("Eliminar");
        jLAceptarAA5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAA5.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA5MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA5MouseExited(evt);
            }
        });
        pRBotonEliminarC.add(jLAceptarAA5, java.awt.BorderLayout.CENTER);

        jPEliminarClientes.add(pRBotonEliminarC);
        pRBotonEliminarC.setBounds(635, 630, 100, 40);

        jTPPantallaAdmin.addTab("tab1", jPEliminarClientes);

        jPAgregarAutos.setBackground(new java.awt.Color(255, 255, 255));
        jPAgregarAutos.setMaximumSize(new java.awt.Dimension(750, 705));
        jPAgregarAutos.setMinimumSize(new java.awt.Dimension(750, 705));
        jPAgregarAutos.setLayout(null);

        panelRPAAE2.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAAE2.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAAE2.setRoundBottomLeft(50);
        panelRPAAE2.setRoundBottomRight(50);
        panelRPAAE2.setRoundTopLeft(50);
        panelRPAAE2.setRoundTopRight(50);
        panelRPAAE2.setLayout(new java.awt.BorderLayout());

        jLPAAE1.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPAAE1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPAAE1.setText("Agregar auto");
        panelRPAAE2.add(jLPAAE1, java.awt.BorderLayout.CENTER);

        jPAgregarAutos.add(panelRPAAE2);
        panelRPAAE2.setBounds(55, 49, 680, 100);

        panelRound14.setBackground(new java.awt.Color(220, 220, 220));
        panelRound14.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound14.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound14.setRoundBottomLeft(20);
        panelRound14.setRoundBottomRight(20);
        panelRound14.setRoundTopLeft(20);
        panelRound14.setRoundTopRight(20);
        panelRound14.setLayout(null);

        jLMarcaAA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLMarcaAA.setText("Marca");
        panelRound14.add(jLMarcaAA);
        jLMarcaAA.setBounds(10, 0, 170, 40);

        jTFMarcaAA.setBackground(new java.awt.Color(220, 220, 220));
        jTFMarcaAA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFMarcaAA.setForeground(new java.awt.Color(170, 170, 170));
        jTFMarcaAA.setText("LLena el campo");
        jTFMarcaAA.setBorder(null);
        jTFMarcaAA.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFMarcaAA.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFMarcaAAFocusLost(evt);
            }
        });
        jTFMarcaAA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFMarcaAAMousePressed(evt);
            }
        });
        jTFMarcaAA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFMarcaAAActionPerformed(evt);
            }
        });
        jTFMarcaAA.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFMarcaAAKeyTyped(evt);
            }
        });
        panelRound14.add(jTFMarcaAA);
        jTFMarcaAA.setBounds(170, 0, 500, 40);

        jPAgregarAutos.add(panelRound14);
        panelRound14.setBounds(55, 270, 680, 40);

        panelRound16.setBackground(new java.awt.Color(220, 220, 220));
        panelRound16.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound16.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound16.setRoundBottomLeft(20);
        panelRound16.setRoundBottomRight(20);
        panelRound16.setRoundTopLeft(20);
        panelRound16.setRoundTopRight(20);
        panelRound16.setLayout(null);

        jLModeloAA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLModeloAA.setText("Modelo");
        panelRound16.add(jLModeloAA);
        jLModeloAA.setBounds(10, 0, 120, 40);

        jTFModeloAA.setBackground(new java.awt.Color(220, 220, 220));
        jTFModeloAA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFModeloAA.setForeground(new java.awt.Color(170, 170, 170));
        jTFModeloAA.setText("LLena el campo");
        jTFModeloAA.setBorder(null);
        jTFModeloAA.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFModeloAA.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFModeloAAFocusLost(evt);
            }
        });
        jTFModeloAA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFModeloAAMousePressed(evt);
            }
        });
        jTFModeloAA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFModeloAAActionPerformed(evt);
            }
        });
        jTFModeloAA.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFModeloAAKeyTyped(evt);
            }
        });
        panelRound16.add(jTFModeloAA);
        jTFModeloAA.setBounds(170, 0, 500, 40);

        jPAgregarAutos.add(panelRound16);
        panelRound16.setBounds(55, 320, 680, 40);

        panelRound17.setBackground(new java.awt.Color(220, 220, 220));
        panelRound17.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound17.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound17.setRoundBottomLeft(20);
        panelRound17.setRoundBottomRight(20);
        panelRound17.setRoundTopLeft(20);
        panelRound17.setRoundTopRight(20);
        panelRound17.setLayout(null);

        jLAnioAA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAnioAA.setText("Año");
        panelRound17.add(jLAnioAA);
        jLAnioAA.setBounds(10, 0, 120, 40);

        jTFAnioAA.setBackground(new java.awt.Color(220, 220, 220));
        jTFAnioAA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFAnioAA.setForeground(new java.awt.Color(170, 170, 170));
        jTFAnioAA.setText("LLena el campo");
        jTFAnioAA.setBorder(null);
        jTFAnioAA.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFAnioAA.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFAnioAAFocusLost(evt);
            }
        });
        jTFAnioAA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFAnioAAMousePressed(evt);
            }
        });
        jTFAnioAA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFAnioAAActionPerformed(evt);
            }
        });
        jTFAnioAA.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFAnioAAKeyTyped(evt);
            }
        });
        panelRound17.add(jTFAnioAA);
        jTFAnioAA.setBounds(170, 0, 500, 40);

        jPAgregarAutos.add(panelRound17);
        panelRound17.setBounds(55, 370, 680, 40);

        panelRound18.setBackground(new java.awt.Color(220, 220, 220));
        panelRound18.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound18.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound18.setRoundBottomLeft(20);
        panelRound18.setRoundBottomRight(20);
        panelRound18.setRoundTopLeft(20);
        panelRound18.setRoundTopRight(20);
        panelRound18.setLayout(null);

        jLPlacaAA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLPlacaAA.setText("Placa");
        panelRound18.add(jLPlacaAA);
        jLPlacaAA.setBounds(10, 0, 120, 40);

        jTFPlacaAA.setBackground(new java.awt.Color(220, 220, 220));
        jTFPlacaAA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFPlacaAA.setForeground(new java.awt.Color(170, 170, 170));
        jTFPlacaAA.setText("LLena el campo");
        jTFPlacaAA.setBorder(null);
        jTFPlacaAA.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFPlacaAA.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFPlacaAAFocusLost(evt);
            }
        });
        jTFPlacaAA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFPlacaAAMousePressed(evt);
            }
        });
        jTFPlacaAA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFPlacaAAActionPerformed(evt);
            }
        });
        jTFPlacaAA.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFPlacaAAKeyTyped(evt);
            }
        });
        panelRound18.add(jTFPlacaAA);
        jTFPlacaAA.setBounds(170, 0, 500, 40);

        jPAgregarAutos.add(panelRound18);
        panelRound18.setBounds(55, 420, 680, 40);

        panelRound19.setBackground(new java.awt.Color(220, 220, 220));
        panelRound19.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound19.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound19.setRoundBottomLeft(20);
        panelRound19.setRoundBottomRight(20);
        panelRound19.setRoundTopLeft(20);
        panelRound19.setRoundTopRight(20);
        panelRound19.setLayout(null);

        jLEmpleadosAA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLEmpleadosAA.setText("Empleados");
        panelRound19.add(jLEmpleadosAA);
        jLEmpleadosAA.setBounds(10, 0, 120, 40);

        jCBEmpleadosAA.setBackground(new java.awt.Color(220, 220, 220));
        jCBEmpleadosAA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBEmpleadosAA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBEmpleadosAA.setBorder(null);
        jCBEmpleadosAA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBEmpleadosAA.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBEmpleadosAA.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBEmpleadosAA.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound19.add(jCBEmpleadosAA);
        jCBEmpleadosAA.setBounds(170, 0, 500, 40);

        jPAgregarAutos.add(panelRound19);
        panelRound19.setBounds(55, 215, 680, 40);

        panelRound20.setBackground(new java.awt.Color(220, 220, 220));
        panelRound20.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound20.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound20.setRoundBottomLeft(20);
        panelRound20.setRoundBottomRight(20);
        panelRound20.setRoundTopLeft(20);
        panelRound20.setRoundTopRight(20);
        panelRound20.setLayout(null);

        jLOtroAA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLOtroAA.setText("Otro");
        panelRound20.add(jLOtroAA);
        jLOtroAA.setBounds(10, 0, 120, 40);

        jTFOtroAA.setBackground(new java.awt.Color(220, 220, 220));
        jTFOtroAA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFOtroAA.setForeground(new java.awt.Color(170, 170, 170));
        jTFOtroAA.setText("LLena el campo");
        jTFOtroAA.setBorder(null);
        jTFOtroAA.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFOtroAA.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFOtroAAFocusLost(evt);
            }
        });
        jTFOtroAA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFOtroAAMousePressed(evt);
            }
        });
        jTFOtroAA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFOtroAAActionPerformed(evt);
            }
        });
        jTFOtroAA.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFOtroAAKeyTyped(evt);
            }
        });
        panelRound20.add(jTFOtroAA);
        jTFOtroAA.setBounds(170, 0, 500, 40);

        jPAgregarAutos.add(panelRound20);
        panelRound20.setBounds(55, 520, 680, 40);

        panelRound21.setBackground(new java.awt.Color(220, 220, 220));
        panelRound21.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound21.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound21.setRoundBottomLeft(20);
        panelRound21.setRoundBottomRight(20);
        panelRound21.setRoundTopLeft(20);
        panelRound21.setRoundTopRight(20);
        panelRound21.setLayout(null);

        jLClienteAA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLClienteAA.setText("Cliente");
        panelRound21.add(jLClienteAA);
        jLClienteAA.setBounds(10, 0, 120, 40);

        jCBClienteAA.setBackground(new java.awt.Color(220, 220, 220));
        jCBClienteAA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBClienteAA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBClienteAA.setBorder(null);
        jCBClienteAA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBClienteAA.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBClienteAA.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBClienteAA.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBClienteAA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBClienteAAActionPerformed(evt);
            }
        });
        panelRound21.add(jCBClienteAA);
        jCBClienteAA.setBounds(170, 0, 500, 40);

        jPAgregarAutos.add(panelRound21);
        panelRound21.setBounds(55, 165, 680, 40);

        panelRound22.setBackground(new java.awt.Color(220, 220, 220));
        panelRound22.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound22.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound22.setRoundBottomLeft(20);
        panelRound22.setRoundBottomRight(20);
        panelRound22.setRoundTopLeft(20);
        panelRound22.setRoundTopRight(20);
        panelRound22.setLayout(null);

        jLEstadoAA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLEstadoAA.setText("Estado");
        panelRound22.add(jLEstadoAA);
        jLEstadoAA.setBounds(10, 0, 120, 40);

        jCBEstadoAA.setBackground(new java.awt.Color(220, 220, 220));
        jCBEstadoAA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBEstadoAA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "En revisión", "En reparación", "Reparado", "Entregado" }));
        jCBEstadoAA.setBorder(null);
        jCBEstadoAA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBEstadoAA.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBEstadoAA.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBEstadoAA.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound22.add(jCBEstadoAA);
        jCBEstadoAA.setBounds(170, 0, 500, 40);

        jPAgregarAutos.add(panelRound22);
        panelRound22.setBounds(55, 570, 680, 40);

        pRBotonAceptarAA.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarAA.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAA.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAA.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAA.setRoundBottomLeft(10);
        pRBotonAceptarAA.setRoundBottomRight(10);
        pRBotonAceptarAA.setRoundTopLeft(10);
        pRBotonAceptarAA.setRoundTopRight(10);
        pRBotonAceptarAA.setLayout(new java.awt.BorderLayout());

        jLAceptarAA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAA.setText("Aceptar");
        jLAceptarAA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAAMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAAMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAAMouseExited(evt);
            }
        });
        pRBotonAceptarAA.add(jLAceptarAA, java.awt.BorderLayout.CENTER);

        jPAgregarAutos.add(pRBotonAceptarAA);
        pRBotonAceptarAA.setBounds(635, 630, 100, 40);

        panelRound64.setBackground(new java.awt.Color(220, 220, 220));
        panelRound64.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound64.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound64.setRoundBottomLeft(20);
        panelRound64.setRoundBottomRight(20);
        panelRound64.setRoundTopLeft(20);
        panelRound64.setRoundTopRight(20);
        panelRound64.setLayout(null);

        jLProblemaAA1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLProblemaAA1.setText("Problema");
        panelRound64.add(jLProblemaAA1);
        jLProblemaAA1.setBounds(10, 0, 120, 40);

        jCBProblemaAA.setBackground(new java.awt.Color(220, 220, 220));
        jCBProblemaAA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBProblemaAA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "Cambio de aceite y filtro", "Reemplazo de bujías", "Cambio de correa de distribución", "Reparación de sobrecalentamiento", "Cambio de pastillas de frenos", "Reemplazo de discos de freno", "Cambio de líquido de frenos", "Reemplazo de amortiguadores", "Alineación y balanceo", "Reemplazo de batería", "Reparación de alternador", "Cambio de líquido de transmisión", "Reparación de transmisión automática", "Recarga de aire acondicionado", "Reparación de calefacción", "Otro" }));
        jCBProblemaAA.setBorder(null);
        jCBProblemaAA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBProblemaAA.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBProblemaAA.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBProblemaAA.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBProblemaAA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBProblemaAAActionPerformed(evt);
            }
        });
        panelRound64.add(jCBProblemaAA);
        jCBProblemaAA.setBounds(170, 0, 500, 40);

        jPAgregarAutos.add(panelRound64);
        panelRound64.setBounds(55, 470, 680, 40);

        jTPPantallaAdmin.addTab("tab1", jPAgregarAutos);

        jPModificarAutos.setBackground(new java.awt.Color(255, 255, 255));
        jPModificarAutos.setMaximumSize(new java.awt.Dimension(750, 705));
        jPModificarAutos.setMinimumSize(new java.awt.Dimension(750, 705));
        jPModificarAutos.setLayout(null);

        panelRPAAE7.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAAE7.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAAE7.setRoundBottomLeft(50);
        panelRPAAE7.setRoundBottomRight(50);
        panelRPAAE7.setRoundTopLeft(50);
        panelRPAAE7.setRoundTopRight(50);
        panelRPAAE7.setLayout(new java.awt.BorderLayout());

        jLPAAE5.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPAAE5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPAAE5.setText("Modificar auto");
        panelRPAAE7.add(jLPAAE5, java.awt.BorderLayout.CENTER);

        jPModificarAutos.add(panelRPAAE7);
        panelRPAAE7.setBounds(55, 10, 680, 100);

        panelRound36.setBackground(new java.awt.Color(220, 220, 220));
        panelRound36.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound36.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound36.setRoundBottomLeft(20);
        panelRound36.setRoundBottomRight(20);
        panelRound36.setRoundTopLeft(20);
        panelRound36.setRoundTopRight(20);
        panelRound36.setLayout(null);

        jLMarcaMA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLMarcaMA.setText("Marca");
        panelRound36.add(jLMarcaMA);
        jLMarcaMA.setBounds(10, 0, 170, 40);

        jTFMarcaMA.setBackground(new java.awt.Color(220, 220, 220));
        jTFMarcaMA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFMarcaMA.setForeground(new java.awt.Color(170, 170, 170));
        jTFMarcaMA.setText("LLena el campo");
        jTFMarcaMA.setBorder(null);
        jTFMarcaMA.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFMarcaMA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFMarcaMAMousePressed(evt);
            }
        });
        jTFMarcaMA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFMarcaMAActionPerformed(evt);
            }
        });
        jTFMarcaMA.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFMarcaMAKeyTyped(evt);
            }
        });
        panelRound36.add(jTFMarcaMA);
        jTFMarcaMA.setBounds(170, 0, 500, 40);

        jPModificarAutos.add(panelRound36);
        panelRound36.setBounds(55, 270, 680, 40);

        panelRound37.setBackground(new java.awt.Color(220, 220, 220));
        panelRound37.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound37.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound37.setRoundBottomLeft(20);
        panelRound37.setRoundBottomRight(20);
        panelRound37.setRoundTopLeft(20);
        panelRound37.setRoundTopRight(20);
        panelRound37.setLayout(null);

        jLModeloMA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLModeloMA.setText("Modelo");
        panelRound37.add(jLModeloMA);
        jLModeloMA.setBounds(10, 0, 120, 40);

        jTFModeloMA.setBackground(new java.awt.Color(220, 220, 220));
        jTFModeloMA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFModeloMA.setForeground(new java.awt.Color(170, 170, 170));
        jTFModeloMA.setText("LLena el campo");
        jTFModeloMA.setBorder(null);
        jTFModeloMA.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFModeloMA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFModeloMAMousePressed(evt);
            }
        });
        jTFModeloMA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFModeloMAActionPerformed(evt);
            }
        });
        jTFModeloMA.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFModeloMAKeyTyped(evt);
            }
        });
        panelRound37.add(jTFModeloMA);
        jTFModeloMA.setBounds(170, 0, 500, 40);

        jPModificarAutos.add(panelRound37);
        panelRound37.setBounds(55, 320, 680, 40);

        panelRound38.setBackground(new java.awt.Color(220, 220, 220));
        panelRound38.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound38.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound38.setRoundBottomLeft(20);
        panelRound38.setRoundBottomRight(20);
        panelRound38.setRoundTopLeft(20);
        panelRound38.setRoundTopRight(20);
        panelRound38.setLayout(null);

        jLAnioMA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAnioMA.setText("Año");
        panelRound38.add(jLAnioMA);
        jLAnioMA.setBounds(10, 0, 120, 40);

        jTFAnioMA.setBackground(new java.awt.Color(220, 220, 220));
        jTFAnioMA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFAnioMA.setForeground(new java.awt.Color(170, 170, 170));
        jTFAnioMA.setText("LLena el campo");
        jTFAnioMA.setBorder(null);
        jTFAnioMA.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFAnioMA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFAnioMAMousePressed(evt);
            }
        });
        jTFAnioMA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFAnioMAActionPerformed(evt);
            }
        });
        jTFAnioMA.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFAnioMAKeyTyped(evt);
            }
        });
        panelRound38.add(jTFAnioMA);
        jTFAnioMA.setBounds(170, 0, 500, 40);

        jPModificarAutos.add(panelRound38);
        panelRound38.setBounds(55, 370, 680, 40);

        panelRound39.setBackground(new java.awt.Color(220, 220, 220));
        panelRound39.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound39.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound39.setRoundBottomLeft(20);
        panelRound39.setRoundBottomRight(20);
        panelRound39.setRoundTopLeft(20);
        panelRound39.setRoundTopRight(20);
        panelRound39.setLayout(null);

        jLPlacaMA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLPlacaMA.setText("Placa");
        panelRound39.add(jLPlacaMA);
        jLPlacaMA.setBounds(10, 0, 120, 40);

        jTFPlacaMA.setBackground(new java.awt.Color(220, 220, 220));
        jTFPlacaMA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFPlacaMA.setForeground(new java.awt.Color(170, 170, 170));
        jTFPlacaMA.setText("LLena el campo");
        jTFPlacaMA.setBorder(null);
        jTFPlacaMA.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFPlacaMA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFPlacaMAMousePressed(evt);
            }
        });
        jTFPlacaMA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFPlacaMAActionPerformed(evt);
            }
        });
        jTFPlacaMA.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFPlacaMAKeyTyped(evt);
            }
        });
        panelRound39.add(jTFPlacaMA);
        jTFPlacaMA.setBounds(170, 0, 500, 40);

        jPModificarAutos.add(panelRound39);
        panelRound39.setBounds(55, 570, 680, 40);

        panelRound40.setBackground(new java.awt.Color(220, 220, 220));
        panelRound40.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound40.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound40.setRoundBottomLeft(20);
        panelRound40.setRoundBottomRight(20);
        panelRound40.setRoundTopLeft(20);
        panelRound40.setRoundTopRight(20);
        panelRound40.setLayout(null);

        jLEmpleadosMA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLEmpleadosMA.setText("Empleado");
        panelRound40.add(jLEmpleadosMA);
        jLEmpleadosMA.setBounds(10, 0, 120, 40);

        jCBEmpleadosMA.setBackground(new java.awt.Color(220, 220, 220));
        jCBEmpleadosMA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBEmpleadosMA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBEmpleadosMA.setBorder(null);
        jCBEmpleadosMA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBEmpleadosMA.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBEmpleadosMA.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBEmpleadosMA.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound40.add(jCBEmpleadosMA);
        jCBEmpleadosMA.setBounds(170, 0, 500, 40);

        jPModificarAutos.add(panelRound40);
        panelRound40.setBounds(55, 217, 680, 40);

        panelRound41.setBackground(new java.awt.Color(220, 220, 220));
        panelRound41.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound41.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound41.setRoundBottomLeft(20);
        panelRound41.setRoundBottomRight(20);
        panelRound41.setRoundTopLeft(20);
        panelRound41.setRoundTopRight(20);
        panelRound41.setLayout(null);

        jLOtroMA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLOtroMA.setText("Otro");
        panelRound41.add(jLOtroMA);
        jLOtroMA.setBounds(10, 0, 120, 40);

        jTFOtroMA.setBackground(new java.awt.Color(220, 220, 220));
        jTFOtroMA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFOtroMA.setForeground(new java.awt.Color(170, 170, 170));
        jTFOtroMA.setText("LLena el campo");
        jTFOtroMA.setBorder(null);
        jTFOtroMA.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFOtroMA.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFOtroMAFocusLost(evt);
            }
        });
        jTFOtroMA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFOtroMAMousePressed(evt);
            }
        });
        jTFOtroMA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFOtroMAActionPerformed(evt);
            }
        });
        jTFOtroMA.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFOtroMAKeyTyped(evt);
            }
        });
        panelRound41.add(jTFOtroMA);
        jTFOtroMA.setBounds(170, 0, 500, 40);

        jPModificarAutos.add(panelRound41);
        panelRound41.setBounds(55, 470, 680, 40);

        panelRound43.setBackground(new java.awt.Color(220, 220, 220));
        panelRound43.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound43.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound43.setRoundBottomLeft(20);
        panelRound43.setRoundBottomRight(20);
        panelRound43.setRoundTopLeft(20);
        panelRound43.setRoundTopRight(20);
        panelRound43.setLayout(null);

        jLAutosMA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAutosMA.setText("Autos");
        panelRound43.add(jLAutosMA);
        jLAutosMA.setBounds(10, 0, 120, 40);

        jCBCAutosMA.setBackground(new java.awt.Color(220, 220, 220));
        jCBCAutosMA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBCAutosMA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBCAutosMA.setBorder(null);
        jCBCAutosMA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBCAutosMA.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBCAutosMA.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBCAutosMA.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBCAutosMA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBCAutosMAActionPerformed(evt);
            }
        });
        panelRound43.add(jCBCAutosMA);
        jCBCAutosMA.setBounds(170, 0, 500, 40);

        jPModificarAutos.add(panelRound43);
        panelRound43.setBounds(55, 117, 680, 40);

        panelRound44.setBackground(new java.awt.Color(220, 220, 220));
        panelRound44.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound44.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound44.setRoundBottomLeft(20);
        panelRound44.setRoundBottomRight(20);
        panelRound44.setRoundTopLeft(20);
        panelRound44.setRoundTopRight(20);
        panelRound44.setLayout(null);

        jLEstadoMA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLEstadoMA.setText("Estado");
        panelRound44.add(jLEstadoMA);
        jLEstadoMA.setBounds(10, 0, 120, 40);

        jCBEstadoMA.setBackground(new java.awt.Color(220, 220, 220));
        jCBEstadoMA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBEstadoMA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "En revisión", "En reparación", "Reparado", "Entregado" }));
        jCBEstadoMA.setBorder(null);
        jCBEstadoMA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBEstadoMA.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBEstadoMA.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBEstadoMA.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound44.add(jCBEstadoMA);
        jCBEstadoMA.setBounds(170, 0, 500, 40);

        jPModificarAutos.add(panelRound44);
        panelRound44.setBounds(55, 520, 680, 40);

        pRBotonAceptarMA.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarMA.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarMA.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarMA.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarMA.setRoundBottomLeft(10);
        pRBotonAceptarMA.setRoundBottomRight(10);
        pRBotonAceptarMA.setRoundTopLeft(10);
        pRBotonAceptarMA.setRoundTopRight(10);
        pRBotonAceptarMA.setLayout(new java.awt.BorderLayout());

        jLAceptarAA2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAA2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAA2.setText("Aceptar");
        jLAceptarAA2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAA2.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA2MouseExited(evt);
            }
        });
        pRBotonAceptarMA.add(jLAceptarAA2, java.awt.BorderLayout.CENTER);

        jPModificarAutos.add(pRBotonAceptarMA);
        pRBotonAceptarMA.setBounds(635, 630, 100, 40);

        panelRound50.setBackground(new java.awt.Color(220, 220, 220));
        panelRound50.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound50.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound50.setRoundBottomLeft(20);
        panelRound50.setRoundBottomRight(20);
        panelRound50.setRoundTopLeft(20);
        panelRound50.setRoundTopRight(20);
        panelRound50.setLayout(null);

        jLClienteMA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLClienteMA.setText("Cliente");
        panelRound50.add(jLClienteMA);
        jLClienteMA.setBounds(10, 0, 120, 40);

        jCBClienteMA.setBackground(new java.awt.Color(220, 220, 220));
        jCBClienteMA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBClienteMA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBClienteMA.setBorder(null);
        jCBClienteMA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBClienteMA.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBClienteMA.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBClienteMA.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBClienteMA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBClienteMAActionPerformed(evt);
            }
        });
        panelRound50.add(jCBClienteMA);
        jCBClienteMA.setBounds(170, 0, 500, 40);

        jPModificarAutos.add(panelRound50);
        panelRound50.setBounds(55, 167, 680, 40);

        panelRound65.setBackground(new java.awt.Color(220, 220, 220));
        panelRound65.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound65.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound65.setRoundBottomLeft(20);
        panelRound65.setRoundBottomRight(20);
        panelRound65.setRoundTopLeft(20);
        panelRound65.setRoundTopRight(20);
        panelRound65.setLayout(null);

        jLProblemaMA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLProblemaMA.setText("Problema");
        panelRound65.add(jLProblemaMA);
        jLProblemaMA.setBounds(10, 0, 120, 40);

        jCBProblemaMA.setBackground(new java.awt.Color(220, 220, 220));
        jCBProblemaMA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBProblemaMA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "Cambio de aceite y filtro", "Reemplazo de bujías", "Cambio de correa de distribución", "Reparación de sobrecalentamiento", "Cambio de pastillas de frenos", "Reemplazo de discos de freno", "Cambio de líquido de frenos", "Reemplazo de amortiguadores", "Alineación y balanceo", "Reemplazo de batería", "Reparación de alternador", "Cambio de líquido de transmisión", "Reparación de transmisión automática", "Recarga de aire acondicionado", "Reparación de calefacción", "Otro" }));
        jCBProblemaMA.setBorder(null);
        jCBProblemaMA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBProblemaMA.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBProblemaMA.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBProblemaMA.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBProblemaMA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBProblemaMAActionPerformed(evt);
            }
        });
        panelRound65.add(jCBProblemaMA);
        jCBProblemaMA.setBounds(170, 0, 500, 40);

        jPModificarAutos.add(panelRound65);
        panelRound65.setBounds(55, 420, 680, 40);

        jTPPantallaAdmin.addTab("tab1", jPModificarAutos);

        jPEliminarAutos.setBackground(new java.awt.Color(255, 255, 255));
        jPEliminarAutos.setMaximumSize(new java.awt.Dimension(750, 705));
        jPEliminarAutos.setMinimumSize(new java.awt.Dimension(750, 705));
        jPEliminarAutos.setLayout(null);

        panelRPAEA.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAEA.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAEA.setRoundBottomLeft(50);
        panelRPAEA.setRoundBottomRight(50);
        panelRPAEA.setRoundTopLeft(50);
        panelRPAEA.setRoundTopRight(50);
        panelRPAEA.setLayout(new java.awt.BorderLayout());

        jLPAEA.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPAEA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPAEA.setText("Eliminar auto");
        panelRPAEA.add(jLPAEA, java.awt.BorderLayout.CENTER);

        jPEliminarAutos.add(panelRPAEA);
        panelRPAEA.setBounds(55, 49, 680, 100);

        panelRound57.setBackground(new java.awt.Color(220, 220, 220));
        panelRound57.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound57.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound57.setRoundBottomLeft(20);
        panelRound57.setRoundBottomRight(20);
        panelRound57.setRoundTopLeft(20);
        panelRound57.setRoundTopRight(20);
        panelRound57.setLayout(null);

        jLAutoEA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAutoEA.setText("Auto");
        panelRound57.add(jLAutoEA);
        jLAutoEA.setBounds(10, 0, 120, 40);

        jCBAutoEA.setBackground(new java.awt.Color(220, 220, 220));
        jCBAutoEA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBAutoEA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBAutoEA.setBorder(null);
        jCBAutoEA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBAutoEA.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBAutoEA.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBAutoEA.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBAutoEA.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBAutoEAActionPerformed(evt);
            }
        });
        panelRound57.add(jCBAutoEA);
        jCBAutoEA.setBounds(170, 0, 500, 40);

        jPEliminarAutos.add(panelRound57);
        panelRound57.setBounds(55, 352, 680, 40);

        pRBotonEliminarA.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonEliminarA.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarA.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarA.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarA.setRoundBottomLeft(10);
        pRBotonEliminarA.setRoundBottomRight(10);
        pRBotonEliminarA.setRoundTopLeft(10);
        pRBotonEliminarA.setRoundTopRight(10);
        pRBotonEliminarA.setLayout(new java.awt.BorderLayout());

        jLAceptarAA6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAA6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAA6.setText("Eliminar");
        jLAceptarAA6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAA6.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA6MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA6MouseExited(evt);
            }
        });
        pRBotonEliminarA.add(jLAceptarAA6, java.awt.BorderLayout.CENTER);

        jPEliminarAutos.add(pRBotonEliminarA);
        pRBotonEliminarA.setBounds(635, 630, 100, 40);

        jTPPantallaAdmin.addTab("tab1", jPEliminarAutos);

        jPAgregarFactura.setBackground(new java.awt.Color(255, 255, 255));
        jPAgregarFactura.setMaximumSize(new java.awt.Dimension(750, 705));
        jPAgregarFactura.setMinimumSize(new java.awt.Dimension(750, 705));
        jPAgregarFactura.setLayout(null);

        panelRPAAE3.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAAE3.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAAE3.setRoundBottomLeft(50);
        panelRPAAE3.setRoundBottomRight(50);
        panelRPAAE3.setRoundTopLeft(50);
        panelRPAAE3.setRoundTopRight(50);
        panelRPAAE3.setLayout(new java.awt.BorderLayout());

        jLPAAE2.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPAAE2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPAAE2.setText("Agregar factura");
        panelRPAAE3.add(jLPAAE2, java.awt.BorderLayout.CENTER);

        jPAgregarFactura.add(panelRPAAE3);
        panelRPAAE3.setBounds(55, 49, 680, 100);

        panelRound24.setBackground(new java.awt.Color(220, 220, 220));
        panelRound24.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound24.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound24.setRoundBottomLeft(20);
        panelRound24.setRoundBottomRight(20);
        panelRound24.setRoundTopLeft(20);
        panelRound24.setRoundTopRight(20);
        panelRound24.setLayout(null);

        jLTotalAF.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLTotalAF.setText("Total");
        panelRound24.add(jLTotalAF);
        jLTotalAF.setBounds(10, 0, 120, 40);

        jTFTotalAF.setBackground(new java.awt.Color(220, 220, 220));
        jTFTotalAF.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFTotalAF.setForeground(new java.awt.Color(170, 170, 170));
        jTFTotalAF.setText("LLena el campo");
        jTFTotalAF.setBorder(null);
        jTFTotalAF.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFTotalAF.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFTotalAFFocusLost(evt);
            }
        });
        jTFTotalAF.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFTotalAFMousePressed(evt);
            }
        });
        jTFTotalAF.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFTotalAFActionPerformed(evt);
            }
        });
        jTFTotalAF.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFTotalAFKeyTyped(evt);
            }
        });
        panelRound24.add(jTFTotalAF);
        jTFTotalAF.setBounds(170, 0, 500, 40);

        jPAgregarFactura.add(panelRound24);
        panelRound24.setBounds(55, 270, 680, 40);

        panelRound27.setBackground(new java.awt.Color(220, 220, 220));
        panelRound27.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound27.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound27.setRoundBottomLeft(20);
        panelRound27.setRoundBottomRight(20);
        panelRound27.setRoundTopLeft(20);
        panelRound27.setRoundTopRight(20);
        panelRound27.setLayout(null);

        jLAutoAF.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAutoAF.setText("Auto");
        panelRound27.add(jLAutoAF);
        jLAutoAF.setBounds(10, 0, 120, 40);

        jCBAutoAF.setBackground(new java.awt.Color(220, 220, 220));
        jCBAutoAF.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBAutoAF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBAutoAF.setBorder(null);
        jCBAutoAF.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBAutoAF.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBAutoAF.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBAutoAF.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBAutoAF.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBAutoAFActionPerformed(evt);
            }
        });
        panelRound27.add(jCBAutoAF);
        jCBAutoAF.setBounds(170, 0, 500, 40);

        jPAgregarFactura.add(panelRound27);
        panelRound27.setBounds(55, 220, 680, 40);

        pRBotonAceptarAF.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarAF.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAF.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAF.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAF.setRoundBottomLeft(10);
        pRBotonAceptarAF.setRoundBottomRight(10);
        pRBotonAceptarAF.setRoundTopLeft(10);
        pRBotonAceptarAF.setRoundTopRight(10);
        pRBotonAceptarAF.setLayout(new java.awt.BorderLayout());

        jLAceptarAA1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAA1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAA1.setText("Aceptar");
        jLAceptarAA1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAA1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA1MouseExited(evt);
            }
        });
        pRBotonAceptarAF.add(jLAceptarAA1, java.awt.BorderLayout.CENTER);

        jPAgregarFactura.add(pRBotonAceptarAF);
        pRBotonAceptarAF.setBounds(635, 630, 100, 40);

        panelRound31.setBackground(new java.awt.Color(220, 220, 220));
        panelRound31.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound31.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound31.setRoundBottomLeft(20);
        panelRound31.setRoundBottomRight(20);
        panelRound31.setRoundTopLeft(20);
        panelRound31.setRoundTopRight(20);
        panelRound31.setLayout(null);

        jLEstadoAF.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLEstadoAF.setText("Estado");
        panelRound31.add(jLEstadoAF);
        jLEstadoAF.setBounds(10, 0, 120, 40);

        jCBEstadoAF.setBackground(new java.awt.Color(220, 220, 220));
        jCBEstadoAF.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBEstadoAF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "Pendiente", "Pagada", "Cancelada" }));
        jCBEstadoAF.setBorder(null);
        jCBEstadoAF.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBEstadoAF.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBEstadoAF.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBEstadoAF.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound31.add(jCBEstadoAF);
        jCBEstadoAF.setBounds(170, 0, 500, 40);

        jPAgregarFactura.add(panelRound31);
        panelRound31.setBounds(55, 370, 680, 40);

        panelRound32.setBackground(new java.awt.Color(220, 220, 220));
        panelRound32.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound32.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound32.setRoundBottomLeft(20);
        panelRound32.setRoundBottomRight(20);
        panelRound32.setRoundTopLeft(20);
        panelRound32.setRoundTopRight(20);
        panelRound32.setLayout(null);

        jLMPagoAF.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLMPagoAF.setText("Metodo de pago");
        panelRound32.add(jLMPagoAF);
        jLMPagoAF.setBounds(10, 0, 150, 40);

        jCBMPagoAF.setBackground(new java.awt.Color(220, 220, 220));
        jCBMPagoAF.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBMPagoAF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "Efectivo", "Tarjeta", "Transferencia" }));
        jCBMPagoAF.setBorder(null);
        jCBMPagoAF.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBMPagoAF.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBMPagoAF.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBMPagoAF.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound32.add(jCBMPagoAF);
        jCBMPagoAF.setBounds(170, 0, 500, 40);

        jPAgregarFactura.add(panelRound32);
        panelRound32.setBounds(55, 320, 680, 40);

        jTPPantallaAdmin.addTab("tab1", jPAgregarFactura);

        jPModificarFactura.setBackground(new java.awt.Color(255, 255, 255));
        jPModificarFactura.setMaximumSize(new java.awt.Dimension(750, 705));
        jPModificarFactura.setMinimumSize(new java.awt.Dimension(750, 705));
        jPModificarFactura.setLayout(null);

        panelRPAAE8.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAAE8.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAAE8.setRoundBottomLeft(50);
        panelRPAAE8.setRoundBottomRight(50);
        panelRPAAE8.setRoundTopLeft(50);
        panelRPAAE8.setRoundTopRight(50);
        panelRPAAE8.setLayout(new java.awt.BorderLayout());

        jLPAAE6.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPAAE6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPAAE6.setText("Modificar factura");
        panelRPAAE8.add(jLPAAE6, java.awt.BorderLayout.CENTER);

        jPModificarFactura.add(panelRPAAE8);
        panelRPAAE8.setBounds(55, 49, 680, 100);

        panelRound51.setBackground(new java.awt.Color(220, 220, 220));
        panelRound51.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound51.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound51.setRoundBottomLeft(20);
        panelRound51.setRoundBottomRight(20);
        panelRound51.setRoundTopLeft(20);
        panelRound51.setRoundTopRight(20);
        panelRound51.setLayout(null);

        jLTotalMF.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLTotalMF.setText("Total");
        panelRound51.add(jLTotalMF);
        jLTotalMF.setBounds(10, 0, 120, 40);

        jTFTotalMF.setBackground(new java.awt.Color(220, 220, 220));
        jTFTotalMF.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFTotalMF.setForeground(new java.awt.Color(170, 170, 170));
        jTFTotalMF.setText("LLena el campo");
        jTFTotalMF.setBorder(null);
        jTFTotalMF.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFTotalMF.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFTotalMFFocusLost(evt);
            }
        });
        jTFTotalMF.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFTotalMFMousePressed(evt);
            }
        });
        jTFTotalMF.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFTotalMFActionPerformed(evt);
            }
        });
        jTFTotalMF.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFTotalMFKeyTyped(evt);
            }
        });
        panelRound51.add(jTFTotalMF);
        jTFTotalMF.setBounds(170, 0, 500, 40);

        jPModificarFactura.add(panelRound51);
        panelRound51.setBounds(55, 270, 680, 40);

        panelRound52.setBackground(new java.awt.Color(220, 220, 220));
        panelRound52.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound52.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound52.setRoundBottomLeft(20);
        panelRound52.setRoundBottomRight(20);
        panelRound52.setRoundTopLeft(20);
        panelRound52.setRoundTopRight(20);
        panelRound52.setLayout(null);

        jLFacturaMF.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLFacturaMF.setText("Factura");
        panelRound52.add(jLFacturaMF);
        jLFacturaMF.setBounds(10, 0, 120, 40);

        jCBFacturaMF.setBackground(new java.awt.Color(220, 220, 220));
        jCBFacturaMF.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBFacturaMF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBFacturaMF.setBorder(null);
        jCBFacturaMF.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBFacturaMF.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBFacturaMF.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBFacturaMF.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBFacturaMF.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBFacturaMFActionPerformed(evt);
            }
        });
        panelRound52.add(jCBFacturaMF);
        jCBFacturaMF.setBounds(170, 0, 500, 40);

        jPModificarFactura.add(panelRound52);
        panelRound52.setBounds(55, 220, 680, 40);

        pRBotonAceptarMF.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarMF.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarMF.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarMF.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarMF.setRoundBottomLeft(10);
        pRBotonAceptarMF.setRoundBottomRight(10);
        pRBotonAceptarMF.setRoundTopLeft(10);
        pRBotonAceptarMF.setRoundTopRight(10);
        pRBotonAceptarMF.setLayout(new java.awt.BorderLayout());

        jLAceptarAA3.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAA3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAA3.setText("Aceptar");
        jLAceptarAA3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAA3.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA3MouseExited(evt);
            }
        });
        pRBotonAceptarMF.add(jLAceptarAA3, java.awt.BorderLayout.CENTER);

        jPModificarFactura.add(pRBotonAceptarMF);
        pRBotonAceptarMF.setBounds(635, 630, 100, 40);

        panelRound53.setBackground(new java.awt.Color(220, 220, 220));
        panelRound53.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound53.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound53.setRoundBottomLeft(20);
        panelRound53.setRoundBottomRight(20);
        panelRound53.setRoundTopLeft(20);
        panelRound53.setRoundTopRight(20);
        panelRound53.setLayout(null);

        jLEstadoMF.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLEstadoMF.setText("Estado");
        panelRound53.add(jLEstadoMF);
        jLEstadoMF.setBounds(10, 0, 120, 40);

        jCBEstadoMF.setBackground(new java.awt.Color(220, 220, 220));
        jCBEstadoMF.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBEstadoMF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "Pendiente", "Pagada", "Cancelada" }));
        jCBEstadoMF.setBorder(null);
        jCBEstadoMF.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBEstadoMF.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBEstadoMF.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBEstadoMF.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound53.add(jCBEstadoMF);
        jCBEstadoMF.setBounds(170, 0, 500, 40);

        jPModificarFactura.add(panelRound53);
        panelRound53.setBounds(55, 370, 680, 40);

        panelRound54.setBackground(new java.awt.Color(220, 220, 220));
        panelRound54.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound54.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound54.setRoundBottomLeft(20);
        panelRound54.setRoundBottomRight(20);
        panelRound54.setRoundTopLeft(20);
        panelRound54.setRoundTopRight(20);
        panelRound54.setLayout(null);

        jLMPagoMF.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLMPagoMF.setText("Metodo de pago");
        panelRound54.add(jLMPagoMF);
        jLMPagoMF.setBounds(10, 0, 150, 40);

        jCBMPagoMF.setBackground(new java.awt.Color(220, 220, 220));
        jCBMPagoMF.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBMPagoMF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "Efectivo", "Tarjeta", "Transferencia" }));
        jCBMPagoMF.setBorder(null);
        jCBMPagoMF.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBMPagoMF.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBMPagoMF.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBMPagoMF.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound54.add(jCBMPagoMF);
        jCBMPagoMF.setBounds(170, 0, 500, 40);

        jPModificarFactura.add(panelRound54);
        panelRound54.setBounds(55, 320, 680, 40);

        jTPPantallaAdmin.addTab("tab1", jPModificarFactura);

        jPEliminarFactura.setBackground(new java.awt.Color(255, 255, 255));
        jPEliminarFactura.setMaximumSize(new java.awt.Dimension(750, 705));
        jPEliminarFactura.setMinimumSize(new java.awt.Dimension(750, 705));
        jPEliminarFactura.setLayout(null);

        panelRPA13.setBackground(new java.awt.Color(220, 220, 220));
        panelRPA13.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPA13.setRoundBottomLeft(50);
        panelRPA13.setRoundBottomRight(50);
        panelRPA13.setRoundTopLeft(50);
        panelRPA13.setRoundTopRight(50);
        panelRPA13.setLayout(new java.awt.BorderLayout());

        jLPAEF.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPAEF.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPAEF.setText("Eliminar factura");
        panelRPA13.add(jLPAEF, java.awt.BorderLayout.CENTER);

        jPEliminarFactura.add(panelRPA13);
        panelRPA13.setBounds(55, 49, 680, 100);

        panelRound58.setBackground(new java.awt.Color(220, 220, 220));
        panelRound58.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound58.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound58.setRoundBottomLeft(20);
        panelRound58.setRoundBottomRight(20);
        panelRound58.setRoundTopLeft(20);
        panelRound58.setRoundTopRight(20);
        panelRound58.setLayout(null);

        jLFacturaEF.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLFacturaEF.setText("Factura");
        panelRound58.add(jLFacturaEF);
        jLFacturaEF.setBounds(10, 0, 120, 40);

        jCBFacturaEF.setBackground(new java.awt.Color(220, 220, 220));
        jCBFacturaEF.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBFacturaEF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBFacturaEF.setBorder(null);
        jCBFacturaEF.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBFacturaEF.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBFacturaEF.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBFacturaEF.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBFacturaEF.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBFacturaEFActionPerformed(evt);
            }
        });
        panelRound58.add(jCBFacturaEF);
        jCBFacturaEF.setBounds(170, 0, 500, 40);

        jPEliminarFactura.add(panelRound58);
        panelRound58.setBounds(55, 352, 680, 40);

        pRBotonEliminarF.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonEliminarF.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarF.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarF.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarF.setRoundBottomLeft(10);
        pRBotonEliminarF.setRoundBottomRight(10);
        pRBotonEliminarF.setRoundTopLeft(10);
        pRBotonEliminarF.setRoundTopRight(10);
        pRBotonEliminarF.setLayout(new java.awt.BorderLayout());

        jLAceptarAA7.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAA7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAA7.setText("Eliminar");
        jLAceptarAA7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAA7.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA7MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA7MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAA7MouseExited(evt);
            }
        });
        pRBotonEliminarF.add(jLAceptarAA7, java.awt.BorderLayout.CENTER);

        jPEliminarFactura.add(pRBotonEliminarF);
        pRBotonEliminarF.setBounds(635, 630, 100, 40);

        jTPPantallaAdmin.addTab("tab1", jPEliminarFactura);

        jPConsultarE.setBackground(new java.awt.Color(255, 255, 255));
        jPConsultarE.setMaximumSize(new java.awt.Dimension(750, 705));
        jPConsultarE.setMinimumSize(new java.awt.Dimension(750, 705));
        jPConsultarE.setLayout(null);

        panelRPB1.setBackground(new java.awt.Color(220, 220, 220));
        panelRPB1.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPB1.setRoundBottomLeft(50);
        panelRPB1.setRoundBottomRight(50);
        panelRPB1.setRoundTopLeft(50);
        panelRPB1.setRoundTopRight(50);
        panelRPB1.setLayout(new java.awt.BorderLayout());

        jLPA7.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPA7.setText("Consultar empleados");
        panelRPB1.add(jLPA7, java.awt.BorderLayout.CENTER);

        jPConsultarE.add(panelRPB1);
        panelRPB1.setBounds(55, 49, 680, 100);

        jScrollPane1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jTConsultarE.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][]
            {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String []
            {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTConsultarE);

        jPConsultarE.add(jScrollPane1);
        jScrollPane1.setBounds(55, 170, 680, 490);

        jTPPantallaAdmin.addTab("tab1", jPConsultarE);

        jPConsultarC.setBackground(new java.awt.Color(255, 255, 255));
        jPConsultarC.setMaximumSize(new java.awt.Dimension(750, 705));
        jPConsultarC.setMinimumSize(new java.awt.Dimension(750, 705));
        jPConsultarC.setLayout(null);

        panelRPB2.setBackground(new java.awt.Color(220, 220, 220));
        panelRPB2.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPB2.setRoundBottomLeft(50);
        panelRPB2.setRoundBottomRight(50);
        panelRPB2.setRoundTopLeft(50);
        panelRPB2.setRoundTopRight(50);
        panelRPB2.setLayout(new java.awt.BorderLayout());

        jLPA8.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPA8.setText("Consultar clientes");
        panelRPB2.add(jLPA8, java.awt.BorderLayout.CENTER);

        jPConsultarC.add(panelRPB2);
        panelRPB2.setBounds(55, 49, 680, 100);

        jScrollPane2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jTConsultarC.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][]
            {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String []
            {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTConsultarC);

        jPConsultarC.add(jScrollPane2);
        jScrollPane2.setBounds(55, 160, 680, 490);

        jTPPantallaAdmin.addTab("tab1", jPConsultarC);

        jPConsultarA.setBackground(new java.awt.Color(255, 255, 255));
        jPConsultarA.setMaximumSize(new java.awt.Dimension(750, 705));
        jPConsultarA.setMinimumSize(new java.awt.Dimension(750, 705));
        jPConsultarA.setLayout(null);

        panelRPB3.setBackground(new java.awt.Color(220, 220, 220));
        panelRPB3.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPB3.setRoundBottomLeft(50);
        panelRPB3.setRoundBottomRight(50);
        panelRPB3.setRoundTopLeft(50);
        panelRPB3.setRoundTopRight(50);
        panelRPB3.setLayout(new java.awt.BorderLayout());

        jLPA9.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPA9.setText("Consultar autos");
        panelRPB3.add(jLPA9, java.awt.BorderLayout.CENTER);

        jPConsultarA.add(panelRPB3);
        panelRPB3.setBounds(55, 49, 680, 100);

        jScrollPane3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jTConsultarA.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][]
            {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String []
            {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(jTConsultarA);

        jPConsultarA.add(jScrollPane3);
        jScrollPane3.setBounds(55, 170, 680, 490);

        jTPPantallaAdmin.addTab("tab1", jPConsultarA);

        jPConsultarF.setBackground(new java.awt.Color(255, 255, 255));
        jPConsultarF.setMaximumSize(new java.awt.Dimension(750, 705));
        jPConsultarF.setMinimumSize(new java.awt.Dimension(750, 705));
        jPConsultarF.setLayout(null);

        panelRPB4.setBackground(new java.awt.Color(220, 220, 220));
        panelRPB4.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPB4.setRoundBottomLeft(50);
        panelRPB4.setRoundBottomRight(50);
        panelRPB4.setRoundTopLeft(50);
        panelRPB4.setRoundTopRight(50);
        panelRPB4.setLayout(new java.awt.BorderLayout());

        jLPA10.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPA10.setText("Consultar facturas");
        panelRPB4.add(jLPA10, java.awt.BorderLayout.CENTER);

        jPConsultarF.add(panelRPB4);
        panelRPB4.setBounds(55, 49, 680, 100);

        jScrollPane4.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jTConsultarF.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][]
            {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String []
            {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane4.setViewportView(jTConsultarF);

        jPConsultarF.add(jScrollPane4);
        jScrollPane4.setBounds(55, 170, 680, 490);

        jTPPantallaAdmin.addTab("tab1", jPConsultarF);

        jPGestionarAdministradores.setBackground(new java.awt.Color(255, 255, 255));
        jPGestionarAdministradores.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPGestionarAdministradores.setMaximumSize(new java.awt.Dimension(750, 705));
        jPGestionarAdministradores.setMinimumSize(new java.awt.Dimension(750, 705));
        jPGestionarAdministradores.setLayout(null);

        panelRGEmpleados1.setBackground(new java.awt.Color(220, 220, 220));
        panelRGEmpleados1.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRGEmpleados1.setRoundBottomLeft(50);
        panelRGEmpleados1.setRoundBottomRight(50);
        panelRGEmpleados1.setRoundTopLeft(50);
        panelRGEmpleados1.setRoundTopRight(50);
        panelRGEmpleados1.setLayout(new java.awt.BorderLayout());

        jLPGE1.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPGE1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPGE1.setText("Gestionar administradores");
        panelRGEmpleados1.add(jLPGE1, java.awt.BorderLayout.CENTER);

        jPGestionarAdministradores.add(panelRGEmpleados1);
        panelRGEmpleados1.setBounds(55, 49, 680, 100);

        panelRBAAd.setBackground(new java.awt.Color(220, 220, 220));
        panelRBAAd.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBAAd.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBAAd.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBAAd.setLayout(null);

        jLGEA1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGEA1.setText("        Agregar");
        jLGEA1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGEA1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGEA1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGEA1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGEA1MouseExited(evt);
            }
        });
        panelRBAAd.add(jLGEA1);
        jLGEA1.setBounds(0, 126, 150, 24);

        jLIGEA1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGEA1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLIGEA1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/AgregarEmpleado.png"))); // NOI18N
        jLIGEA1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGEA1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGEA1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGEA1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGEA1MouseExited(evt);
            }
        });
        panelRBAAd.add(jLIGEA1);
        jLIGEA1.setBounds(0, 0, 150, 126);

        jPGestionarAdministradores.add(panelRBAAd);
        panelRBAAd.setBounds(220, 410, 150, 150);

        panelRBEAd.setBackground(new java.awt.Color(220, 220, 220));
        panelRBEAd.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBEAd.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBEAd.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBEAd.setLayout(null);

        jLGEE1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGEE1.setText("         Eliminar");
        jLGEE1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGEE1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGEE1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGEE1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGEE1MouseExited(evt);
            }
        });
        panelRBEAd.add(jLGEE1);
        jLGEE1.setBounds(0, 126, 150, 24);

        jLIGEE1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIGEE1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLIGEE1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/EliminarEmpleado.png"))); // NOI18N
        jLIGEE1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIGEE1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIGEE1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIGEE1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIGEE1MouseExited(evt);
            }
        });
        panelRBEAd.add(jLIGEE1);
        jLIGEE1.setBounds(0, 0, 150, 126);

        jPGestionarAdministradores.add(panelRBEAd);
        panelRBEAd.setBounds(420, 410, 150, 150);

        panelRSOE1.setBackground(new java.awt.Color(237, 41, 57));
        panelRSOE1.setMaximumSize(new java.awt.Dimension(350, 35));
        panelRSOE1.setMinimumSize(new java.awt.Dimension(350, 35));
        panelRSOE1.setRoundBottomLeft(15);
        panelRSOE1.setRoundBottomRight(15);
        panelRSOE1.setRoundTopLeft(15);
        panelRSOE1.setRoundTopRight(15);
        panelRSOE1.setLayout(null);

        jLabel22.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("      Selecciona una opción");
        panelRSOE1.add(jLabel22);
        jLabel22.setBounds(0, 0, 350, 35);

        jPGestionarAdministradores.add(panelRSOE1);
        panelRSOE1.setBounds(220, 260, 350, 35);

        jTPPantallaAdmin.addTab("tab1", jPGestionarAdministradores);

        jPAgregarAdministrador.setBackground(new java.awt.Color(255, 255, 255));
        jPAgregarAdministrador.setMaximumSize(new java.awt.Dimension(750, 705));
        jPAgregarAdministrador.setMinimumSize(new java.awt.Dimension(750, 705));
        jPAgregarAdministrador.setLayout(null);

        panelRPAAE9.setBackground(new java.awt.Color(220, 220, 220));
        panelRPAAE9.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPAAE9.setRoundBottomLeft(50);
        panelRPAAE9.setRoundBottomRight(50);
        panelRPAAE9.setRoundTopLeft(50);
        panelRPAAE9.setRoundTopRight(50);
        panelRPAAE9.setLayout(new java.awt.BorderLayout());

        jPAgregarClientes2.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jPAgregarClientes2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPAgregarClientes2.setText("Agregar administrador");
        panelRPAAE9.add(jPAgregarClientes2, java.awt.BorderLayout.CENTER);

        jPAgregarAdministrador.add(panelRPAAE9);
        panelRPAAE9.setBounds(55, 49, 680, 100);

        panelRound59.setBackground(new java.awt.Color(220, 220, 220));
        panelRound59.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound59.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound59.setRoundBottomLeft(20);
        panelRound59.setRoundBottomRight(20);
        panelRound59.setRoundTopLeft(20);
        panelRound59.setRoundTopRight(20);
        panelRound59.setLayout(null);

        jLNombreAAd.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLNombreAAd.setText("Nombre/Nombres");
        panelRound59.add(jLNombreAAd);
        jLNombreAAd.setBounds(10, 0, 153, 40);

        jTFNombreAAd.setBackground(new java.awt.Color(220, 220, 220));
        jTFNombreAAd.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFNombreAAd.setForeground(new java.awt.Color(170, 170, 170));
        jTFNombreAAd.setText("LLena el campo");
        jTFNombreAAd.setBorder(null);
        jTFNombreAAd.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFNombreAAd.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFNombreAAdFocusLost(evt);
            }
        });
        jTFNombreAAd.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFNombreAAdMousePressed(evt);
            }
        });
        jTFNombreAAd.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFNombreAAdActionPerformed(evt);
            }
        });
        jTFNombreAAd.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFNombreAAdKeyTyped(evt);
            }
        });
        panelRound59.add(jTFNombreAAd);
        jTFNombreAAd.setBounds(170, 0, 500, 40);

        jPAgregarAdministrador.add(panelRound59);
        panelRound59.setBounds(55, 170, 680, 40);

        panelRound60.setBackground(new java.awt.Color(220, 220, 220));
        panelRound60.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound60.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound60.setRoundBottomLeft(20);
        panelRound60.setRoundBottomRight(20);
        panelRound60.setRoundTopLeft(20);
        panelRound60.setRoundTopRight(20);
        panelRound60.setLayout(null);

        jLApellidosAAd.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLApellidosAAd.setText("Apellidos");
        panelRound60.add(jLApellidosAAd);
        jLApellidosAAd.setBounds(10, 0, 120, 40);

        jTFApellidosAAd.setBackground(new java.awt.Color(220, 220, 220));
        jTFApellidosAAd.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFApellidosAAd.setForeground(new java.awt.Color(170, 170, 170));
        jTFApellidosAAd.setText("LLena el campo");
        jTFApellidosAAd.setBorder(null);
        jTFApellidosAAd.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFApellidosAAd.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFApellidosAAdFocusLost(evt);
            }
        });
        jTFApellidosAAd.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFApellidosAAdMousePressed(evt);
            }
        });
        jTFApellidosAAd.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFApellidosAAdActionPerformed(evt);
            }
        });
        jTFApellidosAAd.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFApellidosAAdKeyTyped(evt);
            }
        });
        panelRound60.add(jTFApellidosAAd);
        jTFApellidosAAd.setBounds(170, 0, 500, 40);

        jPAgregarAdministrador.add(panelRound60);
        panelRound60.setBounds(55, 220, 680, 40);

        panelRound61.setBackground(new java.awt.Color(220, 220, 220));
        panelRound61.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound61.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound61.setRoundBottomLeft(20);
        panelRound61.setRoundBottomRight(20);
        panelRound61.setRoundTopLeft(20);
        panelRound61.setRoundTopRight(20);
        panelRound61.setLayout(null);

        jLUsuarioAAd.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLUsuarioAAd.setText("Usuario");
        panelRound61.add(jLUsuarioAAd);
        jLUsuarioAAd.setBounds(10, 0, 120, 40);

        jTFUsuarioAAd.setBackground(new java.awt.Color(220, 220, 220));
        jTFUsuarioAAd.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFUsuarioAAd.setForeground(new java.awt.Color(170, 170, 170));
        jTFUsuarioAAd.setText("LLena el campo");
        jTFUsuarioAAd.setBorder(null);
        jTFUsuarioAAd.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFUsuarioAAd.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFUsuarioAAdFocusLost(evt);
            }
        });
        jTFUsuarioAAd.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jTFUsuarioAAdMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFUsuarioAAdMousePressed(evt);
            }
        });
        jTFUsuarioAAd.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFUsuarioAAdActionPerformed(evt);
            }
        });
        jTFUsuarioAAd.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFUsuarioAAdKeyTyped(evt);
            }
        });
        panelRound61.add(jTFUsuarioAAd);
        jTFUsuarioAAd.setBounds(170, 0, 500, 40);

        jPAgregarAdministrador.add(panelRound61);
        panelRound61.setBounds(55, 270, 680, 40);

        panelRound62.setBackground(new java.awt.Color(220, 220, 220));
        panelRound62.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound62.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound62.setRoundBottomLeft(20);
        panelRound62.setRoundBottomRight(20);
        panelRound62.setRoundTopLeft(20);
        panelRound62.setRoundTopRight(20);
        panelRound62.setLayout(null);

        jLContraseniaAAd.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLContraseniaAAd.setText("Contraseña");
        panelRound62.add(jLContraseniaAAd);
        jLContraseniaAAd.setBounds(10, 0, 120, 40);

        jTFContraseniaAAd.setBackground(new java.awt.Color(220, 220, 220));
        jTFContraseniaAAd.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTFContraseniaAAd.setForeground(new java.awt.Color(170, 170, 170));
        jTFContraseniaAAd.setText("LLena el campo");
        jTFContraseniaAAd.setBorder(null);
        jTFContraseniaAAd.setPreferredSize(new java.awt.Dimension(100, 40));
        jTFContraseniaAAd.addFocusListener(new java.awt.event.FocusAdapter()
        {
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                jTFContraseniaAAdFocusLost(evt);
            }
        });
        jTFContraseniaAAd.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                jTFContraseniaAAdMousePressed(evt);
            }
        });
        jTFContraseniaAAd.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jTFContraseniaAAdActionPerformed(evt);
            }
        });
        jTFContraseniaAAd.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                jTFContraseniaAAdKeyTyped(evt);
            }
        });
        panelRound62.add(jTFContraseniaAAd);
        jTFContraseniaAAd.setBounds(170, 0, 500, 40);

        jPAgregarAdministrador.add(panelRound62);
        panelRound62.setBounds(55, 320, 680, 40);

        pRBotonAceptarAAd.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarAAd.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAAd.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAAd.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAAd.setRoundBottomLeft(10);
        pRBotonAceptarAAd.setRoundBottomRight(10);
        pRBotonAceptarAAd.setRoundTopLeft(10);
        pRBotonAceptarAAd.setRoundTopRight(10);
        pRBotonAceptarAAd.setLayout(new java.awt.BorderLayout());

        jLAceptarAAd.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAceptarAAd.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAceptarAAd.setText("Aceptar");
        jLAceptarAAd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAceptarAAd.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAceptarAAdMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAceptarAAdMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAceptarAAdMouseExited(evt);
            }
        });
        pRBotonAceptarAAd.add(jLAceptarAAd, java.awt.BorderLayout.CENTER);

        jPAgregarAdministrador.add(pRBotonAceptarAAd);
        pRBotonAceptarAAd.setBounds(635, 630, 100, 40);

        jTPPantallaAdmin.addTab("tab1", jPAgregarAdministrador);

        jPEliminarAdministrador.setBackground(new java.awt.Color(255, 255, 255));
        jPEliminarAdministrador.setMaximumSize(new java.awt.Dimension(750, 705));
        jPEliminarAdministrador.setMinimumSize(new java.awt.Dimension(750, 705));
        jPEliminarAdministrador.setLayout(null);

        panelRPA14.setBackground(new java.awt.Color(220, 220, 220));
        panelRPA14.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPA14.setRoundBottomLeft(50);
        panelRPA14.setRoundBottomRight(50);
        panelRPA14.setRoundTopLeft(50);
        panelRPA14.setRoundTopRight(50);
        panelRPA14.setLayout(new java.awt.BorderLayout());

        jLPAEF1.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPAEF1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPAEF1.setText("Eliminar administrador");
        panelRPA14.add(jLPAEF1, java.awt.BorderLayout.CENTER);

        jPEliminarAdministrador.add(panelRPA14);
        panelRPA14.setBounds(55, 49, 680, 100);

        panelRound63.setBackground(new java.awt.Color(220, 220, 220));
        panelRound63.setMaximumSize(new java.awt.Dimension(680, 40));
        panelRound63.setMinimumSize(new java.awt.Dimension(680, 40));
        panelRound63.setRoundBottomLeft(20);
        panelRound63.setRoundBottomRight(20);
        panelRound63.setRoundTopLeft(20);
        panelRound63.setRoundTopRight(20);
        panelRound63.setLayout(null);

        jLAdministradorEAd.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAdministradorEAd.setText("Administrador");
        panelRound63.add(jLAdministradorEAd);
        jLAdministradorEAd.setBounds(10, 0, 140, 40);

        jCBAdministradorEAd.setBackground(new java.awt.Color(220, 220, 220));
        jCBAdministradorEAd.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBAdministradorEAd.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción" }));
        jCBAdministradorEAd.setBorder(null);
        jCBAdministradorEAd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jCBAdministradorEAd.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBAdministradorEAd.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBAdministradorEAd.setPreferredSize(new java.awt.Dimension(500, 50));
        jCBAdministradorEAd.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jCBAdministradorEAdActionPerformed(evt);
            }
        });
        panelRound63.add(jCBAdministradorEAd);
        jCBAdministradorEAd.setBounds(170, 0, 500, 40);

        jPEliminarAdministrador.add(panelRound63);
        panelRound63.setBounds(55, 352, 680, 40);

        pRBotonEliminarAd.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonEliminarAd.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarAd.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarAd.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonEliminarAd.setRoundBottomLeft(10);
        pRBotonEliminarAd.setRoundBottomRight(10);
        pRBotonEliminarAd.setRoundTopLeft(10);
        pRBotonEliminarAd.setRoundTopRight(10);
        pRBotonEliminarAd.setLayout(new java.awt.BorderLayout());

        jLBEliminarAd.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLBEliminarAd.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLBEliminarAd.setText("Eliminar");
        jLBEliminarAd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLBEliminarAd.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLBEliminarAdMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLBEliminarAdMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLBEliminarAdMouseExited(evt);
            }
        });
        pRBotonEliminarAd.add(jLBEliminarAd, java.awt.BorderLayout.CENTER);

        jPEliminarAdministrador.add(pRBotonEliminarAd);
        pRBotonEliminarAd.setBounds(635, 630, 100, 40);

        jTPPantallaAdmin.addTab("tab1", jPEliminarAdministrador);

        jPBase.setBackground(new java.awt.Color(255, 255, 255));
        jPBase.setMaximumSize(new java.awt.Dimension(750, 705));
        jPBase.setMinimumSize(new java.awt.Dimension(750, 705));
        jPBase.setLayout(null);

        panelRPB.setBackground(new java.awt.Color(220, 220, 220));
        panelRPB.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPB.setRoundBottomLeft(50);
        panelRPB.setRoundBottomRight(50);
        panelRPB.setRoundTopLeft(50);
        panelRPB.setRoundTopRight(50);
        panelRPB.setLayout(new java.awt.BorderLayout());

        jLPA2.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA2.setText("Titulo");
        panelRPB.add(jLPA2, java.awt.BorderLayout.CENTER);

        jPBase.add(panelRPB);
        panelRPB.setBounds(38, 49, 680, 100);

        jTPPantallaAdmin.addTab("tab1", jPBase);

        jPFondoPA.add(jTPPantallaAdmin);
        jTPPantallaAdmin.setBounds(230, -55, 790, 780);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPFondoPA, javax.swing.GroupLayout.PREFERRED_SIZE, 1000, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPFondoPA, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLGestionarMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGestionarMouseEntered
    {//GEN-HEADEREND:event_jLGestionarMouseEntered
        GrisOpaco(jPBotonGestionar);
    }//GEN-LAST:event_jLGestionarMouseEntered

    private void jLConsultarMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLConsultarMouseEntered
    {//GEN-HEADEREND:event_jLConsultarMouseEntered
        GrisOpaco(jPBotonReportes);
    }//GEN-LAST:event_jLConsultarMouseEntered

    private void jLModificarMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLModificarMouseEntered
    {//GEN-HEADEREND:event_jLModificarMouseEntered
        GrisOpaco(jPBotonoModificar);
    }//GEN-LAST:event_jLModificarMouseEntered

    private void jLSalirMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLSalirMouseEntered
    {//GEN-HEADEREND:event_jLSalirMouseEntered
        GrisOpaco(jPBotonSalir);
    }//GEN-LAST:event_jLSalirMouseEntered

    private void jLGestionarMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGestionarMouseExited
    {//GEN-HEADEREND:event_jLGestionarMouseExited
        Gris(jPBotonGestionar);
    }//GEN-LAST:event_jLGestionarMouseExited

    private void jLConsultarMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLConsultarMouseExited
    {//GEN-HEADEREND:event_jLConsultarMouseExited
        Gris(jPBotonReportes);
    }//GEN-LAST:event_jLConsultarMouseExited

    private void jLModificarMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLModificarMouseExited
    {//GEN-HEADEREND:event_jLModificarMouseExited
        Gris(jPBotonoModificar);
    }//GEN-LAST:event_jLModificarMouseExited

    private void jLSalirMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLSalirMouseExited
    {//GEN-HEADEREND:event_jLSalirMouseExited
        Gris(jPBotonSalir);
    }//GEN-LAST:event_jLSalirMouseExited

    private void jLGestionarMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGestionarMouseClicked
    {//GEN-HEADEREND:event_jLGestionarMouseClicked
        jTPPantallaAdmin.setSelectedIndex(1);
    }//GEN-LAST:event_jLGestionarMouseClicked

    private void jLConsultarMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLConsultarMouseClicked
    {//GEN-HEADEREND:event_jLConsultarMouseClicked
        jTPPantallaAdmin.setSelectedIndex(6);
    }//GEN-LAST:event_jLConsultarMouseClicked

    private void jLICAGAMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGAMouseEntered
    {//GEN-HEADEREND:event_jLICAGAMouseEntered
        GrisOpaco(panelRBAA);
    }//GEN-LAST:event_jLICAGAMouseEntered

    private void jLIGAMMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAMMouseEntered
    {//GEN-HEADEREND:event_jLIGAMMouseEntered
        GrisOpaco(panelRBMA);
    }//GEN-LAST:event_jLIGAMMouseEntered

    private void jLIGAEMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAEMouseEntered
    {//GEN-HEADEREND:event_jLIGAEMouseEntered
        GrisOpaco(panelRBEA);
    }//GEN-LAST:event_jLIGAEMouseEntered

    private void jLICAGAMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGAMouseExited
    {//GEN-HEADEREND:event_jLICAGAMouseExited
        Gris(panelRBAA);
    }//GEN-LAST:event_jLICAGAMouseExited

    private void jLIGAMMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAMMouseExited
    {//GEN-HEADEREND:event_jLIGAMMouseExited
        Gris(panelRBMA);
    }//GEN-LAST:event_jLIGAMMouseExited

    private void jLIGAEMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAEMouseExited
    {//GEN-HEADEREND:event_jLIGAEMouseExited
        Gris(panelRBEA);
    }//GEN-LAST:event_jLIGAEMouseExited

    private void jLGAAMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAAMouseEntered
    {//GEN-HEADEREND:event_jLGAAMouseEntered
        GrisOpaco(panelRBAA);
    }//GEN-LAST:event_jLGAAMouseEntered

    private void jLGAMMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAMMouseEntered
    {//GEN-HEADEREND:event_jLGAMMouseEntered
        GrisOpaco(panelRBMA);
    }//GEN-LAST:event_jLGAMMouseEntered

    private void jLGAEMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAEMouseEntered
    {//GEN-HEADEREND:event_jLGAEMouseEntered
        GrisOpaco(panelRBEA);
    }//GEN-LAST:event_jLGAEMouseEntered

    private void jLGAAMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAAMouseClicked
    {//GEN-HEADEREND:event_jLGAAMouseClicked
        jTPPantallaAdmin.setSelectedIndex(14);
        ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteAA);
        EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadosAA);
        panelRound20.setVisible(false);

        jTFTextoPordefecto(jTFMarcaAA);
        jTFTextoPordefecto(jTFModeloAA);
        jTFTextoPordefecto(jTFAnioAA);
        jTFTextoPordefecto(jTFPlacaAA);
        jTFTextoPordefecto(jTFOtroAA);
        jCBProblemaAA.setSelectedIndex(0);
        jCBEstadoAA.setSelectedIndex(0);
    }//GEN-LAST:event_jLGAAMouseClicked

    private void jLGAAMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAAMouseExited
    {//GEN-HEADEREND:event_jLGAAMouseExited
        Gris(panelRBAA);
    }//GEN-LAST:event_jLGAAMouseExited

    private void jLGAMMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAMMouseExited
    {//GEN-HEADEREND:event_jLGAMMouseExited
        Gris(panelRBMA);
    }//GEN-LAST:event_jLGAMMouseExited

    private void jLGAEMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAEMouseExited
    {//GEN-HEADEREND:event_jLGAEMouseExited
        Gris(panelRBEA);
    }//GEN-LAST:event_jLGAEMouseExited

    private void jLIGACMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGACMouseEntered
    {//GEN-HEADEREND:event_jLIGACMouseEntered
        GrisOpaco(panelRBAC);
    }//GEN-LAST:event_jLIGACMouseEntered

    private void jLIGMCMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGMCMouseEntered
    {//GEN-HEADEREND:event_jLIGMCMouseEntered
        GrisOpaco(panelRBMC);
    }//GEN-LAST:event_jLIGMCMouseEntered

    private void jLIGECMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGECMouseEntered
    {//GEN-HEADEREND:event_jLIGECMouseEntered
        GrisOpaco(panelRBEC);
    }//GEN-LAST:event_jLIGECMouseEntered

    private void jLIGACMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGACMouseExited
    {//GEN-HEADEREND:event_jLIGACMouseExited
        Gris(panelRBAC);
    }//GEN-LAST:event_jLIGACMouseExited

    private void jLIGMCMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGMCMouseExited
    {//GEN-HEADEREND:event_jLIGMCMouseExited
        Gris(panelRBMC);
    }//GEN-LAST:event_jLIGMCMouseExited

    private void jLIGECMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGECMouseExited
    {//GEN-HEADEREND:event_jLIGECMouseExited
        Gris(panelRBEC);
    }//GEN-LAST:event_jLIGECMouseExited

    private void jLGACMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGACMouseEntered
    {//GEN-HEADEREND:event_jLGACMouseEntered
        GrisOpaco(panelRBAC);
    }//GEN-LAST:event_jLGACMouseEntered

    private void jLGMCMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGMCMouseEntered
    {//GEN-HEADEREND:event_jLGMCMouseEntered
        GrisOpaco(panelRBMC);
    }//GEN-LAST:event_jLGMCMouseEntered

    private void jLGECMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGECMouseEntered
    {//GEN-HEADEREND:event_jLGECMouseEntered
        GrisOpaco(panelRBEC);
    }//GEN-LAST:event_jLGECMouseEntered

    private void jLGACMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGACMouseExited
    {//GEN-HEADEREND:event_jLGACMouseExited
        Gris(panelRBAC);
    }//GEN-LAST:event_jLGACMouseExited

    private void jLGMCMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGMCMouseExited
    {//GEN-HEADEREND:event_jLGMCMouseExited
        Gris(panelRBMC);
    }//GEN-LAST:event_jLGMCMouseExited

    private void jLGECMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGECMouseExited
    {//GEN-HEADEREND:event_jLGECMouseExited
        Gris(panelRBEC);
    }//GEN-LAST:event_jLGECMouseExited

    private void jLIGEAMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEAMouseEntered
    {//GEN-HEADEREND:event_jLIGEAMouseEntered
        GrisOpaco(panelRBAE);
    }//GEN-LAST:event_jLIGEAMouseEntered

    private void jLIGEMMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEMMouseEntered
    {//GEN-HEADEREND:event_jLIGEMMouseEntered
        GrisOpaco(panelRBME);
    }//GEN-LAST:event_jLIGEMMouseEntered

    private void jLIGEEMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEEMouseEntered
    {//GEN-HEADEREND:event_jLIGEEMouseEntered
        GrisOpaco(panelRBEE);
    }//GEN-LAST:event_jLIGEEMouseEntered

    private void jLIGEAMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEAMouseExited
    {//GEN-HEADEREND:event_jLIGEAMouseExited
        Gris(panelRBAE);
    }//GEN-LAST:event_jLIGEAMouseExited

    private void jLIGEMMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEMMouseExited
    {//GEN-HEADEREND:event_jLIGEMMouseExited
        Gris(panelRBME);
    }//GEN-LAST:event_jLIGEMMouseExited

    private void jLIGEEMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEEMouseExited
    {//GEN-HEADEREND:event_jLIGEEMouseExited
        Gris(panelRBEE);
    }//GEN-LAST:event_jLIGEEMouseExited

    private void jLGEAMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEAMouseEntered
    {//GEN-HEADEREND:event_jLGEAMouseEntered
        GrisOpaco(panelRBAE);
    }//GEN-LAST:event_jLGEAMouseEntered

    private void jLGEMMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEMMouseEntered
    {//GEN-HEADEREND:event_jLGEMMouseEntered
        GrisOpaco(panelRBME);
    }//GEN-LAST:event_jLGEMMouseEntered

    private void jLGEEMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEEMouseEntered
    {//GEN-HEADEREND:event_jLGEEMouseEntered
        GrisOpaco(panelRBEE);
    }//GEN-LAST:event_jLGEEMouseEntered

    private void jLGEAMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEAMouseExited
    {//GEN-HEADEREND:event_jLGEAMouseExited
        Gris(panelRBAE);
    }//GEN-LAST:event_jLGEAMouseExited

    private void jLGEMMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEMMouseExited
    {//GEN-HEADEREND:event_jLGEMMouseExited
        Gris(panelRBME);
    }//GEN-LAST:event_jLGEMMouseExited

    private void jLGEEMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEEMouseExited
    {//GEN-HEADEREND:event_jLGEEMouseExited
        Gris(panelRBEE);
    }//GEN-LAST:event_jLGEEMouseExited

    private void jLInicioMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLInicioMouseClicked
    {//GEN-HEADEREND:event_jLInicioMouseClicked
        jTPPantallaAdmin.setSelectedIndex(0);
    }//GEN-LAST:event_jLInicioMouseClicked

    private void jLInicioMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLInicioMouseEntered
    {//GEN-HEADEREND:event_jLInicioMouseEntered
        GrisOpaco(jPBPantallaInicial);
    }//GEN-LAST:event_jLInicioMouseEntered

    private void jLInicioMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLInicioMouseExited
    {//GEN-HEADEREND:event_jLInicioMouseExited
        Gris(jPBPantallaInicial);
    }//GEN-LAST:event_jLInicioMouseExited

    private void jLModificarMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLModificarMouseClicked
    {//GEN-HEADEREND:event_jLModificarMouseClicked
        jTPPantallaAdmin.setSelectedIndex(7);
        FacturaDAO.cargarFacturasEnComboBoxSoloID(jCBGenerarTF);
        cargarFacturasEnTabla(jTGenerarTF);
    }//GEN-LAST:event_jLModificarMouseClicked

    private void jLSalirMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLSalirMouseClicked
    {//GEN-HEADEREND:event_jLSalirMouseClicked
        if (MensajePregunta("¿Desea salir?") == 0)
        {
            this.dispose();
            new Sesion().setVisible(true);
        }
    }//GEN-LAST:event_jLSalirMouseClicked

    private void jLGAA1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAA1MouseClicked
    {//GEN-HEADEREND:event_jLGAA1MouseClicked
        jTPPantallaAdmin.setSelectedIndex(17);
        AutoDAO.cargarAutosEnComboBox(jCBAutoAF);

        jTFTextoPordefecto(jTFTotalAF);
        jCBMPagoAF.setSelectedIndex(0);
        jCBEstadoAF.setSelectedIndex(0);
    }//GEN-LAST:event_jLGAA1MouseClicked

    private void jLGAA1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAA1MouseEntered
    {//GEN-HEADEREND:event_jLGAA1MouseEntered
        GrisOpaco(panelRBAF);
    }//GEN-LAST:event_jLGAA1MouseEntered

    private void jLGAA1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAA1MouseExited
    {//GEN-HEADEREND:event_jLGAA1MouseExited
        Gris(panelRBAF);
    }//GEN-LAST:event_jLGAA1MouseExited

    private void jLICAGA1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA1MouseEntered
    {//GEN-HEADEREND:event_jLICAGA1MouseEntered
        GrisOpaco(panelRBAF);
    }//GEN-LAST:event_jLICAGA1MouseEntered

    private void jLICAGA1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA1MouseExited
    {//GEN-HEADEREND:event_jLICAGA1MouseExited
        Gris(panelRBAF);
    }//GEN-LAST:event_jLICAGA1MouseExited

    private void jLGAM1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAM1MouseEntered
    {//GEN-HEADEREND:event_jLGAM1MouseEntered
        GrisOpaco(panelRBMF);
    }//GEN-LAST:event_jLGAM1MouseEntered

    private void jLGAM1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAM1MouseExited
    {//GEN-HEADEREND:event_jLGAM1MouseExited
        Gris(panelRBMF);
    }//GEN-LAST:event_jLGAM1MouseExited

    private void jLIGAM1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAM1MouseEntered
    {//GEN-HEADEREND:event_jLIGAM1MouseEntered
        GrisOpaco(panelRBMF);
    }//GEN-LAST:event_jLIGAM1MouseEntered

    private void jLIGAM1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAM1MouseExited
    {//GEN-HEADEREND:event_jLIGAM1MouseExited
        Gris(panelRBMF);
    }//GEN-LAST:event_jLIGAM1MouseExited

    private void jLGAE1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAE1MouseEntered
    {//GEN-HEADEREND:event_jLGAE1MouseEntered
        GrisOpaco(panelRBEF);
    }//GEN-LAST:event_jLGAE1MouseEntered

    private void jLGAE1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAE1MouseExited
    {//GEN-HEADEREND:event_jLGAE1MouseExited
        Gris(panelRBEF);
    }//GEN-LAST:event_jLGAE1MouseExited

    private void jLIGAE1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAE1MouseEntered
    {//GEN-HEADEREND:event_jLIGAE1MouseEntered
        GrisOpaco(panelRBEF);
    }//GEN-LAST:event_jLIGAE1MouseEntered

    private void jLIGAE1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAE1MouseExited
    {//GEN-HEADEREND:event_jLIGAE1MouseExited
        Gris(panelRBEF);
    }//GEN-LAST:event_jLIGAE1MouseExited

    private void jLIGEAMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEAMouseClicked
    {//GEN-HEADEREND:event_jLIGEAMouseClicked
        jTPPantallaAdmin.setSelectedIndex(8);
        jTFTextoPordefecto(jTFNombreAE);
        jTFTextoPordefecto(jTFApellidosAE);
        jTFTextoPordefecto(jTFUsuarioAE);
        jTFTextoPordefecto(jTFContraseniaAE);
        jTFTextoPordefecto(jTFTelefonoAE);
        jTFTextoPordefecto(jTFSueldoAE);
        jCBEstado.setSelectedIndex(0);
        jCBPuesto.setSelectedIndex(0);
    }//GEN-LAST:event_jLIGEAMouseClicked

    private void jLGEAMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEAMouseClicked
    {//GEN-HEADEREND:event_jLGEAMouseClicked
        jTPPantallaAdmin.setSelectedIndex(8);
        jTFTextoPordefecto(jTFNombreAE);
        jTFTextoPordefecto(jTFApellidosAE);
        jTFTextoPordefecto(jTFUsuarioAE);
        jTFTextoPordefecto(jTFContraseniaAE);
        jTFTextoPordefecto(jTFTelefonoAE);
        jTFTextoPordefecto(jTFSueldoAE);
        jCBEstado.setSelectedIndex(0);
        jCBPuesto.setSelectedIndex(0);
    }//GEN-LAST:event_jLGEAMouseClicked

    private void jTFNombreAEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFNombreAEActionPerformed
    {//GEN-HEADEREND:event_jTFNombreAEActionPerformed
        ponerFocoJTF(jTFApellidosAE);
    }//GEN-LAST:event_jTFNombreAEActionPerformed

    private void jTFNombreAEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFNombreAEMousePressed
    {//GEN-HEADEREND:event_jTFNombreAEMousePressed
        vaciarCampo(jTFNombreAE);
    }//GEN-LAST:event_jTFNombreAEMousePressed

    private void jTFApellidosAEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFApellidosAEMousePressed
    {//GEN-HEADEREND:event_jTFApellidosAEMousePressed
        vaciarCampo(jTFApellidosAE);
    }//GEN-LAST:event_jTFApellidosAEMousePressed

    private void jTFUsuarioAEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFUsuarioAEMousePressed
    {//GEN-HEADEREND:event_jTFUsuarioAEMousePressed
        vaciarCampo(jTFUsuarioAE);
    }//GEN-LAST:event_jTFUsuarioAEMousePressed

    private void jTFContraseniaAEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFContraseniaAEMousePressed
    {//GEN-HEADEREND:event_jTFContraseniaAEMousePressed
        vaciarCampo(jTFContraseniaAE);
    }//GEN-LAST:event_jTFContraseniaAEMousePressed

    private void jTFTelefonoAEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFTelefonoAEMousePressed
    {//GEN-HEADEREND:event_jTFTelefonoAEMousePressed
        vaciarCampo(jTFTelefonoAE);
    }//GEN-LAST:event_jTFTelefonoAEMousePressed

    private void jTFSueldoAEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFSueldoAEMousePressed
    {//GEN-HEADEREND:event_jTFSueldoAEMousePressed
        vaciarCampo(jTFSueldoAE);
    }//GEN-LAST:event_jTFSueldoAEMousePressed

    private void jTFApellidosAEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFApellidosAEActionPerformed
    {//GEN-HEADEREND:event_jTFApellidosAEActionPerformed
        ponerFocoJTF(jTFUsuarioAE);
    }//GEN-LAST:event_jTFApellidosAEActionPerformed

    private void jTFUsuarioAEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFUsuarioAEActionPerformed
    {//GEN-HEADEREND:event_jTFUsuarioAEActionPerformed
        ponerFocoJTF(jTFContraseniaAE);
    }//GEN-LAST:event_jTFUsuarioAEActionPerformed

    private void jTFContraseniaAEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFContraseniaAEActionPerformed
    {//GEN-HEADEREND:event_jTFContraseniaAEActionPerformed
        ponerFocoJTF(jTFTelefonoAE);
    }//GEN-LAST:event_jTFContraseniaAEActionPerformed

    private void jTFTelefonoAEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFTelefonoAEActionPerformed
    {//GEN-HEADEREND:event_jTFTelefonoAEActionPerformed
        ponerFocoJTF(jTFSueldoAE);
    }//GEN-LAST:event_jTFTelefonoAEActionPerformed

    private void jLAceptarAEMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAEMouseEntered
    {//GEN-HEADEREND:event_jLAceptarAEMouseEntered
        GrisOpaco(pRBotonAceptarAE);
    }//GEN-LAST:event_jLAceptarAEMouseEntered

    private void jLAceptarAEMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAEMouseExited
    {//GEN-HEADEREND:event_jLAceptarAEMouseExited
        Gris(pRBotonAceptarAE);
    }//GEN-LAST:event_jLAceptarAEMouseExited

    private void jLAceptarAEMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAEMouseClicked
    {//GEN-HEADEREND:event_jLAceptarAEMouseClicked
        if (verificarCampo(jTFNombreAE) && verificarCampo(jTFApellidosAE) && verificarCampo(jTFUsuarioAE)
                && verificarCampo(jTFContraseniaAE) && verificarCampo(jTFTelefonoAE) && verificarCampo(jTFSueldoAE)
                && jCBPuesto.getSelectedIndex() != 0 && jCBEstado.getSelectedIndex() != 0)
        {
            EmpleadoDAO empleado = new EmpleadoDAO();
            try
            {
                EmpleadoDAO.insertarEmpleado(new Empleado(0, jTFNombreAE.getText(), jTFApellidosAE.getText(),
                        jTFUsuarioAE.getText(), jTFContraseniaAE.getText(), jCBPuesto.getSelectedItem().toString(),
                        jTFTelefonoAE.getText(), jCBEstado.getSelectedItem().toString(), Double.parseDouble(jTFSueldoAE.getText())));
                mensajes.MensajeInformacion("Empleado agregado");

                jTFTextoPordefecto(jTFNombreAE);
                jTFTextoPordefecto(jTFApellidosAE);
                jTFTextoPordefecto(jTFUsuarioAE);
                jTFTextoPordefecto(jTFContraseniaAE);
                jTFTextoPordefecto(jTFTelefonoAE);
                jTFTextoPordefecto(jTFSueldoAE);

                jCBEstado.setSelectedIndex(0);
                jCBPuesto.setSelectedIndex(0);

            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jLAceptarAEMouseClicked

    private void jTFSueldoAEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFSueldoAEActionPerformed
    {//GEN-HEADEREND:event_jTFSueldoAEActionPerformed
        ponerFocoJCB(jCBEstado);
    }//GEN-LAST:event_jTFSueldoAEActionPerformed

    private void jTFNombreACMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFNombreACMousePressed
    {//GEN-HEADEREND:event_jTFNombreACMousePressed
        vaciarCampo(jTFNombreAC);
    }//GEN-LAST:event_jTFNombreACMousePressed

    private void jTFNombreACActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFNombreACActionPerformed
    {//GEN-HEADEREND:event_jTFNombreACActionPerformed
        ponerFocoJTF(jTFApellidosAC);
    }//GEN-LAST:event_jTFNombreACActionPerformed

    private void jTFApellidosACMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFApellidosACMousePressed
    {//GEN-HEADEREND:event_jTFApellidosACMousePressed
        vaciarCampo(jTFApellidosAC);
    }//GEN-LAST:event_jTFApellidosACMousePressed

    private void jTFApellidosACActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFApellidosACActionPerformed
    {//GEN-HEADEREND:event_jTFApellidosACActionPerformed
        ponerFocoJTF(jTFTelefonoAC);
    }//GEN-LAST:event_jTFApellidosACActionPerformed

    private void jTFDireccionACMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFDireccionACMousePressed
    {//GEN-HEADEREND:event_jTFDireccionACMousePressed
        vaciarCampo(jTFDireccionAC);
    }//GEN-LAST:event_jTFDireccionACMousePressed

    private void jTFDireccionACActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFDireccionACActionPerformed
    {//GEN-HEADEREND:event_jTFDireccionACActionPerformed
        if (verificarCampo(jTFNombreAC) && verificarCampo(jTFApellidosAC) && verificarCampo(jTFTelefonoAC)
                && verificarCampo(jTFCorreoAC) && verificarCampo(jTFDireccionAC))
        {
            System.out.println("entre");
            ClienteDAO cliente = new ClienteDAO();
            try
            {
                ClienteDAO.insertarCliente(new Cliente(0, jTFNombreAC.getText(), jTFApellidosAC.getText(),
                        jTFTelefonoAC.getText(), jTFCorreoAC.getText(), jTFDireccionAC.getText()));
                mensajes.MensajeInformacion("Cliente insertado");
            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
        System.out.println("no entre");
    }//GEN-LAST:event_jTFDireccionACActionPerformed

    private void jLAceptarAE1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE1MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAE1MouseClicked
        if (verificarCampo(jTFNombreAC) && verificarCampo(jTFApellidosAC) && verificarCampo(jTFTelefonoAC)
                && verificarCampo(jTFCorreoAC) && verificarCampo(jTFDireccionAC))
        {
            ClienteDAO cliente = new ClienteDAO();
            try
            {
                ClienteDAO.insertarCliente(new Cliente(0, jTFNombreAC.getText(), jTFApellidosAC.getText(),
                        jTFTelefonoAC.getText(), jTFCorreoAC.getText(), jTFDireccionAC.getText()));
                mensajes.MensajeInformacion("Cliente insertado");
            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jLAceptarAE1MouseClicked

    private void jLAceptarAE1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE1MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAE1MouseEntered
        GrisOpaco(pRBotonAceptarAC);
    }//GEN-LAST:event_jLAceptarAE1MouseEntered

    private void jLAceptarAE1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE1MouseExited
    {//GEN-HEADEREND:event_jLAceptarAE1MouseExited
        Gris(pRBotonAceptarAC);
    }//GEN-LAST:event_jLAceptarAE1MouseExited

    private void jTFCorreoACActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFCorreoACActionPerformed
    {//GEN-HEADEREND:event_jTFCorreoACActionPerformed
        ponerFocoJTF(jTFDireccionAC);
    }//GEN-LAST:event_jTFCorreoACActionPerformed

    private void jTFCorreoACMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFCorreoACMousePressed
    {//GEN-HEADEREND:event_jTFCorreoACMousePressed
        vaciarCampo(jTFCorreoAC);
    }//GEN-LAST:event_jTFCorreoACMousePressed

    private void jTFTelefonoACActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFTelefonoACActionPerformed
    {//GEN-HEADEREND:event_jTFTelefonoACActionPerformed
        ponerFocoJTF(jTFCorreoAC);
    }//GEN-LAST:event_jTFTelefonoACActionPerformed

    private void jTFTelefonoACMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFTelefonoACMousePressed
    {//GEN-HEADEREND:event_jTFTelefonoACMousePressed
        vaciarCampo(jTFTelefonoAC);
    }//GEN-LAST:event_jTFTelefonoACMousePressed

    private void jLIGACMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGACMouseClicked
    {//GEN-HEADEREND:event_jLIGACMouseClicked
        jTPPantallaAdmin.setSelectedIndex(11);
        jTFTextoPordefecto(jTFNombreAC);
        jTFTextoPordefecto(jTFApellidosAC);
        jTFTextoPordefecto(jTFTelefonoAC);
        jTFTextoPordefecto(jTFCorreoAC);
        jTFTextoPordefecto(jTFDireccionAC);
    }//GEN-LAST:event_jLIGACMouseClicked

    private void jLGACMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGACMouseClicked
    {//GEN-HEADEREND:event_jLGACMouseClicked
        jTPPantallaAdmin.setSelectedIndex(11);
        jTFTextoPordefecto(jTFNombreAC);
        jTFTextoPordefecto(jTFApellidosAC);
        jTFTextoPordefecto(jTFTelefonoAC);
        jTFTextoPordefecto(jTFCorreoAC);
        jTFTextoPordefecto(jTFDireccionAC);
    }//GEN-LAST:event_jLGACMouseClicked

    private void jTFTelefonoACMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFTelefonoACMouseClicked
    {//GEN-HEADEREND:event_jTFTelefonoACMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFTelefonoACMouseClicked

    private void jTFMarcaAAMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFMarcaAAMousePressed
    {//GEN-HEADEREND:event_jTFMarcaAAMousePressed
        vaciarCampo(jTFMarcaAA);
    }//GEN-LAST:event_jTFMarcaAAMousePressed

    private void jTFMarcaAAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFMarcaAAActionPerformed
    {//GEN-HEADEREND:event_jTFMarcaAAActionPerformed
        ponerFocoJTF(jTFModeloAA);
    }//GEN-LAST:event_jTFMarcaAAActionPerformed

    private void jTFModeloAAMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFModeloAAMousePressed
    {//GEN-HEADEREND:event_jTFModeloAAMousePressed
        vaciarCampo(jTFModeloAA);
    }//GEN-LAST:event_jTFModeloAAMousePressed

    private void jTFModeloAAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFModeloAAActionPerformed
    {//GEN-HEADEREND:event_jTFModeloAAActionPerformed
        ponerFocoJTF(jTFAnioAA);
    }//GEN-LAST:event_jTFModeloAAActionPerformed

    private void jTFAnioAAMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFAnioAAMousePressed
    {//GEN-HEADEREND:event_jTFAnioAAMousePressed
        vaciarCampo(jTFAnioAA);
    }//GEN-LAST:event_jTFAnioAAMousePressed

    private void jTFAnioAAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFAnioAAActionPerformed
    {//GEN-HEADEREND:event_jTFAnioAAActionPerformed
        ponerFocoJTF(jTFPlacaAA);
    }//GEN-LAST:event_jTFAnioAAActionPerformed

    private void jTFPlacaAAMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFPlacaAAMousePressed
    {//GEN-HEADEREND:event_jTFPlacaAAMousePressed
        vaciarCampo(jTFPlacaAA);
    }//GEN-LAST:event_jTFPlacaAAMousePressed

    private void jTFPlacaAAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFPlacaAAActionPerformed
    {//GEN-HEADEREND:event_jTFPlacaAAActionPerformed
        ponerFocoJTF(jTFOtroAA);
    }//GEN-LAST:event_jTFPlacaAAActionPerformed

    private void jTFOtroAAMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFOtroAAMousePressed
    {//GEN-HEADEREND:event_jTFOtroAAMousePressed
        vaciarCampo(jTFOtroAA);
    }//GEN-LAST:event_jTFOtroAAMousePressed

    private void jTFOtroAAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFOtroAAActionPerformed
    {//GEN-HEADEREND:event_jTFOtroAAActionPerformed
        ponerFocoJCB(jCBEstadoAA);
    }//GEN-LAST:event_jTFOtroAAActionPerformed

    private void jLAceptarAAMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAAMouseClicked
    {//GEN-HEADEREND:event_jLAceptarAAMouseClicked
        if (jCBClienteAA.getSelectedIndex() != 0 && jCBEmpleadosAA.getSelectedIndex() != 0 && verificarCampo(jTFMarcaAA)
                && verificarCampo(jTFModeloAA) && verificarCampo(jTFAnioAA) && verificarCampo(jTFPlacaAA)
                && verificarCampo(jTFOtroAA) && jCBEstadoAA.getSelectedIndex() != 0)
        {
            try
            {

                if (jCBProblemaAA.getSelectedIndex() != jCBProblemaAA.getItemCount() - 1 && jCBProblemaAA.getSelectedIndex() != 0)
                {
                    String problema = jCBProblemaAA.getSelectedItem().toString();
                    AutoDAO.insertarAuto(new Auto(0, jTFMarcaAA.getText(), jTFModeloAA.getText(),
                            Integer.parseInt(jTFAnioAA.getText()), jTFPlacaAA.getText(),
                            problema, jCBEstadoAA.getSelectedItem().toString(),
                            extraerIdConRegex(jCBClienteAA.getSelectedItem().toString()),
                            extraerIdConRegex(jCBEmpleadosAA.getSelectedItem().toString())));
                    mensajes.MensajeInformacion("Auto insertado");
                    int dias = ProblemasTaller.calcularTiempoEstimado(jCBProblemaAA.getSelectedItem().toString(),
                            extraerIdConRegex(jCBEmpleadosAA.getSelectedItem().toString()));
                    mensajes.MensajeInformacion("Tiempo estimado en base al problema: " + dias);
                } else
                {
                    AutoDAO.insertarAuto(new Auto(0, jTFMarcaAA.getText(), jTFModeloAA.getText(),
                            Integer.parseInt(jTFAnioAA.getText()), jTFPlacaAA.getText(),
                            jTFOtroAA.getText(), jCBEstadoAA.getSelectedItem().toString(),
                            extraerIdConRegex(jCBClienteAA.getSelectedItem().toString()),
                            extraerIdConRegex(jCBEmpleadosAA.getSelectedItem().toString())));
                    mensajes.MensajeInformacion("Auto insertado");
                    mensajes.MensajeInformacion("No se puede calcular el tiempo estimado");
                }
                ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteAA);
                EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadosAA);
                panelRound20.setVisible(false);

                jTFTextoPordefecto(jTFMarcaAA);
                jTFTextoPordefecto(jTFModeloAA);
                jTFTextoPordefecto(jTFAnioAA);
                jTFTextoPordefecto(jTFPlacaAA);
                jTFTextoPordefecto(jTFOtroAA);
                jCBProblemaAA.setSelectedIndex(0);
                jCBEstadoAA.setSelectedIndex(0);
            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jLAceptarAAMouseClicked

    private void jLAceptarAAMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAAMouseEntered
    {//GEN-HEADEREND:event_jLAceptarAAMouseEntered
        GrisOpaco(pRBotonAceptarAA);
    }//GEN-LAST:event_jLAceptarAAMouseEntered

    private void jLAceptarAAMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAAMouseExited
    {//GEN-HEADEREND:event_jLAceptarAAMouseExited
        Gris(pRBotonAceptarAA);
    }//GEN-LAST:event_jLAceptarAAMouseExited

    private void jLICAGAMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGAMouseClicked
    {//GEN-HEADEREND:event_jLICAGAMouseClicked
        jTPPantallaAdmin.setSelectedIndex(14);
        ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteAA);
        EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadosAA);
        panelRound20.setVisible(false);

        jTFTextoPordefecto(jTFMarcaAA);
        jTFTextoPordefecto(jTFModeloAA);
        jTFTextoPordefecto(jTFAnioAA);
        jTFTextoPordefecto(jTFPlacaAA);
        jTFTextoPordefecto(jTFOtroAA);
        jCBProblemaAA.setSelectedIndex(0);
        jCBEstadoAA.setSelectedIndex(0);

    }//GEN-LAST:event_jLICAGAMouseClicked

    private void jTFTotalAFMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFTotalAFMousePressed
    {//GEN-HEADEREND:event_jTFTotalAFMousePressed
        vaciarCampo(jTFTotalAF);
    }//GEN-LAST:event_jTFTotalAFMousePressed

    private void jTFTotalAFActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFTotalAFActionPerformed
    {//GEN-HEADEREND:event_jTFTotalAFActionPerformed
        ponerFocoJCB(jCBMPagoAF);
    }//GEN-LAST:event_jTFTotalAFActionPerformed

    private void jLAceptarAA1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA1MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAA1MouseClicked
        if (jCBAutoAF.getSelectedIndex() != 0 && verificarCampo(jTFTotalAF) && jCBMPagoAF.getSelectedIndex() != 0
                && jCBEstadoAF.getSelectedIndex() != 0)
        {
            FacturaDAO.insertarFactura(new Factura(0, extraerIdCliente(jCBAutoAF.getSelectedItem().toString()),
                    extraerIdAuto(jCBAutoAF.getSelectedItem().toString()), new Date(), Double.parseDouble(jTFTotalAF.getText()),
                    jCBMPagoAF.getSelectedItem().toString(), jCBEstadoAF.getSelectedItem().toString()));
            mensajes.MensajeInformacion("Factura agregada");

            AutoDAO.cargarAutosEnComboBox(jCBAutoAF);

            jTFTextoPordefecto(jTFTotalAF);
            jCBMPagoAF.setSelectedIndex(0);
            jCBEstadoAF.setSelectedIndex(0);
        }
    }//GEN-LAST:event_jLAceptarAA1MouseClicked

    private void jLAceptarAA1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA1MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAA1MouseEntered
        GrisOpaco(pRBotonAceptarAF);
    }//GEN-LAST:event_jLAceptarAA1MouseEntered

    private void jLAceptarAA1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA1MouseExited
    {//GEN-HEADEREND:event_jLAceptarAA1MouseExited
        Gris(pRBotonAceptarAF);
    }//GEN-LAST:event_jLAceptarAA1MouseExited

    private void jLICAGA1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA1MouseClicked
    {//GEN-HEADEREND:event_jLICAGA1MouseClicked
        jTPPantallaAdmin.setSelectedIndex(17);
        AutoDAO.cargarAutosEnComboBox(jCBAutoAF);

        jTFTextoPordefecto(jTFTotalAF);
        jCBMPagoAF.setSelectedIndex(0);
        jCBEstadoAF.setSelectedIndex(0);
    }//GEN-LAST:event_jLICAGA1MouseClicked

    private void jLIGEMMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEMMouseClicked
    {//GEN-HEADEREND:event_jLIGEMMouseClicked
        jTPPantallaAdmin.setSelectedIndex(9);
        EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadoME);
        panelRound23.setVisible(false);
        panelRound25.setVisible(false);
        panelRound26.setVisible(false);
        panelRound28.setVisible(false);
        panelRound30.setVisible(false);
        panelRound34.setVisible(false);
        panelRound35.setVisible(false);
        panelRound29.setVisible(false);
    }//GEN-LAST:event_jLIGEMMouseClicked

    private void jLGEMMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEMMouseClicked
    {//GEN-HEADEREND:event_jLGEMMouseClicked
        jTPPantallaAdmin.setSelectedIndex(9);
        EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadoME);
        panelRound23.setVisible(false);
        panelRound25.setVisible(false);
        panelRound26.setVisible(false);
        panelRound28.setVisible(false);
        panelRound30.setVisible(false);
        panelRound34.setVisible(false);
        panelRound35.setVisible(false);
        panelRound29.setVisible(false);
    }//GEN-LAST:event_jLGEMMouseClicked

    private void jLAceptarAE2MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE2MouseExited
    {//GEN-HEADEREND:event_jLAceptarAE2MouseExited
        Gris(pRBotonAceptarME);
    }//GEN-LAST:event_jLAceptarAE2MouseExited

    private void jLAceptarAE2MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE2MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAE2MouseEntered
        GrisOpaco(pRBotonAceptarME);
    }//GEN-LAST:event_jLAceptarAE2MouseEntered

    private void jLAceptarAE2MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE2MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAE2MouseClicked
        if (verificarCampo(jTFNombreME) && verificarCampo(jTFApellidosME) && verificarCampo(jTFUsuarioME)
                && verificarCampo(jTFContraseniaME) && verificarCampo(jTFTelefonoME) && verificarCampo(jTFSueldoME)
                && jCBPuestoME.getSelectedIndex() != 0 && jCBEstadoME.getSelectedIndex() != 0)
        {
            EmpleadoDAO empleado = new EmpleadoDAO();
            try
            {
                int iD = extraerIdConRegex(jCBEmpleadoME.getSelectedItem().toString());
                EmpleadoDAO.actualizarEmpleadoPorId(iD, new Empleado(iD, jTFNombreME.getText(), jTFApellidosME.getText(),
                        jTFUsuarioME.getText(), jTFContraseniaME.getText(), jCBPuestoME.getSelectedItem().toString(),
                        jTFTelefonoME.getText(), jCBEstadoME.getSelectedItem().toString(), Double.parseDouble(jTFSueldoME.getText())));
                mensajes.MensajeInformacion("Empleado actualizado");
                EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadoME);
                jCBEmpleadoME.setSelectedIndex(0);
                jCBEstadoME.setSelectedIndex(0);
                jCBPuestoME.setSelectedIndex(0);

                jTFTextoPordefecto(jTFNombreME);
                jTFTextoPordefecto(jTFApellidosME);
                jTFTextoPordefecto(jTFUsuarioME);
                jTFTextoPordefecto(jTFContraseniaME);
                jTFTextoPordefecto(jTFTelefonoME);
                jTFTextoPordefecto(jTFSueldoME);

            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jLAceptarAE2MouseClicked

    private void jTFSueldoMEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFSueldoMEActionPerformed
    {//GEN-HEADEREND:event_jTFSueldoMEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFSueldoMEActionPerformed

    private void jTFSueldoMEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFSueldoMEMousePressed
    {//GEN-HEADEREND:event_jTFSueldoMEMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFSueldoMEMousePressed

    private void jCBEmpleadoMEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBEmpleadoMEActionPerformed
    {//GEN-HEADEREND:event_jCBEmpleadoMEActionPerformed
        if (jCBEmpleadoME.getSelectedIndex() != 0)
        {
            try
            {
                int idEmpleado = extraerIdConRegex(jCBEmpleadoME.getSelectedItem().toString());
                Empleado empleado = EmpleadoDAO.obtenerPorId(idEmpleado);
                System.out.println(empleado);
                if (empleado != null)
                {
                    panelRound23.setVisible(true);
                    panelRound25.setVisible(true);
                    panelRound26.setVisible(true);
                    panelRound28.setVisible(true);
                    panelRound30.setVisible(true);
                    panelRound34.setVisible(true);
                    panelRound35.setVisible(true);
                    panelRound29.setVisible(true);

                    // Llenar campos de texto
                    jTFNombreME.setText(empleado.getNombre());
                    jTFApellidosME.setText(empleado.getApellidos());
                    jTFUsuarioME.setText(empleado.getUsuario());
                    jTFContraseniaME.setText(empleado.getContrasenia());
                    jTFTelefonoME.setText(empleado.getTelefono());
                    jTFSueldoME.setText(Double.toString(empleado.getSueldo()));

                    ponerColorNegroJTF(jTFNombreME);
                    ponerColorNegroJTF(jTFApellidosME);
                    ponerColorNegroJTF(jTFUsuarioME);
                    ponerColorNegroJTF(jTFContraseniaME);
                    ponerColorNegroJTF(jTFTelefonoME);
                    ponerColorNegroJTF(jTFSueldoME);

                    if (empleado.getEstado().equals("Activo"))
                    {
                        jCBEstadoME.setSelectedIndex(1);
                    }
                    if (empleado.getEstado().equals("Inactivo"))
                    {
                        jCBEstadoME.setSelectedIndex(2);
                    }
                    if (empleado.getPuesto().equals("Mecanico"))
                    {
                        jCBPuestoME.setSelectedIndex(1);
                    }
                    if (empleado.getPuesto().equals("Administrativo"))
                    {
                        jCBPuestoME.setSelectedIndex(2);
                    }
                }
            } catch (Exception e)
            {
                System.out.println(e);
            }
        } else
        {
            jCBEmpleadoME.setSelectedIndex(0);
            jCBEstadoME.setSelectedIndex(0);
            jCBPuestoME.setSelectedIndex(0);

            jTFTextoPordefecto(jTFNombreME);
            jTFTextoPordefecto(jTFApellidosME);
            jTFTextoPordefecto(jTFUsuarioME);
            jTFTextoPordefecto(jTFContraseniaME);
            jTFTextoPordefecto(jTFTelefonoME);
            jTFTextoPordefecto(jTFSueldoME);

            panelRound23.setVisible(false);
            panelRound25.setVisible(false);
            panelRound26.setVisible(false);
            panelRound28.setVisible(false);
            panelRound30.setVisible(false);
            panelRound34.setVisible(false);
            panelRound35.setVisible(false);
            panelRound29.setVisible(false);
        }

    }//GEN-LAST:event_jCBEmpleadoMEActionPerformed

    private void jTFTelefonoMEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFTelefonoMEActionPerformed
    {//GEN-HEADEREND:event_jTFTelefonoMEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFTelefonoMEActionPerformed

    private void jTFTelefonoMEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFTelefonoMEMousePressed
    {//GEN-HEADEREND:event_jTFTelefonoMEMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFTelefonoMEMousePressed

    private void jTFContraseniaMEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFContraseniaMEActionPerformed
    {//GEN-HEADEREND:event_jTFContraseniaMEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFContraseniaMEActionPerformed

    private void jTFContraseniaMEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFContraseniaMEMousePressed
    {//GEN-HEADEREND:event_jTFContraseniaMEMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFContraseniaMEMousePressed

    private void jTFUsuarioMEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFUsuarioMEActionPerformed
    {//GEN-HEADEREND:event_jTFUsuarioMEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFUsuarioMEActionPerformed

    private void jTFUsuarioMEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFUsuarioMEMousePressed
    {//GEN-HEADEREND:event_jTFUsuarioMEMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFUsuarioMEMousePressed

    private void jTFApellidosMEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFApellidosMEActionPerformed
    {//GEN-HEADEREND:event_jTFApellidosMEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFApellidosMEActionPerformed

    private void jTFApellidosMEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFApellidosMEMousePressed
    {//GEN-HEADEREND:event_jTFApellidosMEMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFApellidosMEMousePressed

    private void jTFNombreMEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFNombreMEActionPerformed
    {//GEN-HEADEREND:event_jTFNombreMEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFNombreMEActionPerformed

    private void jTFNombreMEMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFNombreMEMousePressed
    {//GEN-HEADEREND:event_jTFNombreMEMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFNombreMEMousePressed

    private void jCBClienteMCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBClienteMCActionPerformed
    {//GEN-HEADEREND:event_jCBClienteMCActionPerformed
        if (jCBClienteMC.getSelectedIndex() != 0)
        {
            try
            {
                int idCliente = extraerIdConRegex(jCBClienteMC.getSelectedItem().toString());
                Cliente cliente = ClienteDAO.obtenerPorId(idCliente);
                if (cliente != null)
                {
                    panelRound45.setVisible(true);
                    panelRound46.setVisible(true);
                    panelRound47.setVisible(true);
                    panelRound48.setVisible(true);
                    panelRound49.setVisible(true);

                    // Llenar campos de texto
                    jTFNombreMC.setText(cliente.getNombres());
                    jTFApellidosMC.setText(cliente.getApellidos());
                    jTFTelefonoMC.setText(cliente.getTelefono());
                    jTFCorreoMC.setText(cliente.getCorreo());
                    jTFDireccionMC.setText(cliente.getDireccion());

                    ponerColorNegroJTF(jTFNombreMC);
                    ponerColorNegroJTF(jTFApellidosMC);
                    ponerColorNegroJTF(jTFTelefonoMC);
                    ponerColorNegroJTF(jTFCorreoMC);
                    ponerColorNegroJTF(jTFDireccionMC);
                }
            } catch (Exception e)
            {
                System.out.println(e);
            }
        } else
        {
            jTFTextoPordefecto(jTFNombreMC);
            jTFTextoPordefecto(jTFApellidosMC);
            jTFTextoPordefecto(jTFTelefonoMC);
            jTFTextoPordefecto(jTFCorreoMC);
            jTFTextoPordefecto(jTFDireccionMC);

            panelRound45.setVisible(false);
            panelRound46.setVisible(false);
            panelRound47.setVisible(false);
            panelRound48.setVisible(false);
            panelRound49.setVisible(false);
        }

    }//GEN-LAST:event_jCBClienteMCActionPerformed

    private void jLAceptarAE3MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE3MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAE3MouseClicked
        if (jCBClienteMC.getSelectedIndex() != 0 && verificarCampo(jTFNombreMC) && verificarCampo(jTFApellidosMC)
                && verificarCampo(jTFTelefonoMC) && verificarCampo(jTFCorreoMC) && verificarCampo(jTFDireccionMC))
        {
            try
            {
                int iD = extraerIdConRegex(jCBClienteMC.getSelectedItem().toString());
                ClienteDAO.actualizarClientePorID(iD, new Cliente(iD, jTFNombreMC.getText(), jTFApellidosMC.getText(),
                        jTFTelefonoMC.getText(), jTFCorreoMC.getText(), jTFDireccionMC.getText()));
                mensajes.MensajeInformacion("Cliente actualizado");
            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jLAceptarAE3MouseClicked

    private void jLAceptarAE3MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE3MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAE3MouseEntered
        GrisOpaco(pRBotonAceptarMC);
    }//GEN-LAST:event_jLAceptarAE3MouseEntered

    private void jLAceptarAE3MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE3MouseExited
    {//GEN-HEADEREND:event_jLAceptarAE3MouseExited
        Gris(pRBotonAceptarMC);
    }//GEN-LAST:event_jLAceptarAE3MouseExited

    private void jTFNombreMCMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFNombreMCMousePressed
    {//GEN-HEADEREND:event_jTFNombreMCMousePressed
        vaciarCampo(jTFNombreMC);
    }//GEN-LAST:event_jTFNombreMCMousePressed

    private void jTFNombreMCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFNombreMCActionPerformed
    {//GEN-HEADEREND:event_jTFNombreMCActionPerformed
        ponerFocoJTF(jTFApellidosMC);
    }//GEN-LAST:event_jTFNombreMCActionPerformed

    private void jTFApellidosMCMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFApellidosMCMousePressed
    {//GEN-HEADEREND:event_jTFApellidosMCMousePressed
        vaciarCampo(jTFApellidosMC);
    }//GEN-LAST:event_jTFApellidosMCMousePressed

    private void jTFApellidosMCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFApellidosMCActionPerformed
    {//GEN-HEADEREND:event_jTFApellidosMCActionPerformed
        ponerFocoJTF(jTFTelefonoMC);
    }//GEN-LAST:event_jTFApellidosMCActionPerformed

    private void jTFTelefonoMCMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFTelefonoMCMouseClicked
    {//GEN-HEADEREND:event_jTFTelefonoMCMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFTelefonoMCMouseClicked

    private void jTFTelefonoMCMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFTelefonoMCMousePressed
    {//GEN-HEADEREND:event_jTFTelefonoMCMousePressed
        vaciarCampo(jTFTelefonoMC);
    }//GEN-LAST:event_jTFTelefonoMCMousePressed

    private void jTFTelefonoMCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFTelefonoMCActionPerformed
    {//GEN-HEADEREND:event_jTFTelefonoMCActionPerformed
        ponerFocoJTF(jTFCorreoMC);
    }//GEN-LAST:event_jTFTelefonoMCActionPerformed

    private void jTFCorreoMCMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFCorreoMCMousePressed
    {//GEN-HEADEREND:event_jTFCorreoMCMousePressed
        vaciarCampo(jTFCorreoMC);
    }//GEN-LAST:event_jTFCorreoMCMousePressed

    private void jTFCorreoMCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFCorreoMCActionPerformed
    {//GEN-HEADEREND:event_jTFCorreoMCActionPerformed
        vaciarCampo(jTFDireccionMC);
    }//GEN-LAST:event_jTFCorreoMCActionPerformed

    private void jTFDireccionMCMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFDireccionMCMousePressed
    {//GEN-HEADEREND:event_jTFDireccionMCMousePressed
        vaciarCampo(jTFDireccionMC);
    }//GEN-LAST:event_jTFDireccionMCMousePressed

    private void jTFDireccionMCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFDireccionMCActionPerformed
    {//GEN-HEADEREND:event_jTFDireccionMCActionPerformed
        if (jCBClienteMC.getSelectedIndex() != 0 && verificarCampo(jTFNombreMC) && verificarCampo(jTFApellidosMC)
                && verificarCampo(jTFTelefonoMC) && verificarCampo(jTFCorreoMC) && verificarCampo(jTFDireccionMC))
        {
            try
            {
                int iD = extraerIdConRegex(jCBClienteMC.getSelectedItem().toString());
                ClienteDAO.actualizarClientePorID(iD, new Cliente(iD, jTFNombreMC.getText(), jTFApellidosMC.getText(),
                        jTFTelefonoMC.getText(), jTFCorreoMC.getText(), jTFDireccionMC.getText()));
                mensajes.MensajeInformacion("Cliente actualizado");
            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jTFDireccionMCActionPerformed

    private void jLIGMCMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGMCMouseClicked
    {//GEN-HEADEREND:event_jLIGMCMouseClicked
        jTPPantallaAdmin.setSelectedIndex(12);
        ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteMC);
        panelRound45.setVisible(false);
        panelRound46.setVisible(false);
        panelRound47.setVisible(false);
        panelRound48.setVisible(false);
        panelRound49.setVisible(false);
    }//GEN-LAST:event_jLIGMCMouseClicked

    private void jLGMCMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGMCMouseClicked
    {//GEN-HEADEREND:event_jLGMCMouseClicked
        jTPPantallaAdmin.setSelectedIndex(12);
        ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteMC);
    }//GEN-LAST:event_jLGMCMouseClicked

    private void jTFMarcaMAMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFMarcaMAMousePressed
    {//GEN-HEADEREND:event_jTFMarcaMAMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFMarcaMAMousePressed

    private void jTFMarcaMAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFMarcaMAActionPerformed
    {//GEN-HEADEREND:event_jTFMarcaMAActionPerformed
        ponerFocoJTF(jTFModeloMA);
    }//GEN-LAST:event_jTFMarcaMAActionPerformed

    private void jTFModeloMAMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFModeloMAMousePressed
    {//GEN-HEADEREND:event_jTFModeloMAMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFModeloMAMousePressed

    private void jTFModeloMAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFModeloMAActionPerformed
    {//GEN-HEADEREND:event_jTFModeloMAActionPerformed
        ponerFocoJTF(jTFAnioMA);
    }//GEN-LAST:event_jTFModeloMAActionPerformed

    private void jTFAnioMAMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFAnioMAMousePressed
    {//GEN-HEADEREND:event_jTFAnioMAMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFAnioMAMousePressed

    private void jTFAnioMAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFAnioMAActionPerformed
    {//GEN-HEADEREND:event_jTFAnioMAActionPerformed
        ponerFocoJTF(jTFPlacaMA);
    }//GEN-LAST:event_jTFAnioMAActionPerformed

    private void jTFPlacaMAMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFPlacaMAMousePressed
    {//GEN-HEADEREND:event_jTFPlacaMAMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFPlacaMAMousePressed

    private void jTFPlacaMAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFPlacaMAActionPerformed
    {//GEN-HEADEREND:event_jTFPlacaMAActionPerformed
        ponerFocoJTF(jTFOtroMA);
    }//GEN-LAST:event_jTFPlacaMAActionPerformed

    private void jTFOtroMAMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFOtroMAMousePressed
    {//GEN-HEADEREND:event_jTFOtroMAMousePressed
        vaciarCampo(jTFOtroMA);
    }//GEN-LAST:event_jTFOtroMAMousePressed

    private void jTFOtroMAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFOtroMAActionPerformed
    {//GEN-HEADEREND:event_jTFOtroMAActionPerformed
        ponerFocoJCB(jCBEstadoMA);
    }//GEN-LAST:event_jTFOtroMAActionPerformed

    private void jLAceptarAA2MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA2MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAA2MouseClicked
        if (jCBCAutosMA.getSelectedIndex() != 0 && jCBClienteMA.getSelectedIndex() != 0 && jCBEmpleadosMA.getSelectedIndex() != 0
                && verificarCampo(jTFAnioMA) && verificarCampo(jTFModeloMA) && verificarCampo(jTFAnioMA) && verificarCampo(jTFPlacaMA)
                && verificarCampo(jTFOtroMA))
        {
            try
            {

                if (jCBProblemaMA.getSelectedIndex() != jCBProblemaMA.getItemCount() - 1 && jCBProblemaMA.getSelectedIndex() != 0)
                {
                    String problema = jCBProblemaMA.getSelectedItem().toString();
                    int iD = extraerIdAuto(jCBCAutosMA.getSelectedItem().toString());
                    AutoDAO.actualizarAutoPorID(iD, new Auto(iD, jTFMarcaMA.getText(), jTFModeloMA.getText(),
                            Integer.parseInt(jTFAnioMA.getText()), jTFPlacaMA.getText(), problema,
                            jCBEstadoMA.getSelectedItem().toString(), extraerIdConRegex(jCBClienteMA.getSelectedItem().toString()),
                            extraerIdConRegex(jCBEmpleadosMA.getSelectedItem().toString())));

                    int dias = ProblemasTaller.calcularTiempoEstimado(jCBProblemaAA.getSelectedItem().toString(),
                            extraerIdConRegex(jCBEmpleadosMA.getSelectedItem().toString()));
                    double precio = ProblemasTaller.calcularPrecioEstimado(jCBProblemaAA.getSelectedItem().toString(),
                            extraerIdConRegex(jCBEmpleadosMA.getSelectedItem().toString()));

                    mensajes.MensajeInformacion("Auto actualizado");
                    mensajes.MensajeInformacion("Tiempo estimado en base al problema: " + dias + " dias, y un precio estimado de: " + precio + " pesos mexicanos");

                } else
                {
                    int iD = extraerIdAuto(jCBCAutosMA.getSelectedItem().toString());
                    AutoDAO.actualizarAutoPorID(iD, new Auto(iD, jTFMarcaMA.getText(), jTFModeloMA.getText(),
                            Integer.parseInt(jTFAnioMA.getText()), jTFPlacaMA.getText(), jTFOtroMA.getText(),
                            jCBEstadoMA.getSelectedItem().toString(), extraerIdConRegex(jCBClienteMA.getSelectedItem().toString()),
                            extraerIdConRegex(jCBEmpleadosMA.getSelectedItem().toString())));
                    mensajes.MensajeInformacion("Auto actualizado");
                    mensajes.MensajeInformacion("No se puede calcular el tiempo estimado ni el precio estimado");
                }
                AutoDAO.cargarAutosEnComboBox(jCBCAutosMA);
                ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteMA);
                EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadosMA);

                jTFTextoPordefecto(jTFMarcaMA);
                jTFTextoPordefecto(jTFModeloMA);
                jTFTextoPordefecto(jTFAnioMA);
                jTFTextoPordefecto(jTFOtroMA);
                jTFTextoPordefecto(jTFPlacaMA);

                jCBProblemaMA.setSelectedIndex(0);
                jCBEstadoMA.setSelectedIndex(0);

                panelRound50.setVisible(false);
                panelRound40.setVisible(false);
                panelRound36.setVisible(false);
                panelRound37.setVisible(false);
                panelRound38.setVisible(false);
                panelRound65.setVisible(false);
                panelRound41.setVisible(false);
                panelRound44.setVisible(false);
                panelRound39.setVisible(false);
            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jLAceptarAA2MouseClicked

    private void jLAceptarAA2MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA2MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAA2MouseEntered
        GrisOpaco(pRBotonAceptarMA);
    }//GEN-LAST:event_jLAceptarAA2MouseEntered

    private void jLAceptarAA2MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA2MouseExited
    {//GEN-HEADEREND:event_jLAceptarAA2MouseExited
        Gris(pRBotonAceptarMA);
    }//GEN-LAST:event_jLAceptarAA2MouseExited

    private void jLIGAMMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAMMouseClicked
    {//GEN-HEADEREND:event_jLIGAMMouseClicked
        jTPPantallaAdmin.setSelectedIndex(15);
        AutoDAO.cargarAutosEnComboBox(jCBCAutosMA);
        ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteMA);
        EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadosMA);

        jTFTextoPordefecto(jTFMarcaMA);
        jTFTextoPordefecto(jTFModeloMA);
        jTFTextoPordefecto(jTFAnioMA);
        jTFTextoPordefecto(jTFOtroMA);
        jTFTextoPordefecto(jTFPlacaMA);

        jCBProblemaMA.setSelectedIndex(0);
        jCBEstadoMA.setSelectedIndex(0);

        panelRound50.setVisible(false);
        panelRound40.setVisible(false);
        panelRound36.setVisible(false);
        panelRound37.setVisible(false);
        panelRound38.setVisible(false);
        panelRound65.setVisible(false);
        panelRound41.setVisible(false);
        panelRound44.setVisible(false);
        panelRound39.setVisible(false);
    }//GEN-LAST:event_jLIGAMMouseClicked

    private void jLGAMMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAMMouseClicked
    {//GEN-HEADEREND:event_jLGAMMouseClicked
        jTPPantallaAdmin.setSelectedIndex(15);
        AutoDAO.cargarAutosEnComboBox(jCBCAutosMA);
        ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteMA);
        EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadosMA);
        jTFOtroMA.setEnabled(false);
        jTFOtroMA.setEditable(false);
    }//GEN-LAST:event_jLGAMMouseClicked

    private void jCBCAutosMAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBCAutosMAActionPerformed
    {//GEN-HEADEREND:event_jCBCAutosMAActionPerformed
        if (jCBCAutosMA.getSelectedIndex() != 0)
        {
            try
            {
                int idAuto = extraerIdAuto(jCBCAutosMA.getSelectedItem().toString());
                Auto auto = AutoDAO.obtenerPorId(idAuto);
                if (auto != null)
                {
                    boolean b = false;
                    int idCliente = extraerIdCliente(jCBCAutosMA.getSelectedItem().toString());
                    seleccionarEnComboPorID(idCliente, jCBClienteMA);
                    seleccionarEnComboPorID(auto.getIdEmpleado(), jCBEmpleadosMA);

                    panelRound50.setVisible(true);
                    panelRound40.setVisible(true);
                    panelRound36.setVisible(true);
                    panelRound37.setVisible(true);
                    panelRound38.setVisible(true);
                    panelRound65.setVisible(true);
                    panelRound41.setVisible(true);
                    panelRound44.setVisible(true);
                    panelRound39.setVisible(true);

                    // Llenar campos de texto
                    jTFMarcaMA.setText(auto.getMarca());
                    jTFModeloMA.setText(auto.getModelo());
                    jTFAnioMA.setText(Integer.toString(auto.getAnio()));
                    jTFPlacaMA.setText(auto.getPlaca());

                    for (int i = 0; i < jCBProblemaMA.getItemCount(); i++)
                    {
                        if (jCBProblemaMA.getItemAt(i).equals(auto.getProblema()))
                        {
                            jCBProblemaMA.setSelectedIndex(i);
                            b = true;
                            break;
                        }
                    }
                    if (b)
                    {
                        panelRound41.setVisible(false);
                    } else
                    {
                        System.out.println(auto.getProblema());
                        jTFOtroMA.setText(auto.getProblema());
                        jCBProblemaMA.setSelectedIndex(jCBProblemaMA.getItemCount() - 1);
                    }

                    ponerColorNegroJTF(jTFMarcaMA);
                    ponerColorNegroJTF(jTFModeloMA);
                    ponerColorNegroJTF(jTFAnioMA);
                    ponerColorNegroJTF(jTFPlacaMA);
                    ponerColorNegroJTF(jTFOtroMA);

                    switch (auto.getEstado())
                    {
                        case "En revisión":
                            jCBEstadoMA.setSelectedIndex(1);
                            break;
                        case "En reparación":
                            jCBEstadoMA.setSelectedIndex(2);
                            break;
                        case "Reparado":
                            jCBEstadoMA.setSelectedIndex(3);
                            break;
                        case "Entregado":
                            jCBEstadoMA.setSelectedIndex(4);
                            break;
                        default:
                            break;
                    }
                }
            } catch (Exception e)
            {
                System.out.println(e);
            }
        } else
        {
            ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteMA);
            EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadosMA);

            jTFTextoPordefecto(jTFMarcaMA);
            jTFTextoPordefecto(jTFModeloMA);
            jTFTextoPordefecto(jTFAnioMA);
            jTFTextoPordefecto(jTFOtroMA);
            jTFTextoPordefecto(jTFPlacaMA);

            jCBProblemaMA.setSelectedIndex(0);
            jCBEstadoMA.setSelectedIndex(0);

            panelRound50.setVisible(false);
            panelRound40.setVisible(false);
            panelRound36.setVisible(false);
            panelRound37.setVisible(false);
            panelRound38.setVisible(false);
            panelRound65.setVisible(false);
            panelRound41.setVisible(false);
            panelRound44.setVisible(false);
            panelRound39.setVisible(false);
        }


    }//GEN-LAST:event_jCBCAutosMAActionPerformed

    private void jCBClienteMAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBClienteMAActionPerformed
    {//GEN-HEADEREND:event_jCBClienteMAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCBClienteMAActionPerformed

    private void jTFTotalMFMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFTotalMFMousePressed
    {//GEN-HEADEREND:event_jTFTotalMFMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFTotalMFMousePressed

    private void jTFTotalMFActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFTotalMFActionPerformed
    {//GEN-HEADEREND:event_jTFTotalMFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFTotalMFActionPerformed

    private void jLAceptarAA3MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA3MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAA3MouseClicked
        if (jCBFacturaMF.getSelectedIndex() != 0 && verificarCampo(jTFTotalMF) && jCBMPagoMF.getSelectedIndex() != 0 && jCBEstadoMF.getSelectedIndex() != 0)
        {
            try
            {

                int iDFactura = extraerIdFactura(jCBFacturaMF.getSelectedItem().toString());
                int idCliente = extraerIdClienteFactura(jCBFacturaMF.getSelectedItem().toString());
                int idAuto = extraerIdAuto(jCBFacturaMF.getSelectedItem().toString());
                System.out.println(iDFactura + "," + idCliente + "," + idAuto);

                FacturaDAO.actualizarFacturaPorID(iDFactura, new Factura(iDFactura, idCliente, idAuto, new Date(), Double.parseDouble(jTFTotalMF.getText()),
                        jCBMPagoMF.getSelectedItem().toString(), jCBEstadoMF.getSelectedItem().toString()));
                mensajes.MensajeInformacion("Factura actualizada");

            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jLAceptarAA3MouseClicked

    private void jLAceptarAA3MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA3MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAA3MouseEntered
        GrisOpaco(pRBotonAceptarMF);
    }//GEN-LAST:event_jLAceptarAA3MouseEntered

    private void jLAceptarAA3MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA3MouseExited
    {//GEN-HEADEREND:event_jLAceptarAA3MouseExited
        Gris(pRBotonAceptarMF);
    }//GEN-LAST:event_jLAceptarAA3MouseExited

    private void jLIGAM1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAM1MouseClicked
    {//GEN-HEADEREND:event_jLIGAM1MouseClicked
        jTPPantallaAdmin.setSelectedIndex(18);
        FacturaDAO.cargarFacturasEnComboBox(jCBFacturaMF);

        jTFTextoPordefecto(jTFTotalMF);
        panelRound51.setVisible(false);
        panelRound54.setVisible(false);
        panelRound53.setVisible(false);
    }//GEN-LAST:event_jLIGAM1MouseClicked

    private void jLGAM1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAM1MouseClicked
    {//GEN-HEADEREND:event_jLGAM1MouseClicked
        jTPPantallaAdmin.setSelectedIndex(18);
        FacturaDAO.cargarFacturasEnComboBox(jCBFacturaMF);
    }//GEN-LAST:event_jLGAM1MouseClicked

    private void jCBFacturaMFActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBFacturaMFActionPerformed
    {//GEN-HEADEREND:event_jCBFacturaMFActionPerformed
        if (jCBFacturaMF.getSelectedIndex() != 0)
        {
            try
            {
                int idFactura = extraerIdFactura(jCBFacturaMF.getSelectedItem().toString());
                Factura factura = FacturaDAO.obtenerPorId(idFactura);
                if (factura != null)
                {
                    panelRound51.setVisible(true);
                    panelRound54.setVisible(true);
                    panelRound53.setVisible(true);
                    // Llenar campos de texto
                    jTFTotalMF.setText(Double.toString(factura.getTotal()));
                    ponerColorNegroJTF(jTFTotalMF);
                    switch (factura.getMetodoPago())
                    {
                        case "Efectivo" ->
                            jCBMPagoMF.setSelectedIndex(1);
                        case "Tarjeta" ->
                            jCBMPagoMF.setSelectedIndex(2);
                        case "Transferencia" ->
                            jCBMPagoMF.setSelectedIndex(3);
                    }
                    switch (factura.getEstado())
                    {
                        case "Pendiente" ->
                            jCBEstadoMF.setSelectedIndex(1);
                        case "Pagada" ->
                            jCBEstadoMF.setSelectedIndex(2);
                        case "Cancelada" ->
                            jCBEstadoMF.setSelectedIndex(3);
                    }

                }
            } catch (Exception e)
            {
                System.out.println(e);
            }
        }
    }//GEN-LAST:event_jCBFacturaMFActionPerformed

    private void jCBClienteAAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBClienteAAActionPerformed
    {//GEN-HEADEREND:event_jCBClienteAAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCBClienteAAActionPerformed

    private void jCBAutoAFActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBAutoAFActionPerformed
    {//GEN-HEADEREND:event_jCBAutoAFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCBAutoAFActionPerformed

    private void jCBEmpleadoEEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBEmpleadoEEActionPerformed
    {//GEN-HEADEREND:event_jCBEmpleadoEEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCBEmpleadoEEActionPerformed

    private void jLAceptarAA4MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA4MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAA4MouseClicked
        if (jCBEmpleadoEE.getSelectedIndex() != 0)
        {
            try
            {
                // Ejemplo con JComboBox que muestra facturas
                int idEmpleado = extraerIdConRegex(jCBEmpleadoEE.getSelectedItem().toString());
                EmpleadoDAO.eliminarEmpleado(idEmpleado);
                mensajes.MensajeInformacion("Empleado eliminado");
                EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadoEE);
            } catch (Exception e)
            {
            }
        }
    }//GEN-LAST:event_jLAceptarAA4MouseClicked

    private void jLAceptarAA4MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA4MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAA4MouseEntered
        GrisOpaco(pRBotonEliminarE);
    }//GEN-LAST:event_jLAceptarAA4MouseEntered

    private void jLAceptarAA4MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA4MouseExited
    {//GEN-HEADEREND:event_jLAceptarAA4MouseExited
        Gris(pRBotonEliminarE);
    }//GEN-LAST:event_jLAceptarAA4MouseExited

    private void jCBClienteECActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBClienteECActionPerformed
    {//GEN-HEADEREND:event_jCBClienteECActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCBClienteECActionPerformed

    private void jLAceptarAA5MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA5MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAA5MouseClicked
        if (jCBClienteEC.getSelectedIndex() != 0)
        {
            try
            {
                int iDCliente = extraerIdConRegex(jCBClienteEC.getSelectedItem().toString());
                ClienteDAO.eliminarCliente(iDCliente);
                mensajes.MensajeInformacion("Cliente eliminado");
                ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteEC);
            } catch (Exception e)
            {
            }
        }
    }//GEN-LAST:event_jLAceptarAA5MouseClicked

    private void jLAceptarAA5MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA5MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAA5MouseEntered
        GrisOpaco(pRBotonEliminarC);
    }//GEN-LAST:event_jLAceptarAA5MouseEntered

    private void jLAceptarAA5MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA5MouseExited
    {//GEN-HEADEREND:event_jLAceptarAA5MouseExited
        Gris(pRBotonEliminarC);
    }//GEN-LAST:event_jLAceptarAA5MouseExited

    private void jCBAutoEAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBAutoEAActionPerformed
    {//GEN-HEADEREND:event_jCBAutoEAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCBAutoEAActionPerformed

    private void jLAceptarAA6MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA6MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAA6MouseClicked
        if (jCBAutoEA.getSelectedIndex() != 0)
        {
            try
            {
                int iDAuto = extraerIdAuto(jCBAutoEA.getSelectedItem().toString());
                AutoDAO.eliminarAuto(iDAuto);
                mensajes.MensajeInformacion("Auto Eliminado");
                AutoDAO.cargarAutosEnComboBox(jCBAutoEA);
            } catch (Exception e)
            {
            }
        }
    }//GEN-LAST:event_jLAceptarAA6MouseClicked

    private void jLAceptarAA6MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA6MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAA6MouseEntered
        GrisOpaco(pRBotonEliminarA);
    }//GEN-LAST:event_jLAceptarAA6MouseEntered

    private void jLAceptarAA6MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA6MouseExited
    {//GEN-HEADEREND:event_jLAceptarAA6MouseExited
        Gris(pRBotonEliminarA);
    }//GEN-LAST:event_jLAceptarAA6MouseExited

    private void jCBFacturaEFActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBFacturaEFActionPerformed
    {//GEN-HEADEREND:event_jCBFacturaEFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCBFacturaEFActionPerformed

    private void jLAceptarAA7MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA7MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAA7MouseClicked
        if (jCBFacturaEF.getSelectedIndex() != 0)
        {
            try
            {
                int iDAuto = extraerIdFactura(jCBFacturaEF.getSelectedItem().toString());
                FacturaDAO.eliminarFactura(iDAuto);
                mensajes.MensajeInformacion("Factura eliminada");
                FacturaDAO.cargarFacturasEnComboBox(jCBFacturaEF);
            } catch (Exception e)
            {
            }
        }
    }//GEN-LAST:event_jLAceptarAA7MouseClicked

    private void jLAceptarAA7MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA7MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAA7MouseEntered
        GrisOpaco(pRBotonEliminarF);
    }//GEN-LAST:event_jLAceptarAA7MouseEntered

    private void jLAceptarAA7MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA7MouseExited
    {//GEN-HEADEREND:event_jLAceptarAA7MouseExited
        Gris(pRBotonEliminarF);
    }//GEN-LAST:event_jLAceptarAA7MouseExited

    private void jLIGEEMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEEMouseClicked
    {//GEN-HEADEREND:event_jLIGEEMouseClicked
        jTPPantallaAdmin.setSelectedIndex(10);
        EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadoEE);
    }//GEN-LAST:event_jLIGEEMouseClicked

    private void jLGEEMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEEMouseClicked
    {//GEN-HEADEREND:event_jLGEEMouseClicked
        jTPPantallaAdmin.setSelectedIndex(10);
        EmpleadoDAO.cargarNombresEmpleadosEnComboBox(jCBEmpleadoEE);
    }//GEN-LAST:event_jLGEEMouseClicked

    private void jLIGECMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGECMouseClicked
    {//GEN-HEADEREND:event_jLIGECMouseClicked
        jTPPantallaAdmin.setSelectedIndex(13);
        ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteEC);
    }//GEN-LAST:event_jLIGECMouseClicked

    private void jLGECMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGECMouseClicked
    {//GEN-HEADEREND:event_jLGECMouseClicked
        jTPPantallaAdmin.setSelectedIndex(13);
        ClienteDAO.cargarNombresClientesEnComboBox(jCBClienteEC);
    }//GEN-LAST:event_jLGECMouseClicked

    private void jLIGAEMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAEMouseClicked
    {//GEN-HEADEREND:event_jLIGAEMouseClicked
        jTPPantallaAdmin.setSelectedIndex(16);
        AutoDAO.cargarAutosEnComboBox(jCBAutoEA);
    }//GEN-LAST:event_jLIGAEMouseClicked

    private void jLGAEMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAEMouseClicked
    {//GEN-HEADEREND:event_jLGAEMouseClicked
        jTPPantallaAdmin.setSelectedIndex(16);
        AutoDAO.cargarAutosEnComboBox(jCBAutoEA);
    }//GEN-LAST:event_jLGAEMouseClicked

    private void jLIGAE1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGAE1MouseClicked
    {//GEN-HEADEREND:event_jLIGAE1MouseClicked
        jTPPantallaAdmin.setSelectedIndex(19);
        FacturaDAO.cargarFacturasEnComboBox(jCBFacturaEF);
    }//GEN-LAST:event_jLIGAE1MouseClicked

    private void jLGAE1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAE1MouseClicked
    {//GEN-HEADEREND:event_jLGAE1MouseClicked
        jTPPantallaAdmin.setSelectedIndex(19);
        FacturaDAO.cargarFacturasEnComboBox(jCBFacturaEF);
    }//GEN-LAST:event_jLGAE1MouseClicked

    private void jLAceptarAE6MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE6MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAE6MouseClicked
        if (jCBGenerarTF.getSelectedIndex() != 0)
        {
            if (FacturaDAO.generarTicketPagoPDF(extraerIdFactura(jCBGenerarTF.getSelectedItem().toString())))
            {
                mensajes.MensajeInformacion("Ticker generado correctamente");
            } else
            {
                mensajes.MensajeError("Ticker no generado");
            }

        }
    }//GEN-LAST:event_jLAceptarAE6MouseClicked

    private void jLAceptarAE6MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE6MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAE6MouseEntered
        GrisOpaco(pRBotonGenerarT);
    }//GEN-LAST:event_jLAceptarAE6MouseEntered

    private void jLAceptarAE6MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE6MouseExited
    {//GEN-HEADEREND:event_jLAceptarAE6MouseExited
        Gris(pRBotonGenerarT);
    }//GEN-LAST:event_jLAceptarAE6MouseExited

    private void jLAceptarAE7MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE7MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAE7MouseClicked
        if (jCBGenerarTF.getSelectedIndex() != 0)
        {
            if (FacturaDAO.generarFacturaPDF(extraerIdFactura(jCBGenerarTF.getSelectedItem().toString())))
            {
                mensajes.MensajeInformacion("Factura generada correctamente");
            } else
            {
                mensajes.MensajeError("Factura no generada correctamente");
            }
        }
    }//GEN-LAST:event_jLAceptarAE7MouseClicked

    private void jLAceptarAE7MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE7MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAE7MouseEntered
        GrisOpaco(pRBotonGenerarF);
    }//GEN-LAST:event_jLAceptarAE7MouseEntered

    private void jLAceptarAE7MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE7MouseExited
    {//GEN-HEADEREND:event_jLAceptarAE7MouseExited
        Gris(pRBotonGenerarF);
    }//GEN-LAST:event_jLAceptarAE7MouseExited

    private void jLGEA1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEA1MouseClicked
    {//GEN-HEADEREND:event_jLGEA1MouseClicked
        jTPPantallaAdmin.setSelectedIndex(25);
        jTFTextoPordefecto(jTFNombreAAd);
        jTFTextoPordefecto(jTFApellidosAAd);
        jTFTextoPordefecto(jTFUsuarioAAd);
        jTFTextoPordefecto(jTFContraseniaAAd);
    }//GEN-LAST:event_jLGEA1MouseClicked

    private void jLGEA1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEA1MouseEntered
    {//GEN-HEADEREND:event_jLGEA1MouseEntered
        GrisOpaco(panelRBAAd);
    }//GEN-LAST:event_jLGEA1MouseEntered

    private void jLGEA1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEA1MouseExited
    {//GEN-HEADEREND:event_jLGEA1MouseExited
        Gris(panelRBAAd);
    }//GEN-LAST:event_jLGEA1MouseExited

    private void jLGEE1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEE1MouseClicked
    {//GEN-HEADEREND:event_jLGEE1MouseClicked
        jTPPantallaAdmin.setSelectedIndex(26);
        AdministradorDAO.cargarAdministradoresEnComboBox(jCBAdministradorEAd);
    }//GEN-LAST:event_jLGEE1MouseClicked

    private void jLGEE1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEE1MouseEntered
    {//GEN-HEADEREND:event_jLGEE1MouseEntered
        GrisOpaco(panelRBEAd);
    }//GEN-LAST:event_jLGEE1MouseEntered

    private void jLGEE1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGEE1MouseExited
    {//GEN-HEADEREND:event_jLGEE1MouseExited
        Gris(panelRBEAd);
    }//GEN-LAST:event_jLGEE1MouseExited

    private void jLIGEE1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEE1MouseClicked
    {//GEN-HEADEREND:event_jLIGEE1MouseClicked
        jTPPantallaAdmin.setSelectedIndex(26);
        AdministradorDAO.cargarAdministradoresEnComboBox(jCBAdministradorEAd);
    }//GEN-LAST:event_jLIGEE1MouseClicked

    private void jLIGEE1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEE1MouseEntered
    {//GEN-HEADEREND:event_jLIGEE1MouseEntered
        GrisOpaco(panelRBEAd);
    }//GEN-LAST:event_jLIGEE1MouseEntered

    private void jLIGEE1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEE1MouseExited
    {//GEN-HEADEREND:event_jLIGEE1MouseExited
        Gris(panelRBEAd);
    }//GEN-LAST:event_jLIGEE1MouseExited

    private void jLIGEA1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEA1MouseExited
    {//GEN-HEADEREND:event_jLIGEA1MouseExited
        Gris(panelRBAAd);
    }//GEN-LAST:event_jLIGEA1MouseExited

    private void jLIGEA1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEA1MouseEntered
    {//GEN-HEADEREND:event_jLIGEA1MouseEntered
        GrisOpaco(panelRBAAd);
    }//GEN-LAST:event_jLIGEA1MouseEntered

    private void jLIGEA1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIGEA1MouseClicked
    {//GEN-HEADEREND:event_jLIGEA1MouseClicked
        jTPPantallaAdmin.setSelectedIndex(25);
        jTFTextoPordefecto(jTFNombreAAd);
        jTFTextoPordefecto(jTFApellidosAAd);
        jTFTextoPordefecto(jTFUsuarioAAd);
        jTFTextoPordefecto(jTFContraseniaAAd);
    }//GEN-LAST:event_jLIGEA1MouseClicked

    private void jTFNombreAAdMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFNombreAAdMousePressed
    {//GEN-HEADEREND:event_jTFNombreAAdMousePressed
        vaciarCampo(jTFNombreAAd);
    }//GEN-LAST:event_jTFNombreAAdMousePressed

    private void jTFNombreAAdActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFNombreAAdActionPerformed
    {//GEN-HEADEREND:event_jTFNombreAAdActionPerformed
        ponerFocoJTF(jTFApellidosAAd);
    }//GEN-LAST:event_jTFNombreAAdActionPerformed

    private void jTFApellidosAAdMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFApellidosAAdMousePressed
    {//GEN-HEADEREND:event_jTFApellidosAAdMousePressed
        vaciarCampo(jTFApellidosAAd);
    }//GEN-LAST:event_jTFApellidosAAdMousePressed

    private void jTFApellidosAAdActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFApellidosAAdActionPerformed
    {//GEN-HEADEREND:event_jTFApellidosAAdActionPerformed
        ponerFocoJTF(jTFUsuarioAAd);
    }//GEN-LAST:event_jTFApellidosAAdActionPerformed

    private void jTFUsuarioAAdMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFUsuarioAAdMouseClicked
    {//GEN-HEADEREND:event_jTFUsuarioAAdMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFUsuarioAAdMouseClicked

    private void jTFUsuarioAAdMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFUsuarioAAdMousePressed
    {//GEN-HEADEREND:event_jTFUsuarioAAdMousePressed
        vaciarCampo(jTFUsuarioAAd);
    }//GEN-LAST:event_jTFUsuarioAAdMousePressed

    private void jTFUsuarioAAdActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFUsuarioAAdActionPerformed
    {//GEN-HEADEREND:event_jTFUsuarioAAdActionPerformed
        ponerFocoJTF(jTFContraseniaAAd);
    }//GEN-LAST:event_jTFUsuarioAAdActionPerformed

    private void jTFContraseniaAAdMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFContraseniaAAdMousePressed
    {//GEN-HEADEREND:event_jTFContraseniaAAdMousePressed
        vaciarCampo(jTFContraseniaAAd);
    }//GEN-LAST:event_jTFContraseniaAAdMousePressed

    private void jTFContraseniaAAdActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFContraseniaAAdActionPerformed
    {//GEN-HEADEREND:event_jTFContraseniaAAdActionPerformed
        if (verificarCampo(jTFNombreAAd) && verificarCampo(jTFApellidosAAd) && verificarCampo(jTFUsuarioAAd)
                && verificarCampo(jTFContraseniaAAd))
        {
            try
            {
                AdministradorDAO.insertarAdministrador(new Administrador(0, jTFNombreAAd.getText(), jTFApellidosAAd.getText(),
                        jTFUsuarioAAd.getText(), jTFContraseniaAAd.getText()));
                mensajes.MensajeInformacion("Administrador insertado");
            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jTFContraseniaAAdActionPerformed

    private void jLAceptarAAdMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAAdMouseClicked
    {//GEN-HEADEREND:event_jLAceptarAAdMouseClicked
        if (verificarCampo(jTFNombreAAd) && verificarCampo(jTFApellidosAAd) && verificarCampo(jTFUsuarioAAd)
                && verificarCampo(jTFContraseniaAAd))
        {
            try
            {
                AdministradorDAO.insertarAdministrador(new Administrador(0, jTFNombreAAd.getText(), jTFApellidosAAd.getText(),
                        jTFUsuarioAAd.getText(), jTFContraseniaAAd.getText()));
                mensajes.MensajeInformacion("Administrador insertado");

                jTFTextoPordefecto(jTFNombreAAd);
                jTFTextoPordefecto(jTFApellidosAAd);
                jTFTextoPordefecto(jTFUsuarioAAd);
                jTFTextoPordefecto(jTFContraseniaAAd);
            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jLAceptarAAdMouseClicked

    private void jLAceptarAAdMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAAdMouseEntered
    {//GEN-HEADEREND:event_jLAceptarAAdMouseEntered
        GrisOpaco(pRBotonAceptarAAd);
    }//GEN-LAST:event_jLAceptarAAdMouseEntered

    private void jLAceptarAAdMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAAdMouseExited
    {//GEN-HEADEREND:event_jLAceptarAAdMouseExited
        Gris(pRBotonAceptarAAd);
    }//GEN-LAST:event_jLAceptarAAdMouseExited

    private void jCBAdministradorEAdActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBAdministradorEAdActionPerformed
    {//GEN-HEADEREND:event_jCBAdministradorEAdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCBAdministradorEAdActionPerformed

    private void jLBEliminarAdMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLBEliminarAdMouseClicked
    {//GEN-HEADEREND:event_jLBEliminarAdMouseClicked
        if (jCBAdministradorEAd.getSelectedIndex() != 0)
        {
            try
            {
                int id = extraerIdConRegex(jCBAdministradorEAd.getSelectedItem().toString());
                System.out.println(id);
                AdministradorDAO.eliminarAdministrador(id);
                mensajes.MensajeInformacion("Administrador eliminado");
                AdministradorDAO.cargarAdministradoresEnComboBox(jCBAdministradorEAd);
            } catch (SQLException ex)
            {
                Logger.getLogger(PantallaAdministrador.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
    }//GEN-LAST:event_jLBEliminarAdMouseClicked

    private void jLBEliminarAdMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLBEliminarAdMouseEntered
    {//GEN-HEADEREND:event_jLBEliminarAdMouseEntered
        GrisOpaco(pRBotonEliminarAd);
    }//GEN-LAST:event_jLBEliminarAdMouseEntered

    private void jLBEliminarAdMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLBEliminarAdMouseExited
    {//GEN-HEADEREND:event_jLBEliminarAdMouseExited
        Gris(pRBotonEliminarAd);
    }//GEN-LAST:event_jLBEliminarAdMouseExited

    private void jCBProblemaAAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBProblemaAAActionPerformed
    {//GEN-HEADEREND:event_jCBProblemaAAActionPerformed
        if (jCBProblemaAA.getSelectedIndex() == jCBProblemaAA.getItemCount() - 1)
        {
            panelRound20.setVisible(true);
        } else
        {
            panelRound20.setVisible(false);
        }

    }//GEN-LAST:event_jCBProblemaAAActionPerformed

    private void jCBProblemaMAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jCBProblemaMAActionPerformed
    {//GEN-HEADEREND:event_jCBProblemaMAActionPerformed
        if (jCBProblemaMA.getSelectedIndex() == jCBProblemaMA.getItemCount() - 1)
        {
            panelRound41.setVisible(true);
            jTFTextoPordefecto(jTFOtroMA);
        } else
        {
            panelRound41.setVisible(false);
            jTFTextoPordefecto(jTFOtroMA);

        }
    }//GEN-LAST:event_jCBProblemaMAActionPerformed

    private void jLGAC1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC1MouseClicked
    {//GEN-HEADEREND:event_jLGAC1MouseClicked
        BotonAdministradores();
    }//GEN-LAST:event_jLGAC1MouseClicked

    private void jLGAC1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC1MouseEntered
    {//GEN-HEADEREND:event_jLGAC1MouseEntered
        GrisOpaco(panelRBGAd);
    }//GEN-LAST:event_jLGAC1MouseEntered

    private void jLGAC1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC1MouseExited
    {//GEN-HEADEREND:event_jLGAC1MouseExited
        Gris(panelRBGAd);
    }//GEN-LAST:event_jLGAC1MouseExited

    private void jLGAC2MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC2MouseClicked
    {//GEN-HEADEREND:event_jLGAC2MouseClicked
        BotonEmpleados();
    }//GEN-LAST:event_jLGAC2MouseClicked

    private void jLGAC2MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC2MouseEntered
    {//GEN-HEADEREND:event_jLGAC2MouseEntered
        GrisOpaco(panelRBGE);
    }//GEN-LAST:event_jLGAC2MouseEntered

    private void jLGAC2MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC2MouseExited
    {//GEN-HEADEREND:event_jLGAC2MouseExited
        Gris(panelRBGE);
    }//GEN-LAST:event_jLGAC2MouseExited

    private void jLGAC3MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC3MouseClicked
    {//GEN-HEADEREND:event_jLGAC3MouseClicked
        BotonClientes();
    }//GEN-LAST:event_jLGAC3MouseClicked

    private void jLGAC3MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC3MouseEntered
    {//GEN-HEADEREND:event_jLGAC3MouseEntered
        GrisOpaco(panelRBGC);
    }//GEN-LAST:event_jLGAC3MouseEntered

    private void jLGAC3MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC3MouseExited
    {//GEN-HEADEREND:event_jLGAC3MouseExited
        Gris(panelRBGC);
    }//GEN-LAST:event_jLGAC3MouseExited

    private void jLGAC4MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC4MouseClicked
    {//GEN-HEADEREND:event_jLGAC4MouseClicked
        BotonAutos();
    }//GEN-LAST:event_jLGAC4MouseClicked

    private void jLGAC4MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC4MouseEntered
    {//GEN-HEADEREND:event_jLGAC4MouseEntered
        GrisOpaco(panelRBGA);
    }//GEN-LAST:event_jLGAC4MouseEntered

    private void jLGAC4MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC4MouseExited
    {//GEN-HEADEREND:event_jLGAC4MouseExited
        Gris(panelRBGA);
    }//GEN-LAST:event_jLGAC4MouseExited

    private void jLGAC5MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC5MouseClicked
    {//GEN-HEADEREND:event_jLGAC5MouseClicked
        BotonFacturas();
    }//GEN-LAST:event_jLGAC5MouseClicked

    private void jLGAC5MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC5MouseEntered
    {//GEN-HEADEREND:event_jLGAC5MouseEntered
        GrisOpaco(panelRBGF);
    }//GEN-LAST:event_jLGAC5MouseEntered

    private void jLGAC5MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC5MouseExited
    {//GEN-HEADEREND:event_jLGAC5MouseExited
        Gris(panelRBGF);
    }//GEN-LAST:event_jLGAC5MouseExited

    private void jLICAGA2MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA2MouseClicked
    {//GEN-HEADEREND:event_jLICAGA2MouseClicked
        BotonEmpleados();
    }//GEN-LAST:event_jLICAGA2MouseClicked

    private void jLICAGA2MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA2MouseEntered
    {//GEN-HEADEREND:event_jLICAGA2MouseEntered
        GrisOpaco(panelRBGE);
    }//GEN-LAST:event_jLICAGA2MouseEntered

    private void jLICAGA2MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA2MouseExited
    {//GEN-HEADEREND:event_jLICAGA2MouseExited
        Gris(panelRBGE);
    }//GEN-LAST:event_jLICAGA2MouseExited

    private void jLICAGA3MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA3MouseClicked
    {//GEN-HEADEREND:event_jLICAGA3MouseClicked
        BotonClientes();
    }//GEN-LAST:event_jLICAGA3MouseClicked

    private void jLICAGA3MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA3MouseEntered
    {//GEN-HEADEREND:event_jLICAGA3MouseEntered
        GrisOpaco(panelRBGC);
    }//GEN-LAST:event_jLICAGA3MouseEntered

    private void jLICAGA3MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA3MouseExited
    {//GEN-HEADEREND:event_jLICAGA3MouseExited
        Gris(panelRBGC);
    }//GEN-LAST:event_jLICAGA3MouseExited

    private void jLICAGA4MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA4MouseClicked
    {//GEN-HEADEREND:event_jLICAGA4MouseClicked
        BotonAutos();
    }//GEN-LAST:event_jLICAGA4MouseClicked

    private void jLICAGA4MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA4MouseEntered
    {//GEN-HEADEREND:event_jLICAGA4MouseEntered
        GrisOpaco(panelRBGA);
    }//GEN-LAST:event_jLICAGA4MouseEntered

    private void jLICAGA4MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA4MouseExited
    {//GEN-HEADEREND:event_jLICAGA4MouseExited
        Gris(panelRBGA);
    }//GEN-LAST:event_jLICAGA4MouseExited

    private void jLICAGA5MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA5MouseClicked
    {//GEN-HEADEREND:event_jLICAGA5MouseClicked
        BotonFacturas();
    }//GEN-LAST:event_jLICAGA5MouseClicked

    private void jLICAGA5MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA5MouseEntered
    {//GEN-HEADEREND:event_jLICAGA5MouseEntered
        GrisOpaco(panelRBGF);
    }//GEN-LAST:event_jLICAGA5MouseEntered

    private void jLICAGA5MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA5MouseExited
    {//GEN-HEADEREND:event_jLICAGA5MouseExited
        Gris(panelRBGF);
    }//GEN-LAST:event_jLICAGA5MouseExited

    private void jLICAGA6MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA6MouseClicked
    {//GEN-HEADEREND:event_jLICAGA6MouseClicked
        BotonAdministradores();
    }//GEN-LAST:event_jLICAGA6MouseClicked

    private void jLICAGA6MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA6MouseEntered
    {//GEN-HEADEREND:event_jLICAGA6MouseEntered
        GrisOpaco(panelRBGAd);
    }//GEN-LAST:event_jLICAGA6MouseEntered

    private void jLICAGA6MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA6MouseExited
    {//GEN-HEADEREND:event_jLICAGA6MouseExited
        Gris(panelRBGAd);
    }//GEN-LAST:event_jLICAGA6MouseExited

    private void jLGAC6MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC6MouseClicked
    {//GEN-HEADEREND:event_jLGAC6MouseClicked
        BotonConsultarEmpleados();
    }//GEN-LAST:event_jLGAC6MouseClicked

    private void jLGAC6MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC6MouseEntered
    {//GEN-HEADEREND:event_jLGAC6MouseEntered
        GrisOpaco(panelRBCE);
    }//GEN-LAST:event_jLGAC6MouseEntered

    private void jLGAC6MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC6MouseExited
    {//GEN-HEADEREND:event_jLGAC6MouseExited
        Gris(panelRBCE);
    }//GEN-LAST:event_jLGAC6MouseExited

    private void jLICAGA7MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA7MouseClicked
    {//GEN-HEADEREND:event_jLICAGA7MouseClicked
        BotonConsultarEmpleados();
    }//GEN-LAST:event_jLICAGA7MouseClicked

    private void jLICAGA7MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA7MouseEntered
    {//GEN-HEADEREND:event_jLICAGA7MouseEntered
        GrisOpaco(panelRBCE);
    }//GEN-LAST:event_jLICAGA7MouseEntered

    private void jLICAGA7MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA7MouseExited
    {//GEN-HEADEREND:event_jLICAGA7MouseExited
        Gris(panelRBCE);
    }//GEN-LAST:event_jLICAGA7MouseExited

    private void jLGAC7MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC7MouseClicked
    {//GEN-HEADEREND:event_jLGAC7MouseClicked
        BotonConsultarClientes();
    }//GEN-LAST:event_jLGAC7MouseClicked

    private void jLGAC7MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC7MouseEntered
    {//GEN-HEADEREND:event_jLGAC7MouseEntered
        GrisOpaco(panelRBCC);
    }//GEN-LAST:event_jLGAC7MouseEntered

    private void jLGAC7MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC7MouseExited
    {//GEN-HEADEREND:event_jLGAC7MouseExited
        Gris(panelRBCC);
    }//GEN-LAST:event_jLGAC7MouseExited

    private void jLICAGA8MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA8MouseClicked
    {//GEN-HEADEREND:event_jLICAGA8MouseClicked
        BotonConsultarClientes();
    }//GEN-LAST:event_jLICAGA8MouseClicked

    private void jLICAGA8MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA8MouseEntered
    {//GEN-HEADEREND:event_jLICAGA8MouseEntered
        GrisOpaco(panelRBCC);
    }//GEN-LAST:event_jLICAGA8MouseEntered

    private void jLICAGA8MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA8MouseExited
    {//GEN-HEADEREND:event_jLICAGA8MouseExited
        Gris(panelRBCC);
    }//GEN-LAST:event_jLICAGA8MouseExited

    private void jLGAC8MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC8MouseClicked
    {//GEN-HEADEREND:event_jLGAC8MouseClicked
        BotonConsultarAutos();
    }//GEN-LAST:event_jLGAC8MouseClicked

    private void jLGAC8MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC8MouseEntered
    {//GEN-HEADEREND:event_jLGAC8MouseEntered
        GrisOpaco(panelRBCA);
    }//GEN-LAST:event_jLGAC8MouseEntered

    private void jLGAC8MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC8MouseExited
    {//GEN-HEADEREND:event_jLGAC8MouseExited
        Gris(panelRBCA);
    }//GEN-LAST:event_jLGAC8MouseExited

    private void jLICAGA9MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA9MouseClicked
    {//GEN-HEADEREND:event_jLICAGA9MouseClicked
        BotonConsultarAutos();
    }//GEN-LAST:event_jLICAGA9MouseClicked

    private void jLICAGA9MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA9MouseEntered
    {//GEN-HEADEREND:event_jLICAGA9MouseEntered
        GrisOpaco(panelRBCA);
    }//GEN-LAST:event_jLICAGA9MouseEntered

    private void jLICAGA9MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA9MouseExited
    {//GEN-HEADEREND:event_jLICAGA9MouseExited
        Gris(panelRBCA);
    }//GEN-LAST:event_jLICAGA9MouseExited

    private void jLGAC9MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC9MouseClicked
    {//GEN-HEADEREND:event_jLGAC9MouseClicked
        BotonConsultarAutos();
    }//GEN-LAST:event_jLGAC9MouseClicked

    private void jLGAC9MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC9MouseEntered
    {//GEN-HEADEREND:event_jLGAC9MouseEntered
        GrisOpaco(panelRBCF);
    }//GEN-LAST:event_jLGAC9MouseEntered

    private void jLGAC9MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGAC9MouseExited
    {//GEN-HEADEREND:event_jLGAC9MouseExited
        Gris(panelRBCF);
    }//GEN-LAST:event_jLGAC9MouseExited

    private void jLICAGA10MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA10MouseClicked
    {//GEN-HEADEREND:event_jLICAGA10MouseClicked
        BotonConsultarFacturas();
    }//GEN-LAST:event_jLICAGA10MouseClicked

    private void jLICAGA10MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA10MouseEntered
    {//GEN-HEADEREND:event_jLICAGA10MouseEntered
        GrisOpaco(panelRBCF);
    }//GEN-LAST:event_jLICAGA10MouseEntered

    private void jLICAGA10MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLICAGA10MouseExited
    {//GEN-HEADEREND:event_jLICAGA10MouseExited
        Gris(panelRBCF);
    }//GEN-LAST:event_jLICAGA10MouseExited

    private void jTFNombreAEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFNombreAEKeyTyped
    {//GEN-HEADEREND:event_jTFNombreAEKeyTyped
        jTFNombreYApellidos(evt);
    }//GEN-LAST:event_jTFNombreAEKeyTyped

    private void jTFApellidosAEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFApellidosAEKeyTyped
    {//GEN-HEADEREND:event_jTFApellidosAEKeyTyped
        jTFNombreYApellidos(evt);
    }//GEN-LAST:event_jTFApellidosAEKeyTyped

    private void jTFUsuarioAEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFUsuarioAEKeyTyped
    {//GEN-HEADEREND:event_jTFUsuarioAEKeyTyped
        jTFUsuario(evt);
    }//GEN-LAST:event_jTFUsuarioAEKeyTyped

    private void jTFContraseniaAEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFContraseniaAEKeyTyped
    {//GEN-HEADEREND:event_jTFContraseniaAEKeyTyped
        jTFContrasenia(evt);
    }//GEN-LAST:event_jTFContraseniaAEKeyTyped

    private void jTFTelefonoAEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFTelefonoAEKeyTyped
    {//GEN-HEADEREND:event_jTFTelefonoAEKeyTyped
        jTFTelefono(evt);
    }//GEN-LAST:event_jTFTelefonoAEKeyTyped

    private void jTFSueldoAEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFSueldoAEKeyTyped
    {//GEN-HEADEREND:event_jTFSueldoAEKeyTyped
        jTFSueldo(evt);
    }//GEN-LAST:event_jTFSueldoAEKeyTyped

    private void jTFNombreMEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFNombreMEKeyTyped
    {//GEN-HEADEREND:event_jTFNombreMEKeyTyped
        jTFNombreYApellidos(evt);
    }//GEN-LAST:event_jTFNombreMEKeyTyped

    private void jTFApellidosMEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFApellidosMEKeyTyped
    {//GEN-HEADEREND:event_jTFApellidosMEKeyTyped
        jTFNombreYApellidos(evt);
    }//GEN-LAST:event_jTFApellidosMEKeyTyped

    private void jTFUsuarioMEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFUsuarioMEKeyTyped
    {//GEN-HEADEREND:event_jTFUsuarioMEKeyTyped
        jTFUsuario(evt);
    }//GEN-LAST:event_jTFUsuarioMEKeyTyped

    private void jTFContraseniaMEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFContraseniaMEKeyTyped
    {//GEN-HEADEREND:event_jTFContraseniaMEKeyTyped
        jTFContrasenia(evt);
    }//GEN-LAST:event_jTFContraseniaMEKeyTyped

    private void jTFTelefonoMEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFTelefonoMEKeyTyped
    {//GEN-HEADEREND:event_jTFTelefonoMEKeyTyped
        jTFTelefono(evt);
    }//GEN-LAST:event_jTFTelefonoMEKeyTyped

    private void jTFSueldoMEKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFSueldoMEKeyTyped
    {//GEN-HEADEREND:event_jTFSueldoMEKeyTyped
        jTFSueldo(evt);
    }//GEN-LAST:event_jTFSueldoMEKeyTyped

    private void jTFNombreACKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFNombreACKeyTyped
    {//GEN-HEADEREND:event_jTFNombreACKeyTyped
        jTFNombreYApellidos(evt);
    }//GEN-LAST:event_jTFNombreACKeyTyped

    private void jTFApellidosACKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFApellidosACKeyTyped
    {//GEN-HEADEREND:event_jTFApellidosACKeyTyped
        jTFNombreYApellidos(evt);
    }//GEN-LAST:event_jTFApellidosACKeyTyped

    private void jTFTelefonoACKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFTelefonoACKeyTyped
    {//GEN-HEADEREND:event_jTFTelefonoACKeyTyped
        jTFTelefono(evt);
    }//GEN-LAST:event_jTFTelefonoACKeyTyped

    private void jTFCorreoACKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFCorreoACKeyTyped
    {//GEN-HEADEREND:event_jTFCorreoACKeyTyped
        jTFCorreo(evt);
    }//GEN-LAST:event_jTFCorreoACKeyTyped

    private void jTFDireccionACKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFDireccionACKeyTyped
    {//GEN-HEADEREND:event_jTFDireccionACKeyTyped
        jTFDireccion(evt);
    }//GEN-LAST:event_jTFDireccionACKeyTyped

    private void jTFNombreMCKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFNombreMCKeyTyped
    {//GEN-HEADEREND:event_jTFNombreMCKeyTyped
        jTFNombreYApellidos(evt);
    }//GEN-LAST:event_jTFNombreMCKeyTyped

    private void jTFApellidosMCKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFApellidosMCKeyTyped
    {//GEN-HEADEREND:event_jTFApellidosMCKeyTyped
        jTFNombreYApellidos(evt);
    }//GEN-LAST:event_jTFApellidosMCKeyTyped

    private void jTFTelefonoMCKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFTelefonoMCKeyTyped
    {//GEN-HEADEREND:event_jTFTelefonoMCKeyTyped
        jTFTelefono(evt);
    }//GEN-LAST:event_jTFTelefonoMCKeyTyped

    private void jTFCorreoMCKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFCorreoMCKeyTyped
    {//GEN-HEADEREND:event_jTFCorreoMCKeyTyped
        jTFCorreo(evt);
    }//GEN-LAST:event_jTFCorreoMCKeyTyped

    private void jTFDireccionMCKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFDireccionMCKeyTyped
    {//GEN-HEADEREND:event_jTFDireccionMCKeyTyped
        jTFDireccion(evt);
    }//GEN-LAST:event_jTFDireccionMCKeyTyped

    private void jTFOtroAAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFOtroAAKeyTyped
    {//GEN-HEADEREND:event_jTFOtroAAKeyTyped
        jTFProblema(evt);
    }//GEN-LAST:event_jTFOtroAAKeyTyped

    private void jTFMarcaAAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFMarcaAAKeyTyped
    {//GEN-HEADEREND:event_jTFMarcaAAKeyTyped
        jTFMarcaYModelo(evt);
    }//GEN-LAST:event_jTFMarcaAAKeyTyped

    private void jTFModeloAAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFModeloAAKeyTyped
    {//GEN-HEADEREND:event_jTFModeloAAKeyTyped
        jTFMarcaYModelo(evt);
    }//GEN-LAST:event_jTFModeloAAKeyTyped

    private void jTFAnioAAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFAnioAAKeyTyped
    {//GEN-HEADEREND:event_jTFAnioAAKeyTyped
        jTFAnio(evt);
    }//GEN-LAST:event_jTFAnioAAKeyTyped

    private void jTFPlacaAAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFPlacaAAKeyTyped
    {//GEN-HEADEREND:event_jTFPlacaAAKeyTyped
        jTFPlaca(evt);
    }//GEN-LAST:event_jTFPlacaAAKeyTyped

    private void jTFMarcaMAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFMarcaMAKeyTyped
    {//GEN-HEADEREND:event_jTFMarcaMAKeyTyped
        jTFMarcaYModelo(evt);
    }//GEN-LAST:event_jTFMarcaMAKeyTyped

    private void jTFModeloMAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFModeloMAKeyTyped
    {//GEN-HEADEREND:event_jTFModeloMAKeyTyped
        jTFMarcaYModelo(evt);
    }//GEN-LAST:event_jTFModeloMAKeyTyped

    private void jTFAnioMAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFAnioMAKeyTyped
    {//GEN-HEADEREND:event_jTFAnioMAKeyTyped
        jTFAnio(evt);
    }//GEN-LAST:event_jTFAnioMAKeyTyped

    private void jTFOtroMAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFOtroMAKeyTyped
    {//GEN-HEADEREND:event_jTFOtroMAKeyTyped
        jTFProblema(evt);
    }//GEN-LAST:event_jTFOtroMAKeyTyped

    private void jTFPlacaMAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFPlacaMAKeyTyped
    {//GEN-HEADEREND:event_jTFPlacaMAKeyTyped
        jTFPlaca(evt);
    }//GEN-LAST:event_jTFPlacaMAKeyTyped

    private void jTFTotalAFKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFTotalAFKeyTyped
    {//GEN-HEADEREND:event_jTFTotalAFKeyTyped
        jTFSueldo(evt);
    }//GEN-LAST:event_jTFTotalAFKeyTyped

    private void jTFTotalMFKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFTotalMFKeyTyped
    {//GEN-HEADEREND:event_jTFTotalMFKeyTyped
        jTFSueldo(evt);
    }//GEN-LAST:event_jTFTotalMFKeyTyped

    private void jTFNombreAAdKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFNombreAAdKeyTyped
    {//GEN-HEADEREND:event_jTFNombreAAdKeyTyped
        jTFNombreYApellidos(evt);
    }//GEN-LAST:event_jTFNombreAAdKeyTyped

    private void jTFApellidosAAdKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFApellidosAAdKeyTyped
    {//GEN-HEADEREND:event_jTFApellidosAAdKeyTyped
        jTFNombreYApellidos(evt);
    }//GEN-LAST:event_jTFApellidosAAdKeyTyped

    private void jTFUsuarioAAdKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFUsuarioAAdKeyTyped
    {//GEN-HEADEREND:event_jTFUsuarioAAdKeyTyped
        jTFUsuario(evt);
    }//GEN-LAST:event_jTFUsuarioAAdKeyTyped

    private void jTFContraseniaAAdKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFContraseniaAAdKeyTyped
    {//GEN-HEADEREND:event_jTFContraseniaAAdKeyTyped
        jTFContrasenia(evt);
    }//GEN-LAST:event_jTFContraseniaAAdKeyTyped

    private void jTFNombreAEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFNombreAEFocusLost
    {//GEN-HEADEREND:event_jTFNombreAEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFNombreAEFocusLost

    private void jTFApellidosAEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFApellidosAEFocusLost
    {//GEN-HEADEREND:event_jTFApellidosAEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFApellidosAEFocusLost

    private void jTFUsuarioAEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFUsuarioAEFocusLost
    {//GEN-HEADEREND:event_jTFUsuarioAEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFUsuarioAEFocusLost

    private void jTFContraseniaAEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFContraseniaAEFocusLost
    {//GEN-HEADEREND:event_jTFContraseniaAEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFContraseniaAEFocusLost

    private void jTFTelefonoAEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFTelefonoAEFocusLost
    {//GEN-HEADEREND:event_jTFTelefonoAEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFTelefonoAEFocusLost

    private void jTFSueldoAEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFSueldoAEFocusLost
    {//GEN-HEADEREND:event_jTFSueldoAEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFSueldoAEFocusLost

    private void jTFNombreMEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFNombreMEFocusLost
    {//GEN-HEADEREND:event_jTFNombreMEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFNombreMEFocusLost

    private void jTFApellidosMEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFApellidosMEFocusLost
    {//GEN-HEADEREND:event_jTFApellidosMEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFApellidosMEFocusLost

    private void jTFUsuarioMEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFUsuarioMEFocusLost
    {//GEN-HEADEREND:event_jTFUsuarioMEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFUsuarioMEFocusLost

    private void jTFContraseniaMEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFContraseniaMEFocusLost
    {//GEN-HEADEREND:event_jTFContraseniaMEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFContraseniaMEFocusLost

    private void jTFTelefonoMEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFTelefonoMEFocusLost
    {//GEN-HEADEREND:event_jTFTelefonoMEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFTelefonoMEFocusLost

    private void jTFSueldoMEFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFSueldoMEFocusLost
    {//GEN-HEADEREND:event_jTFSueldoMEFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFSueldoMEFocusLost

    private void jTFNombreACFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFNombreACFocusLost
    {//GEN-HEADEREND:event_jTFNombreACFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFNombreACFocusLost

    private void jTFApellidosACFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFApellidosACFocusLost
    {//GEN-HEADEREND:event_jTFApellidosACFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFApellidosACFocusLost

    private void jTFTelefonoACFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFTelefonoACFocusLost
    {//GEN-HEADEREND:event_jTFTelefonoACFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFTelefonoACFocusLost

    private void jTFCorreoACFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFCorreoACFocusLost
    {//GEN-HEADEREND:event_jTFCorreoACFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFCorreoACFocusLost

    private void jTFDireccionACFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFDireccionACFocusLost
    {//GEN-HEADEREND:event_jTFDireccionACFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFDireccionACFocusLost

    private void jTFMarcaAAFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFMarcaAAFocusLost
    {//GEN-HEADEREND:event_jTFMarcaAAFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFMarcaAAFocusLost

    private void jTFModeloAAFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFModeloAAFocusLost
    {//GEN-HEADEREND:event_jTFModeloAAFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFModeloAAFocusLost

    private void jTFAnioAAFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFAnioAAFocusLost
    {//GEN-HEADEREND:event_jTFAnioAAFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFAnioAAFocusLost

    private void jTFPlacaAAFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFPlacaAAFocusLost
    {//GEN-HEADEREND:event_jTFPlacaAAFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFPlacaAAFocusLost

    private void jTFOtroAAFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFOtroAAFocusLost
    {//GEN-HEADEREND:event_jTFOtroAAFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFOtroAAFocusLost

    private void jTFTotalAFFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFTotalAFFocusLost
    {//GEN-HEADEREND:event_jTFTotalAFFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFTotalAFFocusLost

    private void jTFTotalMFFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFTotalMFFocusLost
    {//GEN-HEADEREND:event_jTFTotalMFFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFTotalMFFocusLost

    private void jTFNombreAAdFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFNombreAAdFocusLost
    {//GEN-HEADEREND:event_jTFNombreAAdFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFNombreAAdFocusLost

    private void jTFApellidosAAdFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFApellidosAAdFocusLost
    {//GEN-HEADEREND:event_jTFApellidosAAdFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFApellidosAAdFocusLost

    private void jTFUsuarioAAdFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFUsuarioAAdFocusLost
    {//GEN-HEADEREND:event_jTFUsuarioAAdFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFUsuarioAAdFocusLost

    private void jTFContraseniaAAdFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFContraseniaAAdFocusLost
    {//GEN-HEADEREND:event_jTFContraseniaAAdFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFContraseniaAAdFocusLost

    private void jTFOtroMAFocusLost(java.awt.event.FocusEvent evt)//GEN-FIRST:event_jTFOtroMAFocusLost
    {//GEN-HEADEREND:event_jTFOtroMAFocusLost
        jTFTextoPorDefectoFoco(evt);
    }//GEN-LAST:event_jTFOtroMAFocusLost

    /**
     * @param args the command line arguments
     */
    public static void main(String args[])
    {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try
        {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels())
            {
                if ("Nimbus".equals(info.getName()))
                {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex)
        {
            java.util.logging.Logger.getLogger(PantallaAdministrador.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex)
        {
            java.util.logging.Logger.getLogger(PantallaAdministrador.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex)
        {
            java.util.logging.Logger.getLogger(PantallaAdministrador.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex)
        {
            java.util.logging.Logger.getLogger(PantallaAdministrador.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                new PantallaAdministrador().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> jCBAdministradorEAd;
    private javax.swing.JComboBox<String> jCBAutoAF;
    private javax.swing.JComboBox<String> jCBAutoEA;
    private javax.swing.JComboBox<String> jCBCAutosMA;
    private javax.swing.JComboBox<String> jCBClienteAA;
    private javax.swing.JComboBox<String> jCBClienteEC;
    private javax.swing.JComboBox<String> jCBClienteMA;
    private javax.swing.JComboBox<String> jCBClienteMC;
    private javax.swing.JComboBox<String> jCBEmpleadoEE;
    private javax.swing.JComboBox<String> jCBEmpleadoME;
    private javax.swing.JComboBox<String> jCBEmpleadosAA;
    private javax.swing.JComboBox<String> jCBEmpleadosMA;
    private javax.swing.JComboBox<String> jCBEstado;
    private javax.swing.JComboBox<String> jCBEstadoAA;
    private javax.swing.JComboBox<String> jCBEstadoAF;
    private javax.swing.JComboBox<String> jCBEstadoMA;
    private javax.swing.JComboBox<String> jCBEstadoME;
    private javax.swing.JComboBox<String> jCBEstadoMF;
    private javax.swing.JComboBox<String> jCBFacturaEF;
    private javax.swing.JComboBox<String> jCBFacturaMF;
    private javax.swing.JComboBox<String> jCBGenerarTF;
    private javax.swing.JComboBox<String> jCBMPagoAF;
    private javax.swing.JComboBox<String> jCBMPagoMF;
    private javax.swing.JComboBox<String> jCBProblemaAA;
    private javax.swing.JComboBox<String> jCBProblemaMA;
    private javax.swing.JComboBox<String> jCBPuesto;
    private javax.swing.JComboBox<String> jCBPuestoME;
    private javax.swing.JLabel jLAceptarAA;
    private javax.swing.JLabel jLAceptarAA1;
    private javax.swing.JLabel jLAceptarAA2;
    private javax.swing.JLabel jLAceptarAA3;
    private javax.swing.JLabel jLAceptarAA4;
    private javax.swing.JLabel jLAceptarAA5;
    private javax.swing.JLabel jLAceptarAA6;
    private javax.swing.JLabel jLAceptarAA7;
    private javax.swing.JLabel jLAceptarAAd;
    private javax.swing.JLabel jLAceptarAE;
    private javax.swing.JLabel jLAceptarAE1;
    private javax.swing.JLabel jLAceptarAE2;
    private javax.swing.JLabel jLAceptarAE3;
    private javax.swing.JLabel jLAceptarAE6;
    private javax.swing.JLabel jLAceptarAE7;
    private javax.swing.JLabel jLAdministradorEAd;
    private javax.swing.JLabel jLAnioAA;
    private javax.swing.JLabel jLAnioMA;
    private javax.swing.JLabel jLApellidosAAd;
    private javax.swing.JLabel jLApellidosAC;
    private javax.swing.JLabel jLApellidosAE;
    private javax.swing.JLabel jLApellidosMC;
    private javax.swing.JLabel jLApellidosME;
    private javax.swing.JLabel jLAutoAF;
    private javax.swing.JLabel jLAutoEA;
    private javax.swing.JLabel jLAutosMA;
    private javax.swing.JLabel jLB;
    private javax.swing.JLabel jLBEliminarAd;
    private javax.swing.JLabel jLClienteAA;
    private javax.swing.JLabel jLClienteEC;
    private javax.swing.JLabel jLClienteMA;
    private javax.swing.JLabel jLClienteMC;
    private javax.swing.JLabel jLConsultar;
    private javax.swing.JLabel jLContraseniaAAd;
    private javax.swing.JLabel jLContraseniaAE;
    private javax.swing.JLabel jLContraseniaME;
    private javax.swing.JLabel jLCorreoAC;
    private javax.swing.JLabel jLCorreoMC;
    private javax.swing.JLabel jLDireccionAC;
    private javax.swing.JLabel jLDireccionMC;
    private javax.swing.JLabel jLEmpleadoEE;
    private javax.swing.JLabel jLEmpleadoME;
    private javax.swing.JLabel jLEmpleadosAA;
    private javax.swing.JLabel jLEmpleadosMA;
    private javax.swing.JLabel jLEstadoAA;
    private javax.swing.JLabel jLEstadoAE;
    private javax.swing.JLabel jLEstadoAF;
    private javax.swing.JLabel jLEstadoMA;
    private javax.swing.JLabel jLEstadoME;
    private javax.swing.JLabel jLEstadoMF;
    private javax.swing.JLabel jLFacturaEF;
    private javax.swing.JLabel jLFacturaMF;
    private javax.swing.JLabel jLGAA;
    private javax.swing.JLabel jLGAA1;
    private javax.swing.JLabel jLGAC;
    private javax.swing.JLabel jLGAC1;
    private javax.swing.JLabel jLGAC2;
    private javax.swing.JLabel jLGAC3;
    private javax.swing.JLabel jLGAC4;
    private javax.swing.JLabel jLGAC5;
    private javax.swing.JLabel jLGAC6;
    private javax.swing.JLabel jLGAC7;
    private javax.swing.JLabel jLGAC8;
    private javax.swing.JLabel jLGAC9;
    private javax.swing.JLabel jLGAE;
    private javax.swing.JLabel jLGAE1;
    private javax.swing.JLabel jLGAM;
    private javax.swing.JLabel jLGAM1;
    private javax.swing.JLabel jLGEA;
    private javax.swing.JLabel jLGEA1;
    private javax.swing.JLabel jLGEC;
    private javax.swing.JLabel jLGEE;
    private javax.swing.JLabel jLGEE1;
    private javax.swing.JLabel jLGEM;
    private javax.swing.JLabel jLGMC;
    private javax.swing.JLabel jLGestionar;
    private javax.swing.JLabel jLICAGA;
    private javax.swing.JLabel jLICAGA1;
    private javax.swing.JLabel jLICAGA10;
    private javax.swing.JLabel jLICAGA2;
    private javax.swing.JLabel jLICAGA3;
    private javax.swing.JLabel jLICAGA4;
    private javax.swing.JLabel jLICAGA5;
    private javax.swing.JLabel jLICAGA6;
    private javax.swing.JLabel jLICAGA7;
    private javax.swing.JLabel jLICAGA8;
    private javax.swing.JLabel jLICAGA9;
    private javax.swing.JLabel jLIGAC;
    private javax.swing.JLabel jLIGAE;
    private javax.swing.JLabel jLIGAE1;
    private javax.swing.JLabel jLIGAM;
    private javax.swing.JLabel jLIGAM1;
    private javax.swing.JLabel jLIGEA;
    private javax.swing.JLabel jLIGEA1;
    private javax.swing.JLabel jLIGEC;
    private javax.swing.JLabel jLIGEE;
    private javax.swing.JLabel jLIGEE1;
    private javax.swing.JLabel jLIGEM;
    private javax.swing.JLabel jLIGMC;
    private javax.swing.JLabel jLIconoEmpresa;
    private javax.swing.JLabel jLIconoG;
    private javax.swing.JLabel jLIconoI;
    private javax.swing.JLabel jLIconoM;
    private javax.swing.JLabel jLIconoR;
    private javax.swing.JLabel jLInicio;
    private javax.swing.JLabel jLMPagoAF;
    private javax.swing.JLabel jLMPagoMF;
    private javax.swing.JLabel jLMarcaAA;
    private javax.swing.JLabel jLMarcaMA;
    private javax.swing.JLabel jLModeloAA;
    private javax.swing.JLabel jLModeloMA;
    private javax.swing.JLabel jLModificar;
    private javax.swing.JLabel jLNombreAAd;
    private javax.swing.JLabel jLNombreAC;
    private javax.swing.JLabel jLNombreAE;
    private javax.swing.JLabel jLNombreMC;
    private javax.swing.JLabel jLNombreME;
    private javax.swing.JLabel jLOtroAA;
    private javax.swing.JLabel jLOtroMA;
    private javax.swing.JLabel jLPA;
    private javax.swing.JLabel jLPA1;
    private javax.swing.JLabel jLPA10;
    private javax.swing.JLabel jLPA2;
    private javax.swing.JLabel jLPA3;
    private javax.swing.JLabel jLPA4;
    private javax.swing.JLabel jLPA5;
    private javax.swing.JLabel jLPA6;
    private javax.swing.JLabel jLPA7;
    private javax.swing.JLabel jLPA8;
    private javax.swing.JLabel jLPA9;
    private javax.swing.JLabel jLPAAE;
    private javax.swing.JLabel jLPAAE1;
    private javax.swing.JLabel jLPAAE2;
    private javax.swing.JLabel jLPAAE3;
    private javax.swing.JLabel jLPAAE5;
    private javax.swing.JLabel jLPAAE6;
    private javax.swing.JLabel jLPAEA;
    private javax.swing.JLabel jLPAEC;
    private javax.swing.JLabel jLPAEE;
    private javax.swing.JLabel jLPAEF;
    private javax.swing.JLabel jLPAEF1;
    private javax.swing.JLabel jLPGE;
    private javax.swing.JLabel jLPGE1;
    private javax.swing.JLabel jLPM;
    private javax.swing.JLabel jLPlacaAA;
    private javax.swing.JLabel jLPlacaMA;
    private javax.swing.JLabel jLProblemaAA1;
    private javax.swing.JLabel jLProblemaMA;
    private javax.swing.JLabel jLPuestoAE;
    private javax.swing.JLabel jLPuestoME;
    private javax.swing.JLabel jLSalir;
    private javax.swing.JLabel jLSueldoAE1;
    private javax.swing.JLabel jLSueldoME;
    private javax.swing.JLabel jLTelefonoAC;
    private javax.swing.JLabel jLTelefonoAE;
    private javax.swing.JLabel jLTelefonoMC;
    private javax.swing.JLabel jLTelefonoME;
    private javax.swing.JLabel jLTotalAF;
    private javax.swing.JLabel jLTotalMF;
    private javax.swing.JLabel jLUsuarioAAd;
    private javax.swing.JLabel jLUsuarioAE;
    private javax.swing.JLabel jLUsuarioME;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPAgregarAdministrador;
    private javax.swing.JPanel jPAgregarAutos;
    private javax.swing.JPanel jPAgregarCliente;
    private javax.swing.JLabel jPAgregarClientes;
    private javax.swing.JLabel jPAgregarClientes1;
    private javax.swing.JLabel jPAgregarClientes2;
    private javax.swing.JPanel jPAgregarEmpleados;
    private javax.swing.JPanel jPAgregarFactura;
    private javax.swing.JPanel jPBPantallaInicial;
    private javax.swing.JPanel jPBarraLAteral;
    private javax.swing.JPanel jPBase;
    private javax.swing.JPanel jPBotonGestionar;
    private javax.swing.JPanel jPBotonReportes;
    private javax.swing.JPanel jPBotonSalir;
    private javax.swing.JPanel jPBotonoModificar;
    private javax.swing.JPanel jPConsultar;
    private javax.swing.JPanel jPConsultarA;
    private javax.swing.JPanel jPConsultarC;
    private javax.swing.JPanel jPConsultarE;
    private javax.swing.JPanel jPConsultarF;
    private javax.swing.JPanel jPEliminarAdministrador;
    private javax.swing.JPanel jPEliminarAutos;
    private javax.swing.JPanel jPEliminarClientes;
    private javax.swing.JPanel jPEliminarEmpleados;
    private javax.swing.JPanel jPEliminarFactura;
    private javax.swing.JPanel jPFondoPA;
    private javax.swing.JPanel jPGenerar;
    private javax.swing.JPanel jPGestionar;
    private javax.swing.JPanel jPGestionarAdministradores;
    private javax.swing.JPanel jPGestionarAutos;
    private javax.swing.JPanel jPGestionarClientes;
    private javax.swing.JPanel jPGestionarEmpleados;
    private javax.swing.JPanel jPGestionarFacturas;
    private javax.swing.JPanel jPIInicio;
    private javax.swing.JPanel jPIconoConsultar;
    private javax.swing.JPanel jPIconoGestionar;
    private javax.swing.JPanel jPIconoModificar;
    private javax.swing.JPanel jPIconoTaller;
    private javax.swing.JPanel jPModificarAutos;
    private javax.swing.JPanel jPModificarCliente;
    private javax.swing.JPanel jPModificarClientes;
    private javax.swing.JPanel jPModificarEmpleados;
    private javax.swing.JPanel jPModificarFactura;
    private javax.swing.JPanel jPPrincipal;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTConsultarA;
    private javax.swing.JTable jTConsultarC;
    private javax.swing.JTable jTConsultarE;
    private javax.swing.JTable jTConsultarF;
    private javax.swing.JTextField jTFAnioAA;
    private javax.swing.JTextField jTFAnioMA;
    private javax.swing.JTextField jTFApellidosAAd;
    private javax.swing.JTextField jTFApellidosAC;
    private javax.swing.JTextField jTFApellidosAE;
    private javax.swing.JTextField jTFApellidosMC;
    private javax.swing.JTextField jTFApellidosME;
    private javax.swing.JTextField jTFContraseniaAAd;
    private javax.swing.JTextField jTFContraseniaAE;
    private javax.swing.JTextField jTFContraseniaME;
    private javax.swing.JTextField jTFCorreoAC;
    private javax.swing.JTextField jTFCorreoMC;
    private javax.swing.JTextField jTFDireccionAC;
    private javax.swing.JTextField jTFDireccionMC;
    private javax.swing.JTextField jTFMarcaAA;
    private javax.swing.JTextField jTFMarcaMA;
    private javax.swing.JTextField jTFModeloAA;
    private javax.swing.JTextField jTFModeloMA;
    private javax.swing.JTextField jTFNombreAAd;
    private javax.swing.JTextField jTFNombreAC;
    private javax.swing.JTextField jTFNombreAE;
    private javax.swing.JTextField jTFNombreMC;
    private javax.swing.JTextField jTFNombreME;
    private javax.swing.JTextField jTFOtroAA;
    private javax.swing.JTextField jTFOtroMA;
    private javax.swing.JTextField jTFPlacaAA;
    private javax.swing.JTextField jTFPlacaMA;
    private javax.swing.JTextField jTFSueldoAE;
    private javax.swing.JTextField jTFSueldoME;
    private javax.swing.JTextField jTFTelefonoAC;
    private javax.swing.JTextField jTFTelefonoAE;
    private javax.swing.JTextField jTFTelefonoMC;
    private javax.swing.JTextField jTFTelefonoME;
    private javax.swing.JTextField jTFTotalAF;
    private javax.swing.JTextField jTFTotalMF;
    private javax.swing.JTextField jTFUsuarioAAd;
    private javax.swing.JTextField jTFUsuarioAE;
    private javax.swing.JTextField jTFUsuarioME;
    private javax.swing.JTable jTGenerarTF;
    private javax.swing.JTabbedPane jTPPantallaAdmin;
    private librerias.PanelRound pRBotonAceptarAA;
    private librerias.PanelRound pRBotonAceptarAAd;
    private librerias.PanelRound pRBotonAceptarAC;
    private librerias.PanelRound pRBotonAceptarAE;
    private librerias.PanelRound pRBotonAceptarAF;
    private librerias.PanelRound pRBotonAceptarMA;
    private librerias.PanelRound pRBotonAceptarMC;
    private librerias.PanelRound pRBotonAceptarME;
    private librerias.PanelRound pRBotonAceptarMF;
    private librerias.PanelRound pRBotonEliminarA;
    private librerias.PanelRound pRBotonEliminarAd;
    private librerias.PanelRound pRBotonEliminarC;
    private librerias.PanelRound pRBotonEliminarE;
    private librerias.PanelRound pRBotonEliminarF;
    private librerias.PanelRound pRBotonGenerarF;
    private librerias.PanelRound pRBotonGenerarT;
    private librerias.PanelRound panelRB;
    private librerias.PanelRound panelRBAA;
    private librerias.PanelRound panelRBAAd;
    private librerias.PanelRound panelRBAC;
    private librerias.PanelRound panelRBAE;
    private librerias.PanelRound panelRBAF;
    private librerias.PanelRound panelRBCA;
    private librerias.PanelRound panelRBCC;
    private librerias.PanelRound panelRBCE;
    private librerias.PanelRound panelRBCF;
    private librerias.PanelRound panelRBEA;
    private librerias.PanelRound panelRBEAd;
    private librerias.PanelRound panelRBEC;
    private librerias.PanelRound panelRBEE;
    private librerias.PanelRound panelRBEF;
    private librerias.PanelRound panelRBGA;
    private librerias.PanelRound panelRBGAd;
    private librerias.PanelRound panelRBGC;
    private librerias.PanelRound panelRBGE;
    private librerias.PanelRound panelRBGF;
    private librerias.PanelRound panelRBMA;
    private librerias.PanelRound panelRBMC;
    private librerias.PanelRound panelRBME;
    private librerias.PanelRound panelRBMF;
    private librerias.PanelRound panelRGAutos;
    private librerias.PanelRound panelRGClientes;
    private librerias.PanelRound panelRGEmpleados;
    private librerias.PanelRound panelRGEmpleados1;
    private librerias.PanelRound panelRGFacturas;
    private librerias.PanelRound panelRIconoTaller;
    private librerias.PanelRound panelRPA;
    private librerias.PanelRound panelRPA13;
    private librerias.PanelRound panelRPA14;
    private librerias.PanelRound panelRPA5;
    private librerias.PanelRound panelRPAAE;
    private librerias.PanelRound panelRPAAE1;
    private librerias.PanelRound panelRPAAE2;
    private librerias.PanelRound panelRPAAE3;
    private librerias.PanelRound panelRPAAE4;
    private librerias.PanelRound panelRPAAE6;
    private librerias.PanelRound panelRPAAE7;
    private librerias.PanelRound panelRPAAE8;
    private librerias.PanelRound panelRPAAE9;
    private librerias.PanelRound panelRPAEA;
    private librerias.PanelRound panelRPAEC;
    private librerias.PanelRound panelRPAEE;
    private librerias.PanelRound panelRPB;
    private librerias.PanelRound panelRPB1;
    private librerias.PanelRound panelRPB2;
    private librerias.PanelRound panelRPB3;
    private librerias.PanelRound panelRPB4;
    private librerias.PanelRound panelRPG;
    private librerias.PanelRound panelRPM;
    private librerias.PanelRound panelRSOA;
    private librerias.PanelRound panelRSOC;
    private librerias.PanelRound panelRSOE;
    private librerias.PanelRound panelRSOE1;
    private librerias.PanelRound panelRSOF;
    private librerias.PanelRound panelRSOG;
    private librerias.PanelRound panelRound10;
    private librerias.PanelRound panelRound11;
    private librerias.PanelRound panelRound12;
    private librerias.PanelRound panelRound13;
    private librerias.PanelRound panelRound14;
    private librerias.PanelRound panelRound15;
    private librerias.PanelRound panelRound16;
    private librerias.PanelRound panelRound17;
    private librerias.PanelRound panelRound18;
    private librerias.PanelRound panelRound19;
    private librerias.PanelRound panelRound2;
    private librerias.PanelRound panelRound20;
    private librerias.PanelRound panelRound21;
    private librerias.PanelRound panelRound22;
    private librerias.PanelRound panelRound23;
    private librerias.PanelRound panelRound24;
    private librerias.PanelRound panelRound25;
    private librerias.PanelRound panelRound26;
    private librerias.PanelRound panelRound27;
    private librerias.PanelRound panelRound28;
    private librerias.PanelRound panelRound29;
    private librerias.PanelRound panelRound3;
    private librerias.PanelRound panelRound30;
    private librerias.PanelRound panelRound31;
    private librerias.PanelRound panelRound32;
    private librerias.PanelRound panelRound33;
    private librerias.PanelRound panelRound34;
    private librerias.PanelRound panelRound35;
    private librerias.PanelRound panelRound36;
    private librerias.PanelRound panelRound37;
    private librerias.PanelRound panelRound38;
    private librerias.PanelRound panelRound39;
    private librerias.PanelRound panelRound4;
    private librerias.PanelRound panelRound40;
    private librerias.PanelRound panelRound41;
    private librerias.PanelRound panelRound42;
    private librerias.PanelRound panelRound43;
    private librerias.PanelRound panelRound44;
    private librerias.PanelRound panelRound45;
    private librerias.PanelRound panelRound46;
    private librerias.PanelRound panelRound47;
    private librerias.PanelRound panelRound48;
    private librerias.PanelRound panelRound49;
    private librerias.PanelRound panelRound5;
    private librerias.PanelRound panelRound50;
    private librerias.PanelRound panelRound51;
    private librerias.PanelRound panelRound52;
    private librerias.PanelRound panelRound53;
    private librerias.PanelRound panelRound54;
    private librerias.PanelRound panelRound55;
    private librerias.PanelRound panelRound56;
    private librerias.PanelRound panelRound57;
    private librerias.PanelRound panelRound58;
    private librerias.PanelRound panelRound59;
    private librerias.PanelRound panelRound6;
    private librerias.PanelRound panelRound60;
    private librerias.PanelRound panelRound61;
    private librerias.PanelRound panelRound62;
    private librerias.PanelRound panelRound63;
    private librerias.PanelRound panelRound64;
    private librerias.PanelRound panelRound65;
    private librerias.PanelRound panelRound7;
    private librerias.PanelRound panelRound8;
    private librerias.PanelRound panelRound9;
    // End of variables declaration//GEN-END:variables
}
