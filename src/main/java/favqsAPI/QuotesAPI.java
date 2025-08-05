package favqsAPI;

import io.restassured.response.Response;
import utils.ConfigReader;
import utils.SessionManager;
import utils.CustomLogFilter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class QuotesAPI {

    private static final String BASE_URI = ConfigReader.getBaseUri();
    private static final String AUTH_HEADER = "Authorization";
    private static final String USER_TOKEN_HEADER = "User-Token";
    private static final String QUOTE_ENDPOINT = "/api/quotes";
    private static final String SCHEMA_PATH = "schemas/quotes_schema.json";

    private static Map<String, String> getAuthHeaders() {
        Map<String, String> headers = new HashMap<>();
        headers.put(AUTH_HEADER, "Token token=" + ConfigReader.getAuthorizationToken());
        headers.put(USER_TOKEN_HEADER, SessionManager.getUserToken());
        return headers;
    }

    public static Response addSimpleQuote(String author, String body) {
        return postQuote(Map.of("author", author, "body", body));
    }

    public static Response addDialogueQuote(List<Map<String, String>> lines, String source, String context, String tags) {
        return postQuote(Map.of(
                "lines", lines,
                "source", source,
                "context", context,
                "tags", tags
        ));
    }

    private static Response postQuote(Map<String, Object> quoteContent) {
        Map<String, Object> requestBody = Map.of("quote", quoteContent);

        return given()
                .baseUri(BASE_URI)
                .headers(getAuthHeaders())
                .contentType("application/json")
                .body(requestBody)
                .filter(new CustomLogFilter())
                .post(QUOTE_ENDPOINT)
                .then()
                .body(matchesJsonSchemaInClasspath(SCHEMA_PATH))
                .extract()
                .response();
    }

    public static Response favoriteQuote(int quoteId) {
        return toggleQuoteAction(quoteId, "fav");
    }

    public static Response unfavoriteQuote(int quoteId) {
        return toggleQuoteAction(quoteId, "unfav");
    }

    public static Response hideQuote(int quoteId) {
        return toggleQuoteAction(quoteId, "hide");
    }

    public static Response unhideQuote(int quoteId) {
        return toggleQuoteAction(quoteId, "unhide");
    }

    private static Response toggleQuoteAction(int quoteId, String action) {
        return given()
                .baseUri(BASE_URI)
                .headers(getAuthHeaders())
                .filter(new CustomLogFilter())
                .put(String.format("%s/%d/%s", QUOTE_ENDPOINT, quoteId, action))
                .then()
                .body(matchesJsonSchemaInClasspath(SCHEMA_PATH))
                .extract()
                .response();
    }
}
