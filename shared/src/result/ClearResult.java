package result;

/**
 * Result of clear request
 */
public class ClearResult {

    String message;
    boolean success;

    /**
     * Makes a ClearResult object
     * @param message Message
     * @param success Clear success (true if successful, false if failure)
     */
    public ClearResult(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public boolean isSuccess() {
        return success;
    }

}
