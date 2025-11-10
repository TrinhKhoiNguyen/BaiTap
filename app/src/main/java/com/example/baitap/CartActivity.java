package com.example.baitap;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CartActivity extends AppCompatActivity implements CartAdapter.OnItemRemovedListener {

    private RecyclerView rvCartItems;
    private TextView tvTotalPrice;
    private CartAdapter adapter;
    private CartManager cartManager;
    private List<CartItem> cartItems = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        rvCartItems = findViewById(R.id.rv_cart_items);
        tvTotalPrice = findViewById(R.id.tv_total_price);
        Button btnCheckout = findViewById(R.id.btn_checkout);

        cartManager = new CartManager(this);

        rvCartItems.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CartAdapter(this, cartItems, this);
        rvCartItems.setAdapter(adapter);

        loadCartItems();

        btnCheckout.setOnClickListener(v -> {
            Intent intent = new Intent(this, CheckoutActivity.class);
            startActivity(intent);
        });
    }

    private void loadCartItems() {
        Map<String, Integer> cart = cartManager.getCart();
        List<Product> allProducts = ProductRepository.getAllProducts();
        cartItems.clear();

        double totalPrice = 0;

        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            Product product = allProducts.stream()
                .filter(p -> String.valueOf(p.getId()).equals(entry.getKey()))
                .findFirst()
                .orElse(null);

            if (product != null) {
                cartItems.add(new CartItem(product, entry.getValue()));
                totalPrice += product.getPrice() * entry.getValue();
            }
        }

        adapter.updateCartItems(cartItems);
        DecimalFormat formatter = new DecimalFormat("###,###,###");
        tvTotalPrice.setText("Tổng: " + formatter.format(totalPrice) + " VND");
    }

    @Override
    public void onItemRemoved(CartItem item) {
        cartManager.removeFromCart(item.getProduct());
        loadCartItems();
    }
}
