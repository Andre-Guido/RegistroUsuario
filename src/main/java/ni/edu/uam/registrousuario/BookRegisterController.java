package ni.edu.uam.registrousuario;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class BookRegisterController {

    @FXML
    private TextField txtTitulo;

    @FXML
    private TextField txtAutor;

    @FXML
    private TextField txtISBN;

    @FXML
    private TextField txtCategoria;

    @FXML
    private TextField txtPrecio;

    @FXML
    private PasswordField txtClave;

    @FXML
    private void guardarLibroAlert(){
        String titulo = txtTitulo.getText();
        String autor = txtAutor.getText();
        String isbn = txtISBN.getText();
        String categoria = txtCategoria.getText();
        Double precio = Double.parseDouble(txtPrecio.getText());
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Información del Libro");
        alert.setHeaderText("Ingreso del libro");
        alert.setContentText("Título: " + titulo + "." + "\nAutor: " + autor +"." +  "\nISBN: " + isbn + "." + "\nCategoría: " + categoria + "." + "\nPrecio (USD): " + precio + ".");
        alert.showAndWait();
    }

    @FXML
    private void limpiarFormulario() {
        txtTitulo.clear();
        txtAutor.clear();
        txtISBN.clear();
        txtCategoria.clear();
        txtPrecio.clear();
        txtClave.clear();
    }
}
