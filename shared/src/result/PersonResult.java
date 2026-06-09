package result;

import model.Person;

/**
 * Result of PersonRequestByID (Search for person by ID)
 */
public class PersonResult {
    /**
     * Data (if an array is needed)
     */
    Person[] data;
    /**
     * Username associated with person
     */
    String associatedUsername;
    /**
     * Unique ID for this person
     */
    String personID;
    /**
     * Person's first name
     */
    String firstName;
    /**
     * Person's last name
     */
    String lastName;
    /**
     * Person's gender
     */
    String gender;
    /**
     * Person's father's personID (if available)
     */
    String fatherID;
    /**
     * Person's mother's personID (if available)
     */
    String motherID;
    /**
     * Person's spouse's personID (if available)
     */
    String spouseID;
    boolean success;
    String message;


    /**
     * Makes a PersonResultByID object
     * @param associatedUsername Username associated with person
     * @param personID Unique ID for this person
     * @param firstName First name of person
     * @param lastName Last name of person
     * @param gender Person's gender
     * @param fatherID Person's father's personID (if available)
     * @param motherID Person's mother's personID (if available)
     * @param spouseID Person's spouse's personID (if available)
     * @param success Result of request (success or failure)
     * @param message Report on request
     */
    public PersonResult(Person[] data, String associatedUsername, String personID, String firstName, String lastName,
                        String gender, String fatherID, String motherID, String spouseID, boolean success, String message) {
        this.data = data;
        this.associatedUsername = associatedUsername;
        this.personID = personID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.fatherID = fatherID;
        this.motherID = motherID;
        this.spouseID = spouseID;
        this.success = success;
        this.message = message;
    }

    public Person[] getData() {
        return data;
    }

    public String getAssociatedUsername() {
        return associatedUsername;
    }

    public String getPersonID() {
        return personID;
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

    public String getFatherID() {
        return fatherID;
    }

    public String getMotherID() {
        return motherID;
    }

    public String getSpouseID() {
        return spouseID;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }


}
