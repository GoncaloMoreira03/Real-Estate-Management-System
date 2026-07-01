package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.application.controller.RegisterStoreController;
import pt.ipp.isep.dei.esoft.project.domain.Address;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

/**
 * The RegisterStoreUI class represents the user interface for registering a store.
 * <p>
 * It implements the Runnable interface.
 */
public class RegisterStoreUI implements Runnable {

    /**
     * The RegisterStoreController responsible for handling the registration of a store.
     */
    private final RegisterStoreController registerStoreController = new RegisterStoreController();

    /**
     * The run method overrides the Runnable interface's run method and is responsible for running the user interface.
     */
    @Override
    public void run() {
        /**
         * Displays welcome message.
         */
        System.out.println("## Welcome to the Register Store UI ##");

        /**
         * Reads the address data from the user.
         */
        System.out.println("---------------------------");
        System.out.println("Address of the store: ");
        String district = Utils.readLineFromConsole("District: ");
        String cityName = Utils.readLineFromConsole("City: ");
        String streetName = Utils.readLineFromConsole("Street: ");
        String zipCode = readValidZipCode();
        System.out.println("---------------------------");

        /**
         * Reads the store data from the user.
         */
        System.out.println("Data of the store: ");
        String id = Utils.readLineFromConsole("ID: ");
        String designation = Utils.readLineFromConsole("Designation: ");
        String phoneNumber = readValidPhoneNumber();
        String email = readValidEmail();
        System.out.println("---------------------------");

        /**
         * Displays the address and store data for confirmation by the user.
         */
        System.out.println("Do you want to confirm the following information?");
        System.out.println();
        System.out.println("The address data: ");
        System.out.println("District: " + district);
        System.out.println("City: " + cityName);
        System.out.println("Street: " + streetName);
        System.out.println("Zip Code: " + zipCode);
        System.out.println();
        System.out.println("---------------------------");
        System.out.println();
        System.out.println("The store data: ");
        System.out.println("ID: " + id);
        System.out.println("Designation: " + designation);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("E-mail: " + email);

        /**
         * Asks for confirmation from the user before proceeding with the registration.
         */
        boolean confirmation = Utils.confirm("Please confirm if you want to proceed with the registration of the store: (Yes/No)");

        if (confirmation) {
            /**
             * Calls the RegisterStoreController to register the store and the address.
             */
            if (!registerStoreController.registerAddress(district, cityName, streetName, zipCode) ||
                    !registerStoreController.registerStore(new Address(streetName, cityName, district, zipCode), id, designation, phoneNumber, email)) {
                System.out.println();
                System.out.println("The registration of the store failed!");
            } else {
                System.out.println();
                System.out.println("The registration of the store succeeded!");
            }
        } else {
            System.out.println();
            System.out.println("The registration of the store was cancelled!");
        }
    }

    /**
     * Reads a valid 5-digit zip code from the user.
     *
     * @return The valid zip code entered by the user.
     */
    private String readValidZipCode() {
        while (true) {
            try {
                String zipCode = Utils.readLineFromConsole("Zip Code (5 digits): ");
                if (zipCode.matches("\\d{5}")) {
                    return zipCode;
                } else {
                    throw new IllegalArgumentException("Invalid zip code! Please enter a 5-digit zip code.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    /**
     * Reads a valid phone number (in the format xxx-xxx-xxxx) from the user.
     *
     * @return The valid phone number entered by the user.
     */
    private String readValidPhoneNumber() {
        while (true) {
            try {
                String phoneNumber = Utils.readLineFromConsole("Phone Number (xxx-xxx-xxxx): ");
                if (phoneNumber.matches("\\d{3}-\\d{3}-\\d{4}")) {
                    return phoneNumber;
                } else {
                    throw new IllegalArgumentException("Invalid phone number! Please enter a phone number in the format xxx-xxx-xxxx.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }


    private String readValidEmail() {
        while (true) {
            try {
                String email = Utils.readLineFromConsole("E-mail: ");
                if (isValidEmail(email)) {
                    return email;
                } else {
                    throw new IllegalArgumentException("Invalid email address! Please enter a valid email address.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private boolean isValidEmail(String email) {
        String EMAIL_REGEX = "[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}";
        return email.matches(EMAIL_REGEX);
    }

}