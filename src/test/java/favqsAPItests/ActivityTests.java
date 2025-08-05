package favqsAPItests;

import favqsAPI.ActivitiesAPI;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;
import pojos.Activity;
import utils.ConfigReader;

import static org.testng.Assert.*;

public class ActivityTests {

    private static final Logger logger = LogManager.getLogger(ActivityTests.class);   // create a Log4j logger instance. Helpful in debugging, reporting, or troubleshooting failures

    private final Activity activity = new Activity();

    @Test(priority = 1)
    public void shouldFetchUserActivitiesWithSession() {
        Response response = ActivitiesAPI.getUserActivities();
        assertEquals(response.getStatusCode(), 200, "Failed to fetch user activities");

        int activityId = response.jsonPath().getInt("activities[0].activity_id");
        assertTrue(activityId > 0, "Invalid activity ID returned");

        activity.setActivity_id(activityId);
        logger.info("Stored activity ID: {}", activityId);
    }

    @Test(priority = 2)
    public void shouldNotFetchActivitiesWithoutSession() {
        Response response = ActivitiesAPI.getActivitiesWithoutSession();
        int statusCode = response.getStatusCode();

        assertNotEquals(statusCode, 200, "Expected non-200 for unauthenticated request");
        logger.info("Unauthenticated activity request correctly failed with status: {}", statusCode);
    }

    @Test(priority = 3)
    public void shouldFetchActivitiesByUserName() {
        String type = "user";
        String userName = ConfigReader.getuserName();

        Response response = ActivitiesAPI.getActivitiesWithUserName(type, userName);
        assertEquals(response.getStatusCode(), 200, "Failed to fetch activities for username");

        String ownerId = response.jsonPath().getString("activities[0].owner_id");
        assertNotNull(ownerId, "Owner ID should not be null");

        logger.info("Successfully fetched activities for user '{}'", userName);
    }

    @Test(priority = 4, dependsOnMethods = "shouldFetchUserActivitiesWithSession")
    public void shouldDeleteActivityById() {
        int activityId = activity.getActivity_id();
        assertTrue(activityId > 0, "No valid activity ID stored from previous test");

        logger.info("Attempting to delete activity with ID: {}", activityId);
        Response response = ActivitiesAPI.deleteActivityById(activityId);
        int statusCode = response.getStatusCode();

        if (statusCode == 200) {
            logger.info("Activity deleted successfully: {}", activityId);
        } else if (statusCode == 404) {
            logger.warn("Activity ID {} not found or already deleted", activityId);
        } else {
            logger.error("Unexpected status code while deleting activity: {}", statusCode);
        }

        assertEquals(statusCode, 200, "Expected successful deletion");
    }

    @Test(priority = 5)
    public void shouldFollowUser() {
        String type = "user";
        String filter = ConfigReader.getfollowUser();

        logger.info("Following user: {}", filter);
        Response response = ActivitiesAPI.followEntity(type, filter);

        assertEquals(response.getStatusCode(), 200, "Failed to follow user");
    }

    @Test(priority = 6)
    public void shouldFollowAuthor() {
        String type = "author";
        String filter = ConfigReader.getauthor();

        logger.info("Following author: {}", filter);
        Response response = ActivitiesAPI.followEntity(type, filter);

        assertEquals(response.getStatusCode(), 200, "Failed to follow author");
    }

    @Test(priority = 7)
    public void shouldFollowTag() {
        String type = "tag";
        String filter = ConfigReader.gettag();

        logger.info("Following tag: {}", filter);
        Response response = ActivitiesAPI.followEntity(type, filter);

        assertEquals(response.getStatusCode(), 200, "Failed to follow tag");
    }

    @Test(priority = 8)
    public void shouldUnfollowUser() {
        String type = "user";
        String filter = ConfigReader.getfollowUser(); 
        logger.info("Unfollowing user: {}", filter);
        Response response = ActivitiesAPI.unfollowEntity(type, filter);

        assertEquals(response.getStatusCode(), 200, "Failed to unfollow user");
    }
}
