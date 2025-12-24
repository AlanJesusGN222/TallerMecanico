/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author alanG
 */
public class ProblemaReparacion
{
    private String nombre;
    private int horasBase;
    private static final double COSTO_POR_HORA = 350.0; // Costo estimado por hora de mano de obra en MXN

    public ProblemaReparacion(String nombre, int horasBase)
    {
        this.nombre = nombre;
        this.horasBase = horasBase;
    }

    // Getters
    public String getNombre()
    {
        return nombre;
    }

    public int getHorasBase()
    {
        return horasBase;
    }

    // Método para calcular el precio estimado
    public double getPrecioEstimado()
    {
        return horasBase * COSTO_POR_HORA;
    }

    @Override
    public String toString()
    {
        return String.format("%s (Tiempo estimado: %d hrs, Costo aproximado: $%.2f MXN)", 
                           nombre, horasBase, getPrecioEstimado());
    }

    // Lista de problemas predefinidos con sus tiempos base
    public static final ProblemaReparacion[] PROBLEMAS_PREDEFINIDOS =
    {
        new ProblemaReparacion("Cambio de aceite y filtro", 2),
        new ProblemaReparacion("Reemplazo de bujías", 3),
        new ProblemaReparacion("Cambio de correa de distribución", 6),
        new ProblemaReparacion("Reparación de sobrecalentamiento", 8),
        new ProblemaReparacion("Cambio de pastillas de frenos", 4),
        new ProblemaReparacion("Reemplazo de discos de freno", 5),
        new ProblemaReparacion("Cambio de líquido de frenos", 2),
        new ProblemaReparacion("Reemplazo de amortiguadores", 6),
        new ProblemaReparacion("Alineación y balanceo", 3),
        new ProblemaReparacion("Reemplazo de batería", 1),
        new ProblemaReparacion("Reparación de alternador", 5),
        new ProblemaReparacion("Cambio de líquido de transmisión", 3),
        new ProblemaReparacion("Reparación de transmisión automática", 12),
        new ProblemaReparacion("Recarga de aire acondicionado", 2),
        new ProblemaReparacion("Reparación de calefacción", 4),
        new ProblemaReparacion("Otro", 4) // Valor por defecto para "Otro"
    };

    // Método para buscar un problema por nombre
    public static ProblemaReparacion buscarPorNombre(String nombre)
    {
        for (ProblemaReparacion problema : PROBLEMAS_PREDEFINIDOS)
        {
            if (problema.getNombre().equalsIgnoreCase(nombre))
            {
                return problema;
            }
        }
        return PROBLEMAS_PREDEFINIDOS[PROBLEMAS_PREDEFINIDOS.length - 1]; // Retorna "Otro" si no encuentra
    }
}