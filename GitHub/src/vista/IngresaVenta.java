package Vista;

import DAO.VentaDAO;
import Modelo.Venta;
import javax.swing.JOptionPane;
import java.util.Date;

public class IngresaVenta extends javax.swing.JFrame {

    public IngresaVenta() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        setTitle("Registrar Venta");
        setSize(400, 400);
        setLayout(null);

        javax.swing.JLabel lblCodVenta = new javax.swing.JLabel("Código Venta:");
        lblCodVenta.setBounds(30, 30, 120, 25);
        add(lblCodVenta);
        javax.swing.JTextField txtCodVenta = new javax.swing.JTextField();
        txtCodVenta.setBounds(160, 30, 180, 25);
        add(txtCodVenta);

        javax.swing.JLabel lblCodCliente = new javax.swing.JLabel("Código Cliente:");
        lblCodCliente.setBounds(30, 70, 120, 25);
        add(lblCodCliente);
        javax.swing.JTextField txtCodCliente = new javax.swing.JTextField();
        txtCodCliente.setBounds(160, 70, 180, 25);
        add(txtCodCliente);

        javax.swing.JLabel lblMontoTotal = new javax.swing.JLabel("Monto Total:");
        lblMontoTotal.setBounds(30, 110, 120, 25);
        add(lblMontoTotal);
        javax.swing.JTextField txtMontoTotal = new javax.swing.JTextField();
        txtMontoTotal.setBounds(160, 110, 180, 25);
        add(txtMontoTotal);

        javax.swing.JLabel lblMontoIGV = new javax.swing.JLabel("Monto IGV:");
        lblMontoIGV.setBounds(30, 150, 120, 25);
        add(lblMontoIGV);
        javax.swing.JTextField txtMontoIGV = new javax.swing.JTextField();
        txtMontoIGV.setBounds(160, 150, 180, 25);
        add(txtMontoIGV);

        javax.swing.JLabel lblIndicador = new javax.swing.JLabel("Indicador:");
        lblIndicador.setBounds(30, 190, 120, 25);
        add(lblIndicador);
        javax.swing.JTextField txtIndicador = new javax.swing.JTextField("Activo");
        txtIndicador.setBounds(160, 190, 180, 25);
        add(txtIndicador);

        javax.swing.JButton btnRegistrar = new javax.swing.JButton("Registrar");
        btnRegistrar.setBounds(120, 250, 150, 40);
        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> {
            try {
                Venta v = new Venta();
                v.setCodVenta(Integer.parseInt(txtCodVenta.getText()));
                v.setCodCliente(Integer.parseInt(txtCodCliente.getText()));
                v.setFechaVenta(new Date());
                v.setMontoTotal(Float.parseFloat(txtMontoTotal.getText()));
                v.setMontoIGV(Float.parseFloat(txtMontoIGV.getText()));
                v.setIndicador(txtIndicador.getText());

                VentaDAO dao = new VentaDAO();
                if (dao.registrarVenta(v)) {
                    JOptionPane.showMessageDialog(this, "Venta registrada correctamente");
                } else {
                    JOptionPane.showMessageDialog(this, "Error al registrar venta (verifica CodCliente existente)");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new IngresaVenta().setVisible(true);
        });
    }
}