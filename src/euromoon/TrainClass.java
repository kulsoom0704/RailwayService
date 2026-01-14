package euromoon;

/**
 * Represents the class of a train carriage.
 */
public enum TrainClass {

    FIRST(20),
    SECOND(40);

    private int numberOfSeats;

    // Constructor (used internally by enum)
    TrainClass(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    // Get number of seats for this train class
    public int getNumberOfSeats() {
        return numberOfSeats;
    }
}