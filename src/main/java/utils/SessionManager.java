package utils;

import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.simple.JSONObject;

import static io.restassured.RestAssured.given;

public class SessionManager {

    private static final Logger logger = LogManager.getLogger(SessionManager.class);
    private static String userToken;

    /**
     * Returns the cached user token. Creates a new session if none exists.
     */
    public static String getUserToken() {
        if (userToken == null) {
            createSession();
        }
        return userToken;
    }

    /**
     * Clears the cached session token.
     */
    public static void clearUserToken() {
        logger.info("Clearing cached user token.");
        userToken = null;
    }

    /**
     * Creates a new session and stores the user token.
     */
    private static void createSession() {
        String email = ConfigReader.getUserEmail();
        String password = ConfigReader.getPassword();
        String baseUri = ConfigReader.getBaseUri();
        String authToken = ConfigReader.getAuthorizationToken();

        logger.info("Creating session for user: {}", email);

        JSONObject user = new JSONObject();
        user.put("login", email);
        user.put("password", password);

        JSONObject body = new JSONObject();
        body.put("user", user);

        Response response = given()
                .baseUri(baseUri)
                .basePath("/api/session")
                .header("Authorization", "Token token=" + authToken)
                .header("Content-Type", "application/json")
                .body(body.toJSONString())
                .post();

        int statusCode = response.getStatusCode();
        logger.info("Session API status code: {}", statusCode);

        if (statusCode != 200) {
            throw new RuntimeException("Failed to create session. HTTP Status: " + statusCode);
        }

        userToken = response.jsonPath().getString("User-Token");

        if (userToken == null) {
            throw new RuntimeException("Session created but User-Token is missing.");
        }

        logger.info("User session created successfully.");
    }
}
