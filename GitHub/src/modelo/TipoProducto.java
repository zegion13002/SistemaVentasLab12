package modelo;

public class TipoProducto {
    private int codTipoProducto;
    private String desTipoProducto;
    private String indicador;

    public TipoProducto() {}

    public int getCodTipoProducto() {
        return codTipoProducto;
    }

    public void setCodTipoProducto(int codTipoProducto) {
        this.codTipoProducto = codTipoProducto;
    }

    public String getDesTipoProducto() {
        return desTipoProducto;
    }

    public void setDesTipoProducto(String desTipoProducto) {
        this.desTipoProducto = desTipoProducto;
    }

    public String getIndicador() {
        return indicador;
    }

    public void setIndicador(String indicador) {
        this.indicador = indicador;
    }
}