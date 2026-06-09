package request;

/**
 * Login data to be verified
 */
public class LoginRequest {
    /**
     * Username
     */
    String username;
    /**
     * Password
     */
    String password;

    /**
     * Makes LoginRequest object
     * @param username Username
     * @param password Password
     */
    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
