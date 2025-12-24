package mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConnection
{

    private static final DatabaseConfig config = new DatabaseConfig();

    // Método para obtener la conexión
    public static Connection getConnection() throws SQLException
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                    config.getUrl(),
                    config.getUser(),
                    config.getPassword()
            );
        } catch (ClassNotFoundException ex)
        {
            throw new SQLException("Driver MySQL no encontrado", ex);
        }
    }

    // Método para probar la conexión
    public static boolean testConnection()
    {
        try (Connection conn = getConnection())
        {
            return conn != null && !conn.isClosed();
        } catch (SQLException ex)
        {
            return false;
        }
    }

    // Método para actualizar configuración
    public static void updateConfig(String url, String user, String password)
    {
        config.setUrl(url);
        config.setUser(user);
        config.setPassword(password);
        config.saveConfig();
    }

    // Método para obtener la configuración actual
    public static DatabaseConfig getConfig()
    {
        return config;
    }

    // Método para cerrar la conexión (igual que antes)
    public static void closeConnection(Connection conn)
    {
        if (conn != null)
        {
            try
            {
                conn.close();
            } catch (SQLException ex)
            {
                System.err.println("Error al cerrar conexión: " + ex.getMessage());
            }
        }
    }
}
