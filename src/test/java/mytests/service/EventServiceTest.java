package mytests.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonReader;
import model.Event;
import model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import request.LoadRequest;
import request.LoginRequest;
import result.EventResult;
import result.LoadResult;
import result.LoginResult;
import service.EventService;
import service.LoadService;
import service.LoginService;

import java.io.FileNotFoundException;
import java.io.FileReader;

import static org.junit.jupiter.api.Assertions.*;

public class EventServiceTest {
    private Event event;
    private User associatedUser;
    private EventService eventService;

    @BeforeEach
    public void setUp() throws FileNotFoundException {
        // Load up data so we can query it for specific events
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        JsonReader jsonReader = new JsonReader(new FileReader("passoffFiles/LoadData.json"));
        // We will use the loadRequest to check the list return
        LoadRequest loadRequest = gson.fromJson(jsonReader, LoadRequest.class);
        LoadService loadService = new LoadService();
        LoadResult loadResult = loadService.load(loadRequest);

        // Make an event to query for in the test
        event = new Event("Together_Forever","patrick", "Golden_Boy", 43.6167F,
                -115.8F, "United States", "Boise", "marriage", 2016);

        // Make a user (we will need to log them in to get an authtoken to use)
        associatedUser = new User("patrick", "spencer", "patrick@spencer.com",
                        "Patrick", "Spencer", "m", "Patrick_Spencer");

        eventService = new EventService();
    }

    @Test
    public void getEventSuccess(){
        // We need to login a user to get an authtoken to pass in as an argument
        LoginService loginService = new LoginService();
        LoginResult loginResult = loginService.login(new LoginRequest(associatedUser.getUsername(),
                                associatedUser.getPassword()));

        EventResult eventResult =  eventService.getEvent(loginResult.getAuthtoken(), event.getEventID());
        assertNotNull(eventResult);
        assertTrue(eventResult.isSuccess());

        // Check all the fields
        assertEquals(event.getAssociatedUsername(), eventResult.getAssociatedUsername());
        assertEquals(event.getEventID(), eventResult.getEventID());
        assertEquals(event.getPersonID(), eventResult.getPersonID());
        assertEquals(event.getLatitude(), eventResult.getLatitude());
        assertEquals(event.getLongitude(), eventResult.getLongitude());
        assertEquals(event.getCountry(), eventResult.getCountry());
        assertEquals(event.getCity(), eventResult.getCity());
        assertEquals(event.getEventType(), eventResult.getEventType());
        assertEquals(event.getYear(), eventResult.getYear());

    }
    @Test
    public void getEventFailure(){
        EventResult result = eventService.getEvent("Invalid token", "Invalid eventID");

        System.out.println(result.getMessage());

        assertFalse(result.isSuccess());
    }


    @Test
    public void getFamilyEventsSuccess(){
        // We need to login a user to get an authtoken to pass in as an argument
        LoginService loginService = new LoginService();
        LoginResult loginResult = loginService.login(new LoginRequest(associatedUser.getUsername(),
                associatedUser.getPassword()));

        EventResult eventResult =  eventService.getFamilyEvents(loginResult.getAuthtoken());
        assertNotNull(eventResult);
        assertTrue(eventResult.isSuccess());
        assertNotNull(eventResult.getData());

    }

    @Test
    public void getFamilyEventsFailure(){
        EventResult result = eventService.getFamilyEvents("Invalid token");

        System.out.println(result.getMessage());

        assertFalse(result.isSuccess());
    }
}
