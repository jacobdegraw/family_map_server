package mytests.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonReader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import request.LoadRequest;
import result.LoadResult;
import service.LoadService;

import java.io.FileNotFoundException;
import java.io.FileReader;

import static org.junit.jupiter.api.Assertions.*;

public class LoadServiceTest {
    private LoadRequest loadRequest;
    private LoadService loadService;
    @BeforeEach
    public void setUp() throws FileNotFoundException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        JsonReader jsonReader = new JsonReader(new FileReader("passoffFiles/LoadData.json"));
        loadRequest = gson.fromJson(jsonReader, LoadRequest.class);
        loadService = new LoadService();
    }

    @Test
    public void loadSuccess(){

        LoadResult loadResult = loadService.load(loadRequest);
        assertNotNull(loadResult);
        assertTrue(loadResult.isSuccess());

        // This part was repurposed from the serverTest to check the numbers
        int users = loadRequest.getUsers().length;
        int persons = loadRequest.getPersons().length;
        int events = loadRequest.getEvents().length;
        //Splits the loadResult message into six crucial parts
        String[] message = loadResult.getMessage().split("(?<=\\D)(?=\\d)|(?<=\\d)(?=\\D)");
        //Checks to be sure the loadResult message confirms that 2 users were added into the database
        Assertions.assertEquals(users, Integer.parseInt(message[1]), "Incorrect number of users added");
        //Checks to be sure the loadResult message confirms that 11 people were added into the database
        Assertions.assertEquals(persons, Integer.parseInt(message[3]), "Incorrect number of persons added");
        //Checks to be sure the loadResult message confirms that 19 events were added into the database
        Assertions.assertEquals(events, Integer.parseInt(message[5]), "Incorrect number of events added");
    }

    @Test
    public void loadFailure(){

        LoadRequest invalidRequest = new LoadRequest(null, null, null);
        LoadResult loadResult = loadService.load(invalidRequest);
        assertFalse(loadResult.isSuccess());
        System.out.println(loadResult.getMessage());

    }
}
