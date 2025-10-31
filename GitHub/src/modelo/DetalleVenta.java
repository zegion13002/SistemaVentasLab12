package modelo;

public class DetalleVenta {
    private int CodDetalleVenta;
    private int CodVenta;
    private int CodProducto;
    private int UnidadesVendidas;
    private double CostoFinal;
    private String Indicador;

    // Getters y setters
    public int getCodDetalleVenta() { return CodDetalleVenta; }
    public void setCodDetalleVenta(int CodDetalleVenta) { this.CodDetalleVenta = CodDetalleVenta; }

    public int getCodVenta() { return CodVenta; }
    public void setCodVenta(int CodVenta) { this.CodVenta = CodVenta; }

    public int getCodProducto() { return CodProducto; }
    public void setCodProducto(int CodProducto) { this.CodProducto = CodProducto; }

    public int getUnidadesVendidas() { return UnidadesVendidas; }
    public void setUnidadesVendidas(int UnidadesVendidas) { this.UnidadesVendidas = UnidadesVendidas; }

    public double getCostoFinal() { return CostoFinal; }
    public void setCostoFinal(double CostoFinal) { this.CostoFinal = CostoFinal; }

    public String getIndicador() { return Indicador; }
    public void setIndicador(String Indicador) { this.Indicador = Indicador; }
}