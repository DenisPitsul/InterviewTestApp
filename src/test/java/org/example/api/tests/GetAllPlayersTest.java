package org.example.api.tests;

import io.qameta.allure.*;
import org.example.api.base.PlayerTest;
import org.example.api.models.getplayers.GetPlayersResponse;
import org.example.api.models.getplayers.Player;
import org.testng.annotations.Test;

@Epic("Player")
@Feature("Get all players")
public class GetAllPlayersTest extends PlayerTest {

    @Test(description = "Verify that user can retrieve a list of all players with valid data")
    @Story("User retrieves all players")
    @Severity(SeverityLevel.CRITICAL)
    public void userCanGetAllPlayers() {
        GetPlayersResponse getPlayersResponse = Allure.step(
                "Send request to GET /player/get/all",
                () -> client.getAllPlayers().as(GetPlayersResponse.class)
        );

        Allure.step("Validate each player has correct data", () -> {
            for (Player player : getPlayersResponse.getPlayers()) {
                softAssert.assertTrue(player.getId() > 0, "Player ID should be greater than 0");
                softAssert.assertNotNull(player.getScreenName(), "Player screenName should not be null");
                softAssert.assertNotNull(player.getRole(), "Player role should not be null");
                softAssert.assertTrue(player.getAge() > 16 && player.getAge() < 60,
                        "Player age should be between 17 and 59 inclusive, but was: " + player.getAge());
                softAssert.assertNotNull(player.getGender(), "Player gender should not be null");
            }
        });

        softAssert.assertAll();
    }
}
