package ni.edu.uam.registrousuario;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class BookRegisterApplication extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader loader = new FXMLLoader(UserFormApplication.class.getResource("BookRegister-view.fxml"));
        Scene scene = new Scene(loader.load(), 550,550);
        primaryStage.setTitle("Registro de Libro");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
