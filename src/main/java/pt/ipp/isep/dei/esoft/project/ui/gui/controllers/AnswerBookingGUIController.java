package pt.ipp.isep.dei.esoft.project.ui.gui.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import pt.ipp.isep.dei.esoft.project.DTO.VisitRequestDTO;
import pt.ipp.isep.dei.esoft.project.application.controller.ManageBookingRequestController;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AnswerBookingGUIController implements Initializable {

    @FXML
    public Stage stage;
    @FXML
    public Scene scene;
    @FXML
    public Parent root;

    @FXML
    public Button returnButton;

    @FXML
    public Button answerButton;

    @FXML
    public TextField textField = new TextField();

    public static VisitRequestDTO chosenRequest;


    String response;

    ManageBookingRequestController manageBookingRequestController = new ManageBookingRequestController();
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    public void switchToListVisits(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/ListVisits.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void setRequest(VisitRequestDTO visitRequest){
        chosenRequest = visitRequest;
    }
    public void respondToRequest(ActionEvent event){
        response = textField.getText();
        manageBookingRequestController.respondBookingRequest(response, chosenRequest);

    }
}
