package paneles;

import javax.swing.*;

public class PanelClientes extends JPanel {

    public JLabel lblTitulo;
    public JTextField txtNombre;
    public JTextField txtApellido;
    public JTextField txtCedula;
    public JRadioButton rdbDebito;
    public JRadioButton rdbCredito;
    public JSpinner spnCantidad;
    public JButton btnValidarDatos;
    public JButton btnRegistrarCompra;
    private JTextArea areaCompras;
    private final JComboBox<String> comboConciertos;

    public PanelClientes() {
        setLayout(null);

        lblTitulo = new JLabel("Proceso de Compra");
        lblTitulo.setBounds(250, 20, 150, 30);
        add(lblTitulo);

        JLabel lblNombreC = new JLabel("Nombre: ");
        lblNombreC.setBounds(20, 55, 150, 30);
        add(lblNombreC);

        txtNombre = new JTextField();
        txtNombre.setBounds(75, 55, 250, 30);
        add(txtNombre);

        JLabel lblApellidoC = new JLabel("Apellido: ");
        lblApellidoC.setBounds(20, 105, 250, 30);
        add(lblApellidoC);

        txtApellido = new JTextField();
        txtApellido.setBounds(75, 105, 250, 30);
        add(txtApellido);

        JLabel lblCedula = new JLabel("Cedúla: ");
        lblCedula.setBounds(20, 155, 250, 30);
        add(lblCedula);

        txtCedula = new JTextField();
        txtCedula.setBounds(75, 155, 250, 30);
        add(txtCedula);

        JLabel lblConcierto = new JLabel("Concierto:");
        lblConcierto.setBounds(20, 205, 80, 30);
        add(lblConcierto);

        comboConciertos = new JComboBox<>();
        comboConciertos.setBounds(105, 205, 270, 30);
        add(comboConciertos);

        JLabel lblCantidad = new JLabel("Boletas:");
        lblCantidad.setBounds(20, 245, 75, 30);
        add(lblCantidad);

        spnCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 3, 1));
        spnCantidad.setBounds(105, 245, 60, 30);
        add(spnCantidad);

        btnValidarDatos = new JButton("Validar datos");
        btnValidarDatos.setBounds(185, 245, 155, 30);
        add(btnValidarDatos);

        rdbDebito = new JRadioButton("Débito");
        rdbDebito.setBounds(20, 285, 90, 30);
        add(rdbDebito);

        rdbCredito = new JRadioButton("Crédito");
        rdbCredito.setBounds(115, 285, 90, 30);
        add(rdbCredito);

        ButtonGroup grupoPago = new ButtonGroup();
        grupoPago.add(rdbDebito);
        grupoPago.add(rdbCredito);

        btnRegistrarCompra = new JButton("Registrar compra");
        btnRegistrarCompra.setBounds(20, 325, 180, 30);
        add(btnRegistrarCompra);

        JLabel lblCompras = new JLabel("Compras registradas");
        lblCompras.setBounds(395, 55, 215, 30);
        add(lblCompras);

        areaCompras = new JTextArea();
        areaCompras.setEditable(false);
        areaCompras.setLineWrap(true);
        areaCompras.setWrapStyleWord(true);

        JScrollPane scrollCompras = new JScrollPane(areaCompras);
        scrollCompras.setBounds(395, 90, 225, 265);
        add(scrollCompras);

        habilitarPago(false);
    }

    public JComboBox<String> getComboConciertos() {
        return comboConciertos;
    }

    public String getFormaPago() {
        if (rdbDebito.isSelected()) {
            return "Débito";
        }
        if (rdbCredito.isSelected()) {
            return "Crédito";
        }
        return null;
    }

    public void habilitarPago(boolean habilitado) {
        rdbDebito.setEnabled(habilitado);
        rdbCredito.setEnabled(habilitado);
        btnRegistrarCompra.setEnabled(habilitado);
    }

    public void mostrarCompras(String texto) {
        areaCompras.setText(texto);
        areaCompras.setCaretPosition(areaCompras.getDocument().getLength());
    }

}
