package com.tictactoe.model;

import java.sql.Timestamp;

public class Game {
    private String gameId;
    private String userId;
    private String outcome;
    private Timestamp timestamp;

    public Game(String gameId, String userId, String outcome, Timestamp timestamp) {
        this.gameId = gameId;
        this.userId = userId;
        this.outcome = outcome;
        this.timestamp = timestamp;
    }

    public String getGameId() {
        return gameId;
    }

    public void setGameId(String gameId) {
        this.gameId = gameId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }
}
