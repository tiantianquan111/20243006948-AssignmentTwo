package com.example.assignmenttwo;

import java.util.ArrayList;

public class Leaderboard {

    private static Leaderboard leaderboardInstance;
    private final ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    // Private constructor prevents external instantiation.
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    // Return the single shared Leaderboard instance.
    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }

        return leaderboardInstance;
    }

    // Add a new player and retain the five highest scores.
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);

        // Sort scores in descending order.
        leaderboard.sort((p1, p2) ->
                Integer.compare(
                        p2.getPlayerScore(),
                        p1.getPlayerScore()
                ));

        // Remove the lowest score when the limit is exceeded.
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    // Return a copy to protect the internal leaderboard.
    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }
}