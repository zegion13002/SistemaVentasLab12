package vista;

import DAO.ProductoDAO;
import modelo.Producto;
import javax.swing.*;
import java.awt.event.*;

public class IngresaProducto extends JFrame {

    private JTextField txtCodigo, txtPrecio, txtStock, txtTipoProducto, txtIndicador;
    private JButton btnRegistrar;

    public IngresaProducto() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Registro de Productos");
        setSize(380, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblCodigo = new JLabel("Código Producto:");
        lblCodigo.setBounds(30, 30, 130, 25);
        add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(170, 30, 150, 25);
        add(txtCodigo);

        JLabel lblPrecio = new JLabel("Precio:");
        lblPrecio.setBounds(30, 70, 130, 25);
        add(lblPrecio);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(170, 70, 150, 25);
        add(txtPrecio);

        JLabel lblStock = new JLabel("Stock:");
        lblStock.setBounds(30, 110, 130, 25);
        add(lblStock);

        txtStock = new JTextField();
        txtStock.setBounds(170, 110, 150, 25);
        add(txtStock);

        JLabel lblTipo = new JLabel("Cod Tipo Producto:");
        lblTipo.setBounds(30, 150, 130, 25);
        add(lblTipo);

        txtTipoProducto = new JTextField();
        txtTipoProducto.setBounds(170, 150, 150, 25);
        add(txtTipoProducto);

        JLabel lblIndicador = new JLabel("Indicador:");
        lblIndicador.setBounds(30, 190, 130, 25);
        add(lblIndicador);

        txtIndicador = new JTextField();
        txtIndicador.setBounds(170, 190, 150, 25);
        add(txtIndicador);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(130, 230, 120, 30);
        add(btnRegistrar);

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarProducto();
            }
        });
    }

    private void registrarProducto() {
        try {
            Producto p = new Producto();
            p.setCodProducto(Integer.parseInt(txtCodigo.getText()));
            p.setPrecio(Float.parseFloat(txtPrecio.getText()));
            p.setStock(Integer.parseInt(txtStock.getText()));
            p.setCodTipoProducto(Integer.parseInt(txtTipoProducto.getText()));
            p.setIndicador(txtIndicador.getText());

            ProductoDAO dao = new ProductoDAO();
            dao.registrar(p);

            JOptionPane.showMessageDialog(this, "Producto registrado correctamente ?");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al registrar producto: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new IngresaProducto().setVisible(true);
    }
}