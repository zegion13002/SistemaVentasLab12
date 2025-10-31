package vista;

import DAO.clienteDAO;
import modelo.Cliente;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class IngresaCliente extends JFrame {

    // Componentes
    private JTextField txtCodCliente, txtNombres, txtApePaterno, txtApeMaterno, txtRuc, txtRazon, txtTelefono, txtIndicador;
    private JButton btnIngresar;

    public IngresaCliente() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Registro de Cliente");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblCodCliente = new JLabel("Código Cliente:");
        lblCodCliente.setBounds(30, 30, 100, 25);
        add(lblCodCliente);

        txtCodCliente = new JTextField();
        txtCodCliente.setBounds(150, 30, 200, 25);
        add(txtCodCliente);

        JLabel lblNombres = new JLabel("Nombres:");
        lblNombres.setBounds(30, 65, 100, 25);
        add(lblNombres);

        txtNombres = new JTextField();
        txtNombres.setBounds(150, 65, 200, 25);
        add(txtNombres);

        JLabel lblApePaterno = new JLabel("Apellido Paterno:");
        lblApePaterno.setBounds(30, 100, 120, 25);
        add(lblApePaterno);

        txtApePaterno = new JTextField();
        txtApePaterno.setBounds(150, 100, 200, 25);
        add(txtApePaterno);

        JLabel lblApeMaterno = new JLabel("Apellido Materno:");
        lblApeMaterno.setBounds(30, 135, 120, 25);
        add(lblApeMaterno);

        txtApeMaterno = new JTextField();
        txtApeMaterno.setBounds(150, 135, 200, 25);
        add(txtApeMaterno);

        JLabel lblRuc = new JLabel("RUC:");
        lblRuc.setBounds(30, 170, 100, 25);
        add(lblRuc);

        txtRuc = new JTextField();
        txtRuc.setBounds(150, 170, 200, 25);
        add(txtRuc);

        JLabel lblRazon = new JLabel("Razón Social:");
        lblRazon.setBounds(30, 205, 100, 25);
        add(lblRazon);

        txtRazon = new JTextField();
        txtRazon.setBounds(150, 205, 200, 25);
        add(txtRazon);

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(30, 240, 100, 25);
        add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(150, 240, 200, 25);
        add(txtTelefono);

        JLabel lblIndicador = new JLabel("Indicador:");
        lblIndicador.setBounds(30, 275, 100, 25);
        add(lblIndicador);

        txtIndicador = new JTextField();
        txtIndicador.setBounds(150, 275, 200, 25);
        add(txtIndicador);

        btnIngresar = new JButton("Registrar Cliente");
        btnIngresar.setBounds(120, 320, 150, 30);
        add(btnIngresar);

        // Acción del botón
        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnIngresarActionPerformed(e);
            }
        });
    }

    private void btnIngresarActionPerformed(ActionEvent evt) {
        try {
            Cliente c = new Cliente();
            c.setCodCliente(Integer.parseInt(txtCodCliente.getText()));
            c.setNombres(txtNombres.getText());
            c.setApe_Paterno(txtApePaterno.getText());
            c.setApe_Materno(txtApeMaterno.getText());
            c.setRuc(txtRuc.getText());
            c.setRazonSocial(Integer.parseInt(txtRazon.getText())); // es INT en la BD
            c.setTelefono(txtTelefono.getText());
            c.setIndicador(txtIndicador.getText());

            clienteDAO dao = new clienteDAO();
            dao.registrar(c);

            JOptionPane.showMessageDialog(this, "Cliente registrado correctamente ?");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al registrar cliente ?: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new IngresaCliente().setVisible(true);
    }
}