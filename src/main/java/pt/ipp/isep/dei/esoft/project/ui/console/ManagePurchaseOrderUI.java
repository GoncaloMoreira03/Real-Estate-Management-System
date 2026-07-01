package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.DTO.PurchaseOrderDTO;
import pt.ipp.isep.dei.esoft.project.application.controller.ManagePurchaseOrderController;
import pt.ipp.isep.dei.esoft.project.domain.Agent;
import pt.ipp.isep.dei.esoft.project.domain.Employee;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.util.List;

/**
 * User interface class for managing purchase orders.
 */
public class ManagePurchaseOrderUI implements Runnable {

    private final ManagePurchaseOrderController controller = new ManagePurchaseOrderController();

    /**
     * Runs the manage purchase order user interface.
     */
    @Override
    public void run() {
        System.out.println("## Manage Purchase Order ##");

        // Get the logged agent
        Employee agent = controller.getCurrentUser();

        // Get the property type from the user
        String propertyType = Utils.readLineFromConsole("Property Type: ");

        // Get the pending purchase orders for the agent and property type
        List<PurchaseOrderDTO> pendingPurchaseOrders = controller.getPendingPurchaseOffers(agent, propertyType);

        // Display the pending purchase orders to the user
        System.out.println("Pending Purchase Orders:");
        for (int i = 0; i < pendingPurchaseOrders.size(); i++) {
            PurchaseOrderDTO purchaseOrderDTO = pendingPurchaseOrders.get(i);
            System.out.println((i + 1) + ". " + purchaseOrderDTO.toString());
        }

        // Get the index of the purchase order from the user
        int selectedIndex = Utils.readIntegerFromConsole("Select the index of the Purchase Order: ") - 1;

        if (selectedIndex < 0 || selectedIndex >= pendingPurchaseOrders.size()) {
            System.out.println("Invalid index. Please try again.");
            return;
        }

        // Get the selected purchase order
        PurchaseOrderDTO selectedPurchaseOrder = pendingPurchaseOrders.get(selectedIndex);

        // Prompt the user to accept or decline the purchase order
        String decision = Utils.readLineFromConsole("Accept (A) or Decline (D): ");

        if (decision.equalsIgnoreCase("A")) {
            String dateOfSale = requestDateOfSale();
            selectedPurchaseOrder.setDateOfSale(dateOfSale);
            controller.acceptPurchaseOrder(selectedPurchaseOrder);
            System.out.println("Purchase Order accepted successfully.");
        } else if (decision.equalsIgnoreCase("D")) {
            controller.declinePurchaseOrder(selectedPurchaseOrder);
            System.out.println("Purchase Order declined successfully.");
        } else {
            System.out.println("Invalid decision. Please try again.");
        }
    }

    /**
     * Prompts the user to enter the date of sale.
     *
     * @return The date of sale entered by the user.
     */
    private String requestDateOfSale() {
        return Utils.readLineFromConsole("Date of Sale: ");
    }
}


