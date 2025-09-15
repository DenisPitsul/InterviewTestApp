package org.example.api.models.deleteplayer;

public class DeletePlayerRequest {
    private Long playerId;

    public DeletePlayerRequest(Long playerId) {
        this.playerId = playerId;
    }

    public DeletePlayerRequest() {}

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }
}
