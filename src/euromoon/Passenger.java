package euromoon;

import java.time.LocalDate;

/*
 * Represents a passenger travelling by train.
 */
public class Passenger extends Person {

    private Certificate certificate;
    public Passenger(
            String firstname,
            String lastname,
            String nationalRegistrationNo,
            LocalDate dateOfBirth,
            Certificate certificate
    ) {
        super(firstname, lastname, nationalRegistrationNo, dateOfBirth);
        this.certificate = certificate;
    }

    public Passenger(String firstName, String lastName, String nationalNumber, Certificate certificate)  {
        super();
    }
}