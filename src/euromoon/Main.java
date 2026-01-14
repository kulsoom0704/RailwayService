package euromoon;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Keep track of registered national numbers (no duplicates allowed)
        Set<String> registeredNationalNumbers = new HashSet<>();

        // Setup train system
        Locomotive locomotive = new Locomotive(1, LocomotiveType.PASSENGER);
        Train train = new euromoon.Train(locomotive);

        Conductor conductor = new Conductor(
                "Alex",
                "Liu",
                "97.02.28-123.45",
                LocalDate.of(1997, 2, 28),
                1
        );


        boolean running = true;

        while (running) {

            // ===== DESTINATION MENU =====
            System.out.println("\n=================================");
            System.out.println(" Welcome to Euromoon Railway Service ");
            System.out.println("=================================");
            System.out.println("1. Milan (€90)");
            System.out.println("2. Berlin (€80)");
            System.out.println("3. Paris (€50)");
            System.out.println("4. Barcelona (€100)");
            System.out.println("5. Exit");
            System.out.print("Choose destination (1-5): ");

            int destinationChoice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (destinationChoice == 5) {
                System.out.println("Thank you for using Euromoon Railway Service!");
                break;
            }

            String destination;
            int basePrice;

            switch (destinationChoice) {
                case 1 -> { destination = "Milan"; basePrice = 90; }
                case 2 -> { destination = "Berlin"; basePrice = 80; }
                case 3 -> { destination = "Paris"; basePrice = 50; }
                case 4 -> { destination = "Barcelona"; basePrice = 100; }
                default -> {
                    System.out.println("Invalid choice.");
                    continue;
                }
            }

            // ===== CLASS SELECTION =====
            System.out.println("\nChoose train class:");
            System.out.println("1. First Class (+€30)");
            System.out.println("2. Second Class");
            System.out.print("Enter choice (1-2): ");

            int classChoice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            TrainClass trainClass;
            int classExtra = 0;

            if (classChoice == 1) {
                trainClass = TrainClass.FIRST;
                classExtra = 30;
            } else if (classChoice == 2) {
                trainClass = TrainClass.SECOND;
            } else {
                System.out.println("Invalid class choice.");
                continue;
            }

            // Create carriage for chosen class
            Carriage carriage = new Carriage(1, trainClass);
            train.addCarriage(carriage);

            // ===== USER INFO =====
            System.out.print("Enter your first name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter your last name: ");
            String lastName = scanner.nextLine();

            // ===== NATIONAL REGISTRATION NUMBER =====
            String nationalNumber;

            while (true) {
                System.out.print("Enter your national registration number: ");
                nationalNumber = scanner.nextLine();

                if (registeredNationalNumbers.contains(nationalNumber)) {
                    System.out.println(" This national registration number is already registered.");
                    System.out.println("Please enter a different one.");
                } else {
                    registeredNationalNumbers.add(nationalNumber);
                    break;
                }
            }

            // ===== CERTIFICATE =====
            System.out.print("Do you have a Euromoon staff certificate? (yes/no): ");
            String certAnswer = scanner.nextLine();

            boolean hasCertificate = certAnswer.equalsIgnoreCase("yes");
            Certificate certificate = new Certificate(hasCertificate);

            Passenger passenger = new Passenger(
                    firstName,
                    lastName,
                    nationalNumber,
                    certificate
            );

            // ===== PRICE CALCULATION =====
            int finalPrice = basePrice + classExtra;

            if (conductor.checkCertificate(certificate)) {
                finalPrice = 0;
            }

            // ===== CREATE JOURNEY & TICKET =====
            Journey journey = new Journey("Brussels", destination, carriage);
            Ticket ticket = new Ticket(passenger, journey, finalPrice);

            // ===== OUTPUT =====
            System.out.println("\n----- Ticket Summary -----");
            System.out.println("Passenger: " + firstName + " " + lastName);
            System.out.println("National Registration Number: " + nationalNumber);
            System.out.println("Destination: " + destination);
            System.out.println("Class: " + trainClass);
            System.out.println("Total Price: €" + ticket.getPrice());
            System.out.println("--------------------------");
        }

        scanner.close();
    }
}