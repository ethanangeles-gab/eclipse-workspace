package dsa_iterative;
import java.util.*;

public class TBS_Iterative {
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
	        startBookingProcess(scanner);
	    }

	    public static void startBookingProcess(Scanner scanner) {
	        while (availableTickets > 0) {
	            System.out.print("Enter the number of tickets you want to book (or enter 0 to exit): ");
	            int requestedTickets = scanner.nextInt();

	            if (requestedTickets == 0) {
	                System.out.println("Exiting the system.");
	                break;
	            }

	            if (requestedTickets <= 0) {
	                System.out.println("Invalid request. Number of tickets must be positive.");
	            } else if (requestedTickets <= availableTickets) {
	                availableTickets -= requestedTickets;
	                System.out.println("Booking successful! Tickets booked: " + requestedTickets);
	                System.out.println("Tickets remaining: " + availableTickets);
	            } else {
	                System.out.println("Not enough tickets available. Please try again.");
	                System.out.println("Available tickets: " + availableTickets);
	            }
	        }

	        if (availableTickets <= 0) {
	            System.out.println("No more tickets available.");
	        }
	    }
	}
