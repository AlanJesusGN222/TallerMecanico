/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysql;

import java.io.*;
import java.util.Properties;

public final class DatabaseConfig
{

    private static final String CONFIG_FILE = "dbconfig.properties";
    private String url;
    private String user;
    private String password;

    public DatabaseConfig()
    {
        loadConfig();
    }

    public void loadConfig()
    {
        Properties prop = new Properties();
        try (InputStream input = new FileInputStream(CONFIG_FILE))
        {
            prop.load(input);
            this.url = prop.getProperty("db.url");
            this.user = prop.getProperty("db.user");
            this.password = prop.getProperty("db.password");
        } catch (IOException ex)
        {
            // Si el archivo no existe, usa valores por defecto
            this.url = "jdbc:mysql://localhost:3306/taller";
            this.user = "root";
            this.password = "061018";
            saveConfig(); // Guarda los valores por defecto
        }
    }

    public void saveConfig()
    {
        Properties prop = new Properties();
        prop.setProperty("db.url", this.url);
        prop.setProperty("db.user", this.user);
        prop.setProperty("db.password", this.password);

        try (OutputStream output = new FileOutputStream(CONFIG_FILE))
        {
            prop.store(output, "Database Configuration");
        } catch (IOException io)
        {
            System.out.println(io);
        }
    }

    // Getters y Setters
    public String getUrl()
    {
        return url;
    }

    public String getUser()
    {
        return user;
    }

    public String getPassword()
    {
        return password;
    }

    public void setUrl(String url)
    {
        this.url = url;
    }

    public void setUser(String user)
    {
        this.user = user;
    }

    public void setPassword(String password)
    {
        this.password = password;
    }
}
