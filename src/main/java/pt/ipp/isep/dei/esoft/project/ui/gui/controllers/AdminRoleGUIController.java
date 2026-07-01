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
import javafx.stage.Stage;
import pt.ipp.isep.dei.esoft.project.ui.console.*;
import pt.ipp.isep.dei.esoft.project.ui.console.authorization.AuthenticationUI;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AdminRoleGUIController implements Initializable{

    @FXML
    private Button store;

    @FXML
    private Button employee;

    @FXML
    private Button accessStores;

    @FXML
    private Button importFile;

    @FXML
    private Label topLabel;

    @FXML
    private Button logout;

    @FXML
    public Stage stage;
    @FXML
    public Scene scene;
    @FXML
    public Parent root;

    public void registerAStore(ActionEvent event){
        topLabel.setText("This functionality is only available through console");
        RegisterStoreUI ui = new RegisterStoreUI();
        ui.run();

    }


    public void registerAnEmployee(ActionEvent event){
        topLabel.setText("This functionality is only available through console");
        RegisterEmployeeUI ui = new RegisterEmployeeUI();
        ui.run();

    }

    public void accessStores(ActionEvent event){
        topLabel.setText("This functionality is only available through console");
        ListUI ui = new ListUI();
        ui.run();
    }

    public void importFiles(ActionEvent event){
        topLabel.setText("This functionality is only available through console");
        LegacySystemUI ui = new LegacySystemUI();
        ui.run();

    }

    public void logout(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/Login.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
