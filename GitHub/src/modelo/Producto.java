package modelo;

public class Producto {
    private int codProducto;
    private float precio;
    private int stock;
    private int codTipoProducto;
    private String indicador;

    public Producto() {}

    public int getCodProducto() {
        return codProducto;
    }

    public void setCodProducto(int codProducto) {
        this.codProducto = codProducto;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getCodTipoProducto() {
        return codTipoProducto;
    }

    public void setCodTipoProducto(int codTipoProducto) {
        this.codTipoProducto = codTipoProducto;
    }

    public String getIndicador() {
        return indicador;
    }

    public void setIndicador(String indicador) {
        this.indicador = indicador;
    }
}