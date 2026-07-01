package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.application.controller.RegisterAccountController;
import pt.ipp.isep.dei.esoft.project.domain.Address;
import pt.ipp.isep.dei.esoft.project.domain.Client;
import pt.ipp.isep.dei.esoft.project.domain.Person;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.io.IOException;

/**
 * User interface class for registering a new account.
 */
public class RegisterAccountUI implements Runnable {
    private String name;
    private String emailAddress;
    private String password;
    private String passportCardNumber;
    private String taxNumber;
    private String phoneNumber;
    private String streetName;
    private String cityName;
    private String zipCode;
    private String district;
    private final RegisterAccountController registerAccountController = new RegisterAccountController();

    /**
     * Gets the RegisterAccountController instance.
     *
     * @return The RegisterAccountController instance.
     */
    private RegisterAccountController getController() {
        return registerAccountController;
    }

    /**
     * Runs the register account user interface.
     */
    @Override
    public void run() {
        System.out.println("###### Register in the system as a client ######");
        int option = displayAddress();
        requestData(option);

        System.out.println();

        System.out.println("The account data: ");
        System.out.println("-----------------------");
        System.out.println("Name: " + name);
        System.out.println("E-mail Address: " + emailAddress);
        System.out.println("Password: " + password);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("PassPort Card Number: " + passportCardNumber);
        System.out.println("Tax Number: " + taxNumber);

        System.out.println();

        System.out.println("The address data: ");
        System.out.println("-----------------------");
        System.out.println("The District Name: " + district);
        System.out.println("The City Name: " + cityName);
        System.out.println("The Street Name: " + streetName);
        System.out.println("The Zip Code (xxxxx): " + zipCode);

        boolean confirmation = Utils.confirm("Please confirm if you want to proceed with the registration of the account: (Yes/No)");
        if (confirmation && option == 1) {
            if (!registerAccountController.registerAccount(name, passportCardNumber, taxNumber, emailAddress, phoneNumber, password, new Address(streetName, cityName, district, zipCode))) {
                System.out.println();
                System.out.println("The registration of the account failed!");
            } else {
                registerAccountController.addUserWithRole(name, emailAddress, password, "CLIENT");
                System.out.println();
                System.out.println("The registration of the account succeeded!");
            }

        } else if (confirmation && option != 1) {
            if (!registerAccountController.registerAccount(name, passportCardNumber, taxNumber, emailAddress, phoneNumber, password)) {
                System.out.println();
                System.out.println("The registration of the account failed!");
            } else {
                registerAccountController.addUserWithRole(name, emailAddress, password, "CLIENT");
                System.out.println();
                System.out.println("The registration of the account succeeded!");
            }

        } else {
            System.out.println();
            System.out.println("The registration of the account was cancelled!");

        }
    }

    /**
     * Requests the necessary data for registering an account.
     *
     * @param option The address option chosen by the user.
     */
    private void requestData(int option) {
        System.out.println("The user data: ");
        System.out.println();
        name = requestName();
        emailAddress = readValidEmail();
        password = requestPassword();
        passportCardNumber = requestPassportCardNumber();
        taxNumber = requestTaxNumber();
        phoneNumber = readValidPhoneNumber();

        if (option == 1) {
            System.out.println("The Address data: ");
            streetName = requestStreet();
            cityName = requestCity();
            zipCode = readValidZipCode();
            district = requestDistrict();
        }
    }

    /**
     * Prompts the user to enter their name.
     *
     * @return The name entered by the user.
     */
    private String requestName() {
        return Utils.readLineFromConsole("Name: ");
    }


    /**
     * Prompts the user to enter their password.
     *
     * @return The password entered by the user.
     */
    private String requestPassword() {
        return Utils.readLineFromConsole("Password: ");
    }

    /**
     * Prompts the user to enter their passport card number.
     *
     * @return The passport card number entered by the user.
     */
    private String requestPassportCardNumber() {
        while (true) {
            try {
                String passportCardNumber = Utils.readLineFromConsole("Passport card number (xxxxxxxxx): ");
                if (passportCardNumber.matches("\\d{9}")) {
                    return passportCardNumber;
                } else {
                    throw new IllegalArgumentException("Invalid passport card number! Please enter a 9-digit number.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * Prompts the user to enter their tax number.
     *
     * @return The tax number entered by the user.
     */
    private String requestTaxNumber() {
        while (true) {
            try {
                String taxNumber = Utils.readLineFromConsole("Tax number (xxx-xx-xxxx): ");
                if (taxNumber.matches("\\d{3}-\\d{2}-\\d{4}")) {
                    return taxNumber;
                } else {
                    throw new IllegalArgumentException("Invalid tax number! Please enter a tax number in the format xxx-xx-xxxx.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    /**
     * Prompts the user to enter their phone number.
     *
     * @return The phone number entered by the user.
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

    /**
     * Prompts the user to enter the street name for their address.
     *
     * @return The street name entered by the user.
     */
    private String requestStreet() {
        return Utils.readLineFromConsole("Street name: ");
    }

    /**
     * Prompts the user to enter the city name for their address.
     *
     * @return The city name entered by the user.
     */
    private String requestCity() {
        return Utils.readLineFromConsole("City name: ");
    }

    /**
     * Prompts the user to enter the zip code for their address.
     *
     * @return The zip code entered by the user.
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
     * Prompts the user to enter the district for their address.
     *
     * @return The district entered by the user.
     */
    private String requestDistrict() {
        return Utils.readLineFromConsole("District: ");
    }

    /**
     * Displays the address option to the user and reads their choice.
     *
     * @return The address option chosen by the user.
     */
    private int displayAddress() {
        return Utils.readIntegerFromConsole("Do you want to register with address?\n" + "1 - Yes\n" + "2 - No\n");
    }
}