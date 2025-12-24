/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasesdao;

import clasesbd.Administrador;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import mysql.MySQLConnection;

public class AdministradorDAO
{

    // Operación CREATE (Insertar)
    public static void insertarAdministrador(Administrador admin) throws SQLException
    {
        String sql = "INSERT INTO administrador (nombres, apellidos, usuario, contrasenia) VALUES (?, ?, ?, ?)";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {

            stmt.setString(1, admin.getNombres());
            stmt.setString(2, admin.getApellidos());
            stmt.setString(3, admin.getUsuario());
            stmt.setString(4, admin.getContrasenia());
            stmt.executeUpdate();

            // Obtener el ID generado
            try (ResultSet generatedKeys = stmt.getGeneratedKeys())
            {
                if (generatedKeys.next())
                {
                    admin.setIdAdministrador(generatedKeys.getInt(1));
                }
            }
        }
    }

    // Operación READ (Obtener todos)
    public static List<Administrador> obtenerTodos() throws SQLException
    {
        List<Administrador> administrador = new ArrayList<>();
        String sql = "SELECT * FROM administrador";

        try (Connection conn = MySQLConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql))
        {

            while (rs.next())
            {
                Administrador admin = new Administrador(
                        rs.getInt("idAdministrador"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getString("usuario"),
                        rs.getString("contrasenia")
                );
                administrador.add(admin);
            }
        }
        return administrador;
    }

    // Operación READ (Obtener por ID)
    public static Administrador obtenerPorId(int id) throws SQLException
    {
        String sql = "SELECT * FROM administrador WHERE idAdministrador = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    return new Administrador(
                            rs.getInt("idAdministrador"),
                            rs.getString("nombres"),
                            rs.getString("apellidos"),
                            rs.getString("usuario"),
                            rs.getString("contrasenia")
                    );
                }
            }
        }
        return null;
    }

    // Operación READ (Login por usuario y contraseña)
    public static Administrador login(String usuario, String contrasenia) throws SQLException
    {
        String sql = "SELECT * FROM administrador WHERE usuario = ? AND contrasenia = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, usuario);
            stmt.setString(2, contrasenia);
            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    return new Administrador(
                            rs.getInt("idAdministrador"),
                            rs.getString("nombres"),
                            rs.getString("apellidos"),
                            rs.getString("usuario"),
                            rs.getString("contrasenia")
                    );
                }
            }
        }
        return null;
    }

    // Operación UPDATE (Actualizar)
    public static void actualizarAdministrador(Administrador admin) throws SQLException
    {
        String sql = "UPDATE administrador SET nombres = ?, apellidos = ?, usuario = ?, contrasenia = ? WHERE idAdministrador = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, admin.getNombres());
            stmt.setString(2, admin.getApellidos());
            stmt.setString(3, admin.getUsuario());
            stmt.setString(4, admin.getContrasenia());
            stmt.setInt(5, admin.getIdAdministrador());
            stmt.executeUpdate();
        }
    }

    // Operación DELETE (Eliminar)
    public static void eliminarAdministrador(int id) throws SQLException
    {
        String sql = "DELETE FROM administrador WHERE idAdministrador = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public static Administrador verificarCredenciales(String usuario, String contrasenia)
    {
        String sql = "SELECT * FROM administrador WHERE usuario = ? AND contrasenia = ?";

        try (Connection conn = MySQLConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql))
        {

            stmt.setString(1, usuario);
            stmt.setString(2, contrasenia);

            try (ResultSet rs = stmt.executeQuery())
            {
                if (rs.next())
                {
                    return new Administrador(
                            rs.getInt("idAdministrador"),
                            rs.getString("nombres"),
                            rs.getString("apellidos"),
                            rs.getString("usuario"),
                            rs.getString("contrasenia")
                    );
                }
            }
        } catch (SQLException ex)
        {
            System.out.println("Error al verificar administrador: " + ex.getMessage());
        }
        return null;
    }

    public static void cargarAdministradoresEnComboBox(JComboBox<String> comboBox)
    {
        comboBox.removeAllItems();
        comboBox.addItem("Selecciona una opción");

        try
        {
            List<Administrador> administradores = obtenerTodos();
            for (Administrador admin : administradores)
            {
                comboBox.addItem( "Usuario: " + admin.getUsuario() + " ID: " + admin.getIdAdministrador());
            }
        } catch (SQLException ex)
        {
            comboBox.addItem("Error al cargar administradores");
            System.out.println("Error al cargar administradores en comboBox: " + ex.getMessage());
        }
    }
}
