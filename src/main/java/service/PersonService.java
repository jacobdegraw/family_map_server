package service;

import dao.AuthtokenDAO;
import dao.Database;
import dao.PersonDAO;
import model.Person;
import result.PersonResult;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Services request to find all family members of the current user
 */
public class PersonService {
    /**
     * Finds all family members of the current user (based on authToken)
     * @param authtoken Authtoken associated with current user
     * @return result
     */
    public PersonResult getFamily(String authtoken){
        Database db = new Database();
        try {
            // Open database connection
            db.openConnection();

            // Use authtoken to get associatedUsername
            AuthtokenDAO aDao= new AuthtokenDAO(db.getConnection());
            String username = aDao.getUser(authtoken);

            // Now get a list to return
            PersonDAO pDao = new PersonDAO(db.getConnection());
            List<Person> familyList = pDao.getPeopleByAssociatedUsername(username);

            // Now turn the list into an array
            Person[] familyArray = new Person[familyList.size()];
            familyList.toArray(familyArray);

            // Close database and return result
            db.closeConnection(true);
            return new PersonResult(familyArray, null, null, null, null,
                                null, null, null, null, true, null);


        } catch (Exception ex){
            ex.printStackTrace();

            // Close database connection, ROLLBACK transaction
            db.closeConnection(false);

            // Create and return FAILURE result object
            return new PersonResult(null, null, null, null, null,
                    null, null, null, null, false,
                    "Error occured searching for person's family");
        }
    }

    /**
     * Finds one person if they are in the user's family
     * @param authtoken Authtoken associated with current user
     * @param personID PersonID of the person to find
     * @return result
     */
    public PersonResult getPerson(String authtoken, String personID) {
        Database db = new Database();
        try {
            // Open database connection
            db.openConnection();

            // Use authtoken to get associatedUsername
            AuthtokenDAO aDao = new AuthtokenDAO(db.getConnection());
            String username = aDao.getUser(authtoken);

            // Now get a list of persons associated with the user
            PersonDAO pDao = new PersonDAO(db.getConnection());
            List<Person> familyList = pDao.getPeopleByAssociatedUsername(username);

            // Make a map of personID : Person so we can easily find the person corresponding to the id
            // if they are in the family
            Map<String, Person> idMap = new TreeMap<>();
            for (Person p : familyList) {
                idMap.put(p.getPersonID(), p);
            }
            Person person = idMap.get(personID);

            // If person is null, it's a failure, otherwise we have the person
            // So close the connection and return it
            db.closeConnection(true);

            if (person == null) {
                return new PersonResult(null, null, null, null, null,
                        null, null, null, null, false,
                        "Error: Person not in family");
            } else {
                return new PersonResult(null, person.getAssociatedUsername(), person.getPersonID(),
                        person.getFirstName(), person.getLastName(), person.getGender(), person.getFatherID(),
                        person.getMotherID(), person.getSpouseID(), true, null);
            }

        } catch (Exception ex) {
            ex.printStackTrace();

            // Close database connection, ROLLBACK transaction
            db.closeConnection(false);

            // Create and return FAILURE result object
            return new PersonResult(null, null, null, null, null,
                    null, null, null, null, false,
                    "Error occured searching for person");
        }
    }
}
