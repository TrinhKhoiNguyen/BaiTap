package com.example.baitap;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 2000; // 2 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.iv_logo);
        AlphaAnimation fadeIn = new AlphaAnimation(0.0f, 1.0f);
        fadeIn.setDuration(1200);
        fadeIn.setFillAfter(true);
        logo.startAnimation(fadeIn);

        new Handler().postDelayed(() -> {
            SharedPreferences appPrefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
            boolean onboardingCompleted = appPrefs.getBoolean("OnboardingCompleted", false);

            Intent intent;
            if (onboardingCompleted) {
                SharedPreferences authPrefs = getSharedPreferences(MainActivity.AUTH_PREFS, MODE_PRIVATE);
                boolean isLoggedIn = authPrefs.contains(MainActivity.LOGGED_IN_USER_EMAIL);
                if (isLoggedIn) {
                    intent = new Intent(SplashActivity.this, HomeActivity.class);
                } else {
                    intent = new Intent(SplashActivity.this, MainActivity.class);
                }
            } else {
                intent = new Intent(SplashActivity.this, OnboardingActivity.class);
            }
            startActivity(intent);
            finish();
        }, SPLASH_DELAY);
    }
}
