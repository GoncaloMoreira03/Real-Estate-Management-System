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
import pt.ipp.isep.dei.esoft.project.ui.console.ListEmployeeUI;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class NetworkRoleGUIController implements Initializable {

    @FXML
    private Button list;

    @FXML
    private Button deals;

    @FXML
    private Button divide;

    @FXML
    private Button logout;


    @FXML
    private Label topLabel;

    @FXML
    private Stage stage;
    @FXML
    private Scene scene;
    @FXML
    private Parent root;

    public void listDeals(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/ListDeals.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void listEmployees(ActionEvent event){
        topLabel.setText("This functionality is only available through console");
        ListEmployeeUI ui = new ListEmployeeUI();
        ui.run();
    }

    public void divideStores(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("/fxml/DivideStores.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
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
