package result;

/**
 * Result of LoadRequest
 */
public class LoadResult{
    /**
     * Report on request
     */
    private String message;
    /**
     * Whether or not request was successful
     */
    private boolean success;

    /**
     * Makes LoadResult object
     * @param message Report on request
     * @param success Whether or not request was successful
     */
    public LoadResult(String message, boolean success) {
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
