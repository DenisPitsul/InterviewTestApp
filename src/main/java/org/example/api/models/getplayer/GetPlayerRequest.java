package org.example.api.models.getplayer;

public class GetPlayerRequest {
    private Long playerId;

    public GetPlayerRequest(Long playerId) {
        this.playerId = playerId;
    }

    public GetPlayerRequest() {}

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }
}
