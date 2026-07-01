package pt.ipp.isep.dei.esoft.project.ui.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;

public class MainGUI extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(new File("C:\\Users\\Admin\\Desktop\\ISEP\\1º Ano\\2º Semestre\\LAPR2\\Projeto Integrador\\lei-23-s2-1da-g04\\src\\main\\resources\\fxml\\ListVisits.fxml").toURL());
        Scene scene = new Scene(loader.load(),320,240);
        stage.setTitle("Welcome!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
