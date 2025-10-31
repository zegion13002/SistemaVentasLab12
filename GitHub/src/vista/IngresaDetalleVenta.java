package vista;

import javax.swing.*;
import DAO.DetalleVentaDAO;
import modelo.DetalleVenta;

public class IngresaDetalleVenta extends javax.swing.JFrame {

    DetalleVentaDAO dao = new DetalleVentaDAO();

    public IngresaDetalleVenta() {
        initComponents();
        setLocationRelativeTo(null);
    }

    // Método para registrar detalle de venta
    private void registrarDetalleVenta() {
        try {
            DetalleVenta d = new DetalleVenta();

            d.setCodDetalleVenta(Integer.parseInt(txtCodDetalleVenta.getText()));
            d.setCodVenta(Integer.parseInt(txtCodVenta.getText()));
            d.setCodProducto(Integer.parseInt(txtCodProducto.getText()));
            d.setUnidadesVendidas(Integer.parseInt(txtUnidadesVendidas.getText()));
            d.setCostoFinal(Double.parseDouble(txtCostoFinal.getText()));
            d.setIndicador(txtIndicador.getText());

            if (dao.agregar(d)) {
                JOptionPane.showMessageDialog(this, "? Detalle de venta registrado correctamente");
            } else {
                JOptionPane.showMessageDialog(this, "? Error al registrar detalle de venta");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "?? Verifica que todos los campos numéricos tengan valores válidos");
        }
    }

    // Ejemplo de diseño mínimo
    private void initComponents() {
        setTitle("Registrar Detalle de Venta");
        setSize(400, 400);
        setLayout(null);

        JLabel lbl1 = new JLabel("Cod Detalle Venta:");
        lbl1.setBounds(20, 20, 150, 30);
        add(lbl1);
        txtCodDetalleVenta = new JTextField();
        txtCodDetalleVenta.setBounds(180, 20, 150, 30);
        add(txtCodDetalleVenta);

        JLabel lbl2 = new JLabel("Cod Venta:");
        lbl2.setBounds(20, 60, 150, 30);
        add(lbl2);
        txtCodVenta = new JTextField();
        txtCodVenta.setBounds(180, 60, 150, 30);
        add(txtCodVenta);

        JLabel lbl3 = new JLabel("Cod Producto:");
        lbl3.setBounds(20, 100, 150, 30);
        add(lbl3);
        txtCodProducto = new JTextField();
        txtCodProducto.setBounds(180, 100, 150, 30);
        add(txtCodProducto);

        JLabel lbl4 = new JLabel("Unidades Vendidas:");
        lbl4.setBounds(20, 140, 150, 30);
        add(lbl4);
        txtUnidadesVendidas = new JTextField();
        txtUnidadesVendidas.setBounds(180, 140, 150, 30);
        add(txtUnidadesVendidas);

        JLabel lbl5 = new JLabel("Costo Final:");
        lbl5.setBounds(20, 180, 150, 30);
        add(lbl5);
        txtCostoFinal = new JTextField();
        txtCostoFinal.setBounds(180, 180, 150, 30);
        add(txtCostoFinal);

        JLabel lbl6 = new JLabel("Indicador:");
        lbl6.setBounds(20, 220, 150, 30);
        add(lbl6);
        txtIndicador = new JTextField("Activo");
        txtIndicador.setBounds(180, 220, 150, 30);
        add(txtIndicador);

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(120, 280, 120, 40);
        btnRegistrar.addActionListener(e -> registrarDetalleVenta());
        add(btnRegistrar);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private JTextField txtCodDetalleVenta;
    private JTextField txtCodVenta;
    private JTextField txtCodProducto;
    private JTextField txtUnidadesVendidas;
    private JTextField txtCostoFinal;
    private JTextField txtIndicador;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new IngresaDetalleVenta().setVisible(true));
    }
}