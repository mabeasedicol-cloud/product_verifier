package com.example.prodcheck;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;

public class MainActivity extends AppCompatActivity {

    private ImageView loadingCharacter;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main); 

        loadingCharacter = findViewById(R.id.loadingCharacter);
        progressBar = findViewById(R.id.progressBar);

        animateProgressBar();

        // Proceed to next activity after delay
        new Handler().postDelayed(() -> {
            startActivity(new Intent(MainActivity.this, VerifyProd.class));
            finish();
        }, 5000); // 3 seconds delay
    }

    private void animateProgressBar() {
        ValueAnimator animator = ValueAnimator.ofInt(0, 100);
        animator.setDuration(5000); // duration matches the delay
        animator.addUpdateListener(animation -> {
            int progress = (int) animation.getAnimatedValue();
            progressBar.setProgress(progress);

            // Move the character along the progress bar
            float progressFraction = progress / 100f;
            float progressBarWidth = progressBar.getWidth();
            float newX = progressBar.getX() + progressFraction * progressBarWidth - (loadingCharacter.getWidth() / 2f);
            loadingCharacter.setX(newX);
        });
        animator.start();
    }
}
