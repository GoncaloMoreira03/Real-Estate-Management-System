package pt.ipp.isep.dei.esoft.project.ui.console.menu;

//import pt.ipp.isep.dei.esoft.project.ui.console.DivideIntoSubsetsUI;
import pt.ipp.isep.dei.esoft.project.ui.console.DivideIntoSubsetsUI;
import pt.ipp.isep.dei.esoft.project.ui.console.ListDealsUI;
import pt.ipp.isep.dei.esoft.project.ui.console.ListEmployeeUI;
import pt.ipp.isep.dei.esoft.project.ui.console.PublishUI;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class NetworkManagerUI implements Runnable {

    public NetworkManagerUI() {

    }

    public void run(){
        List<MenuItem> options = new ArrayList<MenuItem>();

        options.add(new MenuItem("List the employees and stores by order", new ListEmployeeUI()));
        options.add(new MenuItem("List the deals", new ListDealsUI()));
        options.add(new MenuItem("Divide stores into subsets", new DivideIntoSubsetsUI()));

        int option = 0;
        do {
            option = Utils.showAndSelectIndex(options,"\n\nNetwork Manager Menu:");

            if ((option >= 0) && (option < options.size())) {
                options.get(option).run();
            }
        } while (option != -1);

    }
}

