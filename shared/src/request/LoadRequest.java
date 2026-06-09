package request;

import model.Event;
import model.Person;
import model.User;

/**
 * LoadRequest- Gives data to be loaded into database
 */
public class LoadRequest {
    /**
     * Users to be loaded
     */
    User[] users;

    /**
     * Persons to be loaded
     */
    Person[] persons;
    /**
     * Events to be loaded
     */
    Event[] events;

    /**
     * Makes a LoadRequest object
     * @param users Users to be loaded
     * @param persons Persons to be loaded
     * @param events Events to be loaded
     */
    public LoadRequest(User[] users, Person[] persons, Event[] events) {
        this.users = users;
        this.persons = persons;
        this.events = events;
    }

    public User[] getUsers() {
        return users;
    }

    public Person[] getPersons() {
        return persons;
    }

    public Event[] getEvents() {
        return events;
    }
}
