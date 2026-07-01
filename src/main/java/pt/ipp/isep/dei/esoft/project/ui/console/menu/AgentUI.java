package pt.ipp.isep.dei.esoft.project.ui.console.menu;

import pt.ipp.isep.dei.esoft.project.ui.console.*;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;
import pt.ipp.isep.dei.esoft.project.ui.gui.BookingListGUI;

import java.util.ArrayList;
import java.util.List;

public class AgentUI implements Runnable{

    public AgentUI() {
    }

    @Override
    public void run() {
        List<MenuItem> options = new ArrayList<MenuItem>();

        options.add(new MenuItem("Publish a sale announcement", new PublishUI()));
        options.add(new MenuItem("Publish an announcement request", new PublishRequestUI()));
        options.add(new MenuItem("Manage Purchase Orders", new ManagePurchaseOrderUI()));
        options.add(new MenuItem("Manage Booking Requests", new BookingListUI()));

        int option = 0;
        do {
            option = Utils.showAndSelectIndex(options,"\n\nAgent Menu:");

            if ((option >= 0) && (option < options.size())) {
                options.get(option).run();
            }
        } while (option != -1);

    }
}
