package mytests.service;

import dao.*;
import model.Authtoken;
import model.Person;
import model.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import request.RegisterRequest;
import result.RegisterResult;
import service.RegisterService;
import service.jsonmodels.JSONData;

import static org.junit.jupiter.api.Assertions.*;

public class RegisterServiceTest {

    private Database db;
    private RegisterRequest request;
    private RegisterService registerService;
    private UserDAO uDao;
    private  AuthtokenDAO aDao;
    private PersonDAO pDao;
    private User user;


    @BeforeAll
    public static void preSetup() {
        // Get the JSON data
        JSONData jsonData= new JSONData();


    }
    @BeforeEach
    public void setUp() {
        // Make RegisterRequest, user, and RegisterService objects
        request = new RegisterRequest("jkrav42", "123456", "johnkrav42@hotmail.com",
                "John", "Kravitz", "m");

        user = new User("jkrav42", "123456", "johnkrav42@hotmail.com", "John",
                        "Kravitz","m", null);



        registerService = new RegisterService();

        // Clear database before we mess with it
        registerService.clearAll();
    }

    @AfterEach
    public void tearDown() {

        // This will open a connection, so make sure the connection is closed first
        registerService.clearAll();
    }

    @Test
    public void registerPass() throws DataAccessException {
        // Register the user
        RegisterResult result = registerService.register(request);

        assertTrue(result.isSuccess());

        user.setPersonID(result.getPersonID());

        // Check that it was added to the database
        // Gotta open the database (Can't do before each because service opens a connection
        try {
            Database db = new Database();
            db.openConnection();
            uDao = new UserDAO(db.getConnection());
            assertEquals(user, uDao.getUserByUsername(request.getUsername()));

            // Check that an authtoken was entered into the database
            aDao = new AuthtokenDAO(db.getConnection());
            Authtoken authtoken = aDao.getToken(request.getUsername());
            assertNotNull(authtoken);
            assertEquals(request.getUsername(), authtoken.getUsername());

            // Check if the person was made for the user
            pDao = new PersonDAO(db.getConnection());
            Person person = pDao.getPersonByID(user.getPersonID());
            assertEquals(request.getUsername(), person.getAssociatedUsername());
            assertEquals(request.getFirstName(), person.getFirstName());
            assertEquals(request.getLastName(), person.getLastName());


            // Close connection that we opened (have to do here because the services open and close the connection)
            db.closeConnection(false);

        } catch (DataAccessException ex){
            System.out.print("Cannot query database");
            ex.printStackTrace();
            db.closeConnection(false);
        }
    }

    @Test
    public void registerFail(){
        // Register the user
        RegisterResult result = registerService.register(request);

        // Try to register the same user (it should fail)
        RegisterResult testResult = registerService.register(request);
        assertFalse(testResult.isSuccess());

    }
}
