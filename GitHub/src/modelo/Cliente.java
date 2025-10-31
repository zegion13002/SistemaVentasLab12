package modelo;

public class Cliente {
    private int CodCliente;
    private String Nombres;
    private String Ape_Paterno;
    private String Ape_Materno;
    private String Ruc;
    private int RazonSocial;
    private String Telefono;
    private String Indicador;

    // Constructor vacío
    public Cliente() {
    }

    // Constructor con parámetros
    public Cliente(int CodCliente, String Nombres, String Ape_Paterno, String Ape_Materno, String Ruc, int RazonSocial, String Telefono, String Indicador) {
        this.CodCliente = CodCliente;
        this.Nombres = Nombres;
        this.Ape_Paterno = Ape_Paterno;
        this.Ape_Materno = Ape_Materno;
        this.Ruc = Ruc;
        this.RazonSocial = RazonSocial;
        this.Telefono = Telefono;
        this.Indicador = Indicador;
    }

    // Getters y Setters

    public int getCodCliente() {
        return CodCliente;
    }

    public void setCodCliente(int CodCliente) {
        this.CodCliente = CodCliente;
    }

    public String getNombres() {
        return Nombres;
    }

    public void setNombres(String Nombres) {
        this.Nombres = Nombres;
    }

    public String getApe_Paterno() {
        return Ape_Paterno;
    }

    public void setApe_Paterno(String Ape_Paterno) {
        this.Ape_Paterno = Ape_Paterno;
    }

    public String getApe_Materno() {
        return Ape_Materno;
    }

    public void setApe_Materno(String Ape_Materno) {
        this.Ape_Materno = Ape_Materno;
    }

    public String getRuc() {
        return Ruc;
    }

    public void setRuc(String Ruc) {
        this.Ruc = Ruc;
    }

    public int getRazonSocial() {
        return RazonSocial;
    }

    public void setRazonSocial(int RazonSocial) {
        this.RazonSocial = RazonSocial;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public String getIndicador() {
        return Indicador;
    }

    public void setIndicador(String Indicador) {
        this.Indicador = Indicador;
    }
}