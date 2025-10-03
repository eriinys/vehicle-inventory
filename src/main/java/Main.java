import java.util.*;

public class Main {
    public static void main(String[] args) {

        Vehicle[] inventory = new Vehicle[20];
        int vehicleCount = 0;

        inventory[vehicleCount++] = new Vehicle(101121, "Ford Explorer", "Red" , 45000, 13500f);
        inventory[vehicleCount++] = new Vehicle(101122, "Toyota Camry", "Blue", 60000, 11000f);
        inventory[vehicleCount++] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700f);
        inventory[vehicleCount++] = new Vehicle(101124, "Honda Civic", "White", 70000,7500f);
        inventory[vehicleCount++] = new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500f);
        inventory[vehicleCount++] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000f);

        System.out.println("Vehicle Inventory:");
        for (int i = 0; i < vehicleCount; i++) {
            System.out.println(inventory[i]);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("What do you want to do?\n" +
                "1 - List all vehicles\n" +
                "2 - Search by make/model\n" +
                "3 - Search by price range\n" +
                "4 - Search by color\n" +
                "5 - Add a vehicle\n" +
                "6 - Quit\n" +
                "Enter your command");


    }
}
