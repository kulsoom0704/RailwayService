package euromoon;

import java.util.ArrayList;
import java.util.List;
/**
 * Calculates and returns the total number of seats in the train by
 * Looping through all carriages
 * Adding up the number of seats in each carriage
 * Return value
 * Total number of available seats (int)
 * @return
 */
public class Train {

    private Locomotive locomotive;
    private List<Carriage> carriages;

    public Train(Locomotive locomotive) {
        this.locomotive = locomotive;
        this.carriages = new ArrayList<>();
    }

    /**
     * Adds a carriage to the train if it is not null.
     */

    public void addCarriage(Carriage carriage) {
        if (carriage != null) {
            carriages.add(carriage);
        }
    }

    // Get locomotive
    public Locomotive getLocomotive() {
        return locomotive;
    }

    // Get all carriages
    public List<Carriage> getCarriages() {
        return carriages;
    }

    public int getTotalNumberOfSeats() {
        int total = 0;
        for (Carriage carriage : carriages) {
            total += carriage.getNumberOfSeats();
        }
        return total;
    }
}
