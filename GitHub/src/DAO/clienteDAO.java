package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import modelo.Cliente;
import miInterfaces.ICliente;
import Conexion.Conexion;

public class clienteDAO implements ICliente {

    @Override
    public void registrar(Cliente c) {
        Connection conn = null;
        PreparedStatement ps = null;
        Conexion cn = new Conexion();

        try {
            conn = cn.getConexion();
            String sql = "INSERT INTO cliente (CodCliente, Nombres, Ape_Paterno, Ape_Materno, Ruc, RazonSocial, Telefono, Indicador) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, c.getCodCliente());
            ps.setString(2, c.getNombres());
            ps.setString(3, c.getApe_Paterno());
            ps.setString(4, c.getApe_Materno());
            ps.setString(5, c.getRuc());
            ps.setInt(6, c.getRazonSocial());
            ps.setString(7, c.getTelefono());
            ps.setString(8, c.getIndicador());

            ps.executeUpdate();
            System.out.println("? Cliente registrado correctamente.");
        } catch (SQLException e) {
            System.out.println("? Error al registrar cliente: " + e.getMessage());
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.out.println("?? Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
}