package Modelo;

import java.util.Date;

public class Venta {
    private int CodVenta;
    private int CodCliente;
    private Date FechaVenta;
    private float MontoTotal;
    private float MontoIGV;
    private String Indicador;

    public Venta() {}

    public Venta(int CodVenta, int CodCliente, Date FechaVenta, float MontoTotal, float MontoIGV, String Indicador) {
        this.CodVenta = CodVenta;
        this.CodCliente = CodCliente;
        this.FechaVenta = FechaVenta;
        this.MontoTotal = MontoTotal;
        this.MontoIGV = MontoIGV;
        this.Indicador = Indicador;
    }

    public int getCodVenta() {
        return CodVenta;
    }

    public void setCodVenta(int CodVenta) {
        this.CodVenta = CodVenta;
    }

    public int getCodCliente() {
        return CodCliente;
    }

    public void setCodCliente(int CodCliente) {
        this.CodCliente = CodCliente;
    }

    public Date getFechaVenta() {
        return FechaVenta;
    }

    public void setFechaVenta(Date FechaVenta) {
        this.FechaVenta = FechaVenta;
    }

    public float getMontoTotal() {
        return MontoTotal;
    }

    public void setMontoTotal(float MontoTotal) {
        this.MontoTotal = MontoTotal;
    }

    public float getMontoIGV() {
        return MontoIGV;
    }

    public void setMontoIGV(float MontoIGV) {
        this.MontoIGV = MontoIGV;
    }

    public String getIndicador() {
        return Indicador;
    }

    public void setIndicador(String Indicador) {
        this.Indicador = Indicador;
    }
}