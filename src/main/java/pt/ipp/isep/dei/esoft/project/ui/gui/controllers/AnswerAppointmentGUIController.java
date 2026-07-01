package pt.ipp.isep.dei.esoft.project.ui.gui.controllers;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import pt.ipp.isep.dei.esoft.project.DTO.AdvertisementDTO;
import pt.ipp.isep.dei.esoft.project.DTO.ClientDTO;
import pt.ipp.isep.dei.esoft.project.DTO.VisitRequestDTO;
import pt.ipp.isep.dei.esoft.project.Mappers.VisitRequestMapper;
import pt.ipp.isep.dei.esoft.project.application.controller.AnswerAppointmentController;
import pt.ipp.isep.dei.esoft.project.application.controller.ManageBookingRequestController;
import pt.ipp.isep.dei.esoft.project.domain.Advertisement;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class AnswerAppointmentGUIController implements Initializable{

    @FXML
    public Stage stage;
    @FXML
    public Scene scene;
    @FXML
    public Parent root;

    @FXML
    private Button acceptButton;
    @FXML
    private Button rejectButton;

    @FXML
    private Label topLabel;
    @FXML
    private Button backButton;

    @FXML
    private Label label1;

    @FXML
    private Label label2;

    @FXML
    private Label label3;

    @FXML
    private Label label4;

    @FXML
    private Label label5;

    @FXML
    private Label label6;

    AnswerAppointmentController controller = new AnswerAppointmentController();

    private ClientDTO clientDTO = controller.getClientDTO();
    private Advertisement advertisements = controller.getAdvertisementByClientEmail(clientDTO.getEmailAddress(), controller.getVisitRequestDTOs());

    private VisitRequestDTO visitRequestDTO = controller.getVisitRequest(advertisements,controller.getVisitRequestDTOs());


    public void back(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/clientMenu.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void acceptingAppointment(){
        topLabel.setText("Appointment accepted with success");
    }

    public void rejectingAppointment(){
        topLabel.setText("Appointment rejected with success");

    }

    public void displayAgentInfo(Advertisement advertisements){

        label1.setText("The agent name:"+advertisements.getAgent().getName());
        label2.setText("The agent's phone number:"+advertisements.getAgent().getPhoneNumber());
        label3.setText("The property info:"+advertisements.getProperty().toString());

    }


    public void displayVisitRequestInfo(VisitRequestDTO visitRequestDTO){

        label4.setText("Appointment date:"+visitRequestDTO.getDate());
        label5.setText("Appointment starting time:"+visitRequestDTO.getStartTime());
        label6.setText("Appointment end time:"+visitRequestDTO.getEndTime());

    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        displayAgentInfo(advertisements);
        displayVisitRequestInfo(visitRequestDTO);
        controller.sendNotification("The client"+clientDTO.getName()+"is seeing the appointment request");
    }


}
