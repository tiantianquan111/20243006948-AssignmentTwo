package com.example.assignmenttwo;

import android.widget.ImageView;

public class Mole {

    private int index;
    private ImageView imageView;
    private boolean isVisible;

    // Create a mole with its index and corresponding ImageView.
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        setVisible(false);
    }


    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    // Change the image according to the mole's visibility.
    public void setVisible(boolean visible) {
        isVisible = visible;

        if (visible) {
            imageView.setImageResource(R.drawable.img_with_mole);
        } else {
            imageView.setImageResource(R.drawable.img_without_mole);
        }
    }
}