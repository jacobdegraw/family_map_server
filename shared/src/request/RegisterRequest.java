package request;

/**
 * Data to register a user
 */
public class RegisterRequest {
    /**
     * Username
     */
    String username;
    /**
     * Password
     */
    String password;
    /**
     * User's email
     */
    String email;
    /**
     * User's first name
     */
    String firstName;
    /**
     * User's last name
     */
    String lastName;
    /**
     * User's gender
     */
    String gender;

    /**
     * Makes a RegisterRequest object
     * @param username Username
     * @param password Password
     * @param email User's email
     * @param firstName User's first name
     * @param lastName User's last name
     * @param gender User's gender
     */
    public RegisterRequest(String username, String password, String email, String firstName, String lastName, String gender) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }
}
