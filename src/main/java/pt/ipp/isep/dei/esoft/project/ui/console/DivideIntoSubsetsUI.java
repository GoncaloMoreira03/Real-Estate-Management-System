package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.application.controller.DivideIntoSubsetsController;
import pt.ipp.isep.dei.esoft.project.repository.StoreRepository;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

/**
 * User interface class for dividing a list into subsets.
 */
public class DivideIntoSubsetsUI implements Runnable {
    private final DivideIntoSubsetsController controller = new DivideIntoSubsetsController();

    /**
     * Runs the divide into subsets user interface.
     */
    @Override
    public void run() {
        int option;
        System.out.println(controller.getStoreRepository().getStoresList().size());
        do {
            option = Utils.readIntegerFromConsole("Choose the number of stores you want to use to divide the list into two: ");
        } while (option < 0 || option > controller.getStoreRepository().getStoresList().size());

        String output = controller.generateSubsets(option);

        System.out.println(output);
    }
}