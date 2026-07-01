# US 006 - To create a Task 

# 4. Tests 

**Test 1:** Tests the getter in the VisitRequest class. 

	@Test
    void testGetters() {
        // Create sample data for testing
        LocalDate date = LocalDate.of(2023, 6, 13);
        LocalTime startTime = LocalTime.of(9, 0);
        LocalTime endTime = LocalTime.of(10, 0);
        // Create sample data for testing
        String name = "John Doe";
        String passportCardNumber = "123456789";
        String taxNumber = "123-45-6789";
        String emailAddress = "john.doe@example.com";
        String phoneNumber = "123-456-7890";
        int advertisementID = 1;
        double area = 100.0;
        double distanceFromCity = 10.0;
        String photograph = "property.jpg";
        String id = "12345";
        String designation = "Manager";
        String email = "store@example.com";
        String propertyType = "House";
        String requestType = "Sale";
        String date1 = "2023-06-13";
        double salePrice = 200000.0;

        Commission commission1 = new Commission(500.0, 10);
        Address address = new Address("123 Main St", "City", "State", "12345");
        Client client = new Client(name, passportCardNumber, taxNumber, emailAddress, phoneNumber);
        Property property = new Property(area, distanceFromCity, photograph, address);
        OrganizationRole organizationRole = new OrganizationRole("Agent");
        Store store = new Store(address, id, phoneNumber, designation, email);
        Employee employee = new Employee(name, passportCardNumber, taxNumber, emailAddress, phoneNumber, organizationRole, address, store);
        Advertisement advertisement1 = new Advertisement(employee, client, advertisementID, property, propertyType, commission1, requestType, date1, salePrice);


        VisitRequest visitRequest = new VisitRequest(advertisement1, date, startTime, endTime);

        // Test getters
        assertEquals(advertisement1, visitRequest.getAdvertisement(), "Incorrect Advertisement");
        assertEquals(date, visitRequest.getDate(), "Incorrect Date");
        assertEquals(startTime, visitRequest.getStartTime(), "Incorrect Start Time");
        assertEquals(endTime, visitRequest.getEndTime(), "Incorrect End Time");
        assertEquals(VisitRequestStatus.PENDING, visitRequest.getStatus(), "Incorrect Status");
    }

**Test 2:** Tests the getProperty method . 

	 void testGetProperty() {
        // Define the test data
        String name = "John Doe";
        String passportCardNumber = "123456789";
        String taxNumber = "123-45-6789";
        String emailAddress = "john.doe@example.com";
        String phoneNumber = "123-456-7890";
        int advertisementID = 1;
        double area = 100.0;
        double distanceFromCity = 10.0;
        String photograph = "property.jpg";
        String id = "12345";
        String designation = "Manager";
        String email = "store@example.com";
        String propertyType = "House";
        String requestType = "Sale";
        String date1 = "2023-06-13";
        double salePrice = 200000.0;

        Commission commission1 = new Commission(500.0, 10);
        Address address = new Address("123 Main St", "City", "State", "12345");
        Client client = new Client(name, passportCardNumber, taxNumber, emailAddress, phoneNumber);
        Property property = new Property(area, distanceFromCity, photograph, address);
        OrganizationRole organizationRole = new OrganizationRole("Agent");
        Store store = new Store(address, id, phoneNumber, designation, email);
        Employee employee = new Employee(name, passportCardNumber, taxNumber, emailAddress, phoneNumber, organizationRole, address, store);
        Advertisement advertisement1 = new Advertisement(employee, client, advertisementID, property, propertyType, commission1, requestType, date1, salePrice);

        // Call the getProperty method and assert the result
        Property actualProperty = advertisement1.getProperty();
        Assertions.assertEquals(property, actualProperty, "Property should match the expected value");
    }

*It is also recommended to organize this content by subsections.* 

# 5. Construction (Implementation)


## Class AnswerAppointmentController 

```java
package pt.ipp.isep.dei.esoft.project.application.controller;

import pt.ipp.isep.dei.esoft.project.DTO.AdvertisementDTO;
import pt.ipp.isep.dei.esoft.project.DTO.ClientDTO;
import pt.ipp.isep.dei.esoft.project.DTO.VisitRequestDTO;
import pt.ipp.isep.dei.esoft.project.Mappers.AdvertisementMapper;
import pt.ipp.isep.dei.esoft.project.Mappers.ClientMapper;
import pt.ipp.isep.dei.esoft.project.Mappers.VisitRequestMapper;
import pt.ipp.isep.dei.esoft.project.domain.Advertisement;
import pt.ipp.isep.dei.esoft.project.domain.Client;
import pt.ipp.isep.dei.esoft.project.domain.PasswordGenerator;
import pt.ipp.isep.dei.esoft.project.domain.VisitRequest;
import pt.ipp.isep.dei.esoft.project.repository.AdvertisementRepository;
import pt.ipp.isep.dei.esoft.project.repository.AuthenticationRepository;
import pt.ipp.isep.dei.esoft.project.repository.Repositories;
import pt.ipp.isep.dei.esoft.project.repository.ScheduleVisitRepository;
import pt.isep.lei.esoft.auth.UserSession;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
/**
 * Controller class for managing appointment answers and related operations.
 */
public class AnswerAppointmentController {
    ArrayList<Advertisement> advertisements;

    private ScheduleVisitRepository scheduleVisitRepository;
    private AdvertisementRepository advertisementRepository;
    private AuthenticationRepository authenticationRepository = null;

    /**
     * Default constructor for the AnswerAppointmentController class.
     * Initializes the ScheduleVisitRepository and AdvertisementRepository.
     */
    public AnswerAppointmentController() {
        getScheduleVisitRepository();
        getAdvertisementRepository();
    }

    /**
     * Retrieves the ScheduleVisitRepository instance.
     *
     * @return The ScheduleVisitRepository instance.
     */
    public ScheduleVisitRepository getScheduleVisitRepository() {
        if (scheduleVisitRepository == null) {
            Repositories repositories = Repositories.getInstance();

            scheduleVisitRepository = repositories.getScheduleVisitRepository();
        }
        return scheduleVisitRepository;
    }
    /**
     * Retrieves the AdvertisementRepository instance.
     *
     * @return The AdvertisementRepository instance.
     */

    public AdvertisementRepository getAdvertisementRepository() {
        if (advertisementRepository == null) {
            Repositories repositories = Repositories.getInstance();

            advertisementRepository = repositories.getAdvertisementRepository();
        }
        return advertisementRepository;
    }
    /**
     * Retrieves the list of advertisements.
     *
     * @return The list of advertisements.
     */
    public ArrayList<Advertisement> getAdvertisements() {
        AdvertisementRepository advertisementRepository = Repositories.getInstance().getAdvertisementRepository();
        this.advertisements = advertisementRepository.getAdvertisements();
        return advertisements;
    }
    /**
     * Retrieves the list of VisitRequestDTO objects.
     *
     * @return The list of VisitRequestDTO objects.
     */
    public ArrayList<VisitRequestDTO> getVisitRequestDTOs() {
        ArrayList<VisitRequest> list = getScheduleVisitRepository().getVisitsList();
        ArrayList<VisitRequestDTO> listDTO = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            listDTO.add(VisitRequestMapper.toDTO(list.get(i)));
        }
        return listDTO;

    }
    /**
     * Retrieves the list of AdvertisementDTO objects.
     *
     * @return The list of AdvertisementDTO objects.
     */
    public ArrayList<AdvertisementDTO> getAdvertisementsDTOs() {
        ArrayList<Advertisement> lists = getAdvertisements();
        ArrayList<AdvertisementDTO> listsDTO = new ArrayList<>();
        for (int i = 0; i < lists.size(); i++) {
            listsDTO.add(AdvertisementMapper.toDTO(lists.get(i)));
        }
        return listsDTO;
    }
    /**
     * Retrieves the ClientDTO object for the current client.
     *
     * @return The ClientDTO object.
     */
    public ClientDTO getClientDTO() {
        Client client = getCurrentClient();
        ClientDTO clientDTO = ClientMapper.toDTO(client);
        return clientDTO;
    }
    /**
     * Retrieves the Client object for the current client.
     *
     * @return The Client object.
     */
    public Client getCurrentClient() {
        AuthenticationRepository rep = Repositories.getInstance().getAuthenticationRepository();
        UserSession us = rep.getCurrentUserSession();
        String email = us.getUserId().getEmail();
        return Repositories.getInstance().getClientRepository().getClientByEmail(email);
    }

    /**
     * Retrieves the Advertisement object by client email from the provided list of VisitRequestDTO objects.
     *
     * @param email The email address of the client.
     * @param list  The list of VisitRequestDTO objects.
     * @return The Advertisement object.
     */
    public Advertisement getAdvertisementByClientEmail(String email, ArrayList<VisitRequestDTO> list){
        Advertisement advertisement= null;
        for (int i = 0; i < list.size() ; i++) {

            Client client= ClientMapper.toEntity( list.get(i).getAdvertisement().getEmailAddress());
            if ( email.equals(client.getEmailAddress() )  ) {
                advertisement = AdvertisementMapper.toEntity(list.get(i).getAdvertisement());
            }

        }

        return advertisement;
    }
    /**
     * Retrieves the VisitRequestDTO object based on the provided Advertisement object and list of VisitRequestDTO objects.
     *
     * @param advertisement The Advertisement object.
     * @param list          The list of VisitRequestDTO objects.
     * @return The VisitRequestDTO object.
     */
    public VisitRequestDTO getVisitRequest(Advertisement advertisement, ArrayList<VisitRequestDTO> list) {
        VisitRequestDTO visitRequestDTO = null;

        for (int i = 0; i < list.size(); i++) {
            if (advertisement.getProperty().getAddress().equals(list.get(i).getAdvertisement().getProperty().getAddress()))


                visitRequestDTO = list.get(i);
        }

        return visitRequestDTO;
    }

    public boolean sendNotification(String notification){

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("src/AgentsEmail/messages.txt", true));
            writer.write(notification);
            writer.close();
            return true;  // indicate success
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
            return false;  // indicate failure
        }
    }

}



```


## Class AnswerAppointmentUI

```java
package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.DTO.AdvertisementDTO;
import pt.ipp.isep.dei.esoft.project.DTO.ClientDTO;
import pt.ipp.isep.dei.esoft.project.DTO.VisitRequestDTO;
import pt.ipp.isep.dei.esoft.project.INTERFACES.Email;
import pt.ipp.isep.dei.esoft.project.Mappers.VisitRequestMapper;
import pt.ipp.isep.dei.esoft.project.application.controller.AnswerAppointmentController;
import pt.ipp.isep.dei.esoft.project.application.session.ApplicationSession;
import pt.ipp.isep.dei.esoft.project.domain.Address;
import pt.ipp.isep.dei.esoft.project.domain.Advertisement;
import pt.ipp.isep.dei.esoft.project.domain.VisitRequest;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.io.IOException;
import java.util.ArrayList;

/**
 * User interface class for answering appointments.
 * Implements the Runnable interface to allow execution in a separate thread.
 */
public class AnswerAppointmentUI implements Runnable{
    private final AnswerAppointmentController controller = new AnswerAppointmentController();
    private Advertisement advertisements=null;
    /**
     * Retrieves the AnswerAppointmentController instance used by the UI.
     *
     * @return The AnswerAppointmentController instance.
     */
    private AnswerAppointmentController getController() {
        return controller;
    }
    private VisitRequestDTO visitRequestDTO= null;
    /**
     * Runs the AnswerAppointmentUI logic.
     * Prompts the user for confirmation and retrieves appointment details.
     * Executes based on user confirmation.
     */
    public void run(){
        String typedResponse=null;
        ArrayList<AdvertisementDTO> list = controller.getAdvertisementsDTOs();
        ClientDTO clientDTO = controller.getClientDTO();



        advertisements = controller.getAdvertisementByClientEmail(clientDTO.getEmailAddress(), controller.getVisitRequestDTOs());
        visitRequestDTO= controller.getVisitRequest(advertisements,controller.getVisitRequestDTOs());


        displayAgentInfo(advertisements);
        displayVisitRequestInfo(visitRequestDTO);

        VisitRequest visitRequest = VisitRequestMapper.toEntity(visitRequestDTO);

        controller.sendNotification("The client"+clientDTO.getName()+"is seeing the appointment request");




        boolean confirmation = Utils.confirm("Please confirm if you want to accept the appointment proposed: (Yes/No)");
        if (confirmation) {
            System.out.println("Your appointment is set");

        }
        else {
            typedResponse = Utils.readLineFromConsole("Write the reason for not accepting the proposed appointment");
        }




    }

    public void displayAgentInfo(Advertisement advertisements){

        System.out.println("The agent name:"+advertisements.getAgent().getName());
        System.out.println("The agent's phone number:"+advertisements.getAgent().getPhoneNumber());
        System.out.println("The property info:"+advertisements.getProperty().toString());

    }


    public void displayVisitRequestInfo(VisitRequestDTO visitRequestDTO){

        System.out.println("Appointment date:"+visitRequestDTO.getDate());
        System.out.println("Appointment starting time:"+visitRequestDTO.getStartTime());
        System.out.println("Appointment end time:"+visitRequestDTO.getEndTime());

    }

}

```

# 6. Integration and Demo 

* A new option on the Client menu options was added.



# 7. Observations






