package vista;
import javax.swing.*;
import controlador.LoginController;

public class PrincipalView extends JFrame {
 
    public PrincipalView() {

        setTitle("EventosYa");

        setSize(650,450);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(null);


       JTabbedPane pestañas =new JTabbedPane();
       
       JPanel panel1 = new paneles.PanelEventos();
       JPanel panel2 = new paneles.PanelClientes();
       JPanel panel3 = new paneles.CerrarSesion();
       

        pestañas.addTab("Eventos",panel1);

        pestañas.addTab("Clientes",panel2);

        pestañas.addTab("Cerrar Sesion", panel3);

        pestañas.setBounds(0,0,650,450);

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

}

 