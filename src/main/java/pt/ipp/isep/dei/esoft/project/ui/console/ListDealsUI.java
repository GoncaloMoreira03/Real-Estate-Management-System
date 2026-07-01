package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.application.controller.ListDealsController;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.io.IOException;

/**
 * User interface class for listing deals.
 */
public class ListDealsUI implements Runnable {
    private final ListDealsController controller = new ListDealsController();

    /**
     * Runs the list deals user interface.
     */
    @Override
    public void run() {
        try {
            requestData();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Requests data from the user and displays the list of deals.
     *
     * @throws IOException if an I/O error occurs.
     */
    private void requestData() throws IOException {
        long startTime = System.currentTimeMillis();
        int option = displaySortingOptions();
        int option2 = displayAlgorithmOptions();
        if (option2 == 1) {
            controller.getListByGnomeSort(option);
            controller.showDeals(option);
        } else {
            controller.getListByBubbleSort(option);
            controller.showDeals(option);
        }

        long endTime = System.currentTimeMillis();
        long time = endTime - startTime;
        System.out.println("Time: " + time / 1000.0 + " seconds.");
    }

    /**
     * Displays the sorting options and returns the selected option.
     *
     * @return the selected sorting option.
     */
    private int displaySortingOptions() {
        return Utils.readIntegerFromConsole("Type of sorting:\n" + "1 - Ascending\n" + "2 - Descending\n");
    }

    /**
     * Displays the algorithm options and returns the selected option.
     *
     * @return the selected algorithm option.
     */
    private int displayAlgorithmOptions() {
        return Utils.readIntegerFromConsole("Type of algorithm:\n" + "1 - Gnome Sort\n" + "2 - Bubble Sort\n");
    }
}
