package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.DTO.AdvertisementRequestDTO;
import pt.ipp.isep.dei.esoft.project.application.controller.PublishRequestController;
import pt.ipp.isep.dei.esoft.project.domain.Commission;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.io.IOException;
import java.util.ArrayList;

/**
 * User interface class for publishing advertisement requests.
 */
public class PublishRequestUI implements Runnable {
    private AdvertisementRequestDTO advertisementRequest;
    private Commission commission = new Commission(-1, -1);
    private String date;
    private int requestID;
    private double salePrice;
    private String message;
    private final PublishRequestController controller = new PublishRequestController();

    /**
     * Runs the publish request user interface.
     */
    @Override
    public void run() {
        System.out.println("###### Show list of property announcement requests ######");
        try {
            requestData();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Requests data from the user to publish an advertisement request.
     *
     * @throws IOException If an I/O error occurs.
     */
    private void requestData() throws IOException {
        showRequests();

        showRequestSelected(advertisementRequest);
        int option = displayAcceptanceTypeOptions();
        if (option == 1) {
            int option2 = displayCommissionType();
            if (option2 == 1) {
                commission = new Commission(displayFixedAmount());
                double fixedAmount = commission.getFixedAmmount();
                salePrice = advertisementRequest.getRequestedPrice() + fixedAmount;
            } else {
                commission = new Commission(displayPercentage());
                double percentage = commission.getPercentage();
                salePrice = advertisementRequest.getRequestedPrice() + (advertisementRequest.getRequestedPrice() * (percentage / 100));
            }

            date = requestDate();
            System.out.println("Do you want to confirm the following information?");
            System.out.println();
            System.out.println(advertisementRequest);
            System.out.println();
            System.out.println("Commission: " + commission);
            System.out.println("Sale Price: " + salePrice);
            System.out.println();
            System.out.println("Date: " + date);
            boolean confirmation = Utils.confirm("Please confirm if you want to proceed with the publication of the advertisement: (Yes/No)");
            if (confirmation) {
                if (!controller.createAdvertisementFromRequest(advertisementRequest, salePrice, date, commission)) {
                    System.out.println();
                    System.out.println("The publication of the advertisement failed!");
                } else {
                    System.out.println();
                    System.out.println("The publication of the advertisement succeeded!");
                }
            } else {
                System.out.println();
                System.out.println("The publication of the advertisement was cancelled!");
            }
        } else {
            boolean confirmation = Utils.confirm("Please confirm if you want to decline the request: (Yes/No)");
            if (confirmation) {
                controller.declineRequest(advertisementRequest);
                message = requestMessage();
                System.out.println("The request has been denied!");
                controller.sendMessageEmailToClient(advertisementRequest.getEmailAddress(), message);
            } else {
                System.out.println("You can still publish the request!");
            }
        }

    }

    /**
     * Displays the acceptance type options to the user.
     *
     * @return The selected option.
     */
    private int displayAcceptanceTypeOptions() {
        return Utils.readIntegerFromConsole("Type of acceptance:\n" + "1 - Accept\n" + "2 - Decline\n");
    }

    /**
     * Displays the commission type options to the user.
     *
     * @return The selected option.
     */
    private int displayCommissionType() {
        return Utils.readIntegerFromConsole("Type of commission:\n" + "1 - Fixed Amount\n" + "2 - Percentage\n");
    }

    /**
     * Prompts the user to enter the fixed amount for the commission.
     *
     * @return The fixed amount entered by the user.
     */
    private double displayFixedAmount() {
        return Utils.readDoubleFromConsole("Fixed amount: ");
    }

    /**
     * Prompts the user to enter the percentage for the commission.
     *
     * @return The percentage entered by the user.
     */
    private int displayPercentage() {
        return Utils.readIntegerFromConsole("Percentage: ");
    }

    /**
     * Prompts the user to enter the date.
     *
     * @return The date entered by the user.
     */
    private String requestDate() {
        return Utils.readLineFromConsole("Date (yyyy/MM/dd):");
    }

    /**
     * Prompts the user to enter a message.
     *
     * @return The message entered by the user.
     */
    private String requestMessage() {
        return Utils.readLineFromConsole("Message: ");
    }

    /**
     * Displays the list of advertisement requests to the user.
     *
     * @throws IOException If an I/O error occurs.
     */
    private void showRequests() throws IOException {
        ArrayList<AdvertisementRequestDTO> advertisementRequestsList = controller.getAdvertisementRequestsDTOs();
        ArrayList<AdvertisementRequestDTO> filteredList;
        if (!advertisementRequestsList.isEmpty()) {
            filteredList = controller.getAdvertisementRequestsSortedFromTheMostRecentToTheOldest(advertisementRequestsList);
            controller.showAdvertisementRequestsByOrder(filteredList);
            requestID = selectRequestToAnalyse(filteredList);
            advertisementRequest = filteredList.get(requestID - 1);

        } else {
            System.out.println("There are no available requests to publish!");
        }
    }

    /**
     * Prompts the user to select an advertisement request to analyze.
     *
     * @param advertisementRequestList The list of advertisement requests.
     * @return The selected request ID.
     */
    private int selectRequestToAnalyse(ArrayList<AdvertisementRequestDTO> advertisementRequestList) {
        int propertyID = Utils.readIntegerFromConsole("Select the property ID you wish to analyze:");
        if (propertyID >= 1 && propertyID <= advertisementRequestList.size()) {
            return propertyID;
        } else {
            System.out.println("Invalid property number!");
            return -1;
        }
    }

    /**
     * Displays the selected advertisement request to the user.
     *
     * @param advertisementRequest The selected advertisement request.
     */
    private void showRequestSelected(AdvertisementRequestDTO advertisementRequest) {
        System.out.println(advertisementRequest.toString());
    }
}
