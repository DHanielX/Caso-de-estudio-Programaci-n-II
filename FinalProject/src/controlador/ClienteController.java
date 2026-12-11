package controlador;

import javax.swing.JComboBox;
import javax.swing.JToggleButton;
import vista.PrincipalView;
import java.text.ParseException;
import javax.swing.JOptionPane;
import modelo.RegistroCompras;
import paneles.PanelClientes;

public class ClienteController {

    private static final RegistroCompras registro = new RegistroCompras();
    private final PanelClientes panelClientes;

    public ClienteController(PrincipalView vista) {

        this.panelClientes = vista.getPanelClientes();
        JToggleButton[] botones = vista.getPanelEventos().getBotonesConcierto();
        JComboBox<String> combo = vista.getPanelClientes().getComboConciertos();

        for (int i = 0; i < botones.length; i++) {
            int indiceConcierto = i;

            combo.addItem(botones[i].getText());
            botones[i].addActionListener(e -> combo.setSelectedIndex(indiceConcierto));
        }

        combo.setSelectedIndex(-1);

        combo.addActionListener(e -> {
            int indiceConcierto = combo.getSelectedIndex();

            if (indiceConcierto >= 0) {
                botones[indiceConcierto].setSelected(true);
            }
        });

        panelClientes.btnValidarDatos.addActionListener(e
                -> panelClientes.habilitarPago(leerCompra() != null));

        panelClientes.btnRegistrarCompra.addActionListener(e -> registrarCompra());

        actualizarAreaCompras();
    }

    private RegistroCompras.Compra leerCompra() {
        String nombre = panelClientes.txtNombre.getText().trim();
        String apellido = panelClientes.txtApellido.getText().trim();
        String cedula = panelClientes.txtCedula.getText().trim();
        String concierto = (String) panelClientes.getComboConciertos().getSelectedItem();

        if (nombre.isEmpty() || apellido.isEmpty()) {
            avisar("Escribe el primer nombre y el primer apellido.");
            return null;
        }

        if (!cedula.matches("[0-9]+")) {
            avisar("Escribe la cédula usando solo números.");
            return null;
        }

        if (concierto == null) {
            avisar("Selecciona un concierto.");
            return null;
        }

        try {
            panelClientes.spnCantidad.commitEdit();
        } catch (ParseException ex) {
            avisar("Escribe una cantidad válida entre 1 y 3.");
            return null;
        }

        int cantidad = (Integer) panelClientes.spnCantidad.getValue();
        int disponibles = registro.cupoDisponible(cedula);

        if (cantidad < 1 || cantidad > 3) {
            avisar("La cantidad debe estar entre 1 y 3.");
            return null;
        }

        if (cantidad > disponibles) {
            avisar("A esta cédula le quedan " + disponibles + " boletas disponibles.");
            return null;
        }

        return new RegistroCompras.Compra(
                nombre, apellido, cedula, concierto, cantidad,
                panelClientes.getFormaPago()
        );
    }

    private void registrarCompra() {
        RegistroCompras.Compra compra = leerCompra();

        if (compra == null) {
            panelClientes.habilitarPago(false);
            return;
        }

        if (compra.pago() == null) {
            avisar("Selecciona débito o crédito.");
            return;
        }

        if (!registro.registrar(compra)) {
            avisar("La compra supera el límite de boletas por cédula.");
            return;
        }

        actualizarAreaCompras();
        panelClientes.habilitarPago(false);
        avisar("Compra registrada correctamente.");
    }

    private void actualizarAreaCompras() {
        StringBuilder texto = new StringBuilder();

        for (RegistroCompras.Compra compra : registro.getCompras()) {
            texto.append(compra.nombre()).append(" ").append(compra.apellido()).append("\n")
                    .append("Cédula: ").append(compra.cedula()).append("\n")
                    .append(compra.concierto()).append("\n")
                    .append(compra.cantidad()).append(" boleta(s) | ")
                    .append(compra.pago()).append("\n\n");
        }

        panelClientes.mostrarCompras(texto.toString());
    }

    private void avisar(String mensaje) {
        JOptionPane.showMessageDialog(panelClientes, mensaje);
    }
}
