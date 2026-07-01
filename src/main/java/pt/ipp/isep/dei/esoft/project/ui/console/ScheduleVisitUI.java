package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.DTO.AdvertisementDTO;
import pt.ipp.isep.dei.esoft.project.DTO.AdvertisementRequestDTO;
import pt.ipp.isep.dei.esoft.project.application.controller.ScheduleVisitController;
import pt.ipp.isep.dei.esoft.project.domain.Advertisement;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * User interface class for scheduling property visits.
 */
public class ScheduleVisitUI implements Runnable {
    private int advertisementID;
    private Advertisement advertisement;
    private String clientName;
    private String clientPhoneNumber;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private final ScheduleVisitController controller = new ScheduleVisitController();
    Scanner sc = new Scanner(System.in);

    /**
     * Gets the ScheduleVisitController instance.
     *
     * @return The ScheduleVisitController instance.
     */
    private ScheduleVisitController getController() {
        return controller;
    }

    /**
     * Runs the schedule visit user interface.
     */
    @Override
    public void run() {
        System.out.println("###### Leave a message to the agent to schedule a visit to a property ######");

        try {
            requestData();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Requests the necessary data for scheduling a property visit.
     *
     * @throws IOException If an I/O error occurs.
     */
    private void requestData() throws IOException {
        System.out.println("#### Message ####");

        clientName = controller.getCurrentClientName();
        System.out.println("Name: " + clientName);

        clientPhoneNumber = controller.getCurrentClientPhoneNumber();
        System.out.println("Phone Number: " + clientPhoneNumber);
        System.out.println();

        int response;
        do {
            request();
            confirmation();
            response = displayAnotherRequestToScheduleVisitOptions();
        } while (response != 2);
    }

    /**
     * Prompts the user to enter the date for the visit.
     *
     * @return The date entered by the user.
     */
    private LocalDate requestDate() {
        while (true) {
            try {
                System.out.println("Date (yyyy/MM/dd): ");
                String date = sc.nextLine();
                return LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format! Please enter the date in the format yyyy/MM/dd.");
            }
        }
    }

    /**
     * Prompts the user to enter the start time for the visit.
     *
     * @return The start time entered by the user.
     */
    private LocalTime requestStartTime() {
        while (true) {
            try {
                System.out.println("Start Time: (HH:mm)");
                String time = sc.nextLine();
                return LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm"));
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format! Please enter the time in the format HH:mm.");
            }
        }
    }

    /**
     * Prompts the user to enter the end time for the visit.
     *
     * @return The end time entered by the user.
     */
    private LocalTime requestEndTime() {
        while (true) {
            try {
                System.out.println("End Time: (HH:mm)");
                String time = sc.nextLine();
                return LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm"));
            } catch (DateTimeParseException e) {
                System.out.println("Invalid time format! Please enter the time in the format HH:mm.");
            }
        }
    }

    /**
     * Displays the options for scheduling another visit and reads the user's choice.
     *
     * @return The choice made by the user (1 for Yes, 2 for No).
     */
    private int displayAnotherRequestToScheduleVisitOptions() {
        return Utils.readIntegerFromConsole("Do you want to schedule another visit to a property?\n" + "1 - Yes\n" + "2 - No\n");
    }

    /**
     * Requests the necessary information to schedule a visit.
     */
    private void request() {
        ArrayList<Advertisement> advertisementsList = controller.getAdvertisements();
        ArrayList<Advertisement> filteredList = advertisementsList;

        if (!advertisementsList.isEmpty()) {
            filteredList = controller.getAdvertisementsSortedFromTheMostRecentToTheOldest(advertisementsList);
            controller.showAdvertisementsByOrder(filteredList);
        } else {
            System.out.println("There are no available properties to visit!");
        }

        advertisementID = selectPropertyToVisit(advertisementsList);
        date = requestDate();
        startTime = requestStartTime();
        endTime = requestEndTime();
        advertisement = filteredList.get(advertisementID - 1);
    }

    /**
     * Prompts the user to select a property to visit.
     *
     * @param advertisementList The list of available advertisements.
     * @return The selected property ID.
     */
    private int selectPropertyToVisit(ArrayList<Advertisement> advertisementList) {
        int propertyID = Utils.readIntegerFromConsole("Select the property ID you wish to make a visit:\n");

        if (propertyID >= 1 && propertyID <= advertisementList.size()) {
            return propertyID;
        } else {
            System.out.println("Invalid property number!");
            return -1;
        }
    }

    /**
     * Confirms the information and schedules the visit.
     *
     * @throws IOException If an I/O error occurs.
     */
    private void confirmation() throws IOException {
        System.out.println("Do you want to confirm the following information?");
        System.out.println();
        System.out.println("Client Name: " + clientName);
        System.out.println("Client Phone Number: " + clientPhoneNumber);
        System.out.println("Property: " + advertisementID);
        System.out.println("Date: " + date);
        System.out.println("Start Time: " + startTime);
        System.out.println("End Time: " + endTime);

        if (!controller.isOverlappingSchedules(date, startTime, endTime)) {
            System.out.println("The request to schedule a visit has been sent to an agent. Please wait for confirmation!");

            boolean confirmation = Utils.confirm("Please confirm if you want to proceed with the request to schedule a visit to a property: (Yes/No)");

            if (confirmation) {
                controller.createVisit(advertisement, date, startTime, endTime);
                System.out.println();
                System.out.println("The request to schedule a visit to a property succeeded!");
                controller.saveVisitRequest(clientName, advertisementID, clientPhoneNumber, advertisement, date, startTime, endTime);
            } else {
                System.out.println();
                System.out.println("The request to schedule a visit to a property failed!");
            }
        } else {
            System.out.println();
            System.out.println("The visit you tried to schedule overlaps with an existing one. Please choose a different time or date!");
        }
    }
}