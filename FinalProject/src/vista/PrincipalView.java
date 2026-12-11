package vista;

import javax.swing.*;
import controlador.LoginController;
import paneles.PanelEventos;
import paneles.PanelClientes;

public class PrincipalView extends JFrame {

    private final PanelEventos panelEventos;
    private final PanelClientes panelClientes;

    public PrincipalView() {

        setTitle("EventosYa");

        setSize(650, 450);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(null);

        JTabbedPane pestañas = new JTabbedPane();

        panelEventos = new PanelEventos();
        panelClientes = new PanelClientes();
        JPanel panel3 = new paneles.CerrarSesion();

        pestañas.addTab("Eventos", panelEventos);

        pestañas.addTab("Clientes", panelClientes);

        pestañas.addTab("Cerrar Sesion", panel3);

        pestañas.setBounds(0, 0, 650, 450);

        add(pestañas);

        pestañas.addChangeListener(e -> {
            if (pestañas.getSelectedIndex() == 2) {
                dispose();

                LoginView login = new LoginView();
                new LoginController(login);
                login.setVisible(true);
            }
        });

    }

    public PanelEventos getPanelEventos() {
        return panelEventos;
    }

    public PanelClientes getPanelClientes() {
        return panelClientes;
    }

}
