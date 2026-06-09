package mytests.dao;

import dao.DataAccessException;
import dao.Database;
import dao.UserDAO;
import model.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.*;

public class UserDAOTest {
    private Database db;
    private User testUser;
    private UserDAO uDao;

    @BeforeEach
    public void setUp() throws DataAccessException {
        // Here we can set up any classes or variables we will need for each test
        // lets create a new instance of the Database class
        db = new Database();
        // and a new event with random data
        testUser = new User("john123", "pikachu1", "jkrav@hotmail.com",
                "John", "Kravitz", "MALE", "jkrav123");

        // Here, we'll open the connection in preparation for the test case to use it
        Connection conn = db.getConnection();
        //Then we pass that connection to the EventDAO, so it can access the database.
        uDao = new UserDAO(conn);
        //Let's clear the database as well so any lingering data doesn't affect our tests
        uDao.clear();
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
        uDao.createUser(testUser);

        User compareTest = uDao.getUserByID(testUser.getPersonID());

        assertNotNull(compareTest);
        assertEquals(testUser, compareTest);
    }
    @Test
    public void insertFail() throws DataAccessException {
        uDao.createUser(testUser);

        assertThrows(DataAccessException.class, () -> uDao.createUser(testUser), "Exception not thrown for failed insertion");
    }

    @Test
    public void getByUsernamePass() throws DataAccessException {
        uDao.createUser(testUser);

        User compareTest = uDao.getUserByUsername(testUser.getUsername());

        assertNotNull(compareTest);
        assertEquals(testUser, compareTest);
    }
    @Test
    public void getByUsernameFail() throws DataAccessException {
        User compareTest = uDao.getUserByUsername(testUser.getUsername());
        assertNull(compareTest);
    }

    @Test
    public void validatePass() throws DataAccessException {
        uDao.createUser(testUser);

        assertTrue(uDao.validate(testUser.getUsername(), testUser.getPassword()));
    }

    @Test
    public void validateFail() throws DataAccessException {
        uDao.createUser(testUser);

        assertFalse(uDao.validate(testUser.getUsername(), "Bad Password"));
    }

}
