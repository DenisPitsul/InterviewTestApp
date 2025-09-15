package org.example.api.clients;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.example.api.models.createplayer.CreatePlayerRequest;
import org.example.api.models.deleteplayer.DeletePlayerRequest;
import org.example.api.models.getplayer.GetPlayerRequest;
import org.example.api.models.updateplayer.UpdatePlayerRequest;

public class PlayerClient extends BaseClient {
    private final String path = "/player";

    public PlayerClient(String url, ContentType contentType) {
        super(url, contentType);
    }

    @Step("Create player with login: {createPlayerRequest.login}, role: {createPlayerRequest.role}, editor: {createPlayerRequest.editor}")
    public Response createPlayer(CreatePlayerRequest createPlayerRequest) {
        String passwordQuery = createPlayerRequest.getPassword() != null
                ? "&password=" + createPlayerRequest.getPassword()
                : "";

        return prepareRequest()
                .when()
                .get(path + "/create/" + createPlayerRequest.getEditor()
                        + "?age=" + createPlayerRequest.getAge()
                        + "&editor=" + createPlayerRequest.getEditor()
                        + "&gender=" + createPlayerRequest.getGender()
                        + "&login=" + createPlayerRequest.getLogin()
                        + passwordQuery
                        + "&role=" + createPlayerRequest.getRole()
                        + "&screenName=" + createPlayerRequest.getScreenName()
                );
    }

    @Step("Delete player with id: {deletePlayerRequest.playerId} by editor: {editor}")
    public Response deletePlayer(String editor, DeletePlayerRequest deletePlayerRequest) {
        return prepareRequest()
                .body(deletePlayerRequest)
                .when()
                .delete(path + "/delete/" + editor);
    }

    @Step("Get player by id: {getPlayerRequest.playerId}")
    public Response getPlayerById(GetPlayerRequest getPlayerRequest) {
        return prepareRequest()
                .body(getPlayerRequest)
                .when()
                .post(path + "/get");
    }

    @Step("Get all players")
    public Response getAllPlayers() {
        return prepareRequest()
                .when()
                .get(path + "/get/all");
    }

    @Step("Update player with id: {id} by editor: {editor}")
    public Response updatePlayer(String editor, long id, UpdatePlayerRequest updatePlayerRequest) {
        return prepareRequest()
                .body(updatePlayerRequest)
                .when()
                .patch(path + "/update/" + editor + "/" + id);
    }
}
