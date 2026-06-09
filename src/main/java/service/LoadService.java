package service;

import dao.Database;
import dao.EventDAO;
import dao.PersonDAO;
import dao.UserDAO;
import model.Event;
import model.Person;
import model.User;
import request.LoadRequest;
import result.LoadResult;

/**
 * Services request to load data into the database
 */
public class LoadService extends Service {
    /**
     * Loads user, person, and event data from request body into database (after clearing it)
     * @param request LoadRequest
     * @return loadResult
     */
    public LoadResult load(LoadRequest request){
        if (!clearAll()){
            return new LoadResult("Error: Unable to clear database", false);
        }

        Database db = new Database();
        try {
            // Open database connection
            db.openConnection();

            // Create DAO objects
            UserDAO uDao = new UserDAO(db.getConnection());
            PersonDAO pDao = new PersonDAO(db.getConnection());
            EventDAO eDao = new EventDAO(db.getConnection());

            // Make a counter for each so we can add to the message
            int numUsers = 0;
            int numPersons = 0;
            int numEvents = 0;
            // Add to the database for each item
            for (User u : request.getUsers()){
                uDao.createUser(u);
                numUsers++;
            }
            for (Person p : request.getPersons()){
                pDao.createPerson(p);
                numPersons++;
            }
            for (Event e : request.getEvents()){
                eDao.insert(e);
                numEvents++;
            }

            // If we get here, there were no problems
            db.closeConnection(true);
            String message = "Successfully added " + numUsers + " users, " + numPersons +
                                " persons, and " + numEvents + " events to the database.";
            return new LoadResult(message, true);

        }
        catch (Exception ex){
            ex.printStackTrace();

            // Close database connection, ROLLBACK transaction
            db.closeConnection(false);

            // Create and return FAILURE result object
            return new LoadResult("Error: Load failed",false);
        }



    }
}
