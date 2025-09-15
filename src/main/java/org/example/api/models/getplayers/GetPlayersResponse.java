package org.example.api.models.getplayers;

import java.util.List;

public class GetPlayersResponse {
    private List<Player> players;

    public GetPlayersResponse(List<Player> players) {
        this.players = players;
    }

    public GetPlayersResponse() {}

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }
}
