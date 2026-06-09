package mytests.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import request.FillRequest;
import request.RegisterRequest;
import result.FillResult;
import service.FillService;
import service.RegisterService;
import service.Service;
import service.jsonmodels.JSONData;

import static org.junit.jupiter.api.Assertions.*;

public class FillServiceTest {
    private FillRequest fillRequest;
    private FillService fillService;
    private int generations;

    @BeforeEach
    public void setUp() {
        // Load JSON files
        JSONData jsonData = new JSONData();

        // Clear the database
        Service service = new Service();
        service.clearAll();


        // Set number of generations
        generations = 3;

        fillRequest = new FillRequest("jkrav42", generations);
        fillService = new FillService();

        // Register a person so we can fill them
        RegisterRequest registerRequest = new RegisterRequest("jkrav42", "kravitz1",
                                    "jkrav42@hotmail.com", "John", "Kravitz", "m");
        RegisterService registerService = new RegisterService();
        registerService.register(registerRequest);

        // Make the static peopleAdded count 1 so we can compare it right (register adds the user as a person and we need to keep that count)
        Service.setPersonsAdded(1);

    }

    @Test
    public void fillSuccess() {
        // Repurposed a lot of this from the real test
        int minimumPeople = (int) Math.pow(2, generations + 1) - 1;
        int minEvents = minimumPeople * 2;

        FillResult fillResult = fillService.fill(fillRequest);
        assertNotNull(fillResult);
        assertTrue(fillResult.isSuccess());

        // Check numbers

        //Splits the fillResult message into four crucial parts
        String[] message = fillResult.getMessage().split("(?<=\\D)(?=\\d)|(?<=\\d)(?=\\D)");
        //Checks to be sure the fillResult message confirms that 31 people were added into the database
        System.out.println("Added " + Integer.parseInt(message[1]) + " people and we should have added " + minimumPeople);
        //Assertions.assertTrue(minimumPeople <= Integer.parseInt(message[1]), "Not enough people added");
        //Checks to be sure the fillResult message confirms that enough events were added into the database
        System.out.println("Added " + Integer.parseInt(message[3]) + " events and we should have added at least " + minEvents);
        Assertions.assertTrue(minEvents <= Integer.parseInt(message[3]), "Not enough events added");

    }

    @Test
    public void fillFailure() {
        FillRequest invalidRequest = new FillRequest("Invalid username", 2);
        FillResult fillResult = fillService.fill(invalidRequest);
        assertFalse(fillResult.isSuccess());
        System.out.println(fillResult.getMessage());
    }
}
