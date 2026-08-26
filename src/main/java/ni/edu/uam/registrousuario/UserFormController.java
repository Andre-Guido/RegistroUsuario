package ni.edu.uam.registrousuario;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class UserFormController {
    @FXML
    private TextField txtName;

    @FXML
    private TextField txtUser;

    @FXML
    private PasswordField txtPassword;

     @FXML
    private Label lblInformation;

     @FXML
    private void mostrarDatos(){
         String nombre = txtName.getText();
         String usuario = txtUser.getText();
         String password = txtPassword.getText();

         lblInformation.setText("Nombre: " + nombre + "\nUsuario: " + usuario + "\nPassword: " + password);
     }
}
