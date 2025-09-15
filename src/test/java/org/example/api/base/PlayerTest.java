package org.example.api.base;

import io.restassured.http.ContentType;
import org.example.api.clients.PlayerClient;
import org.example.api.models.createplayer.CreatePlayerRequest;
import org.example.api.emun.Gender;
import org.example.api.emun.Role;
import org.example.api.models.deleteplayer.DeletePlayerRequest;
import org.example.api.models.getplayers.GetPlayersResponse;
import org.example.api.models.updateplayer.UpdatePlayerRequest;
import org.example.config.Config;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;

import java.util.Random;
import java.util.UUID;

public abstract class PlayerTest extends BaseTest {

    protected PlayerClient client;
    protected String supervisorLogin = "supervisor";
    protected Random random = new Random();


    @BeforeClass
    protected void initClient() {
        client = new PlayerClient(Config.baseUrl(), ContentType.JSON);
    }

    protected CreatePlayerRequest getRandomCreatePlayerRequest(String editor, Role role) {
        CreatePlayerRequest request = new CreatePlayerRequest();

        request.setEditor(editor);

        // random user login
        String randomLogin = role.getValue() + UUID.randomUUID().toString().substring(0, 8);
        request.setLogin(randomLogin);
        request.setScreenName(randomLogin);

        // gender male or female
        String[] genders = {Gender.MALE.getValue(), Gender.FEMALE.getValue()};
        String gender = genders[new Random().nextInt(genders.length)];
        request.setGender(gender);

        request.setRole(role.getValue());

        // random age 17–60
        int age = 17 + new Random().nextInt(44);
        request.setAge(age);

        // random password
        String randomPassword = "pwd" + UUID.randomUUID().toString().substring(0, 6);
        request.setPassword(randomPassword);

        return request;
    }

    protected UpdatePlayerRequest getRandomUpdatePlayerRequest(Role role) {
        UpdatePlayerRequest request = new UpdatePlayerRequest();

        // random user login
        String randomLogin = role.getValue() + UUID.randomUUID().toString().substring(0, 8);
        request.setLogin(randomLogin);
        request.setScreenName(randomLogin);

        // gender male or female
        String[] genders = {Gender.MALE.getValue(), Gender.FEMALE.getValue()};
        String gender = genders[new Random().nextInt(genders.length)];
        request.setGender(gender);

        // random age 17–59
        int age = 17 + new Random().nextInt(43);
        request.setAge(age);

        // random password
        String randomPassword = "pwd" + UUID.randomUUID().toString().substring(0, 6);
        request.setPassword(randomPassword);

        return request;
    }
}
