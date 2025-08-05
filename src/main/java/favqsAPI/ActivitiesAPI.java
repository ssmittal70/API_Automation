package favqsAPI;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pojos.Activity;
import utils.ConfigReader;
import utils.CustomLogFilter;
import utils.SessionManager;

import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class ActivitiesAPI {

    private static final String BASE_URI = ConfigReader.getBaseUri();
    private static final String ENDPOINT = "/api/activities/";

    private static RequestSpecification getBaseSpec(boolean includeSession) {
        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .addHeader("Authorization", "Token token=" + ConfigReader.getAuthorizationToken())
                .addFilter(new CustomLogFilter())
                .setBasePath(ENDPOINT)
                .log(LogDetail.URI);

        if (includeSession) {
            builder.addHeader("User-Token", SessionManager.getUserToken());
        }

        return builder.build();
    }

    public static Response getUserActivities() {
        return given()
                .spec(getBaseSpec(true))
                .when()
                .get()
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/activity_schema.json"))
                .extract()
                .response();
    }

    public static List<Activity> getUserActivitiesAsList() {
        Response response = getUserActivities();
        return response.jsonPath().getList("activities", Activity.class);
    }

    public static int getFirstActivityId() {
        List<Activity> activities = getUserActivitiesAsList();
        return (activities != null && !activities.isEmpty()) ? activities.get(0).getActivity_id() : -1;
    }

    public static Response getActivitiesWithoutSession() {
        return given()
                .spec(getBaseSpec(false))
                .when()
                .get()
                .then()
                .extract()
                .response();
    }

    public static Response getActivitiesWithUserName(String type, String userName) {
        return given()
                .spec(getBaseSpec(true))
                .queryParam("type", type)
                .queryParam("filter", userName)
                .when()
                .get()
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/activity_schema.json"))
                .extract()
                .response();
    }

    public static Response deleteActivityById(int activityId) {
        return given()
                .spec(getBaseSpec(true))
                .basePath(ENDPOINT + activityId)
                .when()
                .delete()
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/activity_schema.json"))
                .extract()
                .response();
    }

    public static Response followEntity(String type, String filter) {
        return given()
                .spec(getBaseSpec(true))
                .basePath(ENDPOINT + "follow/")
                .queryParam("type", type)
                .queryParam("filter", filter)
                .when()
                .put()
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/activity_schema.json"))
                .extract()
                .response();
    }

    public static Response unfollowEntity(String type, String filter) {
        return given()
                .spec(getBaseSpec(true))
                .basePath(ENDPOINT + "unfollow/")
                .queryParam("type", type)
                .queryParam("filter", filter)
                .when()
                .put()
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/activity_schema.json"))
                .extract()
                .response();
    }
}
