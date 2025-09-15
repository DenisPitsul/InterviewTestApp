package org.example.api.tests;

import io.qameta.allure.*;
import io.restassured.response.Response;
import org.example.api.base.PlayerTest;
import org.example.api.models.createplayer.CreatePlayerRequest;
import org.example.api.models.createplayer.CreatePlayerResponse;
import org.example.api.emun.Role;
import org.example.api.models.getplayer.GetPlayerRequest;
import org.example.api.models.getplayer.GetPlayerResponse;
import org.testng.annotations.Test;

@Epic("Player")
@Feature("Get player by id")
public class GetPlayerByIdTest extends PlayerTest {

    @Test(description = "User can successfully retrieve an existing user by ID")
    @Story("Retrieve existing player")
    @Severity(SeverityLevel.CRITICAL)
    public void userCanGetUserById() {
        CreatePlayerRequest user = Allure.step(
                "Build random USER request (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER)
        );

        CreatePlayerResponse userCreationResponse = Allure.step(
                "Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class)
        );

        GetPlayerRequest getPlayerRequest = Allure.step(
                "Build GetPlayerRequest with id=" + userCreationResponse.getId(),
                () -> new GetPlayerRequest(userCreationResponse.getId())
        );

        GetPlayerResponse getPlayerResponse = Allure.step(
                "Call API: getPlayerById(" + getPlayerRequest.getPlayerId() + ")",
                () -> client.getPlayerById(getPlayerRequest).as(GetPlayerResponse.class)
        );

        Allure.step("Assert response matches created player", () -> {
            softAssert.assertEquals(getPlayerResponse.getId(), userCreationResponse.getId());
            softAssert.assertEquals(getPlayerResponse.getLogin(), user.getLogin());
            softAssert.assertEquals(getPlayerResponse.getPassword(), user.getPassword());
            softAssert.assertEquals(getPlayerResponse.getScreenName(), user.getScreenName());
            softAssert.assertEquals(getPlayerResponse.getGender(), user.getGender());
            softAssert.assertEquals(getPlayerResponse.getAge(), user.getAge());
            softAssert.assertEquals(getPlayerResponse.getRole(), user.getRole());
        });

        softAssert.assertAll();
    }

    @Test(description = "Verify that user cannot retrieve a user with a non-existing ID (404 Not Found)")
    @Story("Request with non-existing id")
    @Severity(SeverityLevel.NORMAL)
    public void userCanNotGetUserByNonExistingId() {
        GetPlayerRequest getPlayerRequest = Allure.step(
                "Build GetPlayerRequest with random non-existing id",
                () -> new GetPlayerRequest((long) random.nextInt(100_000_000))
        );

        Response resp = Allure.step(
                "Call API: getPlayerById(" + getPlayerRequest.getPlayerId() + ")",
                () -> client.getPlayerById(getPlayerRequest)
        );

        Allure.step("Assert HTTP status 404", () -> resp.then().statusCode(404));
    }
}
