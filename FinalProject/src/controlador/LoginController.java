package controlador;

import javax.swing.JOptionPane;
import vista.LoginView;
import vista.PrincipalView;

public class LoginController {

    private LoginView vista;

    public LoginController(LoginView vista) {
        this.vista = vista;

// PROGRAME EL ESCUCHADOR LISTENER
        vista.btnIngresar.addActionListener(e -> validar());
    }

    private void validar() { //PARA SOLUCIONAR DATOS EN CELDAS MANUAL PARSE
        String usuario = vista.txtUsuario.getText();
        String clave = new String(vista.txtClave.getPassword());

//PROCESO DE VALIDACION CONDICIONALES (EQUALS  IGNOREEQUALS)
        if (usuario.equals("Operario") && clave.equals("Caliventas")) {
            PrincipalView principal = new PrincipalView();
            new ClienteController(principal);
            principal.setVisible(true);
            vista.dispose();
        } else {
            JOptionPane.showMessageDialog(vista, "DATOS INCORRECTOS");
        }
    }
}
