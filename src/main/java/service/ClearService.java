package service;

import result.ClearResult;

/**
 * Clear service object carries out the clear
 */
public class ClearService extends Service {
    /**
     * Clears the entire database
     * Should only throw an internal error (DataAccessException)
     * @return clearResult
     */
    public ClearResult clear(){
        if (clearAll()) {
            // If no errors are thrown, this should be a success
            // Make result object and return it
            return new ClearResult("Clear succeeded.", true);
        } else {
            // Create and return FAILURE result object
            return new ClearResult("Error: Clear failed due to database problem", false);
        }

    }


}
