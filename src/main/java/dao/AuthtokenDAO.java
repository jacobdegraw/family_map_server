package dao;

import model.Authtoken;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Authtoken data access object
 */
public class AuthtokenDAO {
    /**
     * Database connection
     */
    private final Connection conn;

    /**
     * Constructor to make the object
     * @param conn Database connection
     */
    public AuthtokenDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Gets an authtoken from the username
     * @param username Username
     * @return authtoken
     * @throws DataAccessException
     */
    public Authtoken getToken(String username) throws DataAccessException {
        ResultSet rs;
        String sql = "SELECT * FROM Authtokens WHERE username = ?;";
        try (PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, username);
            rs = stmt.executeQuery();

            if (rs.next()){
                Authtoken authtoken = new Authtoken(rs.getString("authtoken"), rs.getString("username"));
                return authtoken;
            } else {
                return null;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error encountered while querying for authtoken by username");
        }
    }

    /**
     * Add authtoken to database
     * @param token Authtoken to add
     * @throws DataAccessException
     */
    public void insert(Authtoken token) throws DataAccessException {
        // Make sql query string
        String sql = "INSERT INTO Authtokens (authtoken, username) VALUES (?,?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, token.getAuthtoken());
            stmt.setString(2, token.getUsername());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error encountered while inserting an authtoken into the database");
        }
    }



    /**
     * Verify the user
     * @param authtoken Authtoken for the user
     * @return userVerified True if user is verified, false if not
     * @throws DataAccessException
     */
    public boolean verifyUser(String authtoken) throws DataAccessException {
        ResultSet rs;
        String sql = "SELECT * FROM Authtokens WHERE authtoken = ?;";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, authtoken);
            rs = stmt.executeQuery();
            if (rs.next()){
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error encountered while verifying authtoken");
        }
    }

    /**
     * Return the username of the user that is associated with the authtoken
     * @param authtoken Authtoken for the User
     * @return userName Username associated with authtoken
     * @throws DataAccessException If there is a problem accessing the data or it's not found
     */
    public String getUser(String authtoken) throws DataAccessException {
        ResultSet rs;
        String username = null;
        String sql = "SELECT * FROM Authtokens WHERE authtoken = ?;";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, authtoken);
            rs = stmt.executeQuery();

            if (rs.next()){
                username = rs.getString("username");
            }

            return username;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error encountered while verifying authtoken");
        }
    }

    /**
     * Clears Authtokens table
     * @throws DataAccessException If there is a problem accessing the database
     */
    public void clear() throws DataAccessException {
        String sql = "DELETE FROM Authtokens";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error encountered while clearing the Authtokens table");
        }
    }
}
