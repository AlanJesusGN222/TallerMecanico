package clasesdao;

import clasesbd.Auto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import mysql.IdManager;
import mysql.MySQLConnection;

public class AutoDAO
{

    private static final String TABLA = "autos";

    public AutoDAO()
    {
    }

    // Operación CREATE (Insertar)
    public static boolean insertarAuto(Auto auto)
    {
        String sql = "INSERT INTO " + TABLA + " (marca, modelo, anio, placa, problema, estado, idCliente, idEmpleado) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {

            stmt.setString(1, auto.getMarca());
            stmt.setString(2, auto.getModelo());
            stmt.setInt(3, auto.getAnio());
            stmt.setString(4, auto.getPlaca());
            stmt.setString(5, auto.getProblema());
            stmt.setString(6, auto.getEstado());
            stmt.setInt(7, auto.getIdCliente());
            stmt.setInt(8, auto.getIdEmpleado());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas > 0)
            {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys())
                {
                    if (generatedKeys.next())
                    {
                        auto.setIdAuto(generatedKeys.getInt(1));
                        return true;
                    }
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al insertar auto: " + ex.getMessage());
        }
        return false;
    }

    // Operación READ (Obtener por ID)
    public static Auto obtenerPorId(int id)
    {
        String sql = "SELECT * FROM " + TABLA + " WHERE idAuto = ?";
        Auto auto = null;

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    auto = new Auto(
                            rs.getInt("idAuto"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("anio"),
                            rs.getString("placa"),
                            rs.getString("problema"),
                            rs.getString("estado"),
                            rs.getInt("idCliente"),
                            rs.getInt("idEmpleado")
                    );
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener auto: " + ex.getMessage());
        }
        return auto;
    }

    // Operación READ (Obtener todos)
    public static List<Auto> obtenerTodos()
    {
        List<Auto> autos = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLA;

        try (Connection conn = MySQLConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql))
        {

            while (rs.next())
            {
                Auto auto = new Auto(
                        rs.getInt("idAuto"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("anio"),
                        rs.getString("placa"),
                        rs.getString("problema"),
                        rs.getString("estado"),
                        rs.getInt("idCliente"),
                        rs.getInt("idEmpleado")
                );
                autos.add(auto);
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener autos: " + ex.getMessage());
        }
        return autos;
    }

    // Operación UPDATE (Actualizar)
    public static boolean actualizarAuto(Auto auto)
    {
        String sql = "UPDATE " + TABLA + " SET marca = ?, modelo = ?, anio = ?, placa = ?, problema = ?, estado = ?, idCliente = ?, idEmpleado = ? WHERE idAuto = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, auto.getMarca());
            stmt.setString(2, auto.getModelo());
            stmt.setInt(3, auto.getAnio());
            stmt.setString(4, auto.getPlaca());
            stmt.setString(5, auto.getProblema());
            stmt.setString(6, auto.getEstado());
            stmt.setInt(7, auto.getIdCliente());
            stmt.setInt(8, auto.getIdEmpleado());
            stmt.setInt(9, auto.getIdAuto());

            return stmt.executeUpdate() > 0;
        } catch (SQLException ex)
        {
            System.err.println("Error al actualizar auto: " + ex.getMessage());
        }
        return false;
    }

    public static boolean actualizarAutoPorID(int id, Auto auto)
    {
        String sql = "UPDATE autos SET marca = ?, modelo = ?, anio = ?, placa = ?, "
                + "problema = ?, estado = ?, idCliente = ?, idEmpleado = ? "
                + "WHERE idAuto = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, auto.getMarca());
            stmt.setString(2, auto.getModelo());
            stmt.setInt(3, auto.getAnio());
            stmt.setString(4, auto.getPlaca());
            stmt.setString(5, auto.getProblema());
            stmt.setString(6, auto.getEstado());
            stmt.setInt(7, auto.getIdCliente());
            stmt.setInt(8, auto.getIdEmpleado());
            stmt.setInt(9, id); // Usamos el ID pasado como argumento para WHERE

            return stmt.executeUpdate() > 0;

        } catch (SQLException ex)
        {
            System.err.println("Error al actualizar auto: " + ex.getMessage());
            return false;
        }
    }

    // Operación DELETE (Eliminar)
    public static boolean eliminarAuto(int id)
    {
        String sql = "DELETE FROM " + TABLA + " WHERE idAuto = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException ex)
        {
            System.err.println("Error al eliminar auto: " + ex.getMessage());
        }
        return false;
    }

    // Método para cargar autos en un JComboBox
    public static void cargarAutosEnComboBox(JComboBox<String> comboBox)
    {
        comboBox.removeAllItems();
        comboBox.addItem("Selecciona una opción");

        List<Auto> autos = obtenerTodos();
        for (Auto auto : autos)
        {
            comboBox.addItem("Placa: " + auto.getPlaca() + " ID Auto: " + auto.getIdAuto() + " ID Cliente: " + auto.getIdCliente());
        }
    }

    public static void cargarAutosEnComboBoxIdEmpleado(JComboBox<String> comboBox)
    {
        comboBox.removeAllItems();
        comboBox.addItem("Selecciona una opción");

        try
        {
            int idEmpleado = IdManager.obtenerIdEmpleado();
            List<Auto> autos = obtenerPorEmpleado(idEmpleado);
            for (Auto auto : autos)
            {
                comboBox.addItem("Placa: " + auto.getPlaca() + " ID Auto: " + auto.getIdAuto() + " ID Cliente: " + auto.getIdCliente());
            }
        } catch (Exception e)
        {
            System.out.println(e);
        }

    }

    // Método para obtener autos por cliente
    public static List<Auto> obtenerPorCliente(int idCliente)
    {
        List<Auto> autos = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLA + " WHERE idCliente = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, idCliente);
            try (ResultSet rs = stmt.executeQuery())
            {
                while (rs.next())
                {
                    Auto auto = new Auto(
                            rs.getInt("idAuto"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("anio"),
                            rs.getString("placa"),
                            rs.getString("problema"),
                            rs.getString("estado"),
                            rs.getInt("idCliente"),
                            rs.getInt("idEmpleado")
                    );
                    autos.add(auto);
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener autos por cliente: " + ex.getMessage());
        }
        return autos;
    }

    public static List<Auto> obtenerPorEmpleado(int idEmpleado)
    {
        List<Auto> autos = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLA + " WHERE idEmpleado = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, idEmpleado);
            try (ResultSet rs = stmt.executeQuery())
            {
                while (rs.next())
                {
                    Auto auto = new Auto(
                            rs.getInt("idAuto"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("anio"),
                            rs.getString("placa"),
                            rs.getString("problema"),
                            rs.getString("estado"),
                            rs.getInt("idCliente"),
                            rs.getInt("idEmpleado")
                    );
                    autos.add(auto);
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener autos por empleados: " + ex.getMessage());
        }
        return autos;
    }

    // Método para obtener autos por estado
    public static List<Auto> obtenerPorEstado(String estado)
    {
        List<Auto> autos = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLA + " WHERE estado = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, estado);
            try (ResultSet rs = stmt.executeQuery())
            {
                while (rs.next())
                {
                    Auto auto = new Auto(
                            rs.getInt("idAuto"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("anio"),
                            rs.getString("placa"),
                            rs.getString("problema"),
                            rs.getString("estado"),
                            rs.getInt("idCliente"),
                            rs.getInt("idEmpleado")
                    );
                    autos.add(auto);
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener autos por estado: " + ex.getMessage());
        }
        return autos;
    }

    /**
     * Cuenta los autos que están en estado "En reparación" o "En revisión"
     *
     * @return Número de autos en reparación/revisión, 0 si no hay ninguno o hay
     * error
     */
    public static int contarAutosEnReparacionORevision()
    {
        String sql = "SELECT COUNT(*) FROM " + TABLA
                + " WHERE estado = 'En revisión' OR estado = 'En reparación'";

        try (Connection conn = MySQLConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql))
        {

            if (rs.next())
            {
                return rs.getInt(1);
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al contar autos en reparación/revisión: " + ex.getMessage());
        }
        System.out.println("No conte autos");
        return 0;
    }

    /**
     * Cuenta los autos asignados a un mecánico específico que están en estado
     * "En revisión" o "En reparación"
     *
     * @param idMecanico ID del mecánico a filtrar
     * @return Número de autos asignados al mecánico en esos estados
     */
    public static int contarAutosEnReparacionORevision(int idMecanico)
    {
        String sql = "SELECT COUNT(*) FROM " + TABLA
                + " WHERE (estado = 'En revisión' OR estado = 'En reparación')"
                + " AND idEmpleado = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, idMecanico);

            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    int count = rs.getInt(1);
                    System.out.println("Autos en reparación/revisión para mecánico "
                            + idMecanico + ": " + count);
                    return count;
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al contar autos por mecánico: " + ex.getMessage());
        }
        return 0;
    }
}
