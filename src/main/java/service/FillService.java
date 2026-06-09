package service;

import dao.Database;
import dao.UserDAO;
import model.User;
import request.FillRequest;
import result.FillResult;

/**
 * Services fill request to fill a user's family tree
 */
public class FillService extends Service{
    /**
     * Will loop however many times generations says (given it is in between 0 and 4) and fill each generation
     * @param request FillRequest
     * @return fillResult Result of request
     */
    public FillResult fill(FillRequest request) {
        Database db = new Database();
        try {
            // Open database connection
            db.openConnection();

            // Find the user so we have the right stuff for them
            UserDAO uDao = new UserDAO(db.getConnection());

            User user = uDao.getUserByUsername(request.getUsername());


            generatePerson(user.getUsername(), user.getFirstName(), user.getLastName(), user.getGender(),
                            request.getGenerations(), 2023, user.getPersonID(), null, db.getConnection());


            // Close connection and return a result
            db.closeConnection(true);
            // For some reason it was one short when running on the test, even though in the web browser it worked how it should've??? Still baffled by this one tbh
            // TODO Figure this out
            String message = "Successfully added " + this.getPersonsAdded() + " persons and " +
                                this.getEventsAdded() + "  events to the database.";
            return new FillResult(message, true);


        }catch (Exception ex){
            ex.printStackTrace();

            // Close database connection, ROLLBACK transaction
            db.closeConnection(false);

            // Create and return FAILURE result object
            return new FillResult("Error: Load failure", false);
        }
    }

}
