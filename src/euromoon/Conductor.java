package euromoon;
/*
 * Represents a train conductor.
 * A conductor can check whether a certificate is valid.
 */
import java.time.LocalDate;
public class Conductor extends StaffMember {

    public Conductor(
            String firstname,
            String lastname,
            String nationalRegistrationNo,
            LocalDate dateOfBirth,
            int staffId
    ) {
        super(firstname, lastname, nationalRegistrationNo, dateOfBirth, staffId);
    }

    // Check if a certificate is valid
    public boolean checkCertificate(Certificate certificate) {
        return certificate != null && certificate.isValid();
    }
}
