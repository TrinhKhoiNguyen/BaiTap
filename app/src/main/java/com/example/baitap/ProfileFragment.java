package com.example.baitap;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import static android.content.Context.MODE_PRIVATE;

public class ProfileFragment extends Fragment {

    private View loggedInView, loggedOutView;
    private TextView tvUsername;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Find views for both layouts
        loggedInView = view.findViewById(R.id.logged_in_view);
        loggedOutView = view.findViewById(R.id.logged_out_view);
        tvUsername = view.findViewById(R.id.tv_username);

        // Setup buttons
        TextView btnMyOrders = view.findViewById(R.id.btn_my_orders);
        TextView btnShippingAddress = view.findViewById(R.id.btn_shipping_address);
        TextView btnWishlist = view.findViewById(R.id.btn_wishlist);
        TextView btnSettings = view.findViewById(R.id.btn_settings);
        TextView btnLogout = view.findViewById(R.id.btn_logout);
        Button btnLogin = view.findViewById(R.id.btn_login);

        // Set click listeners
        btnMyOrders.setOnClickListener(
                v -> Toast.makeText(getContext(), "Chức năng này sẽ sớm được phát triển!", Toast.LENGTH_SHORT).show());
        btnShippingAddress.setOnClickListener(
                v -> Toast.makeText(getContext(), "Chức năng này sẽ sớm được phát triển!", Toast.LENGTH_SHORT).show());
        btnWishlist.setOnClickListener(v -> startActivity(new Intent(getActivity(), WishlistActivity.class)));
        btnSettings.setOnClickListener(
                v -> Toast.makeText(getContext(), "Chức năng này sẽ sớm được phát triển!", Toast.LENGTH_SHORT).show());
        btnLogout.setOnClickListener(v -> logout());
        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), MainActivity.class);
            startActivity(intent);
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        checkLoginStatus();
    }

    private void checkLoginStatus() {
        if (getContext() == null)
            return;

        SharedPreferences authPrefs = getContext().getSharedPreferences(MainActivity.AUTH_PREFS, MODE_PRIVATE);
        String userEmail = authPrefs.getString(MainActivity.LOGGED_IN_USER_EMAIL, null);

        if (userEmail != null && !userEmail.isEmpty()) {
            loggedInView.setVisibility(View.VISIBLE);
            loggedOutView.setVisibility(View.GONE);
            loadUsername(userEmail);
        } else {
            loggedInView.setVisibility(View.GONE);
            loggedOutView.setVisibility(View.VISIBLE);
        }
    }

    private void loadUsername(String email) {
        SharedPreferences userPrefs = getContext().getSharedPreferences(RegisterActivity.USER_PREFS, MODE_PRIVATE);
        String username = userPrefs.getString(email + "_username", "");
        tvUsername.setText(username);
    }

    private void logout() {
        SharedPreferences authPrefs = getContext().getSharedPreferences(MainActivity.AUTH_PREFS, MODE_PRIVATE);
        authPrefs.edit().remove(MainActivity.LOGGED_IN_USER_EMAIL).apply();
        checkLoginStatus();
        Toast.makeText(getContext(), "Đã đăng xuất", Toast.LENGTH_SHORT).show();
    }
}
