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
import pt.ipp.isep.dei.esoft.project.DTO.DealsDTO;
import pt.ipp.isep.dei.esoft.project.application.controller.AnalyseDealsController;
import pt.ipp.isep.dei.esoft.project.repository.StaticticsRepository;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class DealsAnalysisGUIController implements Initializable {

    private final AnalyseDealsController controller = new AnalyseDealsController();

    private List<DealsDTO> deals = controller.getDeals();

    private StaticticsRepository statisticsRepository = controller.getStatisticsRepository();

    private double confidenceLevel;

    private int independentVariable;

    @FXML
    private MenuButton regression;

    @FXML
    private MenuItem simple;

    @FXML
    private MenuItem multiple;

    @FXML
    private MenuButton confidence;

    @FXML
    private MenuItem ninety;

    @FXML
    private MenuItem ninetyFive;

    @FXML
    private MenuItem ninetyNine;

    @FXML
    private MenuButton variable;

    @FXML
    private MenuItem area;

    @FXML
    private MenuItem distance;

    @FXML
    private MenuItem bedroom;

    @FXML
    private MenuItem bathroom;

    @FXML
    private MenuItem parking;

    @FXML
    private Button back;

    @FXML
    private ListView<String> information;

    @FXML
    private Label warnings;

    @FXML
    public Stage stage;
    @FXML
    public Scene scene;
    @FXML
    public Parent root;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    }


    public void back(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("/fxml/storeMenu.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void multipleRegression(){
        if (confidenceLevel == 0.0)
            warnings.setText("You must choose a confidence level");
        else
            calcMultipleRegression(deals, confidenceLevel);
    }

    public void simpleRegression(){
        if (confidenceLevel == 0 || independentVariable == 0)
            warnings.setText("You must choose a confidence level and an independent variable");
        else{
            if (independentVariable == 1)
                calcSimpleRegressionArea(deals, confidenceLevel);
            if (independentVariable == 2)
                calcSimpleRegressionDistance(deals, confidenceLevel);
            if(independentVariable == 3)
                calcSimpleRegressionBedrooms(deals, confidenceLevel);
            if (independentVariable == 4)
                calcSimpleRegressionBathrooms(deals, confidenceLevel);
            if (independentVariable == 5)
                calcSimpleRegressionParkingSpaces(deals, confidenceLevel);
        }

    }

    public void calcMultipleRegression(List<DealsDTO> deals, double confidenceLevel) {
        information.getItems().clear();
        List<String> statistics = statisticsRepository.calcMultipleRegression(deals, confidenceLevel);
        information.getItems().add((controller.multiRegressionToString(statistics)));
    }

    public void calcSimpleRegressionArea(List<DealsDTO> deals, double confidenceLevel) {
        information.getItems().clear();
        List<String> statistics = statisticsRepository.calcSimpleRegressionArea(deals, confidenceLevel);
        information.getItems().add(controller.simpleRegressionToString(statistics, 1));
    }

    public void calcSimpleRegressionDistance(List<DealsDTO> deals, double confidenceLevel) {
        information.getItems().clear();
        List<String> statistics = statisticsRepository.calcSimpleRegressionArea(deals, confidenceLevel);
        information.getItems().add(controller.simpleRegressionToString(statistics, 2));
    }

    public void calcSimpleRegressionBedrooms(List<DealsDTO> deals, double confidenceLevel) {
        information.getItems().clear();
        List<String> statistics = statisticsRepository.calcSimpleRegressionArea(deals, confidenceLevel);
        information.getItems().add(controller.simpleRegressionToString(statistics, 3));
    }

    public void calcSimpleRegressionBathrooms(List<DealsDTO> deals, double confidenceLevel) {
        information.getItems().clear();
        List<String> statistics = statisticsRepository.calcSimpleRegressionArea(deals, confidenceLevel);
        information.getItems().add(controller.simpleRegressionToString(statistics, 4));
    }

    public void calcSimpleRegressionParkingSpaces(List<DealsDTO> deals, double confidenceLevel) {
        information.getItems().clear();
        List<String> statistics = statisticsRepository.calcSimpleRegressionArea(deals, confidenceLevel);
        information.getItems().add(controller.simpleRegressionToString(statistics, 5));
    }

    public void setConfidenceLevelTo90(){
        confidenceLevel = 90;
    }

    public void setConfidenceLevelTo95(){
        confidenceLevel = 95;
    }

    public void setConfidenceLevelTo99(){
        confidenceLevel = 99;
    }

    public void setVariableToArea(){
        independentVariable = 1;
    }

    public void setVariableToDistance(){
        independentVariable = 2;
    }

    public void setVariableToBedrooms(){
        independentVariable = 3;
    }

    public void setVariableToBathrooms(){
        independentVariable = 4;
    }

    public void setVariableToParking(){
        independentVariable = 5;
    }

}
