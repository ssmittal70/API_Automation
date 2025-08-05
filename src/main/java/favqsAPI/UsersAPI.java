package favqsAPI;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pojos.User;
import utils.ConfigReader;
import utils.CustomLogFilter;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class UsersAPI {

    private static final String BASE_URI = ConfigReader.getBaseUri();
    private static final String SCHEMA_PATH = "schemas/user_schema.json";

    private static RequestSpecification getUserSpec(String authToken, String userToken) {
        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .addHeader("Authorization", "Token token=\"" + authToken + "\"")
                .addFilter(new CustomLogFilter())
                .setContentType("application/json")
                .log(LogDetail.URI);

        if (userToken != null) {
            builder.addHeader("User-Token", userToken);
        }

        return builder.build();
    }

    public static Response createUserWithAuth(User user, String authToken) {
        Map<String, Object> requestBody = Map.of("user", user);

        return given()
                .spec(getUserSpec(authToken, null))
                .body(requestBody)
                .when()
                .post("/api/users")
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath(SCHEMA_PATH))
                .extract()
                .response();
    }

    public static Response getUser(String login, String userToken, String authToken) {
        return given()
                .spec(getUserSpec(authToken, userToken))
                .when()
                .get("/api/users/" + login)
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath(SCHEMA_PATH))
                .extract()
                .response();
    }

    public static Response updateUser(String login, User updatedUser, String userToken, String authToken) {
        Map<String, Object> requestBody = Map.of("user", updatedUser);

        return given()
                .spec(getUserSpec(authToken, userToken))
                .body(requestBody)
                .when()
                .put("/api/users/" + login)
                .then()
                .extract()
                .response();
    }

    public static Response updateTwitterPic(String login, String userToken, String authToken) {
        Map<String, Object> userMap = Map.of(
                "gravatar", "sgose",
                "pic", "twitter1"
        );

        Map<String, Object> requestBody = Map.of("user", userMap);

        return given()
                .spec(getUserSpec(authToken, userToken))
                .body(requestBody)
                .when()
                .put("/api/users/" + login)
                .then()
                .extract()
                .response();
    }
}
