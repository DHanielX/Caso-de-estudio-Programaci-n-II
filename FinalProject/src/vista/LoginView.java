package vista;

import java.awt.Color;
import java.awt.Image; //OBJETOS JAVA GRAFICOS
import java.io.File;
import javax.swing.*;

public class LoginView extends JFrame {
// INTERFACES ELEMENTOS SEGUROS ENCAPSULAMIENTO

    public JTextField txtUsuario;
    public JPasswordField txtClave;
    public JButton btnIngresar;
//ALIMENTAR GRAFICAMENTE LA VISTA

    public LoginView() {
        setTitle("CaliVentas");
        setSize(400, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(37, 150, 190));
//PROGRAMAR LOS ELEMENTOS PARA USUARIO
        JLabel lbltitulo = new JLabel("Login");
        lbltitulo.setBounds(175, 135, 150, 30);
        add(lbltitulo);

        ImageIcon icono = cargarIcono();
        JLabel lblImagen = new JLabel(icono);
        lblImagen.setBounds(145, 40, 100, 100);
        add(lblImagen);

        JLabel lblUsuario = new JLabel("Usuario: ");
        lblUsuario.setBounds(30, 170, 80, 30);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(110, 170, 200, 30);
        add(txtUsuario);

        JLabel lblClave = new JLabel("Contraseña: ");
        lblClave.setBounds(30, 230, 80, 30);
        add(lblClave);

        txtClave = new JPasswordField();
        txtClave.setBounds(110, 230, 200, 30);
        add(txtClave);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(110, 330, 160, 30);
        btnIngresar.setBackground(Color.WHITE);
        add(btnIngresar);
    }

    private ImageIcon cargarIcono() {
        File archivo = new File("src/images.png");
        if (!archivo.exists()) {
            archivo = new File("FinalProject/src/src/images.png");
        }

        if (archivo.exists()) {
            ImageIcon original = new ImageIcon(archivo.getAbsolutePath());
            Image imagen = original.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            return new ImageIcon(imagen);
        }

        return new ImageIcon();
    }
}
