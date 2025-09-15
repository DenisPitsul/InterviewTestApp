package org.example.api.tests;

import io.qameta.allure.*;
import org.example.api.base.PlayerTest;
import org.example.api.models.createplayer.CreatePlayerRequest;
import org.example.api.models.createplayer.CreatePlayerResponse;
import org.example.api.models.deleteplayer.DeletePlayerRequest;
import org.example.api.emun.Role;
import org.testng.annotations.Test;

@Epic("Player")
@Feature("Delete player")
public class DeletePlayerTest extends PlayerTest {

    @Test(description = "Verify that supervisor can successfully delete a user")
    @Story("Supervisor deletes USER")
    @Severity(SeverityLevel.CRITICAL)
    public void supervisorCanDeleteUser() {
        CreatePlayerRequest user = Allure.step("Build random USER request (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER));

        CreatePlayerResponse userCreationResponse = Allure.step("Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class));

        Allure.step("Delete created USER as supervisor → expect 204", () -> {
            DeletePlayerRequest deletePlayerRequest = new DeletePlayerRequest(userCreationResponse.getId());
            client.deletePlayer(user.getEditor(), deletePlayerRequest)
                    .then()
                    .statusCode(204);
        });
    }

    @Test(description = "Verify that supervisor can not delete a user that has already been deleted (403 Forbidden)")
    @Story("Second delete of same USER is forbidden")
    @Severity(SeverityLevel.NORMAL)
    public void supervisorCanNotDeleteAlreadyDeletedUser() {
        CreatePlayerRequest user = Allure.step("Build & create USER (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER));

        CreatePlayerResponse userCreationResponse = Allure.step("Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class));

        Allure.step("First delete → expect 204", () -> {
            DeletePlayerRequest deletePlayerRequest = new DeletePlayerRequest(userCreationResponse.getId());
            client.deletePlayer(user.getEditor(), deletePlayerRequest)
                    .then()
                    .statusCode(204);
        });

        Allure.step("Second delete of same id → expect 403", () -> {
            DeletePlayerRequest deletePlayerRequest = new DeletePlayerRequest(userCreationResponse.getId());
            client.deletePlayer(user.getEditor(), deletePlayerRequest)
                    .then()
                    .statusCode(403);
        });
    }

    @Test(description = "Verify that admin can successfully delete a user")
    @Story("Admin deletes USER")
    @Severity(SeverityLevel.CRITICAL)
    public void adminCanDeleteUser() {
        CreatePlayerRequest admin = Allure.step("Build random ADMIN request (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.ADMIN));

        CreatePlayerResponse adminCreationResponse = Allure.step("Create ADMIN via API",
                () -> client.createPlayer(admin).as(CreatePlayerResponse.class));

        CreatePlayerRequest user = Allure.step("Build random USER (editor=" + adminCreationResponse.getLogin() + ")",
                () -> getRandomCreatePlayerRequest(adminCreationResponse.getLogin(), Role.USER));

        CreatePlayerResponse userCreationResponse = Allure.step("Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class));

        Allure.step("Admin deletes USER → expect 204", () -> {
            DeletePlayerRequest deletePlayerRequest = new DeletePlayerRequest(userCreationResponse.getId());
            client.deletePlayer(admin.getEditor(), deletePlayerRequest)
                    .then()
                    .statusCode(204);
        });
    }

    @Test(description = "Verify that user can not delete himself")
    @Story("USER cannot self-delete")
    @Severity(SeverityLevel.NORMAL)
    public void userCanNotDeleteHimself() {
        CreatePlayerRequest user = Allure.step("Build random USER request (editor=" + supervisorLogin + ")",
                () -> getRandomCreatePlayerRequest(supervisorLogin, Role.USER));

        CreatePlayerResponse userCreationResponse = Allure.step("Create USER via API",
                () -> client.createPlayer(user).as(CreatePlayerResponse.class));

        Allure.step("USER tries to delete himself → expect 403", () -> {
            DeletePlayerRequest deletePlayerRequest = new DeletePlayerRequest(userCreationResponse.getId());
            client.deletePlayer(userCreationResponse.getLogin(), deletePlayerRequest)
                    .then()
                    .statusCode(403);
        });
    }

    @Test(description = "Verify that supervisor can not delete a non-existing user (403 Forbidden)")
    @Story("Deleting non-existing id is forbidden")
    @Severity(SeverityLevel.NORMAL)
    public void supervisorCanNotDeleteNonExistingUser() {
        Allure.step("Delete random non-existing id → expect 403", () -> {
            DeletePlayerRequest deletePlayerRequest = new DeletePlayerRequest((long) random.nextInt(100_000_000));
            client.deletePlayer(supervisorLogin, deletePlayerRequest)
                    .then()
                    .statusCode(403);
        });
    }
}
