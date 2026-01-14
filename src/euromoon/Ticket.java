package euromoon;

/**
 * Represents a ticket for a passenger on a specific journey.
 */
public class Ticket {

    private Passenger passenger;
    private Journey journey;
    private TicketType ticketType;
    private int price;

    // Constructor
    public Ticket(Passenger passenger, Journey journey,int price) {
        this.passenger = passenger;
        this.journey = journey;
        this.ticketType = ticketType;
        this.price = price;
    }

    // Get passenger
    public Passenger getPassenger() {
        return passenger;
    }

    // Get journey
    public Journey getJourney() {
        return journey;
    }
    public TicketType getTicketType() {
        return ticketType;
    }
    public int getPrice() {
        return price;
    }
}


