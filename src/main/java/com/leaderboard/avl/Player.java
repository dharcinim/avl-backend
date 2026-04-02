package com.leaderboard.avl;

public class Player {
    int playerId;
    String name;
    String country;
    int points;
    
    public Player() {}   // 🔥 REQUIRED (important for JSON)

    
    public Player(int playerId, String name, String country, int points) {
        this.playerId = playerId;
        this.name = name;
        this.country = country;
        this.points = points;
    }
 // ✅ GETTERS
    public int getPlayerId() {
        return playerId;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getPoints() {
        return points;
    }

    // ✅ SETTERS
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}