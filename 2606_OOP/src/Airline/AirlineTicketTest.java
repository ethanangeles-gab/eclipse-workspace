package Airline;

public class AirlineTicketTest {
    public static void main (String[] args){
        AirlineTicketInfo ae1 = new AirlineTicketInfo("Manila, Philippines (MNL)", "Incheon, South Korea (ICN)", "PAL 3829", "13F");
        AirlineTicketInfo ae2 = new AirlineTicketInfo("Gimpo, South Korea (GMP)", "Jeju, South Korea (CJU)", "KAL 1019", "3A");
        ae1.display();
        ae2.display();
    }
}
