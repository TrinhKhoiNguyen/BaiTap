package com.example.baitap;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class CheckoutActivity extends AppCompatActivity {

    private EditText etName, etPhone, etAddress;
    private RadioGroup rgPaymentMethod;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        etName = findViewById(R.id.et_name);
        etPhone = findViewById(R.id.et_phone);
        etAddress = findViewById(R.id.et_address);
        rgPaymentMethod = findViewById(R.id.rg_payment_method);
        Button btnConfirmOrder = findViewById(R.id.btn_confirm_order);

        loadUserInfo();

        btnConfirmOrder.setOnClickListener(v -> {
            if (validateInput()) {
                processOrder();
            }
        });
    }

    private void processOrder() {
        int selectedPaymentId = rgPaymentMethod.getCheckedRadioButtonId();
        RadioButton selectedRadioButton = findViewById(selectedPaymentId);
        String paymentMethod = selectedRadioButton.getText().toString();

        // Show a toast with the selected payment method
        Toast.makeText(this, "Bắt đầu xử lý đơn hàng với: " + paymentMethod, Toast.LENGTH_LONG).show();

        // HERE IS WHERE YOU WOULD START THE ACTUAL PAYMENT INTEGRATION
        if (selectedPaymentId == R.id.rb_cod) {
            // Handle Cash on Delivery
            // For now, we can just treat it as a success
            orderSuccess();
        } else if (selectedPaymentId == R.id.rb_vnpay) {
            // TODO: Start VNPay payment flow
            // You would call the VNPay SDK here
            // For now, we'll just show a placeholder toast
            Toast.makeText(this, "Chức năng thanh toán VNPay chưa được tích hợp.", Toast.LENGTH_SHORT).show();
        } else if (selectedPaymentId == R.id.rb_momo) {
            // TODO: Start Momo payment flow
            // You would call the Momo SDK here
            // For now, we'll just show a placeholder toast
            Toast.makeText(this, "Chức năng thanh toán Momo chưa được tích hợp.", Toast.LENGTH_SHORT).show();
        }
    }

    private void orderSuccess() {
        Toast.makeText(this, "Đặt hàng thành công!", Toast.LENGTH_LONG).show();
        Intent intent = new Intent(this, HomeFragment.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    private void loadUserInfo() {
        SharedPreferences authPrefs = getSharedPreferences(MainActivity.AUTH_PREFS, MODE_PRIVATE);
        String loggedInEmail = authPrefs.getString(MainActivity.LOGGED_IN_USER_EMAIL, null);

        if (loggedInEmail != null) {
            SharedPreferences userPrefs = getSharedPreferences(RegisterActivity.USER_PREFS, MODE_PRIVATE);
            String name = userPrefs.getString(loggedInEmail + "_username", "");
            String phone = userPrefs.getString(loggedInEmail + "_phone", "");

            etName.setText(name);
            etPhone.setText(phone);
            etName.setEnabled(false);
            etPhone.setEnabled(false);
            etName.setTextColor(Color.GRAY);
            etPhone.setTextColor(Color.GRAY);
        }
    }

    private boolean validateInput() {
        if (etName.getText().toString().trim().isEmpty()) {
            etName.setError("Vui lòng nhập họ tên");
            return false;
        }
        if (etPhone.getText().toString().trim().isEmpty()) {
            etPhone.setError("Vui lòng nhập số điện thoại");
            return false;
        }
        if (etAddress.getText().toString().trim().isEmpty()) {
            etAddress.setError("Vui lòng nhập địa chỉ");
            return false;
        }
        return true;
    }
}
