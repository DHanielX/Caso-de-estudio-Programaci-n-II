package vista;

import controlador.LoginController;

public class Main {
      public static void main(String[] args) {
       java.awt.EventQueue.invokeLater(() -> {
           LoginView login =  new LoginView();
           new LoginController(login);
           login.setVisible(true);
 
       });
   }
    
}
