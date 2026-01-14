package euromoon;

public class Certificate {
    /**
     * Represents a certificate (e.g. health or travel certificate).
     * It can be either valid or invalid.
     */

    private boolean valid;


    public Certificate(boolean valid) {
        this.valid = valid;
    }

    /**
     * Check if the certificate is valid
     */

    public boolean isValid() {
        return valid;
    }
}
