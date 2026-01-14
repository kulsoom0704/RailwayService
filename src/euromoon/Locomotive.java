package euromoon;

/**
 * Represents a locomotive (engine) of a train.
 * A locomotive has an id and a type.
 */
public class Locomotive {

    private int id;
    private LocomotiveType type;

    // Constructor
    public Locomotive(int id, LocomotiveType type) {
        this.id = id;
        this.type = type;
    }

    // Get locomotive id
    public int getId() {
        return id;
    }

    // Get locomotive type
    public LocomotiveType getType() {
        return type;
    }
}


