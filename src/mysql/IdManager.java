/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mysql;

import java.io.*;
import java.nio.file.Files;

import java.nio.file.Paths;

public class IdManager
{

    // Nombres de los archivos
    private static final String ADMIN_FILE = "idAdministrador.txt";
    private static final String EMPLOYEE_FILE = "idEmpleado.txt";

    // Método para guardar ID de administrador
    public static void guardarIdAdmin(int id) throws IOException
    {
        guardarId(ADMIN_FILE, id);
    }

    // Método para guardar ID de empleado
    public static void guardarIdEmpleado(int id) throws IOException
    {
        guardarId(EMPLOYEE_FILE, id);
    }

    // Método privado común para guardar IDs
    private static void guardarId(String archivo, int id) throws IOException
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo)))
        {
            writer.write(String.valueOf(id));
        }
    }

    // Método para obtener ID de administrador
    public static int obtenerIdAdmin() throws IOException
    {
        return obtenerId(ADMIN_FILE);
    }

    // Método para obtener ID de empleado
    public static int obtenerIdEmpleado() throws IOException
    {
        return obtenerId(EMPLOYEE_FILE);
    }

    // Método privado común para leer IDs
    private static int obtenerId(String archivo) throws IOException
    {
        if (!Files.exists(Paths.get(archivo)))
        {
            throw new FileNotFoundException("Archivo " + archivo + " no encontrado");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo)))
        {
            String idStr = reader.readLine();
            if (idStr == null || idStr.trim().isEmpty())
            {
                throw new IOException("El archivo " + archivo + " está vacío");
            }
            return Integer.parseInt(idStr.trim());
        }
    }

    // Método para verificar si existe archivo de admin
    public static boolean existeIdAdmin()
    {
        return Files.exists(Paths.get(ADMIN_FILE));
    }

    // Método para verificar si existe archivo de empleado
    public static boolean existeIdEmpleado()
    {
        return Files.exists(Paths.get(EMPLOYEE_FILE));
    }
}
