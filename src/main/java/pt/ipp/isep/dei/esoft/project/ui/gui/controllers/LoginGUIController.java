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
import pt.ipp.isep.dei.esoft.project.application.controller.authorization.AuthenticationController;
import pt.ipp.isep.dei.esoft.project.ui.console.authorization.AuthenticationUI;
import pt.ipp.isep.dei.esoft.project.ui.console.menu.*;
import pt.ipp.isep.dei.esoft.project.ui.console.menu.MenuItem;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;
import pt.isep.lei.esoft.auth.mappers.dto.UserRoleDTO;

import java.io.IOException;
import java.net.URL;
import java.util.*;

public class LoginGUIController implements Initializable {
    @FXML
    public Button btnLogin;
    @FXML
    public PasswordField txtPassword;
    @FXML
    public TextField txtUserId;

    @FXML
    public Label title;

    @FXML
    public Scene scene;

    @FXML
    public Parent root;

    @FXML
    private Stage stage;



    AuthenticationController authenticationController = new AuthenticationController();

    @FXML
    private boolean doLogin() {
        int maxAttempts = 3;
        boolean success = false;
        do {
            maxAttempts--;
            String id = getId();
            String pwd = getPass();

            success = authenticationController.doLogin(id, pwd);
            if (!success) {
                title.setText("You have  " + maxAttempts + " more attempt(s).");
            }
            if (success)
                title.setText("Logged in");

        } while (!success && maxAttempts > 0);
        return success;
    }
    @FXML
    private String getId() {
        String id = txtUserId.getText();
        return id;
    }

    @FXML
    private String getPass() {
        String pwd = txtPassword.getText();
        return pwd;
    }
    @FXML
    private void accessMenu(ActionEvent event) throws IOException {
        boolean success = doLogin();

        if (success) {
            List<UserRoleDTO> roles = this.authenticationController.getUserRoles();
            if ((roles == null) || (roles.isEmpty())) {
                System.out.println("No role assigned to user.");
            } else {
                UserRoleDTO role = selectsRole(roles);
                if (!Objects.isNull(role)) {
                    List<MenuItem> rolesUI = getMenuItemForRoles();
                    this.redirectToRoleGUI(rolesUI, role, event);
                } else {
                    System.out.println("No role selected.");
                }
            }
        }
        this.logout();
    }

    private UserRoleDTO selectsRole(List<UserRoleDTO> roles) {
        if (roles.size() == 1) {
            return roles.get(0);
        } else {
            return (UserRoleDTO) Utils.showAndSelectOne(roles, "Select the role you want to adopt in this session:");
        }
    }

    private List<MenuItem> getMenuItemForRoles() {
        List<MenuItem> rolesUI = new ArrayList<>();
        rolesUI.add(new MenuItem(AuthenticationController.ROLE_ADMIN, new AdminUI()));
        rolesUI.add(new MenuItem(AuthenticationController.ROLE_AGENT, new AgentUI()));
        rolesUI.add(new MenuItem(AuthenticationController.ROLE_CLIENT, new ClientUI()));
        rolesUI.add(new MenuItem(AuthenticationController.ROLE_NETWORKMANAGER, new NetworkManagerUI()));
        rolesUI.add(new MenuItem(AuthenticationController.ROLE_STOREMANAGER, new StoreManagerUI()));
        //TODO: Complete with other user roles and related RoleUI
        return rolesUI;
    }

    public void redirectToRoleGUI(List<MenuItem> rolesUI, UserRoleDTO role, ActionEvent event) throws IOException {
        boolean found = false;
        Iterator<MenuItem> it = rolesUI.iterator();
        while (it.hasNext() && !found) {
            MenuItem item = it.next();
            found = item.hasDescription(role.getDescription());
            if (found) {

                if (role.getDescription().equalsIgnoreCase(AuthenticationController.ROLE_ADMIN))
                    switchToAdminMenu(event);
                if (role.getDescription().equalsIgnoreCase(AuthenticationController.ROLE_AGENT))
                    switchToAgentMenu(event);
                if (role.getDescription().equalsIgnoreCase(AuthenticationController.ROLE_CLIENT))
                    switchToClientMenu(event);
                if (role.getDescription().equalsIgnoreCase(AuthenticationController.ROLE_NETWORKMANAGER))
                    switchToNetworkManagerMenu(event);
                if (role.getDescription().equalsIgnoreCase(AuthenticationController.ROLE_STOREMANAGER))
                    switchToStoreManagerMenu(event);
            }
        }
    }

    public void switchToAdminMenu(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("/fxml/adminMenu.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void switchToAgentMenu(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("/fxml/agentMenu.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void switchToClientMenu(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/clientMenu.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void switchToNetworkManagerMenu(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/networkMenu.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void switchToStoreManagerMenu(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("/fxml/storeMenu.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }



    public void logout(){
        authenticationController.doLogout();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    }
}
