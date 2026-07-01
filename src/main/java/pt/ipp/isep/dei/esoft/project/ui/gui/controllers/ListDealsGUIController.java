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
import pt.ipp.isep.dei.esoft.project.DTO.PurchaseOrderDTO;
import pt.ipp.isep.dei.esoft.project.application.controller.ListDealsController;
import pt.ipp.isep.dei.esoft.project.domain.PurchaseOrder;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ListDealsGUIController implements Initializable {

    ListDealsController controller = new ListDealsController();

    List<PurchaseOrder> deals = controller.getListOfDeals();

    @FXML
    private ListView<PurchaseOrder> listView;

    @FXML
    private MenuButton gnomeSort;

    @FXML
    private MenuItem gnomeAscending;

    @FXML
    private MenuItem gnomeDescending;

    @FXML
    private MenuButton bubbleSort;

    @FXML
    private MenuItem bubbleAscending;

    @FXML
    private MenuItem bubbleDescending;

    @FXML
    private Button backButton;

    @FXML
    private Button showButton;

    @FXML
    public Stage stage;
    @FXML
    public Scene scene;
    @FXML
    public Parent root;

    public void showDeals(){
        listView.getItems().clear();
        for (int i = 0; i < deals.size(); i++) {
            listView.getItems().add(deals.get(i));
        }
    }

    public void sortGnomeAscending(){
        deals = controller.getListByGnomeSort(1);
        showDeals();
    }

    public void sortBubbleDescending(){
        deals = controller.getListByBubbleSort(2);
        showDeals();
    }

    public void sortBubbleAscending(){
        deals = controller.getListByBubbleSort(1);
        showDeals();
    }

    public void sortGnomeDescending(){
        deals = controller.getListByGnomeSort(2);
        showDeals();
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
