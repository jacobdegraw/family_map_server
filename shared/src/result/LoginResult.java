package result;

/**
 * Result of LoginRequest
 */
public class LoginResult {
    /**
     * Authtoken to verify the user
     */
    String authtoken;
    /**
     * Username
     */
    String username;
    /**
     * PersonID of user
     */
    String personID;

    boolean success;
    String message;

    /**
     * Constructor for success
     * @param authtoken Authtoken to verify the user
     * @param username Username
     * @param personID User's personID
     * @param success Whether or not request was successful
     * @param message Report on request
     */
    public LoginResult(String authtoken, String username, String personID, boolean success, String message) {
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
