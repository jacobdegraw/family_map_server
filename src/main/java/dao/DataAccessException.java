package dao;

/**
 * Thrown if there is a problem accessing the database
 */
public class DataAccessException extends Exception {
    DataAccessException(String message) {
        super(message);
    }
}

