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
import org.apache.commons.math3.ode.events.Action;
import pt.ipp.isep.dei.esoft.project.ui.console.AddRequestUI;
import pt.ipp.isep.dei.esoft.project.ui.console.OrderUI;
import pt.ipp.isep.dei.esoft.project.ui.console.ScheduleVisitUI;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;


public class ClientRoleGUIController implements Initializable {

    @FXML
    private Label topLabel;

    @FXML
    private Button requestButton;

    @FXML
    private Button visitButton;

    @FXML
    private Button orderButton;

    @FXML
    private Button appointmentButton;

    @FXML
    private Button logout;

    @FXML
    public Stage stage;
    @FXML
    public Scene scene;
    @FXML
    public Parent root;

    public void initialize() {

    }

    public void submitARequest(ActionEvent event){
        topLabel.setText("This functionality is only available through console");
        AddRequestUI ui = new AddRequestUI();
        ui.run();
    }

    public void scheduleAVisit(ActionEvent event){
        topLabel.setText("This functionality is only available through console");
        ScheduleVisitUI ui = new ScheduleVisitUI();
        ui.run();
    }
    public void makeAnOrder(ActionEvent event){
        topLabel.setText("This functionality is only available through console");
        OrderUI ui = new OrderUI();
        ui.run();
    }

    public void appointmentRequest(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/AnswerAppointment.fxml"));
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
