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
import pt.ipp.isep.dei.esoft.project.ui.console.ManagePurchaseOrderUI;
import pt.ipp.isep.dei.esoft.project.ui.console.OrderUI;
import pt.ipp.isep.dei.esoft.project.ui.console.PublishRequestUI;
import pt.ipp.isep.dei.esoft.project.ui.console.PublishUI;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AgentRoleGUIController implements Initializable {

    @FXML
    private Button announcement;

    @FXML
    private Button request;

    @FXML
    private Button orders;

    @FXML
    private Button booking;

    @FXML
    private Button logout;

    @FXML
    private Label topLabel;

    @FXML
    public Stage stage;
    @FXML
    public Scene scene;
    @FXML
    public Parent root;
    public void publishAnnouncement(ActionEvent event){
        topLabel.setText("This functionality is only available through console");
        PublishUI ui = new PublishUI();
        ui.run();
    }

    public void publishRequest(ActionEvent event){
        topLabel.setText("This functionality is only available through console");
        PublishRequestUI ui = new PublishRequestUI();
        ui.run();
    }

    public void purchaseOrders(ActionEvent event){
        topLabel.setText("This functionality is only available through console");
        ManagePurchaseOrderUI ui = new ManagePurchaseOrderUI();
        ui.run();
    }

    public void bookingRequest(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/ListVisits.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void logout(ActionEvent event) throws IOException{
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
