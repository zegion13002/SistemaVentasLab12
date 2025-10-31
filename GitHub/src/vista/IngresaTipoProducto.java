package vista;

import DAO.TipoProductoDAO;
import modelo.TipoProducto;
import javax.swing.*;
import java.awt.event.*;

public class IngresaTipoProducto extends JFrame {

    private JTextField txtCodigo, txtDescripcion, txtIndicador;
    private JButton btnRegistrar;

    public IngresaTipoProducto() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Registro Tipo de Producto");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblCodigo = new JLabel("Código:");
        lblCodigo.setBounds(30, 30, 100, 25);
        add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(140, 30, 150, 25);
        add(txtCodigo);

        JLabel lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setBounds(30, 70, 100, 25);
        add(lblDescripcion);

        txtDescripcion = new JTextField();
        txtDescripcion.setBounds(140, 70, 150, 25);
        add(txtDescripcion);

        JLabel lblIndicador = new JLabel("Indicador:");
        lblIndicador.setBounds(30, 110, 100, 25);
        add(lblIndicador);

        txtIndicador = new JTextField();
        txtIndicador.setBounds(140, 110, 150, 25);
        add(txtIndicador);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(110, 160, 120, 30);
        add(btnRegistrar);

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarTipoProducto();
            }
        });
    }

    private void registrarTipoProducto() {
        try {
            TipoProducto tp = new TipoProducto();
            tp.setCodTipoProducto(Integer.parseInt(txtCodigo.getText()));
            tp.setDesTipoProducto(txtDescripcion.getText());
            tp.setIndicador(txtIndicador.getText());

            TipoProductoDAO dao = new TipoProductoDAO();
            dao.registrar(tp);

            JOptionPane.showMessageDialog(this, "Tipo de producto registrado correctamente ?");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new IngresaTipoProducto().setVisible(true);
    }
}