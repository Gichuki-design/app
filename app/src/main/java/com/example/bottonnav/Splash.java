package com.example.bottonnav;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);

        // Apply window insets for edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get references to the views
        TextView emoji = findViewById(R.id.emoji);
        TextView welcomeMessage = findViewById(R.id.welcomeMessage);
        TextView extraMessage = findViewById(R.id.extraMessage);
        View progressBar = findViewById(R.id.progressBar);

        // Set initial state (invisible)
        emoji.setAlpha(0f);
        welcomeMessage.setAlpha(0f);
        extraMessage.setAlpha(0f);
        progressBar.setAlpha(0f);

        // Animate the emoji with a bounce effect
        emoji.animate()
                .alpha(1f)
                .setDuration(1000)
                .setStartDelay(300)
                .withStartAction(() -> {
                    // Add a bounce animation to the emoji
                    emoji.startAnimation(AnimationUtils.loadAnimation(Splash.this, R.anim.bounce));
                })
                .start();

        // Animate the welcome message with a slide-up effect
        welcomeMessage.animate()
                .alpha(1f)
                .translationY(0)
                .setDuration(800)
                .setStartDelay(600)
                .withStartAction(() -> {
                    // Set initial position for slide-up
                    welcomeMessage.setTranslationY(50);
                })
                .start();

        // Animate the extra message with a fade-in effect
        extraMessage.animate()
                .alpha(1f)
                .setDuration(800)
                .setStartDelay(900)
                .start();

        // Animate the progress bar with a fade-in effect
        progressBar.animate()
                .alpha(1f)
                .setDuration(1000)
                .setStartDelay(1200)
                .start();

        // Handler to navigate to MainActivity after 3 seconds
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent k = new Intent(Splash.this, MainActivity.class);
                startActivity(k);
                // Add a smooth transition animation
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                finish();
            }
        }, 5000);
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Prevent animation restart when activity is paused
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}