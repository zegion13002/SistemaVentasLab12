package DAO;

import Conexion.Conexion;
import Modelo.Venta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class VentaDAO {
    Conexion conexion = new Conexion();
    Connection conn;
    PreparedStatement ps;

    public boolean registrarVenta(Venta v) {
        String sql = "INSERT INTO venta (CodVenta, CodCliente, FechaVenta, MontoTotal, MontoIGV, Indicador) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            conn = conexion.getConexion();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, v.getCodVenta());
            ps.setInt(2, v.getCodCliente());
            ps.setDate(3, new java.sql.Date(v.getFechaVenta().getTime()));
            ps.setFloat(4, v.getMontoTotal());
            ps.setFloat(5, v.getMontoIGV());
            ps.setString(6, v.getIndicador());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al registrar venta: " + e.getMessage());
            return false;
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                System.out.println("Error cerrando conexión: " + ex.getMessage());
            }
        }
    }
}