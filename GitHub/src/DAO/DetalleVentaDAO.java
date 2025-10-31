package DAO;

import Conexion.Conexion;
import modelo.DetalleVenta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DetalleVentaDAO {

    Conexion cn = new Conexion();
    Connection con;
    PreparedStatement ps;

    public boolean agregar(DetalleVenta d) {
        String sql = "INSERT INTO detalleventa (CodDetalleVenta, CodVenta, CodProducto, UnidadesVendidas, CostoFinal, Indicador) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, d.getCodDetalleVenta());
            ps.setInt(2, d.getCodVenta());
            ps.setInt(3, d.getCodProducto());
            ps.setInt(4, d.getUnidadesVendidas());
            ps.setDouble(5, d.getCostoFinal());
            ps.setString(6, d.getIndicador());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("? Error al registrar detalle de venta: " + e.getMessage());
            return false;
        }
    }
}