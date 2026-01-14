package euromoon;

import java.time.LocalDate;

/**
 * Represents a passenger travelling by train.
 * Stores passenger information and an optional staff certificate used for discounts.
 */
public class Passenger extends Person {

    private Certificate certificate;

    public Passenger(String name, String nationalNumber,
                     Certificate certificate) {

        super(name, nationalNumber);
        this.certificate = certificate;
    }

    public Passenger(String firstName, String lastName, String nationalNumber, LocalDate of, Certificate certificate) {
        super();
    }

    public Certificate getCertificate() {
        return certificate;
    }
    public void setCertificate(Certificate certificate) {
        this.certificate = certificate;
    }

    @Override
    public String getName() {
        return super.getName();
    }
}
