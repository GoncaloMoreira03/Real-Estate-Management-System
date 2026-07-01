package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.application.controller.AddRequestController;
import pt.ipp.isep.dei.esoft.project.application.controller.RegisterAccountController;
import pt.ipp.isep.dei.esoft.project.application.controller.RegisterStoreController;
import pt.ipp.isep.dei.esoft.project.application.controller.ScheduleVisitController;
import pt.ipp.isep.dei.esoft.project.domain.Address;
import pt.ipp.isep.dei.esoft.project.domain.Store;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

/**
 * User interface class for listing entities in the system.
 */
public class ListUI implements Runnable {

    private final RegisterStoreController registerStoreController = new RegisterStoreController();
    private final RegisterAccountController registerAccountController = new RegisterAccountController();
    private final ScheduleVisitController scheduleVisitController = new ScheduleVisitController();
    private final AddRequestController addRequestController = new AddRequestController();

    /**
     * Runs the list user interface.
     */
    @Override
    public void run() {
        System.out.println("## Welcome ##");
        System.out.println("------------------");
        int option = Utils.readIntegerFromConsole("What do you want to list?\n" +
                "1 - Stores in the system\n" +
                "2 - Addresses in the system\n" +
                "3 - Accounts in the system\n" +
                "4 - Clients in the system\n" +
                "5 - Visit schedule in the system\n" +
                "6 - Agents in the system\n");

        if (option == 1) {
            System.out.println("These are all the stores registered in the system:");
            System.out.println();
            System.out.println(registerStoreController.getStoresList());
        }

        if (option == 2) {
            System.out.println("These are all the addresses registered in the system:");
            System.out.println();
            System.out.println(registerStoreController.getAdressesList());
        }

        if (option == 3) {
            System.out.println("These are all the accounts registered in the system:");
            System.out.println();
            System.out.println(registerAccountController.getAccountsList());
        }

        if (option == 4) {
            System.out.println("These are all the clients registered in the system:");
            System.out.println();
            System.out.println(scheduleVisitController.getClientsList());
        }

        if (option == 5) {
            System.out.println("These are all the visits registered in the system:");
            System.out.println();
            System.out.println(scheduleVisitController.getVisitRequestsList());
        }

        if (option == 6) {
            System.out.println("These are all the agents registered in the system:");
            System.out.println();
            System.out.println(addRequestController.getAgentList(new Store(new Address("RUA", "city", "Porto", "12345"), "1", "(345) 496-8432", "USA", "USA@store.com")));
        }
    }
}
