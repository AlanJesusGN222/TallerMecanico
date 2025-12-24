/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import frames.Sesion;
import javax.swing.JOptionPane;
import mysql.MySQLConnection;

/**
 *
 * @author alanG
 */
public class Main
{

    public static void main(String[] args)
    {
        // Verificar conexión al inicio
        if (!MySQLConnection.testConnection())
        {
            JOptionPane.showMessageDialog(null,
                    "No se pudo conectar a la base de datos. Por favor configure la conexión.",
                    "Error de conexión",
                    JOptionPane.ERROR_MESSAGE);

            // Mostrar diálogo de configuración
            DatabaseConfigDialog configDialog = new DatabaseConfigDialog(null);
            configDialog.setVisible(true);

            // Verificar nuevamente después de configurar
            if (!MySQLConnection.testConnection())
            {
                JOptionPane.showMessageDialog(null,
                        "No se pudo establecer la conexión. La aplicación se cerrará.",
                        "Error fatal",
                        JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        }else
        {
            System.out.println("Conexion exitosa");
        }

        Sesion sesion = new Sesion();
        sesion.setVisible(true);
    }
}
