package pt.ipp.isep.dei.esoft.project.ui.gui.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pt.ipp.isep.dei.esoft.project.application.controller.DivideIntoSubsetsController;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class DivideStoresGUIController implements Initializable {

    DivideIntoSubsetsController divideIntoSubsetsController = new DivideIntoSubsetsController();

    @FXML
    private Button backButton;

    @FXML
    private Button divideButton;

    @FXML
    private TextField txtField;

    @FXML
    private Label mainLabel;
    @FXML

    public Stage stage;
    @FXML
    public Scene scene;
    @FXML
    public Parent root;



    public int getNumberOfStores(){
        int number = Integer.parseInt(txtField.getText());
        return number;
    }

    public void divide(){
        int numberOfStores = getNumberOfStores();
        mainLabel.setText(divideIntoSubsetsController.generateSubsets(numberOfStores));
    }

    public void back(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/networkMenu.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
