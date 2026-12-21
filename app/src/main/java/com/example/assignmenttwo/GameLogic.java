package com.example.assignmenttwo;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;
import android.app.Activity;
import android.content.Intent;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000;
    private static final long GAME_DURATION = 30000;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex = -1;

    private final Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;

    private final Random random;
    private final ArrayList<Mole> moles;

    private final TextView scoreTextView;
    private final TextView timerTextView;

    private boolean isGameRunning;
    private final Context context;

    // Initialise the game and create nine mole objects.
    public GameLogic(Context context,
                     ArrayList<ImageView> moleViews,
                     TextView scoreText,
                     TextView timerText) {

        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;

        moleHandler = new Handler(Looper.getMainLooper());
        random = new Random();
        moles = new ArrayList<>();

        for (int i = 0; i < moleViews.size(); i++) {

            Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);

            // Award one point only when a visible mole is clicked.
            mole.getImageView().setOnClickListener(view -> {

                if (isGameRunning && mole.isVisible()) {
                    currentScore++;
                    hideMole();
                    updateScoreText();
                }
            });
        }

        isGameRunning = false;
    }

    // Reset the score and start a new game.
    public void startGame() {

        if (isGameRunning) {
            return;
        }

        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        currentMoleIndex = -1;

        isGameRunning = true;

        updateScoreText();
        updateTimerText();

        startTimer();
        startMoleLoop();
    }

    // Run a 30-second countdown timer.
    public void startTimer() {

        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {

                timeRemaining = (int)
                        ((millisUntilFinished + 999) / 1000);

                updateTimerText();
            }

            @Override
            public void onFinish() {

                timeRemaining = 0;
                updateTimerText();

                stopGame();

                // Transfer the final score to PlayerActivity.
                Intent intent = new Intent(
                        context,
                        PlayerActivity.class
                );

                intent.putExtra(
                        PlayerActivity.EXTRA_SCORE,
                        currentScore
                );

                context.startActivity(intent);

                // Remove GameActivity from the back stack.
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        };

        gameTimer.start();
    }

    // Repeatedly show a mole at a random position.
    private void startMoleLoop() {

        moleRunnable = new Runnable() {
            @Override
            public void run() {

                if (!isGameRunning) {
                    return;
                }

                int previousIndex = currentMoleIndex;

                hideMole();

                int nextIndex = random.nextInt(moles.size());

                while (moles.size() > 1
                        && nextIndex == previousIndex) {

                    nextIndex = random.nextInt(moles.size());
                }

                showMole(nextIndex);

                moleHandler.postDelayed(
                        this,
                        MOLE_DISPLAY_TIME
                );
            }
        };

        moleHandler.post(moleRunnable);
    }

    // Stop the repeating mole loop.
    private void stopMoleLoop() {

        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    // Show the mole at the selected position.
    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    // Hide the currently visible mole.
    private void hideMole() {

        if (currentMoleIndex != -1) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    // Update the score displayed on the screen.
    private void updateScoreText() {

        scoreTextView.setText(
                context.getString(
                        R.string.score_format,
                        currentScore
                )
        );
    }

    // Update the remaining game time.
    private void updateTimerText() {

        timerTextView.setText(
                context.getString(
                        R.string.timer_format,
                        timeRemaining
                )
        );
    }

    // Stop all game actions.
    public void stopGame() {

        isGameRunning = false;

        stopMoleLoop();
        hideMole();

        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
    }
}