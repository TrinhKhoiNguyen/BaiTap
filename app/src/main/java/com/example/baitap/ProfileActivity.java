package com.example.baitap;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ProfileActivity extends AppCompatActivity {

    private EditText etProfileName, etProfileEmail, etProfilePhone;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etProfileName = findViewById(R.id.etProfileName);
        etProfileEmail = findViewById(R.id.etProfileEmail);
        etProfilePhone = findViewById(R.id.etProfilePhone);
        Button btnSaveChanges = findViewById(R.id.btnSaveChanges);
        Button btnLogout = findViewById(R.id.btnLogout);
        Button btnWishlist = findViewById(R.id.btn_wishlist); // Restored this button

        userEmail = getIntent().getStringExtra("USER_EMAIL");

        if (userEmail != null && !userEmail.isEmpty()) {
            loadUserData();
        }

        // Restored the listener
        btnWishlist.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, WishlistActivity.class);
            startActivity(intent);
        });

        btnSaveChanges.setOnClickListener(v -> {
            saveUserData();
        });

        btnLogout.setOnClickListener(v -> {
            logout();
        });
    }

    private void loadUserData() {
        SharedPreferences sharedPreferences = getSharedPreferences(RegisterActivity.USER_PREFS, MODE_PRIVATE);
        String username = sharedPreferences.getString(userEmail + "_username", "");
        String phone = sharedPreferences.getString(userEmail + "_phone", "");

        etProfileName.setText(username);
        etProfileEmail.setText(userEmail);
        etProfilePhone.setText(phone);
    }

    private void saveUserData() {
        if (userEmail == null || userEmail.isEmpty()) return;

        SharedPreferences sharedPreferences = getSharedPreferences(RegisterActivity.USER_PREFS, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        String newUsername = etProfileName.getText().toString().trim();
        String newPhone = etProfilePhone.getText().toString().trim();

        editor.putString(userEmail + "_username", newUsername);
        editor.putString(userEmail + "_phone", newPhone);
        editor.apply();

        Toast.makeText(this, "Thông tin đã được cập nhật!", Toast.LENGTH_SHORT).show();
    }

    private void logout() {
        SharedPreferences authPrefs = getSharedPreferences(MainActivity.AUTH_PREFS, MODE_PRIVATE);
        authPrefs.edit().remove(MainActivity.LOGGED_IN_USER_EMAIL).apply();

        Intent intent = new Intent(this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
