package pt.ipp.isep.dei.esoft.project.ui.gui.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import pt.ipp.isep.dei.esoft.project.Adapters.SortingAdapter;
import pt.ipp.isep.dei.esoft.project.DTO.VisitRequestDTO;
import pt.ipp.isep.dei.esoft.project.ENUMS.VisitRequestStatus;
import pt.ipp.isep.dei.esoft.project.application.controller.BookingListController;
import pt.ipp.isep.dei.esoft.project.domain.Employee;
import pt.ipp.isep.dei.esoft.project.domain.VisitRequest;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class BookingListGUIController implements Initializable {

    @FXML
    public DatePicker beginDatePicker;

    @FXML
    public DatePicker endDatePicker;

    @FXML
    public Button filterButton;

    @FXML
    public Button answerButton;

    @FXML
    private Button backButton;


    @FXML
    public ListView<VisitRequestDTO> visits;

    @FXML
    public Label topLabel;
    @FXML
    public Stage stage;
    @FXML
    public Scene scene;
    @FXML
    public Parent root;


    BookingListController bookingListController = new BookingListController();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }


    @FXML
    public void filterRequests() {
        LocalDate beginDate = getBeginDate();
        LocalDate endDate = getEndDate();
        ArrayList<VisitRequestDTO> visitsDTO = bookingListController.getVisitsDTOs();
        Employee loggedInAgent = bookingListController.getCurrentAgent();

        String sortingAlgorithmClassName = "pt.ipp.isep.dei.esoft.project.domain.BubbleSortAlgorithm";
        //"pt.ipp.isep.dei.esoft.project.domain.GnomeSortAlgorithm"
        SortingAdapter adapter = new SortingAdapter(sortingAlgorithmClassName);
        ArrayList<VisitRequestDTO> sortedVisitRequests = adapter.sortDTO(visitsDTO);
        visits.getItems().clear();
        for (int i = 0; i < sortedVisitRequests.size(); i++) {
            if ((loggedInAgent.equals(sortedVisitRequests.get(i).getAdvertisement().getAgent())) && ((sortedVisitRequests.get(i).getDate().isAfter(beginDate)) && (sortedVisitRequests.get(i).getDate().isBefore(endDate))) && (sortedVisitRequests.get(i).getStatus().equals(VisitRequestStatus.PENDING))) {
                visits.getItems().add(sortedVisitRequests.get(i));
            }
        }

    }

    public LocalDate getBeginDate() {
        LocalDate date = beginDatePicker.getValue();
        return date;
    }

    public LocalDate getEndDate() {
        LocalDate date = endDatePicker.getValue();
        return date;
    }



    public void switchToAnswerVisits(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/AnswerVisits.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void selectedRequest() throws IOException {
        VisitRequestDTO visitRequestDTO = visits.getSelectionModel().getSelectedItem();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/AnswerVisits.fxml"));
        root = loader.load();

        AnswerBookingGUIController answerBookingGUIController = loader.getController();
        answerBookingGUIController.setRequest(visitRequestDTO);
    }

    public void backToAgentMenu(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("/fxml/agentMenu.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


}