package euromoon;

import java.time.LocalDate;

/*
 * Base class representing a person.
 * Other classes like Passenger or Conductor can extend this.
 */
public class Person {

    private String firstname;
    private String lastname;
    private String nationalRegistrationNo;
    private LocalDate dateOfBirth;

    // Constructor
    public Person(String name, String lastname, String nationalRegistrationNo, LocalDate dateOfBirth) {
        this.firstname = name;
        this.lastname = lastname;
        this.nationalRegistrationNo = nationalRegistrationNo;
        this.dateOfBirth = dateOfBirth;
    }

    public Person() {

    }
}

