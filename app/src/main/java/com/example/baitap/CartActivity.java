package com.example.baitap;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity implements CartAdapter.OnQuantityChangeListener {

    private final List<CartItem> cartItems = new ArrayList<>();
    private TextView tvTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        RecyclerView rvCart = findViewById(R.id.rv_cart);
        tvTotal = findViewById(R.id.tv_total_value);
        Button btnCheckout = findViewById(R.id.btn_checkout);

        rvCart.setLayoutManager(new LinearLayoutManager(this));

        seedDemoData();
        CartAdapter adapter = new CartAdapter(this, cartItems, this);
        rvCart.setAdapter(adapter);

        updateTotal();

        btnCheckout.setOnClickListener(v -> {
            // For demo, just update total; hook payment here later
            updateTotal();
        });
    }

    private void seedDemoData() {
        cartItems.clear();
        cartItems.add(new CartItem(new Product("Áo thun trắng cao cấp", "Vải cotton 4 chiều", R.drawable.ao_thun, 350000, "L", "Trắng", "Áo thun"), 1));
        cartItems.add(new CartItem(new Product("Quần Jean ống suông", "Thiết kế hiện đại", R.drawable.quan_jean, 799000, "31", "Xanh", "Quần Jean"), 2));
    }

    private void updateTotal() {
        int total = 0;
        for (CartItem item : cartItems) {
            total += item.getSubtotal();
        }
        DecimalFormat formatter = new DecimalFormat("###,###,###");
        tvTotal.setText(formatter.format(total) + " VND");
    }

    @Override
    public void onQuantityChanged() {
        updateTotal();
    }
}



