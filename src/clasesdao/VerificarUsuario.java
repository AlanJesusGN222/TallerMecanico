/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasesdao;

import clasesbd.Administrador;
import clasesbd.Empleado;

public class VerificarUsuario
{

    // Constantes para tipos de usuario
    public static final int TIPO_ADMINISTRADOR = 1;
    public static final int TIPO_EMPLEADO = 2;
    public static final int CREDENCIALES_INVALIDAS = 0;

    /**
     * Verifica las credenciales en ambas tablas
     *
     * @param usuario Nombre de usuario
     * @param contrasenia Contraseña
     * @return Object[] donde [0] es el tipo de usuario y [1] es el objeto
     * (Administrador o Empleado)
     */
    public static Object[] verificar(String usuario, String contrasenia)
    {
        // Primero verificamos en administradores
        Administrador admin = AdministradorDAO.verificarCredenciales(usuario, contrasenia);
        if (admin != null)
        {
            return new Object[]
            {
                TIPO_ADMINISTRADOR, admin
            };
        }

        // Luego verificamos en empleados
        Empleado empleado = EmpleadoDAO.verificarCredenciales(usuario, contrasenia);
        if (empleado != null)
        {
            return new Object[]
            {
                TIPO_EMPLEADO, empleado
            };
        }

        // Si no se encontró en ninguna tabla
        return new Object[]
        {
            CREDENCIALES_INVALIDAS, null
        };
    }
}
