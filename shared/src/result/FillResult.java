package result;

/**
 * Result of FillRequest
 */
public class FillResult {
    private String message;
    private boolean success;

    /**
     * Makes FillResult object
     * @param message Report on request
     * @param success Whether or not request was successful
     */
    public FillResult(String message, boolean success) {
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
