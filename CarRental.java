import java.util.Scanner;
import java.util.UUID;

public class CarRental {
    public static void main(String[] args) {
        String[] cars = {
            "Hyundai Creta",
            "Kia Seltos",
            "Maruti Swift",
            "Honda City",
            "Toyota Innova Crysta",
            "tata Harrier"
        };
        int[] prices = {3500, 4500, 1800, 2500, 5000, 8500};

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Welcome to DriveEasy Rentals");

            for (int i = 0; i < cars.length; i++) {
                System.out.println((i + 1) + ". " + cars[i] + " - ₹" + prices[i] + "/day");
            }

            System.out.print("Choose a car number: ");
            int carChoice = readInt(scanner);

            System.out.print("Enter rental days: ");
            int days = readInt(scanner);

            scanner.nextLine();
            System.out.print("Enter full name: ");
            String name = scanner.nextLine();

            System.out.print("Enter email address: ");
            String email = scanner.nextLine();

            System.out.print("Enter phone number: ");
            String phone = scanner.nextLine();

            System.out.print("Enter pickup location: ");
            String pickupLocation = scanner.nextLine();

            System.out.print("Enter drop-off location: ");
            String dropLocation = scanner.nextLine();

            System.out.print("Enter pickup date (DD-MM-YYYY): ");
            String pickupDate = scanner.nextLine();

            System.out.print("Enter pickup time (HH:MM): ");
            String pickupTime = scanner.nextLine();

            System.out.print("Enter drop-off date (DD-MM-YYYY): ");
            String dropDate = scanner.nextLine();

            System.out.print("Enter drop-off time (HH:MM): ");
            String dropTime = scanner.nextLine();

            if (carChoice < 1 || carChoice > cars.length || days < 1) {
                System.out.println("Invalid selection.");
                return;
            }

            int index = carChoice - 1;
            int rentalPrice = prices[index] * days;
            int insurance = 500 * days;
            int taxes = (rentalPrice + insurance) * 18 / 100;
            int total = rentalPrice + insurance + taxes;
            String bookingId = "DE-" + UUID.randomUUID().toString().substring(0, 8);

            System.out.println("\n--- Booking Confirmed ---");
            System.out.println("Booking ID: " + bookingId);
            System.out.println("Customer: " + name);
            System.out.println("Car: " + cars[index]);
            System.out.println("Pickup: " + pickupLocation);
            System.out.println("Pickup Date & Time: " + pickupDate + " at " + pickupTime);
            System.out.println("Drop-off: " + dropLocation);
            System.out.println("Drop-off Date & Time: " + dropDate + " at " + dropTime);
            System.out.println("Duration: " + days + " day(s)");
            System.out.println("Rental: ₹" + rentalPrice);
            System.out.println("Insurance: ₹" + insurance);
            System.out.println("Taxes: ₹" + taxes);
            System.out.println("Total: ₹" + total);
            System.out.println("Status: Confirmed");
            System.out.println("Email: " + email);
            System.out.println("Phone: " + phone);
        }
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Enter a valid number: ");
        }
        return scanner.nextInt();
    }
}