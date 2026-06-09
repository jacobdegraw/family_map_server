package service;

import dao.AuthtokenDAO;
import dao.Database;
import dao.UserDAO;
import model.Authtoken;
import model.User;
import request.LoginRequest;
import result.LoginResult;

/**
 * Services request to log user in
 */
public class LoginService {
    /**
     * Logs in user, throws exception if a request property is missing or invalid
     * @param loginRequest LoginRequest data
     * @return Login result
     */

    public LoginResult login(LoginRequest loginRequest) {
        Database db = new Database();
        try {
            // Open database connection
            db.openConnection();

            // Create DAO object
            UserDAO uDao = new UserDAO(db.getConnection());

            // Perform request
            String username = loginRequest.getUsername();
            String password = loginRequest.getPassword();
            boolean loginSuccess = uDao.validate(username, password);

            // Get user, generate authtoken make result object and send it in
            if (loginSuccess) {
                // Get the user so we can work with it
                User user = uDao.getUserByUsername(username);
                String personID = user.getPersonID();

                // Generate authtoken and put in authtoken table
                AuthtokenDAO aDao = new AuthtokenDAO(db.getConnection());
                String authtoken = uDao.generateToken();
                aDao.insert(new Authtoken(authtoken, user.getUsername()));

                // Close database conection, COMMIT transaction
                db.closeConnection(true);

                // Make result object and send back
                return new LoginResult(authtoken, user.getUsername(), user.getPersonID(), true, null);

            } else {
                // Close connection, ROLLBACK transaction
                db.closeConnection(false);

                // Make failure Result object and return it
                return new LoginResult(null, null, null, false,
                        "Error: Invalid username or password");
            }
        }
        catch (Exception ex){
            ex.printStackTrace();

            // Close database connection, ROLLBACK transaction
            db.closeConnection(false);

            // Create and return FAILURE result object
            return new LoginResult(null, null, null, false,
                    "Error: Login failed due to database problem");
        }

    }





}
