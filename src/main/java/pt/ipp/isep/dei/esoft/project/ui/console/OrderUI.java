package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.DTO.AdvertisementDTO;
import pt.ipp.isep.dei.esoft.project.DTO.ClientDTO;
import pt.ipp.isep.dei.esoft.project.DTO.PurchaseOrderDTO;
import pt.ipp.isep.dei.esoft.project.application.controller.OrderController;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.util.ArrayList;

/**
 * User interface class for placing an order.
 */
public class OrderUI implements Runnable {
    private final OrderController controller = new OrderController();

    /**
     * Runs the order placement user interface.
     */
    @Override
    public void run() {
        ArrayList<AdvertisementDTO> list = controller.getAdvertisementsDTOs();

        if (!list.isEmpty()) {
            controller.showAdvertisementsByOrder(list);
        } else {
            System.out.println("Currently there are no advertisements.");
        }

        int advertisementId = selectAdvertisement(list);
        boolean validateChoice = controller.validateAdvertisementChoice(advertisementId, list);
        if (validateChoice) {
            AdvertisementDTO advertisementDTO = list.get(advertisementId - 1);
            double orderAmount = orderAmount();
            boolean validateAmount = controller.validateOrderAmount(orderAmount, advertisementDTO);
            if (!validateAmount) {
                orderAmount = -1.0;
            }
            ClientDTO clientDTO = controller.getClientDTO();

            PurchaseOrderDTO order = controller.createOrder(orderAmount, clientDTO, advertisementDTO);
            if (validateAmount) {
                boolean confirmation = Utils.confirm("Please confirm if you want to proceed with the order submission: (Yes/No)");
                if (confirmation) {
                    if (controller.registerOrder(order)) {
                        System.out.println();
                        System.out.println("Order submitted successfully.");
                    } else {
                        System.out.println();
                        System.out.println("Order submission failed.");
                    }
                }
            }
        }
    }

    /**
     * Prompts the user to enter the order amount.
     *
     * @return The order amount entered by the user.
     */
    private double orderAmount() {
        int offer = Utils.readIntegerFromConsole("Submit your order's amount:");
        return offer;
    }

    /**
     * Prompts the user to select an advertisement.
     *
     * @param list The list of available advertisements.
     * @return The selected advertisement ID.
     */
    private int selectAdvertisement(ArrayList<AdvertisementDTO> list) {
        int propertyID = Utils.readIntegerFromConsole("Select the property ID you wish to make an order to:");
        return propertyID;
    }
}