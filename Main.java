import java.util.*;

class Vehicle {
    String id;
    String type;
    boolean isAvailable;

    Vehicle(String id, String type) {
        this.id = id;
        this.type = type;
        this.isAvailable = true;
    }

    void rent() {
        isAvailable = false;
    }

    void makeAvailable() {
        isAvailable = true;
    }

    String getStatus() {
        return isAvailable ? "Available" : "Rented";
    }

    void display() {
        System.out.printf("%-10s %-15s %-10s\n", id, type, getStatus());
    }
}

public class Main {
    static List<Vehicle> vehicles = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        seedVehicles();

        int choice;
        do {
            System.out.println("\n=== Vehicle Rental System ===");
            System.out.println("1. View Vehicles");
            System.out.println("2. Rent a Vehicle");
            System.out.println("3. Return a Vehicle");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear newline

            switch (choice) {
                case 1:
                    viewVehicles();
                    break;
                case 2:
                    rentVehicle();
                    break;
                case 3:
                    returnVehicle();
                    break;
                case 4:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        } while (choice != 4);
    }

    static void seedVehicles() {
        vehicles.add(new Vehicle("V001", "Car"));
        vehicles.add(new Vehicle("V002", "Bike"));
        vehicles.add(new Vehicle("V003", "Scooter"));
        vehicles.add(new Vehicle("V004", "Truck"));
        vehicles.add(new Vehicle("V005", "Van"));
    }

    static void viewVehicles() {
        System.out.println("\n--- Vehicle List ---");
        System.out.printf("%-10s %-15s %-10s\n", "ID", "Type", "Status");
        for (Vehicle v : vehicles) {
            v.display();
        }
    }

    static void rentVehicle() {
        System.out.print("Enter Vehicle ID to rent: ");
        String id = sc.nextLine().trim().toUpperCase();

        for (Vehicle v : vehicles) {
            if (v.id.equals(id)) {
                if (v.isAvailable) {
                    v.rent();
                    System.out.println("✅ Vehicle rented successfully.");
                } else {
                    System.out.println("❌ Vehicle already rented.");
                }
                return;
            }
        }
        System.out.println("❌ Vehicle ID not found.");
    }

    static void returnVehicle() {
        System.out.print("Enter Vehicle ID to return: ");
        String id = sc.nextLine().trim().toUpperCase();

        for (Vehicle v : vehicles) {
            if (v.id.equals(id)) {
                if (!v.isAvailable) {
                    v.makeAvailable();
                    System.out.println("✅ Vehicle returned successfully.");
                    System.out.println("🙏  Thank You For Your Visit 🙏");
                } else {
                    System.out.println("❌ This vehicle wasn't rented.");
                }
                return;
            }
        }
        System.out.println("❌ Vehicle ID not found.");
    }
}
