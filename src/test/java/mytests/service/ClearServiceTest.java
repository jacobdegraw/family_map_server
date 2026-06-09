package mytests.service;

import dao.*;
import model.Authtoken;
import model.Event;
import model.Person;
import model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import result.ClearResult;
import service.ClearService;
import service.Service;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClearServiceTest {
    private Database db;
    EventDAO eDao;
    Event event;
    PersonDAO pDao;
    Person person;
    UserDAO uDao;
    User user;
    AuthtokenDAO aDao;
    Authtoken authtoken;
    ClearResult result;
    ClearService clearService;

    @BeforeEach
    public void setUp() {
        Service service = new Service();
        service.clearAll();

        // Make database
        db = new Database();
        try {
            db.openConnection();
            // Make an Authtoken object and DAO, add to the database
            authtoken = new Authtoken("1234-auth8", "jpat42");
            aDao = new AuthtokenDAO(db.getConnection());
            aDao.insert(authtoken);

            // Make Event object and DAO
            event = new Event("Biking_123A", "Gale", "Gale123A",
                    35.9f, 140.1f, "Japan", "Ushiku",
                    "Biking_Around", 2016);
            eDao = new EventDAO(db.getConnection());
            eDao.insert(event);

            // Make Person object and DAO
            person = new Person("john123", "jkrav420", "John",
                    "Kravitz", "f", "johnsr123", "suzyq",
                    "emmakrav123");
            pDao = new PersonDAO(db.getConnection());
            pDao.createPerson(person);

            // Make User object
            user = new User("john123", "pikachu1", "jkrav@hotmail.com",
                    "John", "Kravitz", "MALE", "jkrav123");
            uDao = new UserDAO(db.getConnection());
            uDao.createUser(user);

            // Need to close the connection and save the change because a connection is opened when we will test it
            db.closeConnection(true);

        } catch (DataAccessException ex){
            System.out.print("Cannot access database");
            ex.printStackTrace();
            db.closeConnection(false);
            // This just makes sure that it's clear that the test failed
//            fail();
        }

        clearService = new ClearService();
    }

    @Test
    public void clearPass(){
        result = clearService.clear();

        assertTrue(result.isSuccess());


   }

   @Test
    public void clearFail(){
        try {
            // Open a connection, it should throw an error that we catch below
            db.getConnection();

            Database db2 = new Database();
            db2.openConnection();

            result = clearService.clear();

            // If it keeps going here somehow, there is an error
//            assertFalse(result.isSuccess());

        } catch (DataAccessException ex){
            // We want it to get here
            assertTrue(true);
            db.closeConnection(false);
        }
   }

}
