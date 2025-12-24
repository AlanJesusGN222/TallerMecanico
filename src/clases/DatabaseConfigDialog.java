package clases;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import mysql.DatabaseConfig;
import mysql.MySQLConnection;

public class DatabaseConfigDialog extends JDialog
{

    private JTextField urlField;
    private JTextField userField;
    private JPasswordField passwordField;
    private JButton testButton;
    private JButton saveButton;
    private JButton cancelButton;

    public DatabaseConfigDialog(Frame parent)
    {
        super(parent, "Configuración de Base de Datos", true);
        initializeUI();
        loadCurrentConfig();
    }

    private void initializeUI()
    {
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("URL:"));
        urlField = new JTextField();
        add(urlField);

        add(new JLabel("Usuario:"));
        userField = new JTextField();
        add(userField);

        add(new JLabel("Contraseña:"));
        passwordField = new JPasswordField();
        add(passwordField);

        testButton = new JButton("Probar Conexión");
        testButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                testConnection();
            }
        });
        add(testButton);

        saveButton = new JButton("Guardar");
        saveButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                saveConfig();
            }
        });
        add(saveButton);

        cancelButton = new JButton("Cancelar");
        cancelButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                dispose();
            }
        });
        add(cancelButton);

        setSize(400, 200);
        setLocationRelativeTo(null);
    }

    private void loadCurrentConfig()
    {
        DatabaseConfig config = MySQLConnection.getConfig();
        urlField.setText(config.getUrl());
        userField.setText(config.getUser());
        passwordField.setText(new String(config.getPassword()));
    }

    private void testConnection()
    {
        String url = urlField.getText();
        String user = userField.getText();
        String password = new String(passwordField.getPassword());

        MySQLConnection.updateConfig(url, user, password);

        if (MySQLConnection.testConnection())
        {
            JOptionPane.showMessageDialog(this,
                    "Conexión exitosa!",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
        } else
        {
            JOptionPane.showMessageDialog(this,
                    "No se pudo establecer la conexión. Verifique los parámetros.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveConfig()
    {
        String url = urlField.getText();
        String user = userField.getText();
        String password = new String(passwordField.getPassword());

        MySQLConnection.updateConfig(url, user, password);
        dispose();
    }
}
