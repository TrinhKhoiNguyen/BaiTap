package com.example.baitap;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private static final int REGISTER_REQUEST_CODE = 1;
    public static final String AUTH_PREFS = "AuthPrefs";
    public static final String LOGGED_IN_USER_EMAIL = "LOGGED_IN_USER_EMAIL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (isValidLogin(email, password)) {
                // Save logged-in state
                SharedPreferences authPrefs = getSharedPreferences(AUTH_PREFS, MODE_PRIVATE);
                authPrefs.edit().putString(LOGGED_IN_USER_EMAIL, email).apply();

                Toast.makeText(this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();
                
                // Go back to HomeActivity
                Intent intent = new Intent(this, HomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();

            } else {
                Toast.makeText(this, "Sai email hoặc mật khẩu", Toast.LENGTH_SHORT).show();
            }
        });

        btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(this, RegisterActivity.class);
            startActivityForResult(intent, REGISTER_REQUEST_CODE);
        });
    }

    private boolean isValidLogin(String email, String password) {
        if (email.isEmpty() || password.isEmpty()) {
            return false;
        }
        SharedPreferences userPrefs = getSharedPreferences(RegisterActivity.USER_PREFS, MODE_PRIVATE);
        String savedPassword = userPrefs.getString(email + "_password", null);
        return password.equals(savedPassword);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REGISTER_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            String email = data.getStringExtra("email");
            String password = data.getStringExtra("password");

            EditText etEmail = findViewById(R.id.etEmail);
            EditText etPassword = findViewById(R.id.etPassword);

            etEmail.setText(email);
            etPassword.setText(password);
        }
    }
}
