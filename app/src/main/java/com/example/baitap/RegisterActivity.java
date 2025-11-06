package com.example.baitap;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

public class RegisterActivity extends AppCompatActivity {

    public static final String USER_PREFS = "UserPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etUsername = findViewById(R.id.etUsername);
        EditText etNewEmail = findViewById(R.id.etNewEmail);
        EditText etNewPassword = findViewById(R.id.etNewPassword);
        EditText etPhoneNumber = findViewById(R.id.etPhoneNumber);
        CheckBox cbTerms = findViewById(R.id.cbTerms);
        Button btnCreateAccount = findViewById(R.id.btnCreateAccount);

        btnCreateAccount.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String email = etNewEmail.getText().toString().trim();
            String password = etNewPassword.getText().toString().trim();
            String phone = etPhoneNumber.getText().toString().trim();

            if (username.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!cbTerms.isChecked()) {
                Toast.makeText(this, "Bạn phải đồng ý với các điều khoản", Toast.LENGTH_SHORT).show();
                return;
            }

            // Save user data to SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences(USER_PREFS, MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString(email + "_username", username);
            editor.putString(email + "_phone", phone);
            editor.putString(email + "_password", password); // Storing password like this is not secure, but fine for this example
            editor.apply();


            // Registration successful
            Toast.makeText(this, "Đăng ký thành công cho " + username, Toast.LENGTH_SHORT).show();
            
            Intent resultIntent = new Intent();
            resultIntent.putExtra("email", email);
            resultIntent.putExtra("password", password);
            setResult(RESULT_OK, resultIntent);
            
            finish(); // Go back to the login screen
        });
    }
}
