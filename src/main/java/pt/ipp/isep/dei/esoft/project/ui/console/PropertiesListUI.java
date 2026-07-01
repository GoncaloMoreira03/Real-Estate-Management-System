/**

 The PropertiesListUI class represents the user interface for the properties list management system.
 */
package pt.ipp.isep.dei.esoft.project.ui.console;
import pt.ipp.isep.dei.esoft.project.application.controller.PropertiesListController;
import pt.ipp.isep.dei.esoft.project.domain.Advertisement;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.util.ArrayList;

public class PropertiesListUI implements Runnable {

    /**
     * Constructs a new instance of PropertiesListUI.
     */
    public PropertiesListUI() {

    }

    /**
     * Starts the user interface for the properties list management system.
     */


    public void run() {

        PropertiesListController controller = new PropertiesListController();

        ArrayList<Advertisement> list = controller.getAdvertisements();
        ArrayList<Advertisement> filteredList = list;

        controller.showAdvertisementsByOrder(list);

        boolean filters = Utils.confirm("Do you wish to apply filters? (yes,no)");

        if (filters) {
            boolean filter1 = Utils.confirm("Do you want to choose between for sale and for rent properties? (yes,no)");
            if (filter1) {
                String requestType = Utils.readLineFromConsole("Which deal type are you looking for? (s,r)");
                filteredList = controller.getFilteredByRequestTypeList(filteredList, requestType);
                controller.showAdvertisementsByOrder(filteredList);
            }
            boolean filter2 = Utils.confirm("Do you want to choose the property type? (yes,no)");
            if (filter2) {
                String propertyType = Utils.readLineFromConsole("Choose between the options land, house and apartment. (l,h,a)");
                filteredList = controller.getFilteredByPropertyTypeList(filteredList, propertyType);
                controller.showAdvertisementsByOrder(filteredList);
            }

            boolean filter3 = Utils.confirm("Do you want to choose the number of bedrooms? (yes,no)");
            if (filter3) {
                int numberBedrooms = Utils.readIntegerFromConsole("Choose the number of bedrooms. (number)");
                filteredList = controller.getFilteredByNumberBedroomsList(filteredList, numberBedrooms);
                controller.showAdvertisementsByOrder(filteredList);
            }
        }

        ArrayList<Advertisement> sortedList = filteredList;

        boolean sorters = Utils.confirm("Do you wish to apply a sorting method? (yes,no)");
        if (sorters) {
            String sort = Utils.readLineFromConsole("Choose between city, district and price. (c,d,p)");
            if (sort.equalsIgnoreCase("c")) {
                sortedList = controller.getSortedByCityList(filteredList);
                controller.showAdvertisementsByOrder(sortedList);
            }

            if (sort.equalsIgnoreCase("d")) {
                sortedList = controller.getSortedByDistrictList(filteredList);
                controller.showAdvertisementsByOrder(sortedList);

            }

            if (sort.equalsIgnoreCase("p")) {
                sortedList = controller.getSortedByPriceList(filteredList);
                controller.showAdvertisementsByOrder(sortedList);

            }
        }
    }
}


