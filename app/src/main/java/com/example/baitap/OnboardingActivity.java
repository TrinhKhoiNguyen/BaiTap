package com.example.baitap;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.viewpager2.widget.ViewPager2;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private LinearLayout dotsLayout;
    private Button skipButton, nextButton;
    private OnboardingAdapter adapter;

    private int[] images = {
        R.drawable.quan_jean, 
        R.drawable.vay_nu, 
        R.drawable.ao_thun
    };

    private String[] slogans = {
        "Find the perfect style for you",
        "A new collection for every occasion",
        "Comfort and style in one place"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.vp_onboarding);
        dotsLayout = findViewById(R.id.ll_dots);
        skipButton = findViewById(R.id.btn_skip);
        nextButton = findViewById(R.id.btn_next);

        adapter = new OnboardingAdapter(this, images, slogans);
        viewPager.setAdapter(adapter);

        createDots(0);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                createDots(position);
                if (position == adapter.getItemCount() - 1) {
                    nextButton.setText("Finish");
                } else {
                    nextButton.setText("Next");
                }
            }
        });

        skipButton.setOnClickListener(v -> finishOnboarding());
        nextButton.setOnClickListener(v -> {
            if (viewPager.getCurrentItem() < adapter.getItemCount() - 1) {
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
            } else {
                finishOnboarding();
            }
        });
    }

    private void createDots(int currentPosition) {
        dotsLayout.removeAllViews();
        ImageView[] dots = new ImageView[adapter.getItemCount()];

        for (int i = 0; i < adapter.getItemCount(); i++) {
            dots[i] = new ImageView(this);
            if (i == currentPosition) {
                dots[i].setImageDrawable(ContextCompat.getDrawable(this, R.drawable.baseline_favorite_24));
            } else {
                dots[i].setImageDrawable(ContextCompat.getDrawable(this, R.drawable.baseline_favorite_border_24));
            }
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, 
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(8, 0, 8, 0);
            dotsLayout.addView(dots[i], params);
        }
    }

    private void finishOnboarding() {
        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        prefs.edit().putBoolean("OnboardingCompleted", true).apply();

        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
