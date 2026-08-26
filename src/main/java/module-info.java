module ni.edu.uam.registrousuario {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.registrousuario to javafx.fxml;
    exports ni.edu.uam.registrousuario;
}