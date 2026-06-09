package handler;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import result.EventResult;
import service.EventService;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.HttpURLConnection;

public class EventHandler extends Handler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        boolean success = false;

        try {
            // Determine the HTTP request type (GET, POST, etc.).
            // Only allow GET requests for this operation.
            if (exchange.getRequestMethod().toLowerCase().equals("get")) {
                Headers reqHeaders = exchange.getRequestHeaders();
                if (reqHeaders.containsKey("Authorization")) {
                    String authtoken = reqHeaders.getFirst("Authorization");

                    // Get the path (for personID if it's given)
                    // Should look like this: person/[personID]
                    String path = exchange.getRequestURI().toString();
                    String[] split = path.split("/");

                    // Make service object and result object
                    EventService service = new EventService();
                    EventResult result = null;

                    if (split.length == 3) {
                        result = service.getEvent(authtoken, split[2]);
                    } else {
                        result = service.getFamilyEvents(authtoken);
                    }

                    // Check for success to see if we need to send back a bad HTTP requst
                    if (result.isSuccess()) {
                        exchange.sendResponseHeaders(HttpURLConnection.HTTP_OK, 0);
                    } else {
                        exchange.sendResponseHeaders(HttpURLConnection.HTTP_BAD_REQUEST, 0);
                    }

                    // Write json file to response body and close it
                    Writer resBody = new OutputStreamWriter(exchange.getResponseBody());

                    // Make gson object to serialize
                    Gson gson = new GsonBuilder().setPrettyPrinting().create();
                    gson.toJson(result, resBody);
                    resBody.close();

                    success = true;
                }

            }
            if (!success) {
                exchange.sendResponseHeaders(HttpURLConnection.HTTP_NOT_FOUND, 0);
                exchange.getResponseBody().close();
            }
        } catch (IOException e) {
            // Some kind of internal error has occurred inside the server (not the
            // client's fault), so we return an "internal server error" status code
            // to the client.
            exchange.sendResponseHeaders(HttpURLConnection.HTTP_SERVER_ERROR, 0);

            // We are not sending a response body, so close the response body
            // output stream, indicating that the response is complete.
            exchange.getResponseBody().close();

            // Display/log the stack trace
            e.printStackTrace();
        }
    }
}
