package com.example.lab7volkov;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageButton cat_image, dog_image;
    private MediaPlayer catSound, dogSound;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cat_image = findViewById(R.id.imageButtonCat);
        dog_image = findViewById(R.id.imageButtonDog);

        catSound = MediaPlayer.create(this, R.raw.meow);
        dogSound = MediaPlayer.create(this, R.raw.bark);

        cat_image.setOnClickListener(v -> playSound(catSound, dogSound));
        dog_image.setOnClickListener(v -> playSound(dogSound, catSound));
    }

    private void playSound(MediaPlayer play, MediaPlayer stop) {
        if (stop.isPlaying()) {
            stop.pause();
            stop.seekTo(0);
        }
        play.seekTo(0);
        play.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (catSound != null) {
            catSound.release();
            catSound = null;
        }
        if (dogSound != null) {
            dogSound.release();
            dogSound = null;
        }
    }
}