/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasesdao;

import clasesbd.Empleado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import mysql.MySQLConnection;

public class EmpleadoDAO
{

    private static final String TABLA = "empleados";

    public EmpleadoDAO()
    {
    }

    // Operación CREATE (Insertar)
    public static boolean insertarEmpleado(Empleado empleado)
    {
        String sql = "INSERT INTO " + TABLA + " (nombre, apellidos, usuario, contrasenia, puesto, telefono, estado, sueldo) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {

            stmt.setString(1, empleado.getNombre());
            stmt.setString(2, empleado.getApellidos());
            stmt.setString(3, empleado.getUsuario());
            stmt.setString(4, empleado.getContrasenia());
            stmt.setString(5, empleado.getPuesto());
            stmt.setString(6, empleado.getTelefono());
            stmt.setString(7, empleado.getEstado());
            stmt.setDouble(8, empleado.getSueldo());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas > 0)
            {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys())
                {
                    if (generatedKeys.next())
                    {
                        empleado.setIdEmpleado(generatedKeys.getInt(1));
                        return true;
                    }
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al insertar empleado: " + ex.getMessage());
        }
        return false;
    }

    // Operación READ (Obtener por ID)
    public static Empleado obtenerPorId(int id)
    {
        String sql = "SELECT * FROM " + TABLA + " WHERE idEmpleado = ?";
        Empleado empleado = null;

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    empleado = new Empleado(
                            rs.getInt("idEmpleado"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("usuario"),
                            rs.getString("contrasenia"),
                            rs.getString("puesto"),
                            rs.getString("telefono"),
                            rs.getString("estado"),
                            rs.getDouble("sueldo")
                    );
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener empleado: " + ex.getMessage());
        }
        return empleado;
    }

    // Operación READ (Obtener todos)
    public static List<Empleado> obtenerTodos()
    {
        List<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLA;

        try (Connection conn = MySQLConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql))
        {

            while (rs.next())
            {
                Empleado emp = new Empleado(
                        rs.getInt("idEmpleado"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("usuario"),
                        rs.getString("contrasenia"),
                        rs.getString("puesto"),
                        rs.getString("telefono"),
                        rs.getString("estado"),
                        rs.getDouble("sueldo")
                );
                empleados.add(emp);
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener empleados: " + ex.getMessage());
        }
        return empleados;
    }

    // Operación UPDATE (Actualizar)
    public static boolean actualizarEmpleado(Empleado empleado)
    {
        String sql = "UPDATE " + TABLA + " SET nombre = ?, apellidos = ?, usuario = ?, contrasenia = ?, puesto = ?, telefono = ?, estado = ?, sueldo = ? WHERE idEmpleado = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, empleado.getNombre());
            stmt.setString(2, empleado.getApellidos());
            stmt.setString(3, empleado.getUsuario());
            stmt.setString(4, empleado.getContrasenia());
            stmt.setString(5, empleado.getPuesto());
            stmt.setString(6, empleado.getTelefono());
            stmt.setString(7, empleado.getEstado());
            stmt.setDouble(8, empleado.getSueldo());
            stmt.setInt(9, empleado.getIdEmpleado());

            return stmt.executeUpdate() > 0;
        } catch (SQLException ex)
        {
            System.err.println("Error al actualizar empleado: " + ex.getMessage());
        }
        return false;
    }

    // Nueva función para actualizar un empleado por ID
    public static boolean actualizarEmpleadoPorId(int id, Empleado empleado)
    {
        String sql = "UPDATE empleados SET nombre = ?, apellidos = ?, usuario = ?, contrasenia = ?, puesto = ?, telefono = ?, estado = ?, sueldo = ? WHERE idEmpleado = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, empleado.getNombre());
            stmt.setString(2, empleado.getApellidos());
            stmt.setString(3, empleado.getUsuario());
            stmt.setString(4, empleado.getContrasenia());
            stmt.setString(5, empleado.getPuesto());
            stmt.setString(6, empleado.getTelefono());
            stmt.setString(7, empleado.getEstado());
            stmt.setDouble(8, empleado.getSueldo());
            stmt.setInt(9, id); // Usamos el ID pasado como argumento

            return stmt.executeUpdate() > 0;

        } catch (SQLException ex)
        {
            System.err.println("Error al actualizar empleado: " + ex.getMessage());
            return false;
        }
    }

    // Operación DELETE (Eliminar)
    public static boolean eliminarEmpleado(int id)
    {
        String sql = "DELETE FROM " + TABLA + " WHERE idEmpleado = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException ex)
        {
            System.err.println("Error al eliminar empleado: " + ex.getMessage());
        }
        return false;
    }

    // Método adicional para login
    public static Empleado login(String usuario, String contrasenia)
    {
        String sql = "SELECT * FROM " + TABLA + " WHERE usuario = ? AND contrasenia = ?";
        Empleado empleado = null;

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, usuario);
            stmt.setString(2, contrasenia);

            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    empleado = new Empleado(
                            rs.getInt("idEmpleado"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("usuario"),
                            rs.getString("contrasenia"),
                            rs.getString("puesto"),
                            rs.getString("telefono"),
                            rs.getString("estado"),
                            rs.getDouble("sueldo")
                    );
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error en login: " + ex.getMessage());
        }
        return empleado;
    }

    // Método para verificar si usuario existe
    public static boolean existeUsuario(String usuario)
    {
        String sql = "SELECT COUNT(*) FROM " + TABLA + " WHERE usuario = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, usuario);
            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al verificar usuario: " + ex.getMessage());
        }
        return false;
    }

    public static Empleado verificarCredenciales(String usuario, String contrasenia)
    {
        String sql = "SELECT * FROM empleados WHERE usuario = ? AND contrasenia = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, usuario);
            stmt.setString(2, contrasenia);

            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    return new Empleado(
                            rs.getInt("idEmpleado"),
                            rs.getString("nombre"),
                            rs.getString("apellidos"),
                            rs.getString("usuario"),
                            rs.getString("contrasenia"),
                            rs.getString("puesto"),
                            rs.getString("telefono"),
                            rs.getString("estado"),
                            rs.getDouble("sueldo")
                    );
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al verificar empleado: " + ex.getMessage());
        }
        return null;
    }

    public static void cargarNombresEmpleadosEnComboBox(JComboBox<String> comboBox)
    {
        comboBox.removeAllItems();

        comboBox.addItem("Selecciona una opción");

        List<Empleado> empleados = obtenerTodos();
        for (Empleado empleado : empleados)
        {
            comboBox.addItem("Nombre: " + empleado.getNombre() + " Puesto: " + empleado.getPuesto() + " ID: " + empleado.getIdEmpleado());
        }
    }

    /**
     * Obtiene el número total de mecánicos activos en el taller
     *
     * @return Número de mecánicos disponibles, 0 si hay error o no hay
     * mecánicos
     */
    public static int contarMecanicos()
    {
        String sql = "SELECT COUNT(*) FROM " + TABLA + " WHERE puesto = 'Mecanico' AND estado = 'Activo'";

        try (Connection conn = MySQLConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql))
        {

            if (rs.next())
            {
                return rs.getInt(1);
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al contar mecánicos: " + ex.getMessage());
        }
        return 0;
    }

    /**
     * Versión alternativa que filtra por puesto (case insensitive) y estado
     * opcional
     *
     * @param estado Estado del empleado (null para no filtrar por estado)
     * @return Número de empleados con ese puesto
     */
    public static int contarMecanicosActivos(String puesto, String estado)
    {
        String sql = "SELECT COUNT(*) FROM " + TABLA + " WHERE LOWER(puesto) = LOWER(?)"
                + (estado != null ? " AND estado = ?" : "");

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, puesto);
            if (estado != null)
            {
                stmt.setString(2, estado);
            }

            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al contar empleados por puesto: " + ex.getMessage());
        }
        return 0;
    }

    /**
     * Cuenta el número de mecánicos con estado "Activo" en el sistema
     *
     * @return Número de mecánicos activos, 0 si no hay ninguno o ocurre un
     * error
     */
    public static int contarMecanicosActivos()
    {
        String sql = "SELECT COUNT(*) FROM " + TABLA + " WHERE puesto = 'Mecanico' AND estado = 'Activo'";

        try (Connection conn = MySQLConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql))
        {

            if (rs.next())
            {
                return rs.getInt(1);
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al contar mecánicos activos: " + ex.getMessage());
        }
        return 0;
    }
}
