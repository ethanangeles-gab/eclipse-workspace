package dsa_tests;

import java.util.Scanner;

public class TicketBookingSystem {
    private static int availableTickets;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get the number of available tickets from the user
        System.out.print("Enter the number of available tickets: ");
        availableTickets = scanner.nextInt();

        // Validate available tickets
        if (availableTickets < 0) {
            System.out.println("Number of available tickets cannot be negative.");
            return;
        }

        System.out.println("Welcome to the Ticket Booking System!");
        System.out.println("Available tickets: " + availableTickets);

        // Start the booking process
        startBookingProcess();
    }

    public static void startBookingProcess() {
        // If there are no tickets left, end the booking process
        if (availableTickets <= 0) {
            System.out.println("No more tickets available.");
            return;
        }

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of tickets you want to book (or enter 0 to exit): ");
        int requestedTickets = scanner.nextInt();

        if (requestedTickets == 0) {
            System.out.println("Exiting the system.");
            return;
        }

        processBooking(requestedTickets);
    }

    public static void processBooking(int requestedTickets) {
        if (requestedTickets <= 0) {
            System.out.println("Invalid request. Number of tickets must be positive.");
            startBookingProcess(); // Restart booking process
            return;
        }

        if (requestedTickets <= availableTickets) {
            availableTickets -= requestedTickets;
            System.out.println("Booking successful! Tickets booked: " + requestedTickets);
            System.out.println("Tickets remaining: " + availableTickets);
        } else {
            System.out.println("Not enough tickets available. Please try again.");
            System.out.println("Available tickets: " + availableTickets);
        }

        // Continue the booking process
        startBookingProcess();
    }
}




