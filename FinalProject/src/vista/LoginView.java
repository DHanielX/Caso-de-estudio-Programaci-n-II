package vista;

import javax.swing.*; //OBJETOS JAVA GRAFICOS

public class LoginView extends JFrame {
// INTERFACES ELEMENTOS SEGUROS ENCAPSULAMIENTO

    public JTextField txtUsuario;
    public JPasswordField txtClave;
    public JButton btnIngresar;
//ALIMENTAR GRAFICAMENTE LA VISTA

    public LoginView() {
        setTitle("Boletatú");
        setSize(400, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
//PROGRAMAR LOS ELEMENTOS PARA USUARIO
        JLabel lbltitulo = new JLabel("Login");
        lbltitulo.setBounds(150, 20, 150, 60);
        add(lbltitulo);

        JLabel lblUsuario = new JLabel("Usuario: ");
        lblUsuario.setBounds(30, 100, 80, 30);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(110, 100, 200, 30);
        add(txtUsuario);

        JLabel lblClave = new JLabel("Contraseña: ");
        lblClave.setBounds(30, 170, 80, 30);
        add(lblClave);

        txtClave = new JPasswordField();
        txtClave.setBounds(110, 170, 200, 30);
        add(txtClave);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(110, 300, 160, 30);
        add(btnIngresar);
    }
}
