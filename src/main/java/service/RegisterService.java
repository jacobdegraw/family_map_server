package service;

import dao.AuthtokenDAO;
import dao.Database;
import dao.UserDAO;
import model.Authtoken;
import model.Person;
import model.User;
import request.RegisterRequest;
import result.RegisterResult;

/**
 * Services request to register a user
 */
public class RegisterService extends Service {

    /**
     * Adds the user to the database, checking if the user is valid
     * @param registerRequest Object holding data of user to register
     * @return registerResult
     */
    public RegisterResult register(RegisterRequest registerRequest) {
        Database db = new Database();
        try {
            // Open database connection
            db.openConnection();

            // Perform request
            // Make person and generate family tree
            String username = registerRequest.getUsername();
            String gender = registerRequest.getGender();
            Person person = generatePerson(username, registerRequest.getFirstName(), registerRequest.getLastName(), gender, 4, 2023, null, null, db.getConnection());

            // Make UserDao object
            UserDAO uDao = new UserDAO(db.getConnection());
            // Now make the user (made person first so we can use the personID here, hopefully that's ok)
            User user = new User(username, registerRequest.getPassword(),
                    registerRequest.getEmail(), registerRequest.getFirstName(), registerRequest.getLastName(),
                    gender, person.getPersonID());
            uDao.createUser(user);

            // Generate authtoken and put in authtoken table
            AuthtokenDAO aDao = new AuthtokenDAO(db.getConnection());
            String authtoken = uDao.generateToken();
            aDao.insert(new Authtoken(authtoken, user.getUsername()));

            // Close database conection, COMMIT transaction
            db.closeConnection(true);

            // Make result object and send back
            return new RegisterResult(authtoken, user.getUsername(), user.getPersonID(), true, null);
        }
        catch (Exception ex){
            ex.printStackTrace();

            // Cloe database connection, ROLLBACK transaction
            db.closeConnection(false);

            // Create and return FAILURE result object
            return new RegisterResult(null, null, null, false,
                    "Error: Register failed due to database problem");
        }

    }


}
