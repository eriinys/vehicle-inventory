import javax.swing.*;
import java.util.*;

public class Main {
    private static Vehicle[] inventory = new Vehicle[20];
    private static int vehicleCount = 0;

    public static void main(String[] args) {

        inventory[vehicleCount++] = new Vehicle(101121, "Ford Explorer", "Red" , 45000, 13500f);
        inventory[vehicleCount++] = new Vehicle(101122, "Toyota Camry", "Blue", 60000, 11000f);
        inventory[vehicleCount++] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700f);
        inventory[vehicleCount++] = new Vehicle(101124, "Honda Civic", "White", 70000,7500f);
        inventory[vehicleCount++] = new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500f);
        inventory[vehicleCount++] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000f);


        Scanner scanner = new Scanner(System.in);
        //region loop
        while(true) {
            System.out.println("\nWhat do you want to do?\n" +
                    "1 - List all vehicles\n" +
                    "2 - Search by make/model\n" +
                    "3 - Search by price range\n" +
                    "4 - Search by color\n" +
                    "5 - Add a vehicle\n" +
                    "6 - Quit\n" +
                    "Enter your command");
            int command = scanner.nextInt();
            scanner.nextLine();

            switch(command) {
                case 1:
                    listAllVehicles();
                    break;
                case 2:
                    searchByMakeModel(scanner);
                    break;
                case 3:
                    searchByPriceRange(scanner);
                    break;
                case 4:
                    searchByColor(scanner);
                    break;
                case 5:
                    addVehicle(scanner);
                    break;
                case 6:
                    System.out.println("Exiting system.");
                    return;
                default:
                    System.out.println("Invalid input. Try again.");
            }
        }
        //endregion
    }

    //region methods
    private static void listAllVehicles() {
        System.out.println("\nVehicle Inventory:");
        for (int i = 0; i < vehicleCount; i++) {
            System.out.println(inventory[i]);
        }
    }

    private static void searchByMakeModel(Scanner scanner) {
        System.out.println("Enter make/model: ");
        String searchModel = scanner.nextLine();

        boolean match = false;
        for(int i= 0; i<vehicleCount; i++) {
            if (inventory[i].getMakeModel().toLowerCase().contains(searchModel.toLowerCase())) {
                System.out.println(inventory[i]);
                match = true;
            }
        }
        if (!match) {
            System.out.println("No vehicle match found." );
        }
    }

    private static void searchByPriceRange(Scanner scanner) {
        System.out.println("Enter minimum price: ");
        float minPrice = scanner.nextFloat();
        System.out.println("Enter maximum price: ");
        float maxPrice = scanner.nextFloat();
        scanner.nextLine();

        System.out.printf("\nVehicle priced between $%.2f and $%.2f:\n", minPrice, maxPrice);
        boolean match = false;
        for (int i = 0; i < vehicleCount; i++) {
            if (inventory[i].getPrice() >= minPrice && inventory[i].getPrice() <= maxPrice) {
                System.out.println(inventory[i]);
                match = true;
            }
        }
        if (!match) {
            System.out.println("No vehicle match found" );
        }
    }

    private static void searchByColor(Scanner scanner) {
        System.out.println("Enter color: ");
        String searchColor = scanner.nextLine();
        boolean match = false;
        for (int i = 0; i < vehicleCount; i++) {
            if (inventory[i].getColor().equalsIgnoreCase(searchColor)) {
                System.out.println(inventory[i]);
                match = true;
            }
        }
            if (!match) {
                System.out.println("No vehicle match found.");
        }
    }

    private static void addVehicle(Scanner scanner) {
        if (vehicleCount >= inventory.length) {
            System.out.println("Inventory is currently full and cannot add more vehicles at the moment.");
            return;
        }
        //endregion


        System.out.println("Enter vehicle ID: ");
        long vehicleId = scanner.nextLong();
        scanner.nextLine();

        System.out.println("Enter make/model: ");
        String makeModel = scanner.nextLine();

        System.out.println("Enter color: ");
        String color = scanner.nextLine();

        System.out.println("Enter odometer reading: ");
        int odometerReading = scanner.nextInt();

        System.out.println("Enter price: ");
        float price = scanner.nextFloat();
        scanner.nextLine();

        inventory[vehicleCount++] = new Vehicle(vehicleId, makeModel, color, odometerReading, price);
        System.out.println("Successfully added vehicle!");
    }


}
