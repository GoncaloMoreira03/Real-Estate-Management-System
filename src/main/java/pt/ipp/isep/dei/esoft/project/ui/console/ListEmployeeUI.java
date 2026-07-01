package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.application.controller.ListEmployeeController;
import pt.ipp.isep.dei.esoft.project.application.controller.RegisterEmployeeController;
import pt.ipp.isep.dei.esoft.project.application.session.UserSession;
import pt.ipp.isep.dei.esoft.project.domain.Advertisement;
import pt.ipp.isep.dei.esoft.project.domain.Employee;
import pt.ipp.isep.dei.esoft.project.domain.NetworkManager;
import pt.ipp.isep.dei.esoft.project.domain.Store;
import pt.ipp.isep.dei.esoft.project.repository.AuthenticationRepository;
import pt.ipp.isep.dei.esoft.project.repository.Repositories;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * The ListEmployeeUI class represents the user interface for listing employees.
 * It displays a list of employees alphabetically and grouped by store.
 */
public class ListEmployeeUI implements Runnable {
    private ListEmployeeController listEmployeeController = new ListEmployeeController();


    private List<Store> networkManagerStores;
    private NetworkManager networkManager;

    /**
     * Constructs a new instance of the ListEmployeeUI class.
     */
    public ListEmployeeUI() {

    }

    /**
     * Executes the list employee functionality.
     * It lists the employees alphabetically and grouped by store.
     */
    public void run() {
        List<Employee> sortedList;

        System.out.println("List of the employees by alphabetical and grouped by store:");

       NetworkManager networkManager= (NetworkManager) listEmployeeController.getCurrentUser();


        networkManagerStores = listEmployeeController.getNetworkManagerStores(networkManager.getEmailAddress());
        sortedList = listEmployeeController.listEmployees(networkManagerStores);

        for (int i = 0; i < networkManagerStores.size(); i++) {
            System.out.printf("Store:" + networkManagerStores.get(i));
            System.out.printf("Number of properties:%s", listEmployeeController.countPropertiesByStore(networkManagerStores).get(i + 2));
            System.out.println();
            listEmployeeController.showEmployyesByOrder(sortedList, networkManagerStores.get(i));
        }


    }
}
