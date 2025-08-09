package dragonball.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class ApiManager {
    private String apiURL;
    private HttpClient client;
    
    private static Gson gson = new Gson();
    private static final Logger logger = LogManager.getLogger(ApiManager.class.getName());

    public ApiManager(String apiURL) {
        this.apiURL = apiURL;
        this.client = HttpClient.newHttpClient();
    }

    public JsonObject sendHttpRequest() {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(apiURL))
            .GET()
            .header("Accept", "application/json")
            .build();
        
        HttpResponse<String> response;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            logger.error("Error sending HTTP request: " + e.getMessage(), e);

            return null;
        }

        logger.info("Successfully sent HTTP request to " + apiURL);
        logger.info("Response status code: " + response.statusCode());

        return parseResponse(response);
    }

    public JsonObject parseResponse(HttpResponse<String> response) {
        JsonObject jsonResponse;
        try {
             jsonResponse= gson.fromJson(response.body(), JsonObject.class);
        }
        catch (Exception e) {
            logger.error("Error parsing JSON response: " + e.getMessage(), e);
            return null;
        }

        logger.info("Successfully parsed JSON response as a JsonObject");
        
        return jsonResponse;
    }
}
