# US 013 - As a network manager, I want to list all employees working in every store of the network

# 4. Tests 

**Test 1:** Check that it is not possible to create an instance of the Task class with null values. 

	@Test(expected = IllegalArgumentException.class)
		public void ensureNullIsNotAllowed() {
		Task instance = new Task(null, null, null, null, null, null, null);
	}
	

**Test 2:** Check that it is not possible to create an instance of the Task class with a reference containing less than five chars - AC2. 

	@Test(expected = IllegalArgumentException.class)
		public void ensureReferenceMeetsAC2() {
		Category cat = new Category(10, "Category 10");
		
		Task instance = new Task("Ab1", "Task Description", "Informal Data", "Technical Data", 3, 3780, cat);
	}


*It is also recommended to organize this content by subsections.* 

# 5. Construction (Implementation)


## Class CreateTaskController 

```java
package pt.ipp.isep.dei.esoft.project.application.controller;

import pt.ipp.isep.dei.esoft.project.domain.*;
import pt.ipp.isep.dei.esoft.project.repository.*;

import java.util.ArrayList;
import java.util.List;

/**
 * The ListEmployeeController class is responsible for handling the listing of employees.
 * It interacts with the repositories to retrieve employee and store information, and performs sorting operations.
 */
public class ListEmployeeController {

    private StoreRepository storeRepository = null;
    private EmployeeRepository employeeRepository = null;
    private AdvertisementRepository advertisementRepository = null;
    private AdvertisementRequestRepository advertisementRequestRepository = null;
    private Employee employee;
    private ArrayList<Store> storeList;
    Sorting sorter = new Sorting();
    private List<Store> storeNetwork;

    /**
     * Constructs a new instance of the ListEmployeeController class.
     * Initializes the required repositories.
     */

    public ListEmployeeController() {
        getStoreList();
        getEmployeeRepository();
        getAdvertisementRepository();
        getAdvertisementRequestRepository();
    }

    /**
     * Retrieves the advertisement request repository.
     *
     * @return The advertisement request repository.
     */
    public AdvertisementRequestRepository getAdvertisementRequestRepository() {
        if (advertisementRequestRepository == null) {
            Repositories repositories = Repositories.getInstance();
            advertisementRequestRepository = repositories.getAdvertisementRequestRepository();
        }
        return advertisementRequestRepository;
    }

    /**
     * Retrieves the list of stores from the store repository.
     *
     * @return The list of stores.
     */
    public ArrayList<Store> getStoreList() {
        StoreRepository storeRepository = Repositories.getInstance().getStoreRepository();
        this.storeList = storeRepository.getStoresList();
        return storeList;
    }

    /**
     * Retrieves the employee repository.
     *
     * @return The employee repository.
     */

    public EmployeeRepository getEmployeeRepository() {
        if (employeeRepository == null) {
            Repositories repositories = Repositories.getInstance();
            employeeRepository = repositories.getEmployeeRepository();
        }
        return employeeRepository;
    }

    /**
     * Retrieves the advertisement repository.
     *
     * @return The advertisement repository.
     */
    public AdvertisementRepository getAdvertisementRepository() {
        if (advertisementRepository == null) {
            Repositories repositories = Repositories.getInstance();

            advertisementRepository = repositories.getAdvertisementRepository();
        }
        return advertisementRepository;
    }

    /**
     * Lists the employees from the employee repository.
     *
     * @param stores The list of stores to consider.
     * @return The list of employees sorted alphabetically, excluding the network manager.
     */
    public List<Employee> listEmployees(List<Store> stores) {

        List<Employee> list = Sorting.sortEmployees(employeeRepository.getEmployees());
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().equals("Network Manager")) {
                list.remove(i);
            }
        }

        return list;

    }

    /**
     * Retrieves the stores associated with the network manager identified by the given user email.
     *
     * @param userEmail The user email of the network manager.
     * @return The list of stores associated with the network manager.
     */
    public ArrayList<Store> getNetworkManagerStores(String userEmail) {
        NetworkManager networkManager = (NetworkManager) employeeRepository.getEmployeeByEmail(userEmail);
        storeList = (ArrayList<Store>) networkManager.getStoreNetwork();
        return storeList;
    }

    /**
     * Counts the number of properties for each store in the given list of stores.
     *
     * @param stores The list of stores to count the properties for.
     * @return The list of store IDs and their corresponding property counts.
     */
    public List<String> countPropertiesByStore(List<Store> stores) {
        List<String> propertiesCounted = new ArrayList<>();

        for (Store store : stores) {
            propertiesCounted.add(store.getId());
            propertiesCounted.add(String.valueOf(advertisementRequestRepository.getAdvertisementByStore(store)));
        }
        return propertiesCounted;
    }

    public void showEmployyesByOrder(List<Employee> list, Store store) {

        for (int i = 0; i < list.size(); i++) {
            String storeID = String.valueOf((list.get(i).getStore().getId()));
            if ((store.getId()).equals(storeID)) {
                System.out.println(list.get(i));
            }
        }


    }

}

```


## ListEmployeeUI

```java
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
    private AuthenticationRepository authenticationRepository=new AuthenticationRepository();

    private List<Store> networkManagerStores;
    private NetworkManager networkManager;

    /**
     * Constructs a new instance of the ListEmployeeUI class.
     */
    public ListEmployeeUI() {
        getCurrentSession();
    }
    public UserSession getCurrentSession(){
        pt.isep.lei.esoft.auth.UserSession userSession = this.authenticationRepository.getCurrentUserSession();
        return new UserSession(userSession);
    }
    /**
     * Executes the list employee functionality.
     * It lists the employees alphabetically and grouped by store.
     */
    public void run() {
        List<Employee> sortedList;


        System.out.println("List of the employees by alphabetical and grouped by store:");


        //networkManagerStores = listEmployeeController.getNetworkManagerStores(getCurrentSession().getUserEmail());
        networkManagerStores = listEmployeeController.getNetworkManagerStores("network@this.app");
        sortedList = listEmployeeController.listEmployees(networkManagerStores);

        for (int i = 0; i < networkManagerStores.size(); i++) {
            System.out.printf("Store:" + networkManagerStores.get(i));
            System.out.printf("Number of properties:%s", listEmployeeController.countPropertiesByStore(networkManagerStores).get(i + 2));
            System.out.println();
            listEmployeeController.showEmployyesByOrder(sortedList, networkManagerStores.get(i));
        }


    }
}
```

# 6. Integration and Demo 

* A new option on the Employee menu options was added.

* Some demo purposes some tasks are bootstrapped while system starts.


# 7. Observations

Platform and Organization classes are getting too many responsibilities due to IE pattern and, therefore, they are becoming huge and harder to maintain. 

Is there any way to avoid this to happen?





