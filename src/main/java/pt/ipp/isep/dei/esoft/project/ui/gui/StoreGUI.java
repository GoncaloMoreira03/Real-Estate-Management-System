package pt.ipp.isep.dei.esoft.project.ui.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StoreGUI extends Application implements Runnable {
    @Override
    public void run() {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/storeMenu.fxml"));
        Scene scene = new Scene(loader.load(), 600, 400);
        stage.setTitle("Store Menu");
        stage.setScene(scene);
        stage.show();
    }
}
