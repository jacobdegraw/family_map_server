package mytests.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonReader;
import model.Person;
import model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import request.LoadRequest;
import request.LoginRequest;
import result.LoadResult;
import result.LoginResult;
import result.PersonResult;
import service.LoadService;
import service.LoginService;
import service.PersonService;

import java.io.FileNotFoundException;
import java.io.FileReader;

import static org.junit.jupiter.api.Assertions.*;

public class PersonServiceTest {
    private Person person;
    private User associatedUser;
    private PersonService personService;

    @BeforeEach
    public void setUp() throws FileNotFoundException {
        // Load up data so we can query it for specific events
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        JsonReader jsonReader = new JsonReader(new FileReader("passoffFiles/LoadData.json"));
        // We will use the loadRequest to check the list return
        LoadRequest loadRequest = gson.fromJson(jsonReader, LoadRequest.class);
        LoadService loadService = new LoadService();
        LoadResult loadResult = loadService.load(loadRequest);

        // Make a person to query for in the test
        person = new Person("Happy_Birthday", "patrick", "Patrick", "Wilson",
                        "m", null, null, null);

        // Make a user (we will need to log them in to get an authtoken to use)
        associatedUser = new User("patrick", "spencer", "patrick@spencer.com",
                "Patrick", "Spencer", "m", "Patrick_Spencer");

        personService = new PersonService();
    }

    @Test
    public void getPersonSuccess(){
        // We need to login a user to get an authtoken to pass in as an argument
        LoginService loginService = new LoginService();
        LoginResult loginResult = loginService.login(new LoginRequest(associatedUser.getUsername(),
                associatedUser.getPassword()));

        PersonResult personResult = personService.getPerson(loginResult.getAuthtoken(), person.getPersonID());
        assertNotNull(personResult);
        assertTrue(personResult.isSuccess());

        // Check all the fields
        assertEquals(person.getAssociatedUsername(), personResult.getAssociatedUsername());
        assertEquals(person.getPersonID(), personResult.getPersonID());
        assertEquals(person.getFirstName(), personResult.getFirstName());
        assertEquals(person.getLastName(), personResult.getLastName());
        assertEquals(person.getGender(), personResult.getGender());
        assertEquals(person.getFatherID(), personResult.getFatherID());
        assertEquals(person.getMotherID(), personResult.getMotherID());
        assertEquals(person.getSpouseID(), personResult.getSpouseID());


    }

    @Test
    public void getPersonFailure(){
        PersonResult result = personService.getPerson("Invalid token", "Invalid personID");

        System.out.println(result.getMessage());

        assertFalse(result.isSuccess());
    }

    @Test
    public void getFamilyEventsSuccess(){
        // We need to login a user to get an authtoken to pass in as an argument
        LoginService loginService = new LoginService();
        LoginResult loginResult = loginService.login(new LoginRequest(associatedUser.getUsername(),
                associatedUser.getPassword()));

        PersonResult personResult =  personService.getFamily(loginResult.getAuthtoken());
        assertNotNull(personResult);
        assertTrue(personResult.isSuccess());
        assertNotNull(personResult.getData());

    }

    @Test
    public void getFamilyFailure(){
        PersonResult result = personService.getFamily("Invalid token");

        System.out.println(result.getMessage());

        assertFalse(result.isSuccess());
    }




}
