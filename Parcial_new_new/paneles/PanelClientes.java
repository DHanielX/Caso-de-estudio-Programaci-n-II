package paneles;
import javax.swing.*;
public class PanelClientes extends JPanel{
    
     public JLabel lblTitulo;
     public JTextField txtNombre;
     public JTextField txtApellido;
     public JTextField txtCedula;
     public JRadioButton rdbEfectivo;
     public JRadioButton rdbTarjeta;

    public PanelClientes(){
    setLayout(null);

    lblTitulo = new JLabel("Proceso de Compra");
    lblTitulo.setBounds(250,20,150,30);
    add(lblTitulo);

    JLabel lblNombreC = new JLabel("Nombre: ");
    lblNombreC.setBounds(20,55,150,30);
    add(lblNombreC);

    txtNombre = new JTextField();
    txtNombre.setBounds(75,55,250,30);
    add(txtNombre);

    
    JLabel lblApellidoC = new JLabel("Apellido: ");
    lblApellidoC.setBounds(20,105,250,30);
    add(lblApellidoC); 

    txtApellido = new JTextField();
    txtApellido.setBounds(75,105,250,30);
    add(txtApellido);

    JLabel lblCedula = new JLabel("Cedúla: ");
    lblCedula.setBounds(20,155,250,30);
    add(lblCedula);

    txtCedula = new JTextField();
    txtCedula.setBounds(75,155,250,30);
    add(txtCedula);

    JLabel lblPago = new JLabel("Forma de pago:");
    lblPago.setBounds(20,205,150,30);
    add(lblPago);

    rdbEfectivo = new JRadioButton("Efectivo");
    rdbEfectivo.setBounds(150,205,100,30);
    add(rdbEfectivo);

    rdbTarjeta = new JRadioButton("Tarjeta");
    rdbTarjeta.setBounds(250,205,100,30);
    add(rdbTarjeta);

    ButtonGroup grupoPago = new ButtonGroup();
    grupoPago.add(rdbEfectivo);
    grupoPago.add(rdbTarjeta);
    rdbEfectivo.setSelected(true);

    }

    public String getFormaPago() {
        if (rdbTarjeta.isSelected()) {
            return "Tarjeta";
        }
        return "Efectivo";
    }

}