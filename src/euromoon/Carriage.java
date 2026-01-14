package euromoon;
/**
 * A Carriage (wagon) that belongs to a train.
 * Each carriage has:
 * - a unique id
 * - a train class (FIRST or SECOND)
 */
public class Carriage {

    private int id;
    private TrainClass trainClass;

    public Carriage(int id, TrainClass trainClass) {
        this.id = id;
        this.trainClass = trainClass;
    }

    public int getId() {
        return id;
    }

    public TrainClass getTrainClass() {
        return trainClass;
    }

    public int getNumberOfSeats() {
        return trainClass.getNumberOfSeats();
    }
}