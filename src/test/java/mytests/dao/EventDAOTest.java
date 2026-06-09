package mytests.dao;

import dao.DataAccessException;
import dao.Database;
import dao.EventDAO;
import model.Event;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

//We will use this to test that our insert method is working and failing in the right ways
public class EventDAOTest {
    private Database db;
    private Event bestEvent;
    private EventDAO eDao;

    @BeforeEach
    public void setUp() throws DataAccessException {
        // Here we can set up any classes or variables we will need for each test
        // lets create a new instance of the Database class
        db = new Database();
        // and a new event with random data
        bestEvent = new Event("Biking_123A", "Gale", "Gale123A",
                35.9f, 140.1f, "Japan", "Ushiku",
                "Biking_Around", 2016);

        // Here, we'll open the connection in preparation for the test case to use it
        Connection conn = db.getConnection();
        //Then we pass that connection to the EventDAO, so it can access the database.
        eDao = new EventDAO(conn);
        //Let's clear the database as well so any lingering data doesn't affect our tests
        eDao.clear();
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
        // Start by inserting an event into the database.
        eDao.insert(bestEvent);
        // Let's use a find method to get the event that we just put in back out.
        Event compareTest = eDao.find(bestEvent.getEventID());
        // First lets see if our find method found anything at all. If it did then we know that we got
        // something back from our database.
        assertNotNull(compareTest);
        // Now lets make sure that what we put in is the same as what we got out. If this
        // passes then we know that our insert did put something in, and that it didn't change the
        // data in any way.
        // This assertion works by calling the equals method in the Event class.
        assertEquals(bestEvent, compareTest);
    }

    @Test
    public void insertFail() throws DataAccessException {
        // Let's do this test again, but this time lets try to make it fail.
        // If we call the method the first time the event will be inserted successfully.
        eDao.insert(bestEvent);

        // However, our sql table is set up so that the column "eventID" must be unique, so trying to insert
        // the same event again will cause the insert method to throw an exception, and we can verify this
        // behavior by using the assertThrows assertion as shown below.

        // Note: This call uses a lambda function. A lambda function runs the code that comes after
        // the "()->", and the assertThrows assertion expects the code that ran to throw an
        // instance of the class in the first parameter, which in this case is a DataAccessException.
        assertThrows(DataAccessException.class, () -> eDao.insert(bestEvent), "Exception thrown (as expected)");
    }

    @Test
    public void retrievalPass() throws DataAccessException {
        // Insert one event in
        eDao.insert(bestEvent);

        // Make another event to insert so it's not just the same test as above
        Event event2 = new Event("Wedding123", "Porter", "Porter123",
                47.9f, 420.7f, "Slovenia", "Ljubljana",
                "Wedding", 2023);
        eDao.insert(event2);

        Event compareTest1 = eDao.find(bestEvent.getEventID());
        assertNotNull(compareTest1);
        assertEquals(bestEvent, compareTest1);

        Event compareTest2 = eDao.find(event2.getEventID());
        assertNotNull(compareTest2);
        assertEquals(event2, compareTest2);

        // Check if it's the same value
        assertNotEquals(compareTest1, compareTest2);
    }

    @Test
    public void retrievalFail() throws DataAccessException {
        // Add event to db
        eDao.insert(bestEvent);

        // Try to retrieve with a bad ID
        Event test = eDao.find("Invalid ID");

        // test should be null
        assertNull(test);
    }

    @Test
    public void clearPass() throws DataAccessException {
        // Add event to db
        eDao.insert(bestEvent);

        // Now clear it
        eDao.clear();

        // Try to retrieve with bestEvent ID
        Event test = eDao.find(bestEvent.getEventID());

        // test should be null
        assertNull(test);
    }

    @Test
    public void multiRetrievalSuccess() throws DataAccessException {
        eDao.insert(bestEvent);

        // Make more events
        Event event2 = new Event("Wedding123", "Gale", "Gale123A",
                47.9f, 420.7f, "Slovenia", "Ljubljana",
                "Wedding", 2023);
        eDao.insert(event2);

        Event event3 = new Event("Vacation", "Gale", "Gale123A",
                32.8f, 67.9f, "Vietnam", "Hanoi",
                "Vacation", 2023);
        eDao.insert(event3);

        // Make a list of our expected values
        List<Event> expected = new ArrayList<>();
        expected.add(bestEvent);
        expected.add(event2);
        expected.add(event3);

        List<Event> actual = eDao.getEventsByUsername("Gale");

        // Make sure something came back
        assertNotNull(actual);

        // Check if actual = expected
        assertEquals(expected, actual);


    }

    @Test
    public void multiRetrievalFailure() throws DataAccessException {
        // Query with an invalid username
        List<Event> testList = eDao.getEventsByUsername("Invalid username");
        assertNull(testList);
    }

}
