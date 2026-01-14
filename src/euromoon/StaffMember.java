package euromoon;

/**
 * Represents a staff member working for the train company.
 */
public class StaffMember extends Person {

    private int staffId;

    public StaffMember(String name,
                       String nationalRegistrationNumber,
                       int staffId) {

        super(name, nationalRegistrationNumber);
        this.staffId = staffId;
    }

    public int getStaffId() {
        return staffId;
    }
}
