package euromoon;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

/**
 * /**
 *  * Main entry point of the Euromoon Railway Service application.
 *   This console-based application allows users to interact with a railway
 *   ticketing system. The program provides a menu-driven interface where a user
 *   can buy tickets, register passengers, create journeys, and print a boarding
 *  list to a text file.
 *  * Main functionalities:
 *  Register passengers with a unique national registration number
 *  Create a journey with departure and destination stations
 *   Select train class (First or Second class)
 *  Calculate ticket price, including staff certificate discounts
 *   Sell tickets and store them during the program run
 *   Generate a boarding list as a text file named using
 *  departure station, destination, and departure date-time
 *  The boarding list is written to a text file in the project root directory,
 *  for example: <code>Brussels_Paris_2026-03-05T12:30.txt
 *  This class contains the {@code main} method and controls the overall
 *  * application flow using menus and user input.
 *  *
 *  * @author Kulsoom
 *  * @version 1.0
 *  */


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Prevent duplicate passengers
        Set<String> registeredNationalNumbers = new HashSet<>();

        // Store sold tickets
        List<Ticket> soldTickets = new ArrayList<>();

        // Current journey
        Journey currentJourney = null;

        // Fixed conductor
        Conductor conductor = new Conductor(
                "Alex",
                "Liu",
                "97.02.28-123.45",
                LocalDate.of(1997, 2, 28),
                1
        );

        boolean running = true;

        while (running) {

            // ===== MAIN MENU =====
            System.out.println("\n=================================");
            System.out.println(" Welcome to Euromoon Railway ");
            System.out.println("=================================");
            System.out.println("1. Buy ticket");
            System.out.println("2. Print boarding list");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {

                // ===== 1. BUY TICKET =====
                case 1 -> {

                    // --- Passenger ---
                    System.out.print("First name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Last name: ");
                    String lastName = scanner.nextLine();

                    String nationalNumber;
                    while (true) {
                        System.out.print("National registration number: ");
                        nationalNumber = scanner.nextLine();
                        if (registeredNationalNumbers.contains(nationalNumber)) {
                            System.out.println("Already registered. Try another.");
                        } else {
                            registeredNationalNumbers.add(nationalNumber);
                            break;
                        }
                    }

                    System.out.print("Do you have a staff certificate? (yes/no): ");
                    boolean hasCertificate =
                            scanner.nextLine().equalsIgnoreCase("yes");

                    Certificate certificate = new Certificate(hasCertificate);

                    Passenger passenger = new Passenger(
                            firstName,
                            lastName,
                            nationalNumber,
                            LocalDate.of(1997, 1, 1),
                            certificate
                    );

                    // --- Journey ---
                    System.out.print("Departure station: ");
                    String departure = scanner.nextLine();

                    System.out.println("\nChoose destination:");
                    System.out.println("1. Milan (€90)");
                    System.out.println("2. Berlin (€80)");
                    System.out.println("3. Paris (€50)");
                    System.out.println("4. Barcelona (€100)");
                    System.out.print("Choice: ");

                    int destChoice = scanner.nextInt();
                    scanner.nextLine();

                    String destination;
                    int basePrice;

                    switch (destChoice) {
                        case 1 -> { destination = "Milan"; basePrice = 90; }
                        case 2 -> { destination = "Berlin"; basePrice = 80; }
                        case 3 -> { destination = "Paris"; basePrice = 50; }
                        case 4 -> { destination = "Barcelona"; basePrice = 100; }
                        default -> {
                            System.out.println("Invalid destination.");
                            continue;
                        }
                    }

                    currentJourney = new Journey(
                            departure,
                            destination,
                            LocalDateTime.now(),
                            null
                    );

                    // --- Train & class ---
                    Locomotive locomotive =
                            new Locomotive(1, LocomotiveType.PASSENGER);
                    Train train = new Train(locomotive);

                    System.out.println("\nChoose class:");
                    System.out.println("1. First Class (+€30)");
                    System.out.println("2. Second Class");
                    System.out.print("Choice: ");

                    int classChoice = scanner.nextInt();
                    scanner.nextLine();

                    TrainClass trainClass;
                    int classExtra = 0;

                    if (classChoice == 1) {
                        trainClass = TrainClass.FIRST;
                        classExtra = 30;
                    } else {
                        trainClass = TrainClass.SECOND;
                    }

                    train.addCarriage(new Carriage(1, trainClass));
                    currentJourney.setTrain(train);

                    // --- Price ---
                    int totalPrice = basePrice + classExtra;
                    if (conductor.checkCertificate(certificate)) {
                        totalPrice = 0;
                    }

                    Ticket ticket = new Ticket(passenger, currentJourney, totalPrice);
                    soldTickets.add(ticket);

                    // --- Ticket output ---
                    System.out.println("\n============= TICKET =============");
                    System.out.println("Passenger : " + firstName + " " + lastName);
                    System.out.println("From      : " + departure);
                    System.out.println("To        : " + destination);
                    System.out.println("Class     : " + trainClass);
                    System.out.println("Price     : €" + ticket.getPrice());
                    System.out.println("=================================");
                }

                // ===== 2. PRINT BOARDING LIST =====
                case 2 -> {
                    if (currentJourney == null || currentJourney.getTrain() == null) {
                        System.out.println("No journey available.");
                        break;
                    }

                    if (soldTickets.isEmpty()) {
                        System.out.println("No tickets sold yet.");
                        break;
                    }

                    DateTimeFormatter formatter =
                            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

                    String fileName =
                            currentJourney.getDepartureStation() + "_" +
                                    currentJourney.getDestinationStation() + "_" +
                                    currentJourney.getDepartureTime().format(formatter) +
                                    ".txt";
                    System.out.println("DEBUG tickets count = " + soldTickets.size());
                    try (FileWriter writer = new FileWriter(fileName)) {

                        writer.write("=== BOARDING LIST ===\n");
                        writer.write("From: " + currentJourney.getDepartureStation() + "\n");
                        writer.write("To: " + currentJourney.getDestinationStation() + "\n");
                        writer.write("Departure: " +
                                currentJourney.getDepartureTime().format(formatter) + "\n\n");

                        writer.write("Passengers:\n");

                        for (Ticket ticket : soldTickets) {
                            writer.write(
                                    "- " +
                                            ticket.getPassenger().getName() + " " +
                                            ticket.getPassenger().getName() +
                                            " (" + ticket.getPassenger().getNationalRegistrationNumber() + ")\n"
                            );
                        }

                        System.out.println("Boarding list created:");
                        System.out.println(fileName);

                    } catch (IOException e) {
                        System.out.println("Error writing boarding list file.");
                    }
                }

                // ===== 3. EXIT =====
                case 3 -> {
                    running = false;
                    System.out.println("Thank you for using Euromoon Railway Service.");
                }

                default -> System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}

