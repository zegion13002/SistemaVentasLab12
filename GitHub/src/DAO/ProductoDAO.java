package DAO;

import Conexion.Conexion;
import modelo.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ProductoDAO {
    
    Conexion cn = new Conexion();
    Connection con;
    PreparedStatement ps;

    public void registrar(Producto p) {
        String sql = "INSERT INTO producto (CodProducto, Precio, Stock, CodTipoProducto, Indicador) VALUES (?, ?, ?, ?, ?)";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, p.getCodProducto());
            ps.setFloat(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getCodTipoProducto());
            ps.setString(5, p.getIndicador());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al registrar producto: " + e.getMessage());
        }
    }
}