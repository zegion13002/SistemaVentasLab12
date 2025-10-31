package DAO;

import Conexion.Conexion;
import modelo.TipoProducto;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class TipoProductoDAO {
    
    Conexion cn = new Conexion();
    Connection con;
    PreparedStatement ps;

    public void registrar(TipoProducto tp) {
        String sql = "INSERT INTO tipoproducto (CodTipoProducto, DesTipoProducto, Indicador) VALUES (?, ?, ?)";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, tp.getCodTipoProducto());
            ps.setString(2, tp.getDesTipoProducto());
            ps.setString(3, tp.getIndicador());
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error al registrar tipo de producto: " + e.getMessage());
        }
    }
}