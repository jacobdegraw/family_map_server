package model;
import java.util.Objects;

/**
 * Event object
 */
public class Event {
    /**
     * Uniqu ID for event
     */
    private String eventID;
    /**
     * Username of user associated with event
     */
    private String associatedUsername;
    /**
     * ID of person associated with event
     */
    private String personID;
    /**
     * Latitude of where the event took place
     */
    private Float latitude;
    /**
     * Longitude of where the event took place
     */
    private Float longitude;
    /**
     * Country in which the event took place
     */
    private String country;
    /**
     * City in which the event took place
     */
    private String city;
    /**
     * Type of event
     */
    private String eventType;
    /**
     * Year in which the event took place
     */
    private Integer year;

    /**
     * Makes event object
     * @param eventID Event ID
     * @param associatedUsername Associated username
     * @param personID Person ID
     * @param latitude Latitude of event
     * @param longitude Longitude of event
     * @param country Country of event
     * @param city City of event
     * @param eventType Tpe of event
     * @param year Year of event
     */
    public Event(String eventID, String associatedUsername, String personID, Float latitude, Float longitude,
                 String country, String city, String eventType, Integer year) {
        this.eventID = eventID;
        this.associatedUsername = associatedUsername;
        this.personID = personID;
        this.latitude = latitude;
        this.longitude = longitude;
        this.country = country;
        this.city = city;
        this.eventType = eventType;
        this.year = year;
    }

    public String getEventID() {
        return eventID;
    }

    public void setEventID(String eventID) {
        this.eventID = eventID;
    }

    public String getAssociatedUsername() {
        return associatedUsername;
    }

    public void setAssociatedUsername(String associatedUsername) {
        this.associatedUsername = associatedUsername;
    }

    public String getPersonID() {
        return personID;
    }

    public void setPersonID(String personID) {
        this.personID = personID;
    }

    public Float getLatitude() {
        return latitude;
    }

    public void setLatitude(Float latitude) {
        this.latitude = latitude;
    }

    public Float getLongitude() {
        return longitude;
    }

    public void setLongitude(Float longitude) {
        this.longitude = longitude;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Event event = (Event) o;
        return Objects.equals(eventID, event.eventID) && Objects.equals(associatedUsername, event.associatedUsername) && Objects.equals(personID, event.personID) && Objects.equals(latitude, event.latitude) && Objects.equals(longitude, event.longitude) && Objects.equals(country, event.country) && Objects.equals(city, event.city) && Objects.equals(eventType, event.eventType) && Objects.equals(year, event.year);
    }

}