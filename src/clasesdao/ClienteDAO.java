package clasesdao;

import clasesbd.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import mysql.MySQLConnection;

public class ClienteDAO
{

    private static final String TABLA = "clientes";

    public ClienteDAO()
    {
    }

    // Operación CREATE (Insertar)
    public static boolean insertarCliente(Cliente cliente)
    {
        String sql = "INSERT INTO " + TABLA + " (nombres, apellidos, telefono, correo, direccion) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {

            stmt.setString(1, cliente.getNombres());
            stmt.setString(2, cliente.getApellidos());
            stmt.setString(3, cliente.getTelefono());
            stmt.setString(4, cliente.getCorreo());
            stmt.setString(5, cliente.getDireccion());

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas > 0)
            {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys())
                {
                    if (generatedKeys.next())
                    {
                        cliente.setIdCliente(generatedKeys.getInt(1));
                        return true;
                    }
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al insertar cliente: " + ex.getMessage());
        }
        return false;
    }

    // Operación READ (Obtener por ID)
    public static Cliente obtenerPorId(int id)
    {
        String sql = "SELECT * FROM " + TABLA + " WHERE idCliente = ?";
        Cliente cliente = null;

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    cliente = new Cliente(
                            rs.getInt("idCliente"),
                            rs.getString("nombres"),
                            rs.getString("apellidos"),
                            rs.getString("telefono"),
                            rs.getString("correo"),
                            rs.getString("direccion")
                    );
                }
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener cliente: " + ex.getMessage());
        }
        return cliente;
    }

    // Operación READ (Obtener todos)
    public static List<Cliente> obtenerTodos()
    {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLA;

        try (Connection conn = MySQLConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql))
        {

            while (rs.next())
            {
                Cliente cli = new Cliente(
                        rs.getInt("IdCliente"),
                        rs.getString("Nombres"),
                        rs.getString("Apellidos"),
                        rs.getString("Telefono"),
                        rs.getString("Correo"),
                        rs.getString("Direccion")
                );
                clientes.add(cli);
            }
        } catch (SQLException ex)
        {
            System.err.println("Error al obtener clientes: " + ex.getMessage());
        }
        return clientes;
    }

    // Operación UPDATE (Actualizar)
    public static boolean actualizarCliente(Cliente cliente)
    {
        String sql = "UPDATE " + TABLA + " SET nombres = ?, apellidos = ?, telefono = ?, correo = ?, direccion = ? WHERE idCliente = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, cliente.getNombres());
            stmt.setString(2, cliente.getApellidos());
            stmt.setString(3, cliente.getTelefono());
            stmt.setString(4, cliente.getCorreo());
            stmt.setString(5, cliente.getDireccion());
            stmt.setInt(6, cliente.getIdCliente());

            return stmt.executeUpdate() > 0;
        } catch (SQLException ex)
        {
            System.err.println("Error al actualizar cliente: " + ex.getMessage());
        }
        return false;
    }

    public static boolean actualizarClientePorID(int id,Cliente cliente)
    {
        String sql = "UPDATE clientes SET nombres = ?, apellidos = ?, telefono = ?, correo = ?, direccion = ? WHERE idCliente = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, cliente.getNombres());
            stmt.setString(2, cliente.getApellidos());
            stmt.setString(3, cliente.getTelefono());
            stmt.setString(4, cliente.getCorreo());
            stmt.setString(5, cliente.getDireccion());
            stmt.setInt(6, id); // Usamos el ID pasado como argumento

            return stmt.executeUpdate() > 0;

        } catch (SQLException ex)
        {
            System.err.println("Error al actualizar cliente: " + ex.getMessage());
            return false;
        }
    }

    // Operación DELETE (Eliminar)
    public static boolean eliminarCliente(int id)
    {
        String sql = "DELETE FROM " + TABLA + " WHERE idCliente = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException ex)
        {
            System.err.println("Error al eliminar cliente: " + ex.getMessage());
        }
        return false;
    }
// Operación para cargar clientes en un JComboBox

    public static void cargarNombresClientesEnComboBox(JComboBox<String> comboBox)
    {
        comboBox.removeAllItems();

        comboBox.addItem("Selecciona una opción");

        List<Cliente> clientes = obtenerTodos();
        for (Cliente cliente : clientes)
        {
            comboBox.addItem("Nombre: " + cliente.getNombres() + " ID: " + cliente.getIdCliente());
        }
    }
}
