package com.example.assignmenttwo;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.activity.SystemBarStyle;

public class PlayerActivity extends AppCompatActivity {

    public static final String EXTRA_SCORE = "final_score";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;

    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(
                this,
                SystemBarStyle.dark(getColor(R.color.game_purple)),
                SystemBarStyle.dark(getColor(R.color.black))
        );

        setContentView(R.layout.activity_player);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);
                    return insets;
                });

        // Connect the XML components.
        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        // Receive the final score from GameLogic.
        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);

        tv_playerscore.setText(
                getString(R.string.score_format, finalScore)
        );

        // Obtain the shared leaderboard instance.
        leaderboardInstance = Leaderboard.getInstance();
    }

    // Validate player information and submit the final score.
    public void onclickSubmit(View view) {

        String playerName =
                et_playername.getText().toString().trim();

        // Validate the player's name.
        if (playerName.isEmpty()) {
            et_playername.setError(
                    getString(R.string.name_required)
            );
            return;
        }

        int selectedId = rg_avatar.getCheckedRadioButtonId();

        // Validate the avatar selection.
        if (selectedId == -1) {
            Toast.makeText(
                    this,
                    R.string.avatar_required,
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        int avatarResource;

        // Match the selected colour to its drawable resource.
        if (selectedId == R.id.rb_grey) {
            avatarResource = R.drawable.img_grey_mole;
        } else if (selectedId == R.id.rb_blue) {
            avatarResource = R.drawable.img_blue_mole;
        } else if (selectedId == R.id.rb_orange) {
            avatarResource = R.drawable.img_orange_mole;
        } else if (selectedId == R.id.rb_green) {
            avatarResource = R.drawable.img_green_mole;
        } else if (selectedId == R.id.rb_purple) {
            avatarResource = R.drawable.img_purple_mole;
        } else {
            avatarResource = R.drawable.img_pink_mole;
        }

        Drawable playerAvatar =
                ContextCompat.getDrawable(this, avatarResource);

        // Create the player and update the leaderboard.
        Player player = new Player(
                playerName,
                playerAvatar,
                finalScore
        );

        view.setEnabled(false);

        leaderboardInstance.updateLeaderboard(player);

        // Open the leaderboard and remove this activity.
        Intent intent = new Intent(
                this,
                LeaderboardActivity.class
        );

        startActivity(intent);
        finish();
    }
}