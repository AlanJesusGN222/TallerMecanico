/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import clasesdao.AutoDAO;
import clasesdao.EmpleadoDAO;

/**
 *
 * @author alanG
 */
public class ProblemasTaller
{
    // Constante para el costo por hora de mano de obra
    private static final double COSTO_POR_HORA = 350.0; // Costo estimado por hora en MXN
    
    public ProblemasTaller()
    {
    }

    // Método para calcular tiempo estimado en días enteros
    public static int calcularTiempoEstimado(String problemaSeleccionado, int idMecanico)
    {
        // Obtener el problema correspondiente
        ProblemaReparacion problema = ProblemaReparacion.buscarPorNombre(problemaSeleccionado);

        // Obtener autos asignados al mecánico
        int numAutos = AutoDAO.contarAutosEnReparacionORevision(idMecanico);
        System.out.println("Autos asignados al mecánico " + idMecanico + ": " + numAutos);

        // 1. Factor base de ritmo relajado (70% de eficiencia)
        double eficienciaBase = 0.7;

        // 2. Factor de carga (impacto reducido porque se toman su tiempo)
        double factorCarga = 1.0 + (numAutos * 0.02); // Solo 2% más por auto

        // 3. Variabilidad diaria (días más o menos productivos)
        double variabilidad = 0.8 + (Math.random() * 0.4); // Entre 80% y 120%

        // 4. Cálculo de horas ajustado al ritmo relajado
        double horasEstimadas = (problema.getHorasBase() * factorCarga * variabilidad) / eficienciaBase;

        // 5. Conversión a días con redondeo "generoso"
        return redondearTiempoRelajado(horasEstimadas / 8.0, problema.getHorasBase());
    }

    // Método para calcular precio estimado en pesos mexicanos
    public static double calcularPrecioEstimado(String problemaSeleccionado, int idMecanico)
    {
        // Obtener el problema correspondiente
        ProblemaReparacion problema = ProblemaReparacion.buscarPorNombre(problemaSeleccionado);
        
        // Calcular horas estimadas (similar al método de tiempo)
        int numAutos = AutoDAO.contarAutosEnReparacionORevision(idMecanico);
        double factorCarga = 1.0 + (numAutos * 0.02);
        double variabilidad = 0.8 + (Math.random() * 0.4);
        double eficienciaBase = 0.7;
        double horasEstimadas = (problema.getHorasBase() * factorCarga * variabilidad) / eficienciaBase;
        
        // Calcular precio base (horas base * costo por hora)
        double precioBase = problema.getHorasBase() * COSTO_POR_HORA;
        
        // Ajustar precio según horas estimadas (con un mínimo del precio base)
        double precioAjustado = Math.max(precioBase, horasEstimadas * COSTO_POR_HORA);
        
        // Redondear a 2 decimales
        return Math.round(precioAjustado * 100.0) / 100.0;
    }

    private static int redondearTiempoRelajado(double diasDecimales, int horasBase)
    {
        // Ajustes especiales para trabajos largos
        if (horasBase >= 8)
        {
            return (int) Math.max(2, Math.ceil(diasDecimales * 1.2));
        }

        // Para trabajos cortos
        if (diasDecimales <= 1.0)
        {
            return 1;
        }
        if (diasDecimales <= 2.0)
        {
            return 2;
        }

        // Redondeo siempre hacia arriba para trabajos medios/largos
        return (int) Math.ceil(diasDecimales * 1.1);
    }
}