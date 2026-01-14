package euromoon;
/**
 * Represents a journey from one station to another.
 * A journey uses a specific carriage.
 * @author Kulmoon
 */
public class Journey {

    private String departureStation;
    private String destinationStation;
    private Carriage carriage;

    // Constructor
    public Journey(String departureStation, String destinationStation, Carriage carriage) {
        this.departureStation = departureStation;
        this.destinationStation = destinationStation;
        this.carriage = carriage;
    }

    // Get departure station
    public String getDepartureStation() {
        return departureStation;
    }

    // Get destination station
    public String getDestinationStation() {
        return destinationStation;
    }

    // Get carriage used for the journey
    public Carriage getCarriage() {
        return carriage;
    }
}