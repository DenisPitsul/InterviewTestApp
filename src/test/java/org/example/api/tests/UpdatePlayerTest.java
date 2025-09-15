package org.example.api.tests;

import io.qameta.allure.*;
import io.restassured.response.Response;
import org.example.api.base.PlayerTest;
import org.example.api.emun.Role;
import org.example.api.models.createplayer.CreatePlayerRequest;
import org.example.api.models.createplayer.CreatePlayerResponse;
import org.example.api.models.updateplayer.UpdatePlayerRequest;
import org.example.api.models.updateplayer.UpdatePlayerResponse;
import org.testng.annotations.Test;

@Epic("Player")
@Feature("Update player")
public class UpdatePlayerTest extends PlayerTest {

    @Test(description = "Verify that supervisor can successfully update all player fields.")
    @Story("Supervisor updates all fields")
    @Severity(SeverityLevel.CRITICAL)
    public void supervisorCanUpdateAllPlayerTest() {
        CreatePlayerRequest user = Allure.step(
                "Build random USER (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        UpdatePlayerRequest updatePlayerRequest = Allure.step(
                "Build random UpdatePlayerRequest for role USER",
                () -> getRandomUpdatePlayerRequest(Role.USER)
        );

        UpdatePlayerResponse updatePlayerResponse = Allure.step(
                "Update player id=" + userCreationResponse.getId() + " as supervisor",
                () -> client.updatePlayer(supervisorLogin, userCreationResponse.getId(), updatePlayerRequest)
                        .as(UpdatePlayerResponse.class)
        );

        Allure.step("Assert all updated fields & unchanged role", () -> {
            softAssert.assertEquals(updatePlayerResponse.getId(), userCreationResponse.getId(), "Player ID should remain the same.");
            softAssert.assertEquals(updatePlayerResponse.getLogin(), updatePlayerRequest.getLogin(), "Login should be updated.");
            softAssert.assertEquals(updatePlayerResponse.getScreenName(), updatePlayerRequest.getScreenName(), "ScreenName should be updated.");
            softAssert.assertEquals(updatePlayerResponse.getGender(), updatePlayerRequest.getGender(), "Gender should be updated.");
            softAssert.assertEquals(updatePlayerResponse.getAge(), updatePlayerRequest.getAge(), "Age should be updated.");
            softAssert.assertEquals(updatePlayerResponse.getRole(), user.getRole(), "Role should not change.");
        });

        Allure.step("Finalize soft assertions", () -> softAssert.assertAll());
    }

    @Test(description = "Verify that supervisor can update only player age and all other fields remain unchanged.")
    @Story("Supervisor updates only age")
    @Severity(SeverityLevel.NORMAL)
    public void supervisorCanUpdatePlayerAgeAndRestFieldsAreLeftTheSameTest() {
        CreatePlayerRequest user = Allure.step(
                "Build random USER (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        Integer ageToUpdate = 25;
        UpdatePlayerRequest updatePlayerRequest = Allure.step(
                "Build UpdatePlayerRequest: age=" + ageToUpdate,
                () -> {
                    UpdatePlayerRequest r = new UpdatePlayerRequest();
                    r.setAge(ageToUpdate);
                    return r;
                }
        );

        UpdatePlayerResponse updatePlayerResponse = Allure.step(
                "Update player id=" + userCreationResponse.getId() + " as supervisor",
                () -> client.updatePlayer(supervisorLogin, userCreationResponse.getId(), updatePlayerRequest)
                        .as(UpdatePlayerResponse.class)
        );

        Allure.step("Assert only age changed, other fields unchanged", () -> {
            softAssert.assertEquals(updatePlayerResponse.getId(), userCreationResponse.getId(), "Player ID should remain the same.");
            softAssert.assertEquals(updatePlayerResponse.getLogin(), userCreationResponse.getLogin(), "Login should remain unchanged.");
            softAssert.assertEquals(updatePlayerResponse.getScreenName(), user.getScreenName(), "ScreenName should remain unchanged.");
            softAssert.assertEquals(updatePlayerResponse.getGender(), user.getGender(), "Gender should remain unchanged.");
            softAssert.assertEquals(updatePlayerResponse.getAge(), ageToUpdate, "Age should be updated to the new value.");
            softAssert.assertEquals(updatePlayerResponse.getRole(), user.getRole(), "Role should remain unchanged.");
        });

        Allure.step("Finalize soft assertions", () -> softAssert.assertAll());
    }

    @Test(description = "Verify that supervisor cannot update player age to 16 (minimum allowed is 17).")
    @Story("Validation: age < 17 is rejected")
    @Severity(SeverityLevel.NORMAL)
    public void supervisorCanNotUpdatePlayerAgeWith16Test() {
        CreatePlayerRequest user = Allure.step(
                "Build random USER (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        UpdatePlayerRequest updatePlayerRequest = Allure.step(
                "Build UpdatePlayerRequest: age=16",
                () -> {
                    UpdatePlayerRequest r = new UpdatePlayerRequest();
                    r.setAge(16);
                    return r;
                }
        );

        Response resp = Allure.step(
                "Update player with invalid age → expect 400",
                () -> client.updatePlayer(supervisorLogin, userCreationResponse.getId(), updatePlayerRequest)
        );

        Allure.step("Assert HTTP status 400", () -> resp.then().statusCode(400));
    }

    @Test(description = "Verify that supervisor cannot update player age to 60 (maximum allowed is 59).")
    @Story("Validation: age >= 60 is rejected")
    @Severity(SeverityLevel.NORMAL)
    public void supervisorCanNotUpdatePlayerAgeWith60Test() {
        CreatePlayerRequest user = Allure.step(
                "Build random USER (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        UpdatePlayerRequest updatePlayerRequest = Allure.step(
                "Build UpdatePlayerRequest: age=60",
                () -> {
                    UpdatePlayerRequest r = new UpdatePlayerRequest();
                    r.setAge(60);
                    return r;
                }
        );

        Response resp = Allure.step(
                "Update player with invalid age → expect 400",
                () -> client.updatePlayer(supervisorLogin, userCreationResponse.getId(), updatePlayerRequest)
        );

        Allure.step("Assert HTTP status 400", () -> resp.then().statusCode(400));
    }

    @Test(description = "Verify that supervisor cannot update player password shorter than 7 characters.")
    @Story("Validation: password too short")
    @Severity(SeverityLevel.NORMAL)
    public void supervisorCanNotUpdatePlayerPasswordThatLessThan7CharsTest() {
        CreatePlayerRequest user = Allure.step(
                "Build random USER (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        UpdatePlayerRequest updatePlayerRequest = Allure.step(
                "Build UpdatePlayerRequest: short password",
                () -> {
                    UpdatePlayerRequest r = new UpdatePlayerRequest();
                    r.setPassword("pass");
                    return r;
                }
        );

        Response resp = Allure.step(
                "Update player with short password → expect 400",
                () -> client.updatePlayer(supervisorLogin, userCreationResponse.getId(), updatePlayerRequest)
        );

        Allure.step("Assert HTTP status 400", () -> resp.then().statusCode(400));
    }

    @Test(description = "Verify that supervisor cannot update player password longer than 25 characters.")
    @Story("Validation: password too long")
    @Severity(SeverityLevel.NORMAL)
    public void supervisorCanNotUpdatePlayerPasswordThatMoreThan25CharsTest() {
        CreatePlayerRequest user = Allure.step(
                "Build random USER (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        UpdatePlayerRequest updatePlayerRequest = Allure.step(
                "Build UpdatePlayerRequest: long password (>25)",
                () -> {
                    UpdatePlayerRequest r = new UpdatePlayerRequest();
                    r.setPassword("password1234567890password123");
                    return r;
                }
        );

        Response resp = Allure.step(
                "Update player with long password → expect 400",
                () -> client.updatePlayer(supervisorLogin, userCreationResponse.getId(), updatePlayerRequest)
        );

        Allure.step("Assert HTTP status 400", () -> resp.then().statusCode(400));
    }

    @Test(description = "Verify that supervisor cannot update player login to an already existing login.")
    @Story("Uniqueness: login must be unique")
    @Severity(SeverityLevel.NORMAL)
    public void supervisorCanNotUpdatePlayerLoginWithAlreadyExistUserLoginTest() {
        CreatePlayerRequest userToUpdate = Allure.step(
                "Build random USER to update (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userToUpdateCreationResponse = Allure.step(
                "Create USER to update",
                () -> client.createPlayer(userToUpdate).as(CreatePlayerResponse.class)
        );

        CreatePlayerRequest anotherUser = Allure.step(
                "Build another USER (for conflicting login)",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        Allure.step("Create another USER (conflict setup)", () -> client.createPlayer(anotherUser));

        UpdatePlayerRequest updatePlayerRequest = Allure.step(
                "Build UpdatePlayerRequest: login=" + anotherUser.getLogin() + " (conflict)",
                () -> {
                    UpdatePlayerRequest r = new UpdatePlayerRequest();
                    r.setLogin(anotherUser.getLogin());
                    return r;
                }
        );

        Response resp = Allure.step(
                "Update with conflicting login → expect 409",
                () -> client.updatePlayer(supervisorLogin, userToUpdateCreationResponse.getId(), updatePlayerRequest)
        );

        Allure.step("Assert HTTP status 409", () -> resp.then().statusCode(409));
    }

    @Test(description = "Verify that supervisor cannot update player screenName to an already existing screenName.")
    @Story("Uniqueness: screenName must be unique")
    @Severity(SeverityLevel.NORMAL)
    public void supervisorCanNotUpdatePlayerScreenNameWithAlreadyExistUserScreenNameTest() {
        CreatePlayerRequest userToUpdate = Allure.step(
                "Build random USER to update (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userToUpdateCreationResponse = Allure.step(
                "Create USER to update",
                () -> client.createPlayer(userToUpdate).as(CreatePlayerResponse.class)
        );

        CreatePlayerRequest anotherUser = Allure.step(
                "Build another USER (for conflicting screenName)",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse anotherUserCreationResponse = Allure.step(
                "Create another USER (conflict setup)",
                () -> client.createPlayer(anotherUser).as(CreatePlayerResponse.class)
        );

        UpdatePlayerRequest updatePlayerRequest = Allure.step(
                "Build UpdatePlayerRequest: screenName=" + anotherUserCreationResponse.getScreenName() + " (conflict)",
                () -> {
                    UpdatePlayerRequest r = new UpdatePlayerRequest();
                    r.setScreenName(anotherUserCreationResponse.getScreenName());
                    return r;
                }
        );

        Response resp = Allure.step(
                "Update with conflicting screenName → expect 409",
                () -> client.updatePlayer(supervisorLogin, userToUpdateCreationResponse.getId(), updatePlayerRequest)
        );

        Allure.step("Assert HTTP status 409", () -> resp.then().statusCode(409));
    }

    @Test(description = "Verify that admin can update a user's age.")
    @Story("Admin updates user's age")
    @Severity(SeverityLevel.NORMAL)
    public void adminCanUpdateUser() {
        CreatePlayerRequest admin = Allure.step(
                "Build random ADMIN (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.ADMIN)
        );

        CreatePlayerResponse adminCreationResponse = Allure.step(
                "Create ADMIN via API",
                () -> client.createPlayer(admin).as(CreatePlayerResponse.class)
        );

        CreatePlayerRequest user = Allure.step(
                "Build random USER (editor=" + adminCreationResponse.getLogin() + ")",
                () -> getRandomCreatePlayerRequest(adminCreationResponse.getLogin(), Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        UpdatePlayerRequest updatePlayerRequest = Allure.step(
                "Build UpdatePlayerRequest: age=33",
                () -> {
                    UpdatePlayerRequest r = new UpdatePlayerRequest();
                    r.setAge(33);
                    return r;
                }
        );

        UpdatePlayerResponse updatePlayerResponse = Allure.step(
                "Admin updates user's age",
                () -> client.updatePlayer(admin.getLogin(), userCreationResponse.getId(), updatePlayerRequest)
                        .as(UpdatePlayerResponse.class)
        );

        Allure.step("Assert age updated", () ->
                softAssert.assertEquals(updatePlayerResponse.getAge(), updatePlayerRequest.getAge(), "Age should be updated.")
        );

        softAssert.assertAll();
    }

    @Test(description = "Verify that user cannot update another User (should return 403 Forbidden).")
    @Story("User cannot update another user")
    @Severity(SeverityLevel.NORMAL)
    public void userCanNotUpdateAnotherUser() {
        CreatePlayerRequest user = Allure.step(
                "Build USER1 (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Create USER1 via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        CreatePlayerRequest anotherUser = Allure.step(
                "Build USER2 (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse anotherUserCreationResponse = Allure.step(
                "Create USER2 via API",
                () -> client.createPlayer(anotherUser).as(CreatePlayerResponse.class)
        );

        UpdatePlayerRequest updatePlayerRequest = Allure.step(
                "Build UpdatePlayerRequest: age=33",
                () -> {
                    UpdatePlayerRequest r = new UpdatePlayerRequest();
                    r.setAge(33);
                    return r;
                }
        );

        Response resp = Allure.step(
                "USER1 tries to update USER2 → expect 403",
                () -> client.updatePlayer(userCreationResponse.getLogin(), anotherUserCreationResponse.getId(), updatePlayerRequest)
        );

        Allure.step("Assert HTTP status 403", () -> resp.then().statusCode(403));
    }
}
