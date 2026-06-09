package service;

import dao.AuthtokenDAO;
import dao.Database;
import dao.EventDAO;
import model.Event;
import result.EventResult;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Services request to search for all events for all family members of current user
 */
public class EventService {

    /**
     * Finds ONE event for A SPECIFIC person
     * @param authtoken Authtoken to determine what user
     * @param eventID ID of the event to search for
     * @return events Returns ALL events for ALL family members
     */
    public EventResult getEvent(String authtoken, String eventID){
        Database db = new Database();
        try {
            // Open database connection
            db.openConnection();

            // Use authtoken to get associatedUsername
            AuthtokenDAO aDao = new AuthtokenDAO(db.getConnection());
            String username = aDao.getUser(authtoken);

            // Now get a list of events associated with the user
            EventDAO eDao = new EventDAO(db.getConnection());
            List<Event> eventList = eDao.getEventsByUsername(username);

            // Make a map of personID : Person so we can easily find the person corresponding to the id
            // if they are in the family
            Map<String, Event> idMap = new TreeMap<>();
            for (Event e : eventList) {
                idMap.put(e.getEventID(), e);
            }
            Event event = idMap.get(eventID);

            // If event is null, it's a failure, otherwise we have the person
            // So close the connection and return it
            db.closeConnection(true);

            if (event == null){
                return new EventResult(null, null, null, null, null,
                        null, null, null, null, null, false,
                        "Error: Event not found");
            } else {
                return new EventResult(null, event.getAssociatedUsername(), event.getEventID(),
                                        event.getPersonID(), event.getLatitude(), event.getLongitude(),
                                        event.getCountry(), event.getCity(), event.getEventType(), event.getYear(),
                                        true, null);
            }

        } catch (Exception ex) {
            ex.printStackTrace();

            // Close database connection, ROLLBACK transaction
            db.closeConnection(false);

            // Create and return FAILURE result object
            return new EventResult(null, null, null, null, null,
                    null, null, null, null, null, false,
                    "Error occured searching for event");
        }

    }

    /**
     * Returns ALL events for ALL family members of current user
     * Throws an exception if the authToken is not found
     * @param authtoken Authtoken of current user
     * @return eventResult Result of request
     */
    public EventResult getFamilyEvents(String authtoken){
        Database db = new Database();
        try {
            // Open database connection
            db.openConnection();


            // Use authtoken to get associatedUsername
            AuthtokenDAO aDao= new AuthtokenDAO(db.getConnection());
            String username = aDao.getUser(authtoken);

            // Now get a list of events associated with the user
            EventDAO eDao = new EventDAO(db.getConnection());
            List<Event> eventList = eDao.getEventsByUsername(username);

            // Now turn the list into an array
            Event[] eventArray = new Event[eventList.size()];
            eventList.toArray(eventArray);

            // Close database and return result
            db.closeConnection(true);
            return new EventResult(eventArray, null, null, null, null,
                    null, null, null, null, null, true, null);

        } catch (Exception ex) {
            ex.printStackTrace();

            // Close database connection, ROLLBACK transaction
            db.closeConnection(false);

            // Create and return FAILURE result object
            return new EventResult(null, null, null, null, null,
                    null, null, null, null, null, false,
                    "Error occured searching for family events");
        }
    }


}
