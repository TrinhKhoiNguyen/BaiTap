package com.example.baitap;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    private final Fragment homeFragment = new HomeFragment();
    private final Fragment notificationsFragment = new NotificationsFragment();
    private final Fragment cartFragment = new CartFragment();
    private final Fragment profileFragment = new ProfileFragment();
    private final FragmentManager fm = getSupportFragmentManager();
    private Fragment active = homeFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnNavigationItemSelectedListener(navListener);

        fm.beginTransaction().add(R.id.fragment_container, profileFragment, "4").hide(profileFragment).commit();
        fm.beginTransaction().add(R.id.fragment_container, cartFragment, "3").hide(cartFragment).commit();
        fm.beginTransaction().add(R.id.fragment_container, notificationsFragment, "2").hide(notificationsFragment).commit();
        fm.beginTransaction().add(R.id.fragment_container, homeFragment, "1").commit();

        // Add badge to notifications icon
        bottomNav.getOrCreateBadge(R.id.nav_notifications).setNumber(3);
    }

    private final BottomNavigationView.OnNavigationItemSelectedListener navListener = item -> {
        int itemId = item.getItemId();
        if (itemId == R.id.nav_home) {
            fm.beginTransaction().hide(active).show(homeFragment).commit();
            active = homeFragment;
            return true;
        } else if (itemId == R.id.nav_notifications) {
            fm.beginTransaction().hide(active).show(notificationsFragment).commit();
            active = notificationsFragment;
            // Clear badge when notifications are viewed
            BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
            bottomNav.getOrCreateBadge(R.id.nav_notifications).clearNumber();
            return true;
        } else if (itemId == R.id.nav_cart) {
            fm.beginTransaction().hide(active).show(cartFragment).commit();
            active = cartFragment;
            return true;
        } else if (itemId == R.id.nav_profile) {
            fm.beginTransaction().hide(active).show(profileFragment).commit();
            active = profileFragment;
            return true;
        }
        return false;
    };
}
