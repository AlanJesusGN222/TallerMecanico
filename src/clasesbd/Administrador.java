package clasesbd;

public class Administrador
{

    private int idAdministrador;
    private String nombres;
    private String apellidos;
    private String usuario;
    private String contrasenia;

    public Administrador(int idAdministrador, String nombres, String apellidos, String usuario, String contrasenia)
    {
        this.idAdministrador = idAdministrador;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
    }

    public int getIdAdministrador()
    {
        return idAdministrador;
    }

    public void setIdAdministrador(int idAdministrador)
    {
        this.idAdministrador = idAdministrador;
    }

    public String getNombres()
    {
        return nombres;
    }

    public void setNombres(String nombres)
    {
        this.nombres = nombres;
    }

    public String getApellidos()
    {
        return apellidos;
    }

    public void setApellidos(String apellidos)
    {
        this.apellidos = apellidos;
    }

    public String getUsuario()
    {
        return usuario;
    }

    public void setUsuario(String usuario)
    {
        this.usuario = usuario;
    }

    public String getContrasenia()
    {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia)
    {
        this.contrasenia = contrasenia;
    }

}
