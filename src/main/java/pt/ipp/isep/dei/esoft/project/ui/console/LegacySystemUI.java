package pt.ipp.isep.dei.esoft.project.ui.console;

import pt.ipp.isep.dei.esoft.project.application.controller.LegacySystemController;
import pt.ipp.isep.dei.esoft.project.domain.Address;
import pt.ipp.isep.dei.esoft.project.domain.AvailableEquipment;
import pt.ipp.isep.dei.esoft.project.domain.Property;
import pt.ipp.isep.dei.esoft.project.domain.PurchaseOrder;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Objects;

/**
 * User interface class for importing data from a legacy system.
 */
public class LegacySystemUI implements Runnable {

    private final LegacySystemController controller = new LegacySystemController();

    /**
     * Runs the legacy system import user interface.
     */
    @Override
    public void run() {
        System.out.println("Import Legacy System");
        String csvFile = Utils.readLineFromConsole("Please insert the file name:");
        String line;
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(csvFile));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
            // Check if the file is empty
            if (br.readLine() == null) {
                System.out.println("The file is empty.");
                return;
            }

            // Validate if the file is a CSV file
            if (!csvFile.toLowerCase().endsWith(".csv")) {
                System.out.println("The file is not a CSV file.");
                return;
            }

            // Read and process each line
            while ((line = br.readLine()) != null) {
                String[] values = line.split(";");

                String sid = values[0];
                String ownerName = values[1];
                String ownerPassportNum = values[2];
                String ownerTIN = values[3];
                String ownerEmail = values[4];
                String ownerPhone = values[5];
                String propertyType = values[6];
                double propertyArea = Double.parseDouble(values[7]);
                String propertyLocation = values[8];
                double propertyDistance = Double.parseDouble(values[9]);
                int numBedrooms = Integer.parseInt(values[10]);
                int numBathrooms = Integer.parseInt(values[11]);
                int numParking = Integer.parseInt(values[12]);
                int centralHeating = values[13].equals("Y") ? 1 : 0;
                int airConditioned = values[14].equals("Y") ? 1 : 0;
                int exsitenceOfBasement = values[15].equals("Y") ? 1 : 0;
                int inhabitableLoft = values[16].equals("Y") ? 1 : 0;
                int sunExposure;
                switch (values[17]) {
                    case "N":
                        sunExposure = 1;
                        break;
                    case "S":
                        sunExposure = 2;
                        break;
                    case "E":
                        sunExposure = 3;
                        break;
                    case "W":
                        sunExposure = 4;
                        break;
                    default:
                        sunExposure = -1;
                        break;
                }
                double requestedPrice = Double.parseDouble(values[18]);
                double saleRentPrice = Double.parseDouble(values[19]);
                String commission = values[20];
                String contractDuration = values[21];
                String dateAnnounceRequest = values[22];
                String dateofSale = values[23];
                String businessType = values[24];
                String storeID = values[25];
                String storeName = values[26];
                String storeLocation = values[27];
                String storePhoneNumber = values[28];
                String storeEmailAddress = values[29];

                //Create Property
                String photograph = "No photos attached.";
                Property property = controller.getPropertyRepository().createPropertyEmpty();
                Address propertyAddress = controller.getAddressRepository().createAddressString(propertyLocation);
                if (Objects.equals(propertyType, "house")) {
                    property = controller.getPropertyRepository().createHouse2(propertyArea, propertyDistance, photograph, propertyAddress, numBedrooms, numBathrooms, numParking, new AvailableEquipment(centralHeating, airConditioned), exsitenceOfBasement, inhabitableLoft, sunExposure);
                } else if (Objects.equals(propertyType, "apartment")) {
                    property = controller.getPropertyRepository().createResidence2(propertyArea, propertyDistance, photograph, propertyAddress, numBathrooms, numBedrooms, numParking, new AvailableEquipment(centralHeating, airConditioned));
                } else if (Objects.equals(propertyType, "property")) {
                    property = controller.getPropertyRepository().createProperty2(propertyArea, propertyDistance, photograph, propertyAddress);
                }

                String status = "Not Active";
                PurchaseOrder purchaseOrder = controller.createDealFromCSV(ownerPassportNum, ownerTIN, ownerName, ownerPhone, ownerEmail, propertyType, property, requestedPrice, businessType, commission, saleRentPrice, dateAnnounceRequest, dateofSale, storeID, storeName, storeLocation, storePhoneNumber, storeEmailAddress, "000000000", "000-00-0000", "Legacy Agent", "000-000-0000", "legacy@realstateUSA.com");
                controller.addDeal(purchaseOrder);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            br.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("File successfully imported.");
        controller.print();
    }
}
