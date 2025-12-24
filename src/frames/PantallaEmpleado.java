/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frames;

import clases.ProblemasTaller;
import clasesbd.Auto;
import clasesbd.Cliente;
import clasesbd.Empleado;
import clasesbd.Factura;
import clasesdao.AutoDAO;
import clasesdao.ClienteDAO;
import clasesdao.EmpleadoDAO;
import clasesdao.FacturaDAO;
import static frames.PantallaAdministrador.cargarEmpleadosEnTabla;
import static frames.PantallaAdministrador.extraerIdConRegex;
import static frames.PantallaAdministrador.extraerIdFactura;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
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
import mysql.IdManager;

/**
 *
 * @author alanG
 */
public class PantallaEmpleado extends javax.swing.JFrame
{

    MensajeJOP mensajes = new MensajeJOP();

    /**
     * Creates new form PantallaAdmin
     */
    public PantallaEmpleado()
    {
        initComponents();
        this.setLocationRelativeTo(null);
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

    private boolean verificarCampo(JTextField jtext)
    {
        return (!jtext.getText().equals("LLenar el campo"));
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

    private void vaciarCampo(JTextField campo)
    {
        if (campo.getText().equals("LLena el campo"))
        {
            campo.setText("");
            campo.setForeground(new Color(0, 0, 0));
        }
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

    public static void cargarEmpleadosEnTabla(JTable tabla, int idEmpleado)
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

    public static void cargarAutosEnTabla(JTable tabla, int idCliente)
    {
        // Obtener lista de autos
        List<Auto> autos = AutoDAO.obtenerPorEmpleado(idCliente);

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

    private int obtenerIDEmpleado()
    {
        try
        {
            int idEmpleado = IdManager.obtenerIdEmpleado();
            return idEmpleado;
        } catch (Exception e)
        {
            System.out.println(e);
        }
        return 0;
    }

    private void jTFTextoPordefecto(JTextField campo)
    {

        campo.setText("LLena el campo");
        campo.setForeground(new Color(170, 170, 170));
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

    private void ponerColorNegroJTF(JTextField campo)
    {
        campo.setForeground(new Color(0, 0, 0));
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
        jPBotonAutos = new javax.swing.JPanel();
        jPIconoAutos = new javax.swing.JPanel();
        jLIconoAutos = new javax.swing.JLabel();
        jLAutos = new javax.swing.JLabel();
        jPBotonGTF = new javax.swing.JPanel();
        jPIGenerarTF = new javax.swing.JPanel();
        jLIconoTF = new javax.swing.JLabel();
        jLGenerarTF = new javax.swing.JLabel();
        jPBotonSalir = new javax.swing.JPanel();
        jLSalir = new javax.swing.JLabel();
        jTPPantallaEmpleado = new javax.swing.JTabbedPane();
        jPPrincipal = new javax.swing.JPanel();
        panelRPE = new librerias.PanelRound();
        jLPE = new javax.swing.JLabel();
        panelRB = new librerias.PanelRound();
        jLB = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPAutos = new javax.swing.JPanel();
        panelRGAutos = new librerias.PanelRound();
        jLPA = new javax.swing.JLabel();
        panelRBAA = new librerias.PanelRound();
        jLAVA = new javax.swing.JLabel();
        jLIAVA = new javax.swing.JLabel();
        panelRBAE = new librerias.PanelRound();
        jLAE = new javax.swing.JLabel();
        jLIAE = new javax.swing.JLabel();
        panelRSOA = new librerias.PanelRound();
        jLabel7 = new javax.swing.JLabel();
        jPGenerar = new javax.swing.JPanel();
        panelRPM = new librerias.PanelRound();
        jLPM = new javax.swing.JLabel();
        jCBGenerarTF = new javax.swing.JComboBox<>();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTGenerarTF = new javax.swing.JTable();
        pRBotonAceptarC1 = new librerias.PanelRound();
        jLAceptarAE6 = new javax.swing.JLabel();
        pRBotonAceptarC2 = new librerias.PanelRound();
        jLAceptarAE7 = new javax.swing.JLabel();
        jPCuenta = new javax.swing.JPanel();
        panelRGMiCuenta = new librerias.PanelRound();
        jLPA1 = new javax.swing.JLabel();
        panelRBVI = new librerias.PanelRound();
        jLVIC = new javax.swing.JLabel();
        panelRSOMC = new librerias.PanelRound();
        jLabel8 = new javax.swing.JLabel();
        jPConsultarAutos = new javax.swing.JPanel();
        panelRPB2 = new librerias.PanelRound();
        jLPA4 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTConsultarA = new javax.swing.JTable();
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
        panelRound43 = new librerias.PanelRound();
        jLAutosMA = new javax.swing.JLabel();
        jCBCAutosMA = new javax.swing.JComboBox<>();
        panelRound44 = new librerias.PanelRound();
        jLEstadoMA = new javax.swing.JLabel();
        jCBEstadoMA = new javax.swing.JComboBox<>();
        pRBotonAceptarAA2 = new librerias.PanelRound();
        jLAceptarAA2 = new javax.swing.JLabel();
        panelRound65 = new librerias.PanelRound();
        jLProblemaMA = new javax.swing.JLabel();
        jCBProblemaMA = new javax.swing.JComboBox<>();
        panelRound41 = new librerias.PanelRound();
        jLOtroMA = new javax.swing.JLabel();
        jTFOtroMA = new javax.swing.JTextField();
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
        jLIconoI.setBounds(-4, 0, 60, 50);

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
        jPBPantallaInicial.setBounds(0, 290, 250, 50);

        jPBotonAutos.setBackground(new java.awt.Color(220, 220, 220));
        jPBotonAutos.setMaximumSize(new java.awt.Dimension(250, 50));
        jPBotonAutos.setMinimumSize(new java.awt.Dimension(250, 50));
        jPBotonAutos.setPreferredSize(new java.awt.Dimension(250, 50));
        jPBotonAutos.setLayout(null);

        jPIconoAutos.setBackground(new java.awt.Color(255, 255, 255));
        jPIconoAutos.setMaximumSize(new java.awt.Dimension(50, 50));
        jPIconoAutos.setMinimumSize(new java.awt.Dimension(50, 50));
        jPIconoAutos.setLayout(null);

        jLIconoAutos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIconoAutos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Autos.png"))); // NOI18N
        jPIconoAutos.add(jLIconoAutos);
        jLIconoAutos.setBounds(-2, 0, 50, 50);

        jPBotonAutos.add(jPIconoAutos);
        jPIconoAutos.setBounds(0, 0, 50, 50);

        jLAutos.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAutos.setText(" Autos");
        jLAutos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAutos.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAutosMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAutosMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAutosMouseExited(evt);
            }
        });
        jPBotonAutos.add(jLAutos);
        jLAutos.setBounds(50, 0, 200, 50);

        jPBarraLAteral.add(jPBotonAutos);
        jPBotonAutos.setBounds(0, 360, 250, 50);

        jPBotonGTF.setBackground(new java.awt.Color(220, 220, 220));
        jPBotonGTF.setMaximumSize(new java.awt.Dimension(250, 50));
        jPBotonGTF.setMinimumSize(new java.awt.Dimension(250, 50));
        jPBotonGTF.setLayout(null);

        jPIGenerarTF.setBackground(new java.awt.Color(255, 255, 255));
        jPIGenerarTF.setMaximumSize(new java.awt.Dimension(50, 50));
        jPIGenerarTF.setMinimumSize(new java.awt.Dimension(50, 50));
        jPIGenerarTF.setLayout(null);

        jLIconoTF.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIconoTF.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Reporte.png"))); // NOI18N
        jPIGenerarTF.add(jLIconoTF);
        jLIconoTF.setBounds(2, 0, 40, 50);

        jPBotonGTF.add(jPIGenerarTF);
        jPIGenerarTF.setBounds(0, 0, 50, 50);

        jLGenerarTF.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLGenerarTF.setText(" Generar ticket/factura");
        jLGenerarTF.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLGenerarTF.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLGenerarTFMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLGenerarTFMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLGenerarTFMouseExited(evt);
            }
        });
        jPBotonGTF.add(jLGenerarTF);
        jLGenerarTF.setBounds(50, 0, 200, 50);

        jPBarraLAteral.add(jPBotonGTF);
        jPBotonGTF.setBounds(0, 430, 250, 50);

        jPBotonSalir.setBackground(new java.awt.Color(220, 220, 220));
        jPBotonSalir.setMaximumSize(new java.awt.Dimension(125, 50));
        jPBotonSalir.setMinimumSize(new java.awt.Dimension(125, 50));
        jPBotonSalir.setPreferredSize(new java.awt.Dimension(125, 50));
        jPBotonSalir.setLayout(new java.awt.BorderLayout());

        jLSalir.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLSalir.setText("         Salir");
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
        jPBotonSalir.setBounds(60, 580, 125, 50);

        jPFondoPA.add(jPBarraLAteral);
        jPBarraLAteral.setBounds(0, 0, 250, 700);

        jTPPantallaEmpleado.setMaximumSize(new java.awt.Dimension(750, 740));

        jPPrincipal.setBackground(new java.awt.Color(255, 255, 255));
        jPPrincipal.setMaximumSize(new java.awt.Dimension(750, 705));
        jPPrincipal.setMinimumSize(new java.awt.Dimension(750, 705));
        jPPrincipal.setLayout(null);

        panelRPE.setBackground(new java.awt.Color(220, 220, 220));
        panelRPE.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPE.setRoundBottomLeft(50);
        panelRPE.setRoundBottomRight(50);
        panelRPE.setRoundTopLeft(50);
        panelRPE.setRoundTopRight(50);
        panelRPE.setLayout(new java.awt.BorderLayout());

        jLPE.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPE.setText("                  Pantalla empleado");
        panelRPE.add(jLPE, java.awt.BorderLayout.CENTER);

        jPPrincipal.add(panelRPE);
        panelRPE.setBounds(55, 49, 680, 100);

        panelRB.setBackground(new java.awt.Color(220, 220, 220));
        panelRB.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRB.setRoundBottomLeft(50);
        panelRB.setRoundBottomRight(50);
        panelRB.setRoundTopLeft(50);
        panelRB.setRoundTopRight(50);
        panelRB.setLayout(new java.awt.BorderLayout());

        jLB.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLB.setText("                       Bienvenid@");
        panelRB.add(jLB, java.awt.BorderLayout.CENTER);

        jPPrincipal.add(panelRB);
        panelRB.setBounds(55, 570, 680, 100);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/IconoEmpresa.png"))); // NOI18N
        jPPrincipal.add(jLabel1);
        jLabel1.setBounds(220, 200, 350, 350);

        jTPPantallaEmpleado.addTab("tab1", jPPrincipal);

        jPAutos.setBackground(new java.awt.Color(255, 255, 255));
        jPAutos.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPAutos.setMaximumSize(new java.awt.Dimension(750, 705));
        jPAutos.setMinimumSize(new java.awt.Dimension(750, 705));
        jPAutos.setLayout(null);

        panelRGAutos.setBackground(new java.awt.Color(220, 220, 220));
        panelRGAutos.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRGAutos.setRoundBottomLeft(50);
        panelRGAutos.setRoundBottomRight(50);
        panelRGAutos.setRoundTopLeft(50);
        panelRGAutos.setRoundTopRight(50);
        panelRGAutos.setLayout(new java.awt.BorderLayout());

        jLPA.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA.setText("                            Autos");
        panelRGAutos.add(jLPA, java.awt.BorderLayout.CENTER);

        jPAutos.add(panelRGAutos);
        panelRGAutos.setBounds(55, 49, 680, 100);

        panelRBAA.setBackground(new java.awt.Color(220, 220, 220));
        panelRBAA.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBAA.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBAA.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBAA.setLayout(null);

        jLAVA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLAVA.setText("       Ver autos");
        jLAVA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAVA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAVAMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAVAMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAVAMouseExited(evt);
            }
        });
        panelRBAA.add(jLAVA);
        jLAVA.setBounds(0, 126, 150, 24);

        jLIAVA.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIAVA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIAVA.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/VerAutos.png"))); // NOI18N
        jLIAVA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIAVA.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIAVAMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIAVAMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIAVAMouseExited(evt);
            }
        });
        panelRBAA.add(jLIAVA);
        jLIAVA.setBounds(0, 0, 150, 126);

        jPAutos.add(panelRBAA);
        panelRBAA.setBounds(180, 410, 150, 150);

        panelRBAE.setBackground(new java.awt.Color(220, 220, 220));
        panelRBAE.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBAE.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBAE.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBAE.setLayout(null);

        jLAE.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        jLAE.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLAE.setText("Modificar");
        jLAE.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLAE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLAEMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLAEMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLAEMouseExited(evt);
            }
        });
        panelRBAE.add(jLAE);
        jLAE.setBounds(0, 129, 150, 21);

        jLIAE.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLIAE.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLIAE.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/ActualizarAuto.png"))); // NOI18N
        jLIAE.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLIAE.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLIAEMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLIAEMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLIAEMouseExited(evt);
            }
        });
        panelRBAE.add(jLIAE);
        jLIAE.setBounds(0, 0, 150, 129);

        jPAutos.add(panelRBAE);
        panelRBAE.setBounds(430, 410, 150, 150);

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
        jLabel7.setText("      Selecciona una opción");
        panelRSOA.add(jLabel7, java.awt.BorderLayout.CENTER);

        jPAutos.add(panelRSOA);
        panelRSOA.setBounds(220, 260, 350, 35);

        jTPPantallaEmpleado.addTab("tab1", jPAutos);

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
        jLPM.setText("Pantalla generar ticket/factura");
        panelRPM.add(jLPM, java.awt.BorderLayout.CENTER);

        jPGenerar.add(panelRPM);
        panelRPM.setBounds(55, 49, 680, 100);

        jCBGenerarTF.setBackground(new java.awt.Color(204, 204, 204));
        jCBGenerarTF.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jCBGenerarTF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una factura" }));
        jCBGenerarTF.setBorder(null);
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
        jScrollPane5.setBounds(55, 260, 680, 330);

        pRBotonAceptarC1.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarC1.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarC1.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarC1.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarC1.setRoundBottomLeft(10);
        pRBotonAceptarC1.setRoundBottomRight(10);
        pRBotonAceptarC1.setRoundTopLeft(10);
        pRBotonAceptarC1.setRoundTopRight(10);
        pRBotonAceptarC1.setLayout(new java.awt.BorderLayout());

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
        pRBotonAceptarC1.add(jLAceptarAE6, java.awt.BorderLayout.CENTER);

        jPGenerar.add(pRBotonAceptarC1);
        pRBotonAceptarC1.setBounds(55, 620, 100, 40);

        pRBotonAceptarC2.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarC2.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarC2.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarC2.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarC2.setRoundBottomLeft(10);
        pRBotonAceptarC2.setRoundBottomRight(10);
        pRBotonAceptarC2.setRoundTopLeft(10);
        pRBotonAceptarC2.setRoundTopRight(10);
        pRBotonAceptarC2.setLayout(new java.awt.BorderLayout());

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
        pRBotonAceptarC2.add(jLAceptarAE7, java.awt.BorderLayout.CENTER);

        jPGenerar.add(pRBotonAceptarC2);
        pRBotonAceptarC2.setBounds(635, 630, 100, 40);

        jTPPantallaEmpleado.addTab("tab1", jPGenerar);

        jPCuenta.setBackground(new java.awt.Color(255, 255, 255));
        jPCuenta.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPCuenta.setMaximumSize(new java.awt.Dimension(750, 705));
        jPCuenta.setMinimumSize(new java.awt.Dimension(750, 705));
        jPCuenta.setLayout(null);

        panelRGMiCuenta.setBackground(new java.awt.Color(220, 220, 220));
        panelRGMiCuenta.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRGMiCuenta.setRoundBottomLeft(50);
        panelRGMiCuenta.setRoundBottomRight(50);
        panelRGMiCuenta.setRoundTopLeft(50);
        panelRGMiCuenta.setRoundTopRight(50);
        panelRGMiCuenta.setLayout(new java.awt.BorderLayout());

        jLPA1.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA1.setText("                          Mi cuenta");
        panelRGMiCuenta.add(jLPA1, java.awt.BorderLayout.CENTER);

        jPCuenta.add(panelRGMiCuenta);
        panelRGMiCuenta.setBounds(55, 49, 680, 100);

        panelRBVI.setBackground(new java.awt.Color(220, 220, 220));
        panelRBVI.setMaximumSize(new java.awt.Dimension(150, 150));
        panelRBVI.setMinimumSize(new java.awt.Dimension(150, 150));
        panelRBVI.setPreferredSize(new java.awt.Dimension(125, 125));
        panelRBVI.setLayout(null);

        jLVIC.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLVIC.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLVIC.setText("Modificar cuenta");
        jLVIC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLVIC.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                jLVICMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jLVICMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jLVICMouseExited(evt);
            }
        });
        panelRBVI.add(jLVIC);
        jLVIC.setBounds(0, 176, 200, 24);

        jPCuenta.add(panelRBVI);
        panelRBVI.setBounds(280, 390, 200, 200);

        panelRSOMC.setBackground(new java.awt.Color(237, 41, 57));
        panelRSOMC.setMaximumSize(new java.awt.Dimension(350, 35));
        panelRSOMC.setMinimumSize(new java.awt.Dimension(350, 35));
        panelRSOMC.setPreferredSize(new java.awt.Dimension(350, 35));
        panelRSOMC.setRoundBottomLeft(15);
        panelRSOMC.setRoundBottomRight(15);
        panelRSOMC.setRoundTopLeft(15);
        panelRSOMC.setRoundTopRight(15);
        panelRSOMC.setLayout(new java.awt.BorderLayout());

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("      Selecciona una opción");
        panelRSOMC.add(jLabel8, java.awt.BorderLayout.CENTER);

        jPCuenta.add(panelRSOMC);
        panelRSOMC.setBounds(220, 260, 350, 35);

        jTPPantallaEmpleado.addTab("tab1", jPCuenta);

        jPConsultarAutos.setBackground(new java.awt.Color(255, 255, 255));
        jPConsultarAutos.setMaximumSize(new java.awt.Dimension(750, 705));
        jPConsultarAutos.setMinimumSize(new java.awt.Dimension(750, 705));
        jPConsultarAutos.setLayout(null);

        panelRPB2.setBackground(new java.awt.Color(220, 220, 220));
        panelRPB2.setMaximumSize(new java.awt.Dimension(680, 100));
        panelRPB2.setRoundBottomLeft(50);
        panelRPB2.setRoundBottomRight(50);
        panelRPB2.setRoundTopLeft(50);
        panelRPB2.setRoundTopRight(50);
        panelRPB2.setLayout(new java.awt.BorderLayout());

        jLPA4.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLPA4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLPA4.setText("Consultar autos");
        panelRPB2.add(jLPA4, java.awt.BorderLayout.CENTER);

        jPConsultarAutos.add(panelRPB2);
        panelRPB2.setBounds(55, 49, 680, 100);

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

        jPConsultarAutos.add(jScrollPane3);
        jScrollPane3.setBounds(55, 170, 680, 490);

        jTPPantallaEmpleado.addTab("tab1", jPConsultarAutos);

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
        jLPAAE5.setText("                    Modificar auto");
        panelRPAAE7.add(jLPAAE5, java.awt.BorderLayout.CENTER);

        jPModificarAutos.add(panelRPAAE7);
        panelRPAAE7.setBounds(55, 49, 680, 100);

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
        panelRound36.setBounds(55, 260, 680, 40);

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
        panelRound37.setBounds(55, 310, 680, 40);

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
        panelRound38.setBounds(55, 360, 680, 40);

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
        panelRound39.setBounds(55, 410, 680, 40);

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
        panelRound43.setBounds(55, 210, 680, 40);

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
        jLEstadoMA.setBounds(10, 0, 110, 40);

        jCBEstadoMA.setBackground(new java.awt.Color(220, 220, 220));
        jCBEstadoMA.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jCBEstadoMA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona una opción", "En revisión", "En reparación", "Reparado", "Entregado" }));
        jCBEstadoMA.setBorder(null);
        jCBEstadoMA.setMaximumSize(new java.awt.Dimension(500, 50));
        jCBEstadoMA.setMinimumSize(new java.awt.Dimension(500, 50));
        jCBEstadoMA.setPreferredSize(new java.awt.Dimension(500, 50));
        panelRound44.add(jCBEstadoMA);
        jCBEstadoMA.setBounds(170, 0, 500, 40);

        jPModificarAutos.add(panelRound44);
        panelRound44.setBounds(55, 560, 680, 40);

        pRBotonAceptarAA2.setBackground(new java.awt.Color(220, 220, 220));
        pRBotonAceptarAA2.setMaximumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAA2.setMinimumSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAA2.setPreferredSize(new java.awt.Dimension(100, 40));
        pRBotonAceptarAA2.setRoundBottomLeft(10);
        pRBotonAceptarAA2.setRoundBottomRight(10);
        pRBotonAceptarAA2.setRoundTopLeft(10);
        pRBotonAceptarAA2.setRoundTopRight(10);
        pRBotonAceptarAA2.setLayout(new java.awt.BorderLayout());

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
        pRBotonAceptarAA2.add(jLAceptarAA2, java.awt.BorderLayout.CENTER);

        jPModificarAutos.add(pRBotonAceptarAA2);
        pRBotonAceptarAA2.setBounds(635, 630, 100, 40);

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
        panelRound65.setBounds(55, 460, 680, 40);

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
        panelRound41.setBounds(55, 510, 680, 40);

        jTPPantallaEmpleado.addTab("tab1", jPModificarAutos);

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

        jTPPantallaEmpleado.addTab("tab1", jPBase);

        jPFondoPA.add(jTPPantallaEmpleado);
        jTPPantallaEmpleado.setBounds(230, -40, 790, 750);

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

    private void jLAutosMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAutosMouseEntered
    {//GEN-HEADEREND:event_jLAutosMouseEntered
        GrisOpaco(jPBotonAutos);
    }//GEN-LAST:event_jLAutosMouseEntered

    private void jLSalirMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLSalirMouseEntered
    {//GEN-HEADEREND:event_jLSalirMouseEntered
        GrisOpaco(jPBotonSalir);
    }//GEN-LAST:event_jLSalirMouseEntered

    private void jLAutosMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAutosMouseExited
    {//GEN-HEADEREND:event_jLAutosMouseExited
        Gris(jPBotonAutos);
    }//GEN-LAST:event_jLAutosMouseExited

    private void jLSalirMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLSalirMouseExited
    {//GEN-HEADEREND:event_jLSalirMouseExited
        Gris(jPBotonSalir);
    }//GEN-LAST:event_jLSalirMouseExited

    private void jLAVAMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAVAMouseClicked
    {//GEN-HEADEREND:event_jLAVAMouseClicked
        jTPPantallaEmpleado.setSelectedIndex(4);
        cargarAutosEnTabla(jTConsultarA, obtenerIDEmpleado());
    }//GEN-LAST:event_jLAVAMouseClicked

    private void jLAVAMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAVAMouseEntered
    {//GEN-HEADEREND:event_jLAVAMouseEntered
        GrisOpaco(panelRBAA);
    }//GEN-LAST:event_jLAVAMouseEntered

    private void jLAVAMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAVAMouseExited
    {//GEN-HEADEREND:event_jLAVAMouseExited
        Gris(panelRBAA);
    }//GEN-LAST:event_jLAVAMouseExited

    private void jLIAVAMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIAVAMouseEntered
    {//GEN-HEADEREND:event_jLIAVAMouseEntered
        GrisOpaco(panelRBAA);
    }//GEN-LAST:event_jLIAVAMouseEntered

    private void jLIAVAMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIAVAMouseExited
    {//GEN-HEADEREND:event_jLIAVAMouseExited
        Gris(panelRBAA);
    }//GEN-LAST:event_jLIAVAMouseExited

    private void jLAEMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAEMouseEntered
    {//GEN-HEADEREND:event_jLAEMouseEntered
        GrisOpaco(panelRBAE);
    }//GEN-LAST:event_jLAEMouseEntered

    private void jLAEMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAEMouseExited
    {//GEN-HEADEREND:event_jLAEMouseExited
        Gris(panelRBAE);
    }//GEN-LAST:event_jLAEMouseExited

    private void jLIAEMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIAEMouseEntered
    {//GEN-HEADEREND:event_jLIAEMouseEntered
        GrisOpaco(panelRBAE);
    }//GEN-LAST:event_jLIAEMouseEntered

    private void jLIAEMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIAEMouseExited
    {//GEN-HEADEREND:event_jLIAEMouseExited
        Gris(panelRBAE);
    }//GEN-LAST:event_jLIAEMouseExited

    private void jLAutosMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAutosMouseClicked
    {//GEN-HEADEREND:event_jLAutosMouseClicked
        jTPPantallaEmpleado.setSelectedIndex(1);
    }//GEN-LAST:event_jLAutosMouseClicked

    private void jLVICMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLVICMouseClicked
    {//GEN-HEADEREND:event_jLVICMouseClicked
        jTPPantallaEmpleado.setSelectedIndex(6);
    }//GEN-LAST:event_jLVICMouseClicked

    private void jLVICMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLVICMouseEntered
    {//GEN-HEADEREND:event_jLVICMouseEntered
        GrisOpaco(panelRBVI);
    }//GEN-LAST:event_jLVICMouseEntered

    private void jLVICMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLVICMouseExited
    {//GEN-HEADEREND:event_jLVICMouseExited
        Gris(panelRBVI);
    }//GEN-LAST:event_jLVICMouseExited

    private void jLSalirMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLSalirMouseClicked
    {//GEN-HEADEREND:event_jLSalirMouseClicked
        if (MensajePregunta("¿Desea salir?") == 0)
        {
            this.dispose();
            new Sesion().setVisible(true);
        }
    }//GEN-LAST:event_jLSalirMouseClicked

    private void jLInicioMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLInicioMouseClicked
    {//GEN-HEADEREND:event_jLInicioMouseClicked
        jTPPantallaEmpleado.setSelectedIndex(0);
    }//GEN-LAST:event_jLInicioMouseClicked

    private void jLInicioMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLInicioMouseEntered
    {//GEN-HEADEREND:event_jLInicioMouseEntered
        GrisOpaco(jPBPantallaInicial);
    }//GEN-LAST:event_jLInicioMouseEntered

    private void jLInicioMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLInicioMouseExited
    {//GEN-HEADEREND:event_jLInicioMouseExited
        Gris(jPBPantallaInicial);
    }//GEN-LAST:event_jLInicioMouseExited

    private void jLGenerarTFMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGenerarTFMouseClicked
    {//GEN-HEADEREND:event_jLGenerarTFMouseClicked
        jTPPantallaEmpleado.setSelectedIndex(2);
        FacturaDAO.cargarFacturasEnComboBoxSoloID(jCBGenerarTF);
        cargarFacturasEnTabla(jTGenerarTF);
    }//GEN-LAST:event_jLGenerarTFMouseClicked

    private void jLGenerarTFMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGenerarTFMouseEntered
    {//GEN-HEADEREND:event_jLGenerarTFMouseEntered
        GrisOpaco(jPBotonGTF);
    }//GEN-LAST:event_jLGenerarTFMouseEntered

    private void jLGenerarTFMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLGenerarTFMouseExited
    {//GEN-HEADEREND:event_jLGenerarTFMouseExited
        Gris(jPBotonGTF);
    }//GEN-LAST:event_jLGenerarTFMouseExited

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
        // TODO add your handling code here:
    }//GEN-LAST:event_jLAceptarAE6MouseEntered

    private void jLAceptarAE6MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE6MouseExited
    {//GEN-HEADEREND:event_jLAceptarAE6MouseExited
        // TODO add your handling code here:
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
        // TODO add your handling code here:
    }//GEN-LAST:event_jLAceptarAE7MouseEntered

    private void jLAceptarAE7MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAE7MouseExited
    {//GEN-HEADEREND:event_jLAceptarAE7MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_jLAceptarAE7MouseExited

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
        ponerFocoJCB(jCBProblemaMA);
    }//GEN-LAST:event_jTFPlacaMAActionPerformed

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
                    // Llenar campos de texto
                    jTFMarcaMA.setText(auto.getMarca());
                    jTFModeloMA.setText(auto.getModelo());
                    jTFAnioMA.setText(Integer.toString(auto.getAnio()));
                    jTFPlacaMA.setText(auto.getPlaca());

                    panelRound36.setVisible(true);
                    panelRound37.setVisible(true);
                    panelRound38.setVisible(true);
                    panelRound39.setVisible(true);
                    panelRound65.setVisible(true);
                    panelRound41.setVisible(true);
                    panelRound44.setVisible(true);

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
        }
    }//GEN-LAST:event_jCBCAutosMAActionPerformed

    private void jLAceptarAA2MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA2MouseClicked
    {//GEN-HEADEREND:event_jLAceptarAA2MouseClicked
        if (jCBCAutosMA.getSelectedIndex() != 0 && verificarCampo(jTFAnioMA) && verificarCampo(jTFModeloMA)
                && verificarCampo(jTFAnioMA) && verificarCampo(jTFPlacaMA) && verificarCampo(jTFOtroMA))
        {
            try
            {

                if (jCBProblemaMA.getSelectedIndex() != jCBProblemaMA.getItemCount() - 1 && jCBProblemaMA.getSelectedIndex() != 0)
                {
                    String problema = jCBProblemaMA.getSelectedItem().toString();
                    int iD = extraerIdAuto(jCBCAutosMA.getSelectedItem().toString());
                    Auto auto = AutoDAO.obtenerPorId(iD);
                    AutoDAO.actualizarAutoPorID(iD, new Auto(iD, jTFMarcaMA.getText(), jTFModeloMA.getText(),
                            Integer.parseInt(jTFAnioMA.getText()), jTFPlacaMA.getText(), problema, jCBEstadoMA.getSelectedItem().toString(),
                            auto.getIdCliente(), auto.getIdEmpleado()));

                    int dias = ProblemasTaller.calcularTiempoEstimado(jCBProblemaMA.getSelectedItem().toString(), auto.getIdEmpleado());
                    double precio = ProblemasTaller.calcularPrecioEstimado(jCBProblemaMA.getSelectedItem().toString(), auto.getIdEmpleado());
                    mensajes.MensajeInformacion("Auto actualizado");
                    mensajes.MensajeInformacion("Tiempo estimado en base al problema: " + dias + " dias, y un precio estimado de: " + precio + " pesos mexicanos");

                    jCBProblemaMA.setSelectedIndex(0);
                    jCBEstadoMA.setSelectedIndex(0);

                    panelRound36.setVisible(false);
                    panelRound37.setVisible(false);
                    panelRound38.setVisible(false);
                    panelRound39.setVisible(false);
                    panelRound65.setVisible(false);
                    panelRound41.setVisible(false);
                    panelRound44.setVisible(false);
                    AutoDAO.cargarAutosEnComboBoxIdEmpleado(jCBCAutosMA);

                } else
                {
                    int iD = extraerIdAuto(jCBCAutosMA.getSelectedItem().toString());
                    Auto auto = AutoDAO.obtenerPorId(iD);
                    AutoDAO.actualizarAutoPorID(iD, new Auto(iD, jTFMarcaMA.getText(), jTFModeloMA.getText(),
                            Integer.parseInt(jTFAnioMA.getText()), jTFPlacaMA.getText(), jTFOtroMA.getText(), jCBEstadoMA.getSelectedItem().toString(),
                            auto.getIdCliente(), auto.getIdEmpleado()));
                    mensajes.MensajeInformacion("Auto actualizado");
                    mensajes.MensajeInformacion("No se puede calcular el tiempo estimado ni el precio estimado");

                    jCBProblemaMA.setSelectedIndex(0);
                    jCBEstadoMA.setSelectedIndex(0);

                    panelRound36.setVisible(false);
                    panelRound37.setVisible(false);
                    panelRound38.setVisible(false);
                    panelRound39.setVisible(false);
                    panelRound65.setVisible(false);
                    panelRound41.setVisible(false);
                    panelRound44.setVisible(false);
                    AutoDAO.cargarAutosEnComboBoxIdEmpleado(jCBCAutosMA);
                }
            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jLAceptarAA2MouseClicked

    private void jLAceptarAA2MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA2MouseEntered
    {//GEN-HEADEREND:event_jLAceptarAA2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_jLAceptarAA2MouseEntered

    private void jLAceptarAA2MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAceptarAA2MouseExited
    {//GEN-HEADEREND:event_jLAceptarAA2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_jLAceptarAA2MouseExited

    private void jLIAVAMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIAVAMouseClicked
    {//GEN-HEADEREND:event_jLIAVAMouseClicked
        jTPPantallaEmpleado.setSelectedIndex(4);
        cargarAutosEnTabla(jTConsultarA, obtenerIDEmpleado());
    }//GEN-LAST:event_jLIAVAMouseClicked

    private void jLIAEMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLIAEMouseClicked
    {//GEN-HEADEREND:event_jLIAEMouseClicked
        jTPPantallaEmpleado.setSelectedIndex(5);
        AutoDAO.cargarAutosEnComboBoxIdEmpleado(jCBCAutosMA);
        jTFTextoPordefecto(jTFMarcaMA);
        jTFTextoPordefecto(jTFModeloMA);
        jTFTextoPordefecto(jTFAnioMA);
        jTFTextoPordefecto(jTFPlacaMA);
        jTFTextoPordefecto(jTFOtroMA);

        jCBProblemaMA.setSelectedIndex(0);
        jCBEstadoMA.setSelectedIndex(0);

        panelRound36.setVisible(false);
        panelRound37.setVisible(false);
        panelRound38.setVisible(false);
        panelRound39.setVisible(false);
        panelRound65.setVisible(false);
        panelRound41.setVisible(false);
        panelRound44.setVisible(false);
    }//GEN-LAST:event_jLIAEMouseClicked

    private void jLAEMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jLAEMouseClicked
    {//GEN-HEADEREND:event_jLAEMouseClicked
        jTPPantallaEmpleado.setSelectedIndex(5);
        AutoDAO.cargarAutosEnComboBoxIdEmpleado(jCBCAutosMA);
        jTFTextoPordefecto(jTFMarcaMA);
        jTFTextoPordefecto(jTFModeloMA);
        jTFTextoPordefecto(jTFAnioMA);
        jTFTextoPordefecto(jTFPlacaMA);
        jTFTextoPordefecto(jTFOtroMA);

        jCBProblemaMA.setSelectedIndex(0);
        jCBEstadoMA.setSelectedIndex(0);

        panelRound36.setVisible(false);
        panelRound37.setVisible(false);
        panelRound38.setVisible(false);
        panelRound39.setVisible(false);
        panelRound65.setVisible(false);
        panelRound41.setVisible(false);
        panelRound44.setVisible(false);
    }//GEN-LAST:event_jLAEMouseClicked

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

    private void jTFOtroMAMousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jTFOtroMAMousePressed
    {//GEN-HEADEREND:event_jTFOtroMAMousePressed
        vaciarCampo(jTFOtroMA);
    }//GEN-LAST:event_jTFOtroMAMousePressed

    private void jTFOtroMAActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jTFOtroMAActionPerformed
    {//GEN-HEADEREND:event_jTFOtroMAActionPerformed
        ponerFocoJCB(jCBEstadoMA);
    }//GEN-LAST:event_jTFOtroMAActionPerformed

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

    private void jTFPlacaMAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFPlacaMAKeyTyped
    {//GEN-HEADEREND:event_jTFPlacaMAKeyTyped
        jTFPlaca(evt);
    }//GEN-LAST:event_jTFPlacaMAKeyTyped

    private void jTFOtroMAKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_jTFOtroMAKeyTyped
    {//GEN-HEADEREND:event_jTFOtroMAKeyTyped
        jTFProblema(evt);
    }//GEN-LAST:event_jTFOtroMAKeyTyped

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
            java.util.logging.Logger.getLogger(PantallaEmpleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex)
        {
            java.util.logging.Logger.getLogger(PantallaEmpleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex)
        {
            java.util.logging.Logger.getLogger(PantallaEmpleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex)
        {
            java.util.logging.Logger.getLogger(PantallaEmpleado.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                new PantallaEmpleado().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> jCBCAutosMA;
    private javax.swing.JComboBox<String> jCBEstadoMA;
    private javax.swing.JComboBox<String> jCBGenerarTF;
    private javax.swing.JComboBox<String> jCBProblemaMA;
    private javax.swing.JLabel jLAE;
    private javax.swing.JLabel jLAVA;
    private javax.swing.JLabel jLAceptarAA2;
    private javax.swing.JLabel jLAceptarAE6;
    private javax.swing.JLabel jLAceptarAE7;
    private javax.swing.JLabel jLAnioMA;
    private javax.swing.JLabel jLAutos;
    private javax.swing.JLabel jLAutosMA;
    private javax.swing.JLabel jLB;
    private javax.swing.JLabel jLEstadoMA;
    private javax.swing.JLabel jLGenerarTF;
    private javax.swing.JLabel jLIAE;
    private javax.swing.JLabel jLIAVA;
    private javax.swing.JLabel jLIconoAutos;
    private javax.swing.JLabel jLIconoI;
    private javax.swing.JLabel jLIconoTF;
    private javax.swing.JLabel jLInicio;
    private javax.swing.JLabel jLMarcaMA;
    private javax.swing.JLabel jLModeloMA;
    private javax.swing.JLabel jLOtroMA;
    private javax.swing.JLabel jLPA;
    private javax.swing.JLabel jLPA1;
    private javax.swing.JLabel jLPA2;
    private javax.swing.JLabel jLPA4;
    private javax.swing.JLabel jLPAAE5;
    private javax.swing.JLabel jLPE;
    private javax.swing.JLabel jLPM;
    private javax.swing.JLabel jLPlacaMA;
    private javax.swing.JLabel jLProblemaMA;
    private javax.swing.JLabel jLSalir;
    private javax.swing.JLabel jLVIC;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPAutos;
    private javax.swing.JPanel jPBPantallaInicial;
    private javax.swing.JPanel jPBarraLAteral;
    private javax.swing.JPanel jPBase;
    private javax.swing.JPanel jPBotonAutos;
    private javax.swing.JPanel jPBotonGTF;
    private javax.swing.JPanel jPBotonSalir;
    private javax.swing.JPanel jPConsultarAutos;
    private javax.swing.JPanel jPCuenta;
    private javax.swing.JPanel jPFondoPA;
    private javax.swing.JPanel jPGenerar;
    private javax.swing.JPanel jPIGenerarTF;
    private javax.swing.JPanel jPIInicio;
    private javax.swing.JPanel jPIconoAutos;
    private javax.swing.JPanel jPIconoTaller;
    private javax.swing.JPanel jPModificarAutos;
    private javax.swing.JPanel jPPrincipal;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTConsultarA;
    private javax.swing.JTextField jTFAnioMA;
    private javax.swing.JTextField jTFMarcaMA;
    private javax.swing.JTextField jTFModeloMA;
    private javax.swing.JTextField jTFOtroMA;
    private javax.swing.JTextField jTFPlacaMA;
    private javax.swing.JTable jTGenerarTF;
    private javax.swing.JTabbedPane jTPPantallaEmpleado;
    private librerias.PanelRound pRBotonAceptarAA2;
    private librerias.PanelRound pRBotonAceptarC1;
    private librerias.PanelRound pRBotonAceptarC2;
    private librerias.PanelRound panelRB;
    private librerias.PanelRound panelRBAA;
    private librerias.PanelRound panelRBAE;
    private librerias.PanelRound panelRBVI;
    private librerias.PanelRound panelRGAutos;
    private librerias.PanelRound panelRGMiCuenta;
    private librerias.PanelRound panelRIconoTaller;
    private librerias.PanelRound panelRPAAE7;
    private librerias.PanelRound panelRPB;
    private librerias.PanelRound panelRPB2;
    private librerias.PanelRound panelRPE;
    private librerias.PanelRound panelRPM;
    private librerias.PanelRound panelRSOA;
    private librerias.PanelRound panelRSOMC;
    private librerias.PanelRound panelRound36;
    private librerias.PanelRound panelRound37;
    private librerias.PanelRound panelRound38;
    private librerias.PanelRound panelRound39;
    private librerias.PanelRound panelRound41;
    private librerias.PanelRound panelRound43;
    private librerias.PanelRound panelRound44;
    private librerias.PanelRound panelRound65;
    // End of variables declaration//GEN-END:variables
}
