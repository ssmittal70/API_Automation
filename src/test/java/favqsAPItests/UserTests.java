package favqsAPItests;

import favqsAPI.UsersAPI;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojos.User;
import utils.ConfigReader;
import utils.TestDataGenerator;

public class UserTests {

    private static final Logger logger = LogManager.getLogger(UserTests.class);   // create a Log4j logger instance. Helpful in debugging, reporting, or troubleshooting failures
    private User testUser;

    @Test(priority = 1)
    public void createUser() {
        String login = TestDataGenerator.generateUsername();
        String email = TestDataGenerator.generateEmail();
        String password = ConfigReader.getPassword();
        String authToken = ConfigReader.getAuthorizationToken();

        Assert.assertTrue(login.matches("^[a-zA-Z0-9_]{1,20}$"), "Invalid login format");
        Assert.assertTrue(email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$"), "Invalid email format");
        Assert.assertTrue(password.length() >= 5 && password.length() <= 120, "Invalid password length");

        testUser = new User(login, email, password);
        Response response = UsersAPI.createUserWithAuth(testUser, authToken);

        Assert.assertEquals(response.getStatusCode(), 200, "User creation failed");

        String userToken = response.jsonPath().getString("User-Token");
        String loginResponse = response.jsonPath().getString("login");

        Assert.assertNotNull(userToken, "User-Token should not be null");
        Assert.assertEquals(loginResponse, login, "Login mismatch");

        testUser.setLogin(loginResponse);
        testUser.setUserToken(userToken);
    }

    @Test(priority = 2, dependsOnMethods = "createUser")
    public void getUser() {
        Response response = UsersAPI.getUser(
                testUser.getLogin(),
                testUser.getUserToken(),
                ConfigReader.getAuthorizationToken()
        );

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("login"), testUser.getLogin());
        Assert.assertEquals(response.jsonPath().get("account_details") != null, true, "`account_details` should be present");


    }

    @Test(priority = 3, dependsOnMethods = "createUser")
    public void updateUser() {
        User updatedUser = new User();
        updatedUser.setLogin(TestDataGenerator.generateUpdatedUsername());
        updatedUser.setPassword(ConfigReader.getPassword());

        Response response = UsersAPI.updateUser(
                testUser.getLogin(),
                updatedUser,
                testUser.getUserToken(),
                ConfigReader.getAuthorizationToken()
        );

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), "User successfully updated.");

        updatedUser.setEmail(TestDataGenerator.generateUpdatedEmail());

        testUser.setLogin(updatedUser.getLogin());
        testUser.setEmail(updatedUser.getEmail());
    }

    @Test(priority = 4, dependsOnMethods = "createUser")
    public void updateTwitterPic() {
        Response response = UsersAPI.updateTwitterPic(
                testUser.getLogin(),
                testUser.getUserToken(),
                ConfigReader.getAuthorizationToken()
        );

        Assert.assertEquals(response.getStatusCode(), 200);

        int errorCode = response.jsonPath().getInt("error_code");
        String message = response.jsonPath().getString("message");

        Assert.assertEquals(errorCode, 32, "Expected error_code 32");
        Assert.assertEquals(message, "Pic twitter1 is not a valid pic", "Unexpected error message");
    }
  
    @Test(priority = 5)
    public void createUserWithMultipleValidationErrors() {
        String login = TestDataGenerator.generateUsername();  // valid login
        String email = "invalid_email_format";
        String password = "123"; // too short

        User invalidUser = new User(login, email, password);

        Response response = UsersAPI.createUserWithAuth(invalidUser, ConfigReader.getAuthorizationToken());

        Assert.assertEquals(response.jsonPath().getInt("error_code"), 32);
        String message = response.jsonPath().getString("message");

        Assert.assertTrue(message.contains("Email is not a valid email"), "Expected email validation error");
        Assert.assertTrue(message.contains("Password is too short"), "Expected password length error");
    }


}
