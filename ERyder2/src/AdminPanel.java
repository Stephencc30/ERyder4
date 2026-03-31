import java.util.Scanner;

public class AdminPanel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BikeRental bikeRental = new BikeRental();
        System.out.println("=== ERyder Admin Panel ===");
        System.out.println("1. Demo the Bike Rental System");
        System.out.println("2. Exit");
        System.out.print("Please enter your choice (1/2): ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                bikeRental.simulateApplicationInput();
                break;
            case 2:
                System.out.println("Exiting Admin Panel...");
                break;
            default:
                System.out.println("Invalid choice! Exiting...");
        }

        scanner.close();
    }
}