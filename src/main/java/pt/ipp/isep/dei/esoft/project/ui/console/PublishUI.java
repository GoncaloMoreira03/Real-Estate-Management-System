package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.application.controller.PublishController;
import pt.ipp.isep.dei.esoft.project.domain.*;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;

public class PublishUI implements Runnable {
    /**
     * The client´s email address
     */
    private String emailAddress;
    private static final String EMAIL_REGEX = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}";

    private Employee agent;

    /**
     * The client´s attributes
     */
    private Client owner;

    /**
     * The type of request
     */
    private String requestType;

    /**
     * The type of property
     */
    private String propertyType;

    /**
     * The property's area
     */
    private double area;

    /**
     * The property's street name
     */
    private String streetName;

    /**
     * The property's city name
     */
    private String cityName;

    /**
     * The property's zip code
     */
    private String zipCode;

    /**
     * The property's district
     */
    private String district;

    /**
     * The property's photograph
     */
    private String photograph;

    /**
     * The property's distance from city
     */
    private double distanceFromCity;

    /**
     * The property's price
     */
    private double requestedPrice;

    /**
     * The property's number of bedrooms
     */
    private int numberBedrooms = -1;

    /**
     * The property's number of bathrooms
     */
    private int numberBathrooms = -1;

    /**
     * The property's number of parking spaces
     */
    private int numberParkingSpaces = -1;

    /**
     * The property's existence of basement
     */
    private int existenceBasement = -1;

    /**
     * The property's existence of loft
     */
    private int existenceLoft = -1;

    /**
     * The property's existence of sun exposure
     */
    private int sunExposure = -1;

    /**
     * The property's available equipments
     */
    private AvailableEquipment availableEquipments = new AvailableEquipment(0, 0);

    /**
     * The property's photograph URI list
     */
    ArrayList<String> photographURIList = new ArrayList<>();

    /**
     * The advertisement's commission
     */
    private Commission commission = new Commission(-1,-1);

    /**
     * The advertisement's date
     */
    private String date;

    private int advertisementID;
    private String agentPhone;
    private String agentName;
    private String ownerPhone;
    private String ownerName;
    private double salePrice;

    /**
     * The UI's controller
     */
    private final PublishController publishController = new PublishController();

    /**
     * Get controller
     *
     * @return controller
     */
    private PublishController getPublishController() {
        return publishController;
    }

    /**
     * Requests the client's email address and execute all the request data method
     */
    @Override
    public void run() {
        System.out.println("###### Publish a sale announcement ######");
        try {
            requestData();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    private void requestData() throws IOException{
        emailAddress = requestOwnersEmail();
        if (publishController.getClient(emailAddress) != null){
            System.out.println("The owner is registered in the system!");
        } else {
            System.out.println("The owner is not registered in the system.");
        }
        advertisementID = requestAdvertisementID();
        int option = displayPropertyTypeOptions();
        requestType = displayRequestTypeOptions();

        propertyType = PropertyType.getPropertyTypes()[0];
        area = requestArea();
        distanceFromCity = requestDistanceFromCity();
        requestedPrice = requestPrice();
        System.out.println();
        System.out.println("### Address ###");
        streetName = requestStreet();
        cityName = requestCity();
        zipCode = requestZipCode();
        district = requestDistrict();

        photograph = requestPhotographsURI();
        do {
            photographURIList = publishController.addPhotographsURIToList(photograph, photographURIList);
            photograph = Utils.readLineFromConsole("");
        } while (!Objects.equals(photograph, "FINISH"));

        int option2 = -1;
        int option3 = -1;
        int option4 = -1;
        if (option == 2 || option == 3) {
            propertyType = PropertyType.getPropertyTypes()[1];
            numberBedrooms = requestNumberBedrooms();

            option2 = displayNumberOfBathroomsOptions();
            if (option2 == 1) {
                numberBathrooms = Utils.readIntegerFromConsole("Number of bathrooms: ");
            } else {
                numberBathrooms = -1;
            }
            numberParkingSpaces = requestNumberParkingSpaces();

            option3 = displayAvailableEquipmentOptions();
            if (option3 == 1) {
                availableEquipments = new AvailableEquipment(displayAirConditioning(), displayCentralHeating());
            } else {
                availableEquipments = new AvailableEquipment(0, 0);
            }

            if (option == 3) {
                propertyType = PropertyType.getPropertyTypes()[2];
                existenceBasement = Utils.readIntegerFromConsole("Existence of Basement:\n" + "1 - Yes\n" + "2 - No\n");
                existenceLoft = Utils.readIntegerFromConsole("Existence of Loft:\n" + "1 - Yes\n" + "2 - No\n");

                option4 = displaySunExposureOptions();
                if (option4 == 1) {
                    sunExposure = Utils.readIntegerFromConsole("Sun Exposure:\n" + "1 - North\n" + "2 - South\n" + "3 - East\n" + "4 - West\n");
                } else {
                    sunExposure = -1;
                }
            }
        }

        int option5 = displayCommissionType();
        if (option5 == 1) {
            commission = new Commission(displayFixedAmmount());
            salePrice = requestedPrice + commission.getFixedAmmount();
        } else {
            commission = new Commission(displayPercentage());
            double percentage = commission.getPercentage();
            salePrice = requestedPrice + (requestedPrice*(percentage/100));
        }

        date = requestDate();
        agentPhone = publishController.getCurrentUserPhoneNumber();
        agentName = publishController.getCurrentUserName();
        ownerPhone = publishController.getOwnersPhoneNumber(emailAddress);
        ownerName = publishController.getOwnersName(emailAddress);
        System.out.println();
        System.out.println("Do you want to confirm the following information?");
        System.out.println();
        System.out.println("Owner's info: " + publishController.getClient(emailAddress));
        System.out.println();
        System.out.println("Advertisement ID: " + advertisementID);
        System.out.println("Property Type: " + propertyType);
        System.out.println("Area (square feet): " + area);
        System.out.println("Distance from city (miles): " + distanceFromCity);
        System.out.println("Requested Price (USD): " + requestedPrice);
        System.out.println();
        System.out.println("### Address ###");
        System.out.println("Street: " + streetName);
        System.out.println("City: " + cityName);
        System.out.println("Zip Code: " + zipCode);
        System.out.println("District: " + district);
        System.out.println();
        System.out.println("Photographs: " + photographURIList);
        if (option == 2 || option == 3) {
            System.out.println("Number of bedrooms: " + numberBedrooms);
            if (option2 == 1){
                System.out.println("Number of bathrooms: " + numberBathrooms);
            }
            System.out.println("Number of parking spaces: " + numberParkingSpaces);
            System.out.println();

            if (option3 == 1){
                System.out.println("### Available Equipments ### " + availableEquipments);
            }

            if (option == 3) {
                if (existenceBasement == 1){
                    System.out.println("Property has basement.");
                } else {
                    System.out.println("Property doesn't have basement.");
                }
                if (existenceLoft == 1){
                    System.out.println("Property has loft.");
                } else {
                    System.out.println("Property doesn't have loft.");
                }

                if (option4 == 1){
                    switch(sunExposure){
                        case 1:
                            System.out.println("Sun exposure: North");
                            break;
                        case 2:
                            System.out.println("Sun exposure: South");
                            break;
                        case 3:
                            System.out.println("Sun exposure: East");
                            break;
                        case 4:
                            System.out.println("Sun exposure: West");
                            break;
                    }
                }
            }
        }
        System.out.println();
        System.out.println("Commission: " + commission);
        System.out.println("Sale Price (USD): " + salePrice);
        System.out.println();
        System.out.println("Date (yyyy/mm/dd): " + date);

        boolean confirmation = Utils.confirm("Please confirm if you want to proceed with the publishment of the advertisement: (Yes/No)");
        if (confirmation) {
            agent = publishController.getCurrentAgent();
            if (!publishController.registerAddress(streetName, cityName, district, zipCode) ||
                    !publishController.createProperty(area, distanceFromCity, photograph, new Address(streetName, cityName, district, zipCode)) ||
                    !publishController.createResidence(area, distanceFromCity, photograph, new Address(streetName, cityName, district, zipCode), numberBedrooms, numberBathrooms, numberParkingSpaces, availableEquipments) ||
                    !publishController.createHouse(area, distanceFromCity, photograph, new Address(streetName, cityName, district, zipCode), numberBedrooms, numberBathrooms, numberParkingSpaces, availableEquipments, existenceBasement, existenceLoft, sunExposure) ||
                    !publishController.createAdvertisement(agent, publishController.getClient(emailAddress), advertisementID, new Property(area, distanceFromCity, photograph, new Address(streetName, cityName, district, zipCode)), propertyType, requestType,  date, salePrice, commission)) {
                System.out.println();
                System.out.println("The publishment of the advertisement failed!");
            } else {
                System.out.println();
                System.out.println("The publishment of the advertisement succeeded!");
                publishController.sendSMSMessageToOwner(ownerPhone, agentPhone, ownerName, streetName, cityName, district, zipCode, date, agentName);
            }
        } else {
            System.out.println();
            System.out.println("The publishment of the advertisement was cancelled!");
        }
    }

    /**
     * The request of the owner's email address
     *
     * @return displays "Owner's Email: "
     */
    private String requestOwnersEmail() {
        String email;
        do {
            email = Utils.readLineFromConsole("Owner's Email: ");
            if (!email.matches(EMAIL_REGEX)) {
                System.out.println("Invalid email format. Please enter a valid email address.");
            }
        } while (!email.matches(EMAIL_REGEX));
        return email;
    }

    /**
     * Displays type of request options
     *
     * @return type of request options
     */
    private String displayRequestTypeOptions() {
        return Utils.readLineFromConsole("Type of request:\n" + "1 - Sale\n" + "2 - Rent\n");
    }

    /**
     * Requests the photograph's URI
     *
     * @return displays "Photographs URI: (Type 'FINISH' when you're done.)"
     */
    private String requestPhotographsURI() {
        return Utils.readLineFromConsole("Photographs URI: (Type 'FINISH' when you're done.)");
    }

    /**
     * Requests the property's area
     *
     * @return displays "Area (m2): "
     */
    private double requestArea() {
        return Utils.readDoubleFromConsole("Area (square feet): ");
    }

    public int requestAdvertisementID() {
        return Utils.readIntegerFromConsole("Advertisement ID: ");
    }

    /**
     * Requests the property's distance from the city centre
     *
     * @return displays "Distance from the city centre: "
     */
    private double requestDistanceFromCity() {
        return Utils.readDoubleFromConsole("Distance from city centre (miles): ");
    }

    private double requestPrice() {
        return Utils.readDoubleFromConsole("Requested Price (USD): ");
    }

    /**
     * Requests the property's street name
     *
     * @return displays "Street name: "
     */
    private String requestStreet() {
        return Utils.readLineFromConsole("Street name: ");
    }

    /**
     * Requests the property's city name
     *
     * @return displays "City name: "
     */
    private String requestCity() {
        return Utils.readLineFromConsole("City name: ");
    }

    /**
     * Requests the property's zip code
     *
     * @return displays "Zip code: "
     */
    private String requestZipCode() {
        String zipCode;
        do {
            try {
                zipCode = Utils.readLineFromConsole("Zip code: ");
                if (zipCode.length() != 5) {
                    throw new IllegalArgumentException("Zip code must be 5 digits.");
                }
                Integer.parseInt(zipCode); // Ensure it's a valid integer
                break; // Break the loop if no exception is thrown
            } catch (NumberFormatException e) {
                System.out.println("Invalid zip code format. Please enter a 5-digit number.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (true);
        return zipCode;
    }

    /**
     * Requests the property's district
     *
     * @return displays "District: "
     */
    private String requestDistrict() {
        return Utils.readLineFromConsole("District: ");
    }

    /**
     * Requests the property's number of bedrooms
     *
     * @return displays "Number of bedrooms: "
     */
    private int requestNumberBedrooms() {
        return Utils.readIntegerFromConsole("Number of bedrooms: ");
    }

    /**
     * Requests the property's number of parking spaces
     *
     * @return displays "Number of parking spaces: "
     */
    private int requestNumberParkingSpaces() {
        return Utils.readIntegerFromConsole("Number of parking spaces: ");
    }

    /**
     * Displays types of properties options
     *
     * @return displays "Type of property:\n" + "1 - Land\n" + "2 - Apartment\n" + "3 - House\n"
     */
    private int displayPropertyTypeOptions() {
        return Utils.readIntegerFromConsole("Type of property:\n" + "1 - Land\n" + "2 - Apartment\n" + "3 - House\n");
    }

    /**
     * Displays the property's number of bathrooms options
     *
     * @return displays "Do you want to put the number of bathrooms?\n" + "1 - Yes\n" + "2 - No\n"
     */
    private int displayNumberOfBathroomsOptions() {
        return Utils.readIntegerFromConsole("Do you want to put the number of bathrooms?\n" + "1 - Yes\n" + "2 - No\n");
    }

    /**
     * Displays the property's sun exposure options
     *
     * @return displays "Do you want to put the sun exposure?\n" + "1 - Yes\n" + "2 - No\n"
     */
    private int displaySunExposureOptions() {
        return Utils.readIntegerFromConsole("Do you want to put the sun exposure?\n" + "1 - Yes\n" + "2 - No\n");
    }

    /**
     * Displays the property's available equipment options
     *
     * @return displays "Do you want to put the number of available equipments?\n" + "1 - Yes\n" + "2 - No\n"
     */
    private int displayAvailableEquipmentOptions() {
        return Utils.readIntegerFromConsole("Do you want to put the number of available equipments?\n" + "1 - Yes\n" + "2 - No\n");
    }

    /**
     * Requests the property's number of air conditioning
     *
     * @return displays "Number of air conditioning: "
     */
    private int displayAirConditioning() {
        return Utils.readIntegerFromConsole("Number of air conditioning: ");
    }

    /**
     * Requests the property's number of central heating
     *
     * @return displays "Number of central heating: "
     */
    private int displayCentralHeating() {
        return Utils.readIntegerFromConsole("Number of central heating: ");
    }

    /**
     * Requests the advertisement's date
     *
     * @return displays "Date: "
     */
    private String requestDate() {
        String date;
        do {
            try {
                date = Utils.readLineFromConsole("Date (yyyy/mm/dd): ");
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
                dateFormat.setLenient(false);
                Date parsedDate = dateFormat.parse(date);
                break; // Break the loop if no exception is thrown
            } catch (ParseException e) {
                System.out.println("Invalid date format. Please enter the date in yyyy/mm/dd format.");
            }
        } while (true);
        return date;
    }
    private int displayCommissionType() {
        return Utils.readIntegerFromConsole("Type of commission:\n" + "1 - Fixed Ammount\n" + "2 - Percentage\n");
    }

    /**
     * Displays the commission's fixed ammount
     *
     * @return displays "Fixed ammount: "
     */
    private double displayFixedAmmount() {
        return Utils.readDoubleFromConsole("Fixed ammount: ");
    }

    /**
     * Displays the commission's percentage
     *
     * @return displays "Percentage: "
     */
    private int displayPercentage() {
        return Utils.readIntegerFromConsole("Percentage: ");
    }

}