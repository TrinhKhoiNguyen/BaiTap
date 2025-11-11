package com.example.baitap;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    private final Fragment homeFragment = new HomeFragment();
    private final Fragment notificationsFragment = new NotificationsFragment();
    private final Fragment cartFragment = new CartFragment();
    private final Fragment profileFragment = new ProfileFragment();
    private Fragment active = homeFragment;
    private FragmentManager fragmentManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        fragmentManager = getSupportFragmentManager();

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                switchFragment(homeFragment);
                return true;
            } else if (itemId == R.id.nav_notifications) {
                switchFragment(notificationsFragment);
                bottomNav.getOrCreateBadge(R.id.nav_notifications).clearNumber();
                return true;
            } else if (itemId == R.id.nav_cart) {
                switchFragment(cartFragment);
                return true;
            } else if (itemId == R.id.nav_profile) {
                switchFragment(profileFragment);
                return true;
            }
            return false;
        });

        fragmentManager.beginTransaction().add(R.id.fragment_container, profileFragment, "4").hide(profileFragment).commit();
        fragmentManager.beginTransaction().add(R.id.fragment_container, cartFragment, "3").hide(cartFragment).commit();
        fragmentManager.beginTransaction().add(R.id.fragment_container, notificationsFragment, "2").hide(notificationsFragment).commit();
        fragmentManager.beginTransaction().add(R.id.fragment_container, homeFragment, "1").commit();

        bottomNav.getOrCreateBadge(R.id.nav_notifications).setNumber(3);
    }

    private void switchFragment(@NonNull Fragment targetFragment) {
        if (active == targetFragment) {
            return;
        }
        fragmentManager.beginTransaction().hide(active).show(targetFragment).commit();
        active = targetFragment;
    }
}
