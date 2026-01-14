package euromoon;

import java.time.LocalDate;

/**
 * Represents a train conductor.
 * A conductor can check whether a certificate is valid.
 */
public class Conductor extends StaffMember {

    public Conductor(String alex, String name,
                     String nationalRegistrationNumber,
                     LocalDate localDate, int staffId) {

        super(name, nationalRegistrationNumber, staffId);
    }

    public boolean checkCertificate(Certificate certificate) {
        return certificate != null && certificate.isValid();
    }
}

