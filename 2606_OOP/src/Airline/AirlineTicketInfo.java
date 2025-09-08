package Airline;

public class AirlineTicketInfo {
    String departure;
    String arrival;
    String flightNum;
    String seatArrangement;

    AirlineTicketInfo (String departure, String arrival, String flightNum, String seatArrangement) {
        this.departure = departure;
        this.arrival = arrival;
        this.flightNum = flightNum;
        this.seatArrangement = seatArrangement;
    }

    void display () {
        System.out.println("\nTICKET INFORMATION");
        System.out.println("From: " + departure);
        System.out.println("To: " + arrival);
        System.out.println("No: " + flightNum);
        System.out.println("Seat: " + seatArrangement);
        System.out.println("ENJOY!");

    }
}
