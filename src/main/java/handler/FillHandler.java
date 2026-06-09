package handler;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.sun.net.httpserver.HttpExchange;
import request.FillRequest;
import result.FillResult;
import service.FillService;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.HttpURLConnection;

public class FillHandler extends Handler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        boolean success = false;

        try {
            // Determine the HTTP request type (GET, POST, etc.).
            // Only allow POST requests for this operation.
            // This operation requires a POST request, because the
            // client is "posting" information to the server for processing.
            if (exchange.getRequestMethod().toLowerCase().equals("post")) {

                // Get the path (for the username and generations)
                // Should look like this: [username]/{numGenerations}
                StringBuilder sb = new StringBuilder(exchange.getRequestURI().toString());
                // /fill/[username]/{generations}
                String path  = sb.substring(6);

                // Process path
                String[] arguments = path.split("/");


                String username;
                int generations = 4;
                // Make sure input is valid (there are two arguments and the integer is positive)
                if (arguments.length == 1){
                    username = arguments[0];
                } else if (arguments.length != 2 || Integer.parseInt(arguments[1]) < 0){
                    exchange.sendResponseHeaders(HttpURLConnection.HTTP_NOT_FOUND, 0);
                    exchange.getResponseBody().close();
                    return;
                } else {
                    username = arguments[0];
                    generations = Integer.parseInt(arguments[1]);

                }

                // Make request and service objects and run it
                FillRequest request = new FillRequest(username, generations);
                FillService service = new FillService();
                FillResult result = service.fill(request);

                // Send response header
                exchange.sendResponseHeaders(HttpURLConnection.HTTP_OK, 0);

                // Write json file to response body and close it
                Writer resBody = new OutputStreamWriter(exchange.getResponseBody());

                // Make gson object to serialize
                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                gson.toJson(result, resBody);
                resBody.close();

                success = true;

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
