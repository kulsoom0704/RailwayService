package euromoon;

import java.time.LocalDate;

/**
 * Base class representing a person.
 * Other classes like Passenger or Conductor can extend this.
 */
public class Person {

    private String name;
    private String nationalRegistrationNumber;

    public Person(String name, String nationalRegistrationNumber) {
        this.name = name;
        this.nationalRegistrationNumber = nationalRegistrationNumber;
    }

    public Person() {

    }

    public String getName() {
        return name;
    }

    public String getNationalRegistrationNumber() {
        return nationalRegistrationNumber;
    }
}

