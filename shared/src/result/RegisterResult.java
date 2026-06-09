package result;

/**
 * Result of a user's registration
 */
public class RegisterResult{
    /**
     * User authtoken
     */
    String authtoken;
    /**
     * Username
     */
    String username;
    /**
     * User's personID
     */
    String personID;
    /**
     * Whether or not request was successful
     */
    boolean success;
    String message;

    /**
     * Constructor for success
     * @param authtoken User authtoken
     * @param username Username
     * @param personID PersonID for user
     * @param success Whether or not request was successful
     * @param message Report on request
     */
    public RegisterResult(String authtoken, String username, String personID, boolean success, String message) {
        this.authtoken = authtoken;
        this.username = username;
        this.personID = personID;
        this.success = success;
        this.message = message;
    }

    public String getAuthtoken() {
        return authtoken;
    }

    public String getUsername() {
        return username;
    }

    public String getPersonID() {
        return personID;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}
