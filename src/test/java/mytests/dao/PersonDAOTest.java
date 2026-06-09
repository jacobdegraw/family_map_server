package mytests.dao;

import dao.DataAccessException;
import dao.Database;
import dao.PersonDAO;
import model.Person;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PersonDAOTest {
    private Database db;
    private Person testPerson;
    private PersonDAO pDao;

    @BeforeEach
    public void setUp() throws DataAccessException {
        // Here we can set up any classes or variables we will need for each test
        // lets create a new instance of the Database class
        db = new Database();
        // and a new event with random data
        testPerson = new Person("john123", "jkrav420", "John",
                "Kravitz", "f", "johnsr123", "suzyq",
                "emmakrav123");

        // Here, we'll open the connection in preparation for the test case to use it
        Connection conn = db.getConnection();
        //Then we pass that connection to the EventDAO, so it can access the database.
        pDao = new PersonDAO(conn);
        //Let's clear the database as well so any lingering data doesn't affect our tests
        pDao.clear();
    }

    @AfterEach
    public void tearDown() {
        // Here we close the connection to the database file, so it can be opened again later.
        // We will set commit to false because we do not want to save the changes to the database
        // between test cases.
        db.closeConnection(false);
    }

    @Test
    public void insertPass() throws DataAccessException {
        // Set fatherID to null (it should still work)
        testPerson.setFatherID(null);
        // Start by inserting an event into the database.
        pDao.createPerson(testPerson);
        // Let's use a find method to get the event that we just put in back out.
        Person compareTest = pDao.getPersonByID(testPerson.getPersonID());
        // First lets see if our find method found anything at all. If it did then we know that we got
        // something back from our database.
        assertNotNull(compareTest);
        // Now lets make sure that what we put in is the same as what we got out. If this
        // passes then we know that our insert did put something in, and that it didn't change the
        // data in any way.
        // This assertion works by calling the equals method in the Event class.
        assertEquals(testPerson, compareTest);
    }

    @Test
    public void insertFail() {
        // We are going to make a person with a null personID
        testPerson.setPersonID(null);

        // Now when we query, an exception should get raised
        assertThrows(DataAccessException.class, () -> pDao.createPerson(testPerson), "Exception not thrown for failed insertion");
    }

    @Test
    public void retrievalSuccess() throws DataAccessException {
        // Insert into the database
        pDao.createPerson(testPerson);

        // Make another person
        Person person2 = new Person("Steve123", "scolby420", "Steve",
                "Colby", "m", "stevesr123", "alicej",
                null);
        pDao.createPerson(person2);

        Person compareTest1 = pDao.getPersonByID(testPerson.getPersonID());
        assertNotNull(compareTest1);
        assertEquals(testPerson, compareTest1);

        Person compareTest2 = pDao.getPersonByID(person2.getPersonID());
        assertNotNull(compareTest2);
        assertEquals(person2, compareTest2);

        // Check if it's the same value
        assertNotEquals(compareTest1, compareTest2);

    }

    @Test
    public void retrievalFailure() throws DataAccessException {
        // Go straight for a retrieval without putting anything into the database
        Person test = pDao.getPersonByID(testPerson.getPersonID());
        assertNull(test);
    }

    @Test
    public void clearSuccess() throws DataAccessException {
        // Add event to db
        pDao.createPerson(testPerson);

        // Now clear it
        pDao.clear();

        // Try to retrieve with bestEvent ID
        Person test = pDao.getPersonByID(testPerson.getPersonID());

        // test should be null
        assertNull(test);
    }

    @Test
    public void multiRetrievalSuccess() throws DataAccessException {
        pDao.createPerson(testPerson);
        // Make some more people
        Person person2 = new Person("Steve123", "jkrav420", "Steve",
                "Colby", "m", "stevesr123", null,
                "colb-jaycee123");
        pDao.createPerson(person2);

        // Make another person
        Person person3 = new Person("jenny423", "jkrav420", "Jennifer",
                "Taylor", "f", "stevesr123", "alicej",
                "colb-jaycee123");
        pDao.createPerson(person3);

        // Make a list of our expected values
        List<Person> expected = new ArrayList<>();
        expected.add(testPerson);
        expected.add(person2);
        expected.add(person3);

        List<Person> actual = pDao.getPeopleByAssociatedUsername("jkrav420");

        // Make sure it gets something back
        assertNotNull(actual);

        // Check if actual equals expected
        assertEquals(expected, actual);
    }

    @Test
    public void multiRetrievalFailure() throws DataAccessException {

        // Query with an invalid username
        List<Person> testList = pDao.getPeopleByAssociatedUsername("Invalid username");
        assertNull(testList);
    }

    @Test
    public void multiRetrievalOneEntry() throws DataAccessException {
        pDao.createPerson(testPerson);


        List<Person> expected = new ArrayList<>();
        expected.add(testPerson);

        List<Person> actual = pDao.getPeopleByAssociatedUsername("jkrav420");
    }
}
