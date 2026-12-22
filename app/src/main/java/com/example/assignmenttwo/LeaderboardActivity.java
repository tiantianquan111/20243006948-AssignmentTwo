package com.example.assignmenttwo;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.activity.SystemBarStyle;

import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(
                this,
                SystemBarStyle.dark(getColor(R.color.game_purple)),
                SystemBarStyle.dark(getColor(R.color.black))
        );

        setContentView(R.layout.activity_leaderboard);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);
                    return insets;
                });

        displayLeaderboard();
    }

    // Display the five highest player scores.
    private void displayLeaderboard() {

        ArrayList<Player> players =
                Leaderboard.getInstance().getLeaderboard();

        int[] rowIds = {
                R.id.leaderboard_row_1,
                R.id.leaderboard_row_2,
                R.id.leaderboard_row_3,
                R.id.leaderboard_row_4,
                R.id.leaderboard_row_5
        };

        int[] avatarIds = {
                R.id.iv_leaderboard_avatar1,
                R.id.iv_leaderboard_avatar2,
                R.id.iv_leaderboard_avatar3,
                R.id.iv_leaderboard_avatar4,
                R.id.iv_leaderboard_avatar5
        };

        int[] nameIds = {
                R.id.tv_leaderboard_name1,
                R.id.tv_leaderboard_name2,
                R.id.tv_leaderboard_name3,
                R.id.tv_leaderboard_name4,
                R.id.tv_leaderboard_name5
        };

        int[] scoreIds = {
                R.id.tv_leaderboard_score1,
                R.id.tv_leaderboard_score2,
                R.id.tv_leaderboard_score3,
                R.id.tv_leaderboard_score4,
                R.id.tv_leaderboard_score5
        };

        // Populate available rows and hide unused rows.
        for (int i = 0; i < rowIds.length; i++) {

            View row = findViewById(rowIds[i]);

            if (i < players.size()) {

                Player player = players.get(i);

                ImageView avatarView =
                        findViewById(avatarIds[i]);

                TextView nameView =
                        findViewById(nameIds[i]);

                TextView scoreView =
                        findViewById(scoreIds[i]);

                avatarView.setImageDrawable(
                        player.getPlayerAvatar()
                );

                nameView.setText(
                        getString(
                                R.string.player_scored,
                                player.getPlayerName()
                        )
                );

                scoreView.setText(
                        String.valueOf(player.getPlayerScore())
                );

                row.setVisibility(View.VISIBLE);

            } else {

                row.setVisibility(View.GONE);
            }
        }
    }
}