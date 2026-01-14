package euromoon;

import java.time.LocalDateTime;

/**
 * Represents a journey from one station to another.
 * A journey uses a specific carriage.
 * @author Kulsoom
 */


public class Journey {

    private String departureStation;
    private String destinationStation;
    private LocalDateTime departureTime;
    private Train train;

    public Journey(String departureStation,
                   String destinationStation,
                   LocalDateTime departureTime,
                   Train train) {
        this.departureStation = departureStation;
        this.destinationStation = destinationStation;
        this.departureTime = departureTime;
        this.train = train;
    }
    public void setTrain(Train train) {
        this.train = train;
    }

    public Train getTrain() {
        return train;
    }

    public Journey(String brussels, String destination, Carriage carriage) {
    }

    public String getDepartureStation() {
        return departureStation;
    }

    public String getDestinationStation() {
        return destinationStation;
    }
    public LocalDateTime getDepartureTime() {
        return departureTime;
    }


    }