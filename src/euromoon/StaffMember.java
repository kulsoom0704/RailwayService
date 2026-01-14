package euromoon;
/*
 * Represents a staff member working for the train company.
 */

import java.time.LocalDate;

public class StaffMember extends Person {

    private int staffId;

    public StaffMember(
            String firstname,
            String lastname,
            String nationalRegistrationNo,
            LocalDate dateOfBirth,
            int staffId
    ) {
        super(firstname, lastname, nationalRegistrationNo, dateOfBirth);
        this.staffId = staffId;
    }

    public int getStaffId() {
        return staffId;
    }
}