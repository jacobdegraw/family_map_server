package model;

import java.util.Objects;

/**
 * Person object
 */
public class Person {
    /**
     * Unique ID of the person
     */
    private String personID;
    /**
     * Username associated with this person
     */
    private String associatedUsername;
    /**
     * First name of person
     */
    private String firstName;
    /**
     * Last name of person
     */
    private String lastName;
    /**
     * Gender of person
     */
    private String gender;
    /**
     * ID of person's father (if they have one)
     */
    private String fatherID;
    /**
     * ID of person's mother (if they have one)
     */
    private String motherID;
    /**
     * ID of person's spouse (if they have one)
     */
    private String spouseID;

    /**
     * Makes person object
     * @param personID Person's ID
     * @param associatedUsername Username of associated user
     * @param firstName First name
     * @param lastName Last name
     * @param gender Gender
     * @param fatherID Father's personID
     * @param motherID Mother's personID
     * @param spouseID Spouse's personID
     */
    public Person(String personID, String associatedUsername, String firstName, String lastName, String gender, String fatherID, String motherID, String spouseID) {
        this.personID = personID;
        this.associatedUsername = associatedUsername;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.fatherID = fatherID;
        this.motherID = motherID;
        this.spouseID = spouseID;
    }

    public String getPersonID() {
        return personID;
    }

    public void setPersonID(String personID) {
        this.personID = personID;
    }

    public String getAssociatedUsername() {
        return associatedUsername;
    }

    public void setAssociatedUsername(String associatedUsername) {
        this.associatedUsername = associatedUsername;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getFatherID() {
        return fatherID;
    }

    public void setFatherID(String fatherID) {
        this.fatherID = fatherID;
    }

    public String getMotherID() {
        return motherID;
    }

    public void setMotherID(String motherID) {
        this.motherID = motherID;
    }

    public String getSpouseID() {
        return spouseID;
    }

    public void setSpouseID(String spouseID) {
        this.spouseID = spouseID;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(personID, person.personID) && Objects.equals(associatedUsername, person.associatedUsername) &&
                Objects.equals(firstName, person.firstName) && Objects.equals(lastName, person.lastName) &&
                Objects.equals(gender, person.gender) && Objects.equals(fatherID, person.fatherID) &&
                Objects.equals(motherID, person.motherID) && Objects.equals(spouseID, person.spouseID);
    }
}
