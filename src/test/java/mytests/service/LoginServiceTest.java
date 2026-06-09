package mytests.service;

import dao.AuthtokenDAO;
import dao.DataAccessException;
import dao.Database;
import dao.UserDAO;
import model.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import request.LoginRequest;
import request.RegisterRequest;
import result.LoginResult;
import result.RegisterResult;
import service.LoginService;
import service.RegisterService;
import service.jsonmodels.JSONData;

import static org.junit.jupiter.api.Assertions.*;

public class LoginServiceTest {
    private Database db;
    private RegisterRequest registerRequest;
    private RegisterService registerService;
    private RegisterResult registerResult;
    private LoginRequest loginRequest;
    private LoginService loginService;
    private  LoginResult loginResult;
    private UserDAO uDao;
    private AuthtokenDAO aDao;
    private User user;

    @BeforeAll
    public static void preSetup() {
        // Get the JSON data
        JSONData jsonData = new JSONData();
    }

    @BeforeEach
    public void setUp() {
        // Make RegisterRequest, user, and RegisterService objects
        registerRequest = new RegisterRequest("jkrav42", "123456", "johnkrav42@hotmail.com",
                "John", "Kravitz", "m");

        user = new User("jkrav42", "123456", "johnkrav42@hotmail.com", "John",
                "Kravitz", "m", null);


        // Register a test user so we can log them in
        registerService = new RegisterService();
        registerResult = registerService.register(registerRequest);

        // Make login request and services
        loginRequest = new LoginRequest("jkrav42", "123456");
        loginService = new LoginService();

    }

    @AfterEach
    public void tearDown() {
        // This will open a connection, so make sure the connection is closed first
        registerService.clearAll();
    }

    @Test
    public void loginSuccess() {
        loginResult = loginService.login(loginRequest);

        assertNotNull(loginResult);
        assertTrue(loginResult.isSuccess());

        // Query authtoken to make sure an authtoken is made
        try {
            Database db = new Database();
            db.openConnection();
            aDao = new AuthtokenDAO(db.getConnection());

            // Test that the a new authtoken was created
            assertNotNull(aDao.getToken(loginRequest.getUsername()));

            // Make sure the authtoken corresponds to the right username
            assertTrue(aDao.verifyUser(loginResult.getAuthtoken()));

            db.closeConnection(false);
        } catch (DataAccessException ex){
            System.out.print("Cannot access database");
            ex.printStackTrace();
            db.closeConnection(false);
            // This just makes sure that it's clear that the test failed
            assertTrue(false);
        }
    }

    @Test
    public void loginFail(){
        // Make a fake loginRequest for a user that doesn't exist
        LoginRequest fakeRequest = new LoginRequest("invalid username", "invalid password");

        loginResult = loginService.login(fakeRequest);
        assertFalse(loginResult.isSuccess());
    }

}
