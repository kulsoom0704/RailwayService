package euromoon;

import java.util.ArrayList;
import java.util.List;

public class Train {

    private Locomotive locomotive;
    private List<Carriage> carriages;

    // Constructor
    public Train(Locomotive locomotive) {
        this.locomotive = locomotive;
        this.carriages = new ArrayList<>();
    }

    // Add a carriage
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

    // Get total number of seats
    public int getTotalNumberOfSeats() {
        int total = 0;
        for (Carriage carriage : carriages) {
            total += carriage.getNumberOfSeats();
        }
        return total;
    }
}
