package clasesbd;

public class Auto
{

    private int idAuto;
    private String marca;
    private String modelo;
    private int anio;
    private String placa;
    private String problema;
    private String estado;
    private int idCliente;
    private int idEmpleado;

    // Constructor
    public Auto(int idAuto, String marca, String modelo, int anio, String placa, String problema, String estado, int idCliente, int idEmpleado)
    {
        this.idAuto = idAuto;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.placa = placa;
        this.problema = problema;
        this.estado = estado;
        this.idCliente = idCliente;
        this.idEmpleado = idEmpleado;
    }
    
    // Getters y Setters
    // ...

    public int getIdAuto()
    {
        return idAuto;
    }

    public void setIdAuto(int idAuto)
    {
        this.idAuto = idAuto;
    }

    public String getMarca()
    {
        return marca;
    }

    public void setMarca(String marca)
    {
        this.marca = marca;
    }

    public String getModelo()
    {
        return modelo;
    }

    public void setModelo(String modelo)
    {
        this.modelo = modelo;
    }

    public int getAnio()
    {
        return anio;
    }

    public void setAnio(int anio)
    {
        this.anio = anio;
    }

    public String getPlaca()
    {
        return placa;
    }

    public void setPlaca(String placa)
    {
        this.placa = placa;
    }

    public String getProblema()
    {
        return problema;
    }

    public void setProblema(String problema)
    {
        this.problema = problema;
    }

    public String getEstado()
    {
        return estado;
    }

    public void setEstado(String estado)
    {
        this.estado = estado;
    }

    public int getIdCliente()
    {
        return idCliente;
    }

    public void setIdCliente(int idCliente)
    {
        this.idCliente = idCliente;
    }

    public int getIdEmpleado()
    {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado)
    {
        this.idEmpleado = idEmpleado;
    }

    @Override
    public String toString()
    {
        return "Auto{" + "idAuto=" + idAuto + ", marca=" + marca + ", modelo=" + modelo + ", anio=" + anio + ", placa=" + placa + ", problema=" + problema + ", estado=" + estado + ", idCliente=" + idCliente + ", idEmpleado=" + idEmpleado + '}';
    }
    
}
