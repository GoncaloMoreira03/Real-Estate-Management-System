package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.application.controller.RegisterEmployeeController;
import pt.ipp.isep.dei.esoft.project.domain.*;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.util.List;

/**
 * The RegisterEmployeeUI class represents the user interface for registering a new employee.
 * <p>
 * It allows the user to select the role and store for the employee and input the employee's personal information and address.
 *
 * @author 1211846
 */

public class RegisterEmployeeUI implements Runnable {

    private RegisterEmployeeController registerEmployeeController = new RegisterEmployeeController();

    /**
     * Constructs a new instance of RegisterEmployeeUI.
     */
    public RegisterEmployeeUI() {

    }

    /**
     * Starts the RegisterEmployeeUI and allows the user to register a new employee.
     * <p>
     * Displays the available roles and stores and prompts the user to select one for the employee.
     * <p>
     * Prompts the user to input the employee's personal information and address.
     * <p>
     * Asks for confirmation before registering the employee.
     */

    @Override
    public void run() {
// Get available roles and stores
        List<OrganizationRole> roleList = registerEmployeeController.getRoles();
        List<Store> storeList = registerEmployeeController.getStoreList();
        // Display roles
        System.out.println("Roles");
        for (int i = 0; i < roleList.size(); i++) {
            System.out.printf("%d%s%n", i, roleList.get(i));
        }
        // Select organization role
        OrganizationRole organizationRole;
        organizationRole = roleList.get(Utils.readIntegerFromConsole("Insert the role number:"));
        // Display stores
        System.out.println("Stores");

        for (int i = 0; i < storeList.size(); i++) {
            System.out.printf("%d%s%n", i, storeList.get(i));
        }
        // Select store
        Store store;
        store = storeList.get(Utils.readIntegerFromConsole("Insert de Store number: "));
// Input employee information
        System.out.println("Welcome to the Register Employee UI");
        System.out.println("------------------------------------------------------------------------------");
        String name = Utils.readLineFromConsole("Insert Employee name:  ");
        System.out.println("------------------------------------------------------------------------------");
        String passportCardNumber = Utils.readLineFromConsole("Insert Passport Number: ");
        System.out.println("------------------------------------------------------------------------------");
        String taxNumber = Utils.readLineFromConsole("Insert Tax Number: ");
        System.out.println("------------------------------------------------------------------------------");
        String emailAddress = Utils.readLineFromConsole("Insert email address: ");
        System.out.println("------------------------------------------------------------------------------");
        String phoneNumber = Utils.readLineFromConsole("Insert phone number: ");
        System.out.println("------------------------------------------------------------------------------");
        System.out.println("Address of the employee: ");
// Input employee address
        String district = Utils.readLineFromConsole("District: ");
        String cityName = Utils.readLineFromConsole("City: ");
        String streetName = Utils.readLineFromConsole("Street: ");
        String zipCode = Utils.readLineFromConsole("Zip Code: ");
        System.out.println("------------------------------------------------------------------------------");

// Confirm registration
        boolean confirmation = Utils.confirm("Please confirm if you want to proceed with the registration of the employee: (Yes/No)");
        if (confirmation) {
            if (!registerEmployeeController.registerEmployee(new Employee(name, passportCardNumber, taxNumber, emailAddress, phoneNumber, organizationRole, new Address(streetName, cityName, district, zipCode), store))) {
                System.out.println();
                System.out.println("The registration of the employee failed!");
            } else {
                System.out.println();
                System.out.println("The registration of the employee succeeded!");
            }

        } else {
            System.out.println();
            System.out.println("The registration of the store employee was cancelled!");
        }

    }
}
