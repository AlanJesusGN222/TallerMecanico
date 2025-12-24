/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clasesbd;

import java.util.Date;

/**
 *
 * @author alanG
 */
public class Factura
{

    private int idFactura;
    private int idCliente;
    private int idAuto;
    private Date fechaEmision;
    private double total;
    private String metodoPago;
    private String estado;

    public Factura(int idFactura, int idCliente, int idAuto, Date fechaEmision, double total, String metodoPago, String estado)
    {
        this.idFactura = idFactura;
        this.idCliente = idCliente;
        this.idAuto = idAuto;
        this.fechaEmision = fechaEmision;
        this.total = total;
        this.metodoPago = metodoPago;
        this.estado = estado;
    }

    public int getIdFactura()
    {
        return idFactura;
    }

    public void setIdFactura(int idFactura)
    {
        this.idFactura = idFactura;
    }

    public int getIdCliente()
    {
        return idCliente;
    }

    public void setIdCliente(int idCliente)
    {
        this.idCliente = idCliente;
    }

    public int getIdAuto()
    {
        return idAuto;
    }

    public void setIdAuto(int idAuto)
    {
        this.idAuto = idAuto;
    }

    public Date getFechaEmision()
    {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision)
    {
        this.fechaEmision = fechaEmision;
    }

    public double getTotal()
    {
        return total;
    }

    public void setTotal(double total)
    {
        this.total = total;
    }

    public String getMetodoPago()
    {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago)
    {
        this.metodoPago = metodoPago;
    }

    public String getEstado()
    {
        return estado;
    }

    public void setEstado(String estado)
    {
        this.estado = estado;
    }

}
