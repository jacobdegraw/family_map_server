package result;

import model.Event;

/**
 * Result of EventRequestByID
 */
public class EventResult {
    /**
     * Array of events
     */
    Event[] data;

    /**
     * Username of user associated with the event
     */
    String associatedUsername;
    /**
     * ID of the event
     */
    String eventID;
    /**
     * ID of person associated with the event
     */
    String personID;
    /**
     * Latitude event took place
     */
    Float latitude;
    /**
     * Longitude event took place
     */
    Float longitude;
    /**
     * Country in which the event took place
     */
    String country;
    /**
     * City in which the event took place
     */
    String city;
    /**
     * Type of event
     */
    String eventType;
    /**
     * Year in which the event took place
     */
    Integer year;
    boolean success;
    String message;


    /**
     * Makes an EventResultByID object
     * @param data Array of events
     * @param associatedUsername Username of user associated with the event
     * @param eventID ID of event
     * @param personID ID of person associated with event
     * @param latitude Latitude event took place
     * @param longitude Longitude event took place
     * @param country Country in which event took place
     * @param city City in which event took place
     * @param eventType Type of event
     * @param year Year of event
     * @param success Whether or not request was successful
     * @param message Report on request
     */
    public EventResult(Event[] data, String associatedUsername, String eventID, String personID, Float latitude,
                       Float longitude, String country, String city, String eventType, Integer year, boolean success, String message) {
        this.data = data;
        this.associatedUsername = associatedUsername;
        this.eventID = eventID;
        this.personID = personID;
        this.latitude = latitude;
        this.longitude = longitude;
        this.country = country;
        this.city = city;
        this.eventType = eventType;
        this.year = year;
        this.success = success;
        this.message = message;
    }

    public Event[] getData() {
        return data;
    }

    public String getAssociatedUsername() {
        return associatedUsername;
    }

    public String getEventID() {
        return eventID;
    }

    public String getPersonID() {
        return personID;
    }

    public float getLatitude() {
        return latitude;
    }

    public float getLongitude() {
        return longitude;
    }

    public String getCountry() {
        return country;
    }

    public String getCity() {
        return city;
    }

    public String getEventType() {
        return eventType;
    }

    public int getYear() {
        return year;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}
