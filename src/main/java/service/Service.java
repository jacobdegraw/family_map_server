package service;

import dao.*;
import model.Event;
import model.Person;
import service.jsonmodels.JSONData;
import service.jsonmodels.Location;

import java.sql.Connection;
import java.util.Objects;
import java.util.UUID;

/**
 * This class contains some useful functions that will be used by multiple services
 */
public class Service {
    private static int personsAdded;
    private int eventsAdded;

    public void Service(){
        personsAdded = 0;
        eventsAdded = 0;
    }

    public static int getPersonsAdded() {
        return personsAdded;
    }

    public static void setPersonsAdded(int personsAdded) {
        Service.personsAdded = personsAdded;
    }

    public int getEventsAdded() {
        return eventsAdded;
    }

    public void setEventsAdded(int eventsAdded) {
        this.eventsAdded = eventsAdded;
    }

    public Person generatePerson(String username, String firstName, String lastName, String gender, int generations, int year, String personID,
                                 String spouseID, Connection conn) throws DataAccessException {


        // Create DAO objects
        PersonDAO pDao = new PersonDAO(conn);
        EventDAO eDao = new EventDAO(conn);

        Person mother = null;
        Person father = null;

        if (generations >= 1) {
            // Make mother and father recursively

            // Make motherID and fatherID now and pass them into the recursion so spouseID will be set properly
            String motherID = UUID.randomUUID().toString();
            String fatherID = UUID.randomUUID().toString();
            mother = generatePerson(username, null, null, "f", generations - 1, year - 30, motherID, fatherID, conn);
            father = generatePerson(username, null, null, "m", generations - 1, year - 30, fatherID, motherID, conn);


            // Make a marriage event fo both the mother and the father
            Location marriageLocation = JSONData.getLocation();
            Event fatherMarriage = new Event(UUID.randomUUID().toString(), username, father.getPersonID(),
                                             marriageLocation.getLatitude(), marriageLocation.getLongitude(),
                                             marriageLocation.getCountry(), marriageLocation.getCity(),
                                            "Marriage", year - 25);
            Event motherMarriage = new Event(UUID.randomUUID().toString(), username, mother.getPersonID(),
                                             marriageLocation.getLatitude(), marriageLocation.getLongitude(),
                                             marriageLocation.getCountry(), marriageLocation.getCity(),
                                    "Marriage", year - 25);

            // Add the marriage event into the database
            eDao.insert(fatherMarriage);
            eDao.insert(motherMarriage);
            eventsAdded += 2;

        }


        // Get fatherID and motherID (unless it needs to be null)
        String fatherID = null;
        String motherID = null;
        if (father != null){
            fatherID = father.getPersonID();
        }
        if (mother != null){
            motherID = mother.getPersonID();
        }

        // Set person's properties and add to database (if it wasn't already added as a parent)
        String newPersonID;
        if (personID != null) {
            newPersonID = personID;
        } else {
            newPersonID = UUID.randomUUID().toString();
        }


        if (firstName == null) {
            if (Objects.equals(gender, "FEMALE") || Objects.equals(gender, "f")) {
                firstName = JSONData.getFName();
            } else {
                firstName = JSONData.getMName();
            }
        }

        if (lastName == null){
            lastName = JSONData.getSName();
        }

        Person person = new Person(newPersonID, username, firstName, lastName,
                gender, fatherID, motherID, spouseID);
        if (pDao.getPersonByID(person.getPersonID()) == null) {
            pDao.createPerson(person);
            ++personsAdded;
        }

        // Add birth event (year - 15)
        Location birthLocation = JSONData.getLocation();
        Event birth = new Event(UUID.randomUUID().toString(), username, person.getPersonID(),
                            birthLocation.getLatitude(), birthLocation.getLongitude(), birthLocation.getCountry(),
                            birthLocation.getCity(), "Birth", year - 20);
        eDao.insert(birth);
        eventsAdded++;

        // Add death event (if 2023 - year > 25, this gives us a way to not add a death event if it is the user
        if (2023 - year > 25) {
            Location deathLocation = JSONData.getLocation();
            Event death = new Event(UUID.randomUUID().toString(), username, person.getPersonID(),
                    deathLocation.getLatitude(), deathLocation.getLongitude(), deathLocation.getCountry(),
                    deathLocation.getCity(), "Death", year + 20);
            eDao.insert(death);
            eventsAdded++;
        }


        return person;
    }

    public boolean clearAll() {
        Database db = new Database();
        try {
            // Open database connection
            db.openConnection();

            // Create DAO objects
            AuthtokenDAO aDao = new AuthtokenDAO(db.getConnection());
            EventDAO eDao = new EventDAO(db.getConnection());
            PersonDAO pDao = new PersonDAO(db.getConnection());
            UserDAO uDao = new UserDAO(db.getConnection());

            // Perform request (clear each table)
            aDao.clear();
            eDao.clear();
            pDao.clear();
            uDao.clear();


            // If it gets here without errors, the clear was successful
            // Close the connection and return
            db.closeConnection(true);
            return true;

        } catch (Exception ex){
            ex.printStackTrace();

            // Close database connection, ROLLBACK transaction
            db.closeConnection(false);

            return false;
        }
    }

}
