package com.example.assignmenttwo;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000;

    private int currentMoleIndex = -1;
    private final Handler moleHandler;
    private Runnable moleRunnable;

    private final Random random;
    private final ArrayList<Mole> moles;

    private final TextView scoreTextView;
    private final TextView timerTextView;

    private boolean isGameRunning;
    private final Context context;

    // Initialise the game and create a Mole object for each hole.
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
            moles.add(new Mole(i, moleViews.get(i)));
        }

        isGameRunning = false;
    }

    // Start the game.
    public void startGame() {
        if (isGameRunning) {
            return;
        }

        isGameRunning = true;
        startMoleLoop();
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

                // Avoid showing the mole in the same hole twice in a row.
                while (moles.size() > 1 && nextIndex == previousIndex) {
                    nextIndex = random.nextInt(moles.size());
                }

                showMole(nextIndex);

                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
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

    // Stop the game when the activity is no longer visible.
    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        hideMole();
    }
}