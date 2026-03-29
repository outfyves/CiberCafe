package cibercafe.modelo;

/**
 * Cliente - Modelo que representa un cliente del cibercafé.
 *
 * Proyecto : Sistema de Gestión CiberCafe
 * Evidencia: GA7-220501096-AA2-EV01
 */
public class Cliente {

    // -------------------------------------------------------
    // Atributos
    // -------------------------------------------------------
    private int    idCliente;
    private String nombre;
    private String apellido;
    private String cedula;
    private String correo;
    private String telefono;

    // -------------------------------------------------------
    // Constructores
    // -------------------------------------------------------
    public Cliente() {}

    public Cliente(String nombre, String apellido, String cedula,
                   String correo, String telefono) {
        this.nombre   = nombre;
        this.apellido = apellido;
        this.cedula   = cedula;
        this.correo   = correo;
        this.telefono = telefono;
    }

    public Cliente(int idCliente, String nombre, String apellido, String cedula,
                   String correo, String telefono) {
        this(nombre, apellido, cedula, correo, telefono);
        this.idCliente = idCliente;
    }

    // -------------------------------------------------------
    // Getters y Setters
    // -------------------------------------------------------
    public int getIdCliente()           { return idCliente; }
    public void setIdCliente(int id)    { this.idCliente = id; }

    public String getNombre()           { return nombre; }
    public void setNombre(String n)     { this.nombre = n; }

    public String getApellido()         { return apellido; }
    public void setApellido(String a)   { this.apellido = a; }

    public String getCedula()           { return cedula; }
    public void setCedula(String c)     { this.cedula = c; }

    public String getCorreo()           { return correo; }
    public void setCorreo(String e)     { this.correo = e; }

    public String getTelefono()         { return telefono; }
    public void setTelefono(String t)   { this.telefono = t; }

    // -------------------------------------------------------
    // toString (útil para debug y JComboBox)
    // -------------------------------------------------------
    @Override
    public String toString() {
        return apellido + ", " + nombre + " [" + cedula + "]";
    }
}
