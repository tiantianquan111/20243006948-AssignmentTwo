package com.example.assignmenttwo;

import android.graphics.drawable.Drawable;

public class Player {

    private String playerName;
    private Drawable playerAvatar;
    private int playerScore;

    // Create a player with a name, avatar and final score.
    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}