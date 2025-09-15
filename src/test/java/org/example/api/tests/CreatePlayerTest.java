package org.example.api.tests;

import io.qameta.allure.*;
import io.restassured.response.Response;
import org.example.api.base.PlayerTest;
import org.example.api.models.createplayer.CreatePlayerRequest;
import org.example.api.models.createplayer.CreatePlayerResponse;
import org.example.api.emun.Role;
import org.testng.annotations.Test;

@Epic("Player")
@Feature("Create player")
public class CreatePlayerTest extends PlayerTest {

    @Test(description = "Verify that supervisor can create a new user with valid random data and verify response matches request")
    @Story("Supervisor creates USER")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Supervisor creates a USER with random valid data and response matches request payload")
    public void supervisorCanCreateUserTest() {
        CreatePlayerRequest user = Allure.step(
                "Build random USER request as editor=" + supervisorLogin,
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Call API: createPlayer (supervisor creates USER)",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        Allure.step("Assert response fields match request", () -> {
            softAssert.assertTrue(userCreationResponse.getId() > 0,
                    "Expected user ID to be greater than 0, but got: " + userCreationResponse.getId());
            softAssert.assertEquals(userCreationResponse.getLogin(), user.getLogin(),
                    "Login in response does not match the requested login");
            softAssert.assertEquals(userCreationResponse.getPassword(), user.getPassword(),
                    "Password in response does not match the requested password");
            softAssert.assertEquals(userCreationResponse.getScreenName(), user.getScreenName(),
                    "ScreenName in response does not match the requested screenName");
            softAssert.assertEquals(userCreationResponse.getAge(), user.getAge(),
                    "Age in response does not match the requested age");
            softAssert.assertEquals(userCreationResponse.getRole(), user.getRole(),
                    "Role in response does not match the requested role");
            softAssert.assertEquals(userCreationResponse.getGender(), user.getGender(),
                    "Gender in response does not match the requested gender");
        });

        softAssert.assertAll();
    }

    @Test(description = "Verify that admin can create a new user with valid random data and verify response matches request")
    @Story("Admin creates USER")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Admin account is created by supervisor, then admin creates a USER; response matches request")
    public void adminCanCreateUserTest() {
        CreatePlayerRequest admin = Allure.step(
                "Build random ADMIN request as editor=" + supervisorLogin,
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.ADMIN)
        );

        CreatePlayerResponse adminCreationResponse = Allure.step(
                "Call API: createPlayer (supervisor creates ADMIN)",
                () -> client.createPlayer(admin).as(CreatePlayerResponse.class)
        );

        CreatePlayerRequest user = Allure.step(
                "Build random USER request as editor=" + adminCreationResponse.getLogin(),
                () -> getRandomCreatePlayerRequest(adminCreationResponse.getLogin(), Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Call API: createPlayer (admin creates USER)",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        Allure.step("Assert response fields match request", () -> {
            softAssert.assertTrue(userCreationResponse.getId() > 0,
                    "Expected user ID to be greater than 0, but got: " + userCreationResponse.getId());
            softAssert.assertEquals(userCreationResponse.getLogin(), user.getLogin(),
                    "Login in response does not match the requested login");
            softAssert.assertEquals(userCreationResponse.getPassword(), user.getPassword(),
                    "Password in response does not match the requested password");
            softAssert.assertEquals(userCreationResponse.getScreenName(), user.getScreenName(),
                    "ScreenName in response does not match the requested screenName");
            softAssert.assertEquals(userCreationResponse.getAge(), user.getAge(),
                    "Age in response does not match the requested age");
            softAssert.assertEquals(userCreationResponse.getRole(), user.getRole(),
                    "Role in response does not match the requested role");
            softAssert.assertEquals(userCreationResponse.getGender(), user.getGender(),
                    "Gender in response does not match the requested gender");
        });

        softAssert.assertAll();
    }

    @Test(description = "Verify that user cannot create another user (should return 403 Forbidden)")
    @Story("USER cannot create another USER")
    @Severity(SeverityLevel.NORMAL)
    public void userCanNotCreateUserTest() {
        CreatePlayerRequest user = Allure.step(
                "Build random USER (editor=supervisor) and create it",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Call API: createPlayer (supervisor creates USER)",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        CreatePlayerRequest anotherUser = Allure.step(
                "Build another USER request as editor=" + userCreationResponse.getLogin(),
                () -> getRandomCreatePlayerRequest(userCreationResponse.getLogin(), Role.USER)
        );

        Response resp = Allure.step(
                "Attempt: created USER tries to create another USER",
                () -> client.createPlayer(anotherUser)
        );

        Allure.step("Assert HTTP status 403", () -> resp.then().statusCode(403));
    }

    @Test(description = "Verify that user cannot be created with age 16 (should return 400 Bad Request)")
    @Story("Validation: age < 17 is rejected")
    @Severity(SeverityLevel.NORMAL)
    public void userCanNotBeCreatedWithAgeLessThan17Test() {
        CreatePlayerRequest user = Allure.step(
                "Build USER with age=16",
                () -> {
                    CreatePlayerRequest u = getRandomCreatePlayerRequest(supervisorLogin, Role.USER);
                    u.setAge(16);
                    return u;
                }
        );

        Allure.step("Call API: expect 400", () -> client.createPlayer(user).then().statusCode(400));
    }

    @Test(description = "Verify that user cannot be created with age 60 (should return 400 Bad Request)")
    @Story("Validation: age >= 60 is rejected")
    @Severity(SeverityLevel.NORMAL)
    public void userCanNotBeCreatedWithAge60Test() {
        CreatePlayerRequest user = Allure.step(
                "Build USER with age=60",
                () -> {
                    CreatePlayerRequest u = getRandomCreatePlayerRequest(supervisorLogin, Role.USER);
                    u.setAge(60);
                    return u;
                }
        );

        Allure.step("Call API: expect 400", () -> client.createPlayer(user).then().statusCode(400));
    }

    @Test(description = "Verify that user cannot be created with password shorter than 7 characters (should return 400 Bad Request)")
    @Story("Validation: password too short")
    @Severity(SeverityLevel.NORMAL)
    public void userCanNotBeCreatedWithAgePasswordLengthLessThan7CharsTest() {
        CreatePlayerRequest user = Allure.step(
                "Build USER with short password (<7)",
                () -> {
                    CreatePlayerRequest u = getRandomCreatePlayerRequest(supervisorLogin, Role.USER);
                    u.setPassword("pass");
                    return u;
                }
        );

        Allure.step("Call API: expect 400", () -> client.createPlayer(user).then().statusCode(400));
    }

    @Test(description = "Verify that user cannot be created with password longer than 15 characters (should return 400 Bad Request)")
    @Story("Validation: password too long")
    @Severity(SeverityLevel.NORMAL)
    public void userCanNotBeCreatedWithAgePasswordLengthMoreThan15CharsTest() {
        CreatePlayerRequest user = Allure.step(
                "Build USER with long password (>15)",
                () -> {
                    CreatePlayerRequest u = getRandomCreatePlayerRequest(supervisorLogin, Role.USER);
                    u.setPassword("password1234567890");
                    return u;
                }
        );

        Allure.step("Call API: expect 400", () -> client.createPlayer(user).then().statusCode(400));
    }
}
