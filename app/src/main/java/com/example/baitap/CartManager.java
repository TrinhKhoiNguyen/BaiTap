package com.example.baitap;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashMap;
import java.util.Map;

public class CartManager {

    private static final String PREFS_NAME = "CartPreferences";
    private static final String KEY_CART_ITEMS = "cart_items";

    private SharedPreferences sharedPreferences;

    public CartManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void addToCart(Product product, int quantity) {
        Map<String, Integer> cart = getCart();
        // If product exists, add to quantity. Otherwise, add new.
        int currentQuantity = cart.getOrDefault(String.valueOf(product.getId()), 0);
        cart.put(String.valueOf(product.getId()), currentQuantity + quantity);
        saveCart(cart);
    }

    public void removeFromCart(Product product) {
        Map<String, Integer> cart = getCart();
        cart.remove(String.valueOf(product.getId()));
        saveCart(cart);
    }

    public Map<String, Integer> getCart() {
        String cartString = sharedPreferences.getString(KEY_CART_ITEMS, null);
        Map<String, Integer> cart = new HashMap<>();

        if (cartString != null && !cartString.isEmpty()) {
            String[] items = cartString.split(";");
            for (String item : items) {
                String[] parts = item.split(":");
                if (parts.length == 2) {
                    try {
                        cart.put(parts[0], Integer.parseInt(parts[1]));
                    } catch (NumberFormatException e) {
                        // Ignore malformed entries
                    }
                }
            }
        }
        return cart;
    }

    private void saveCart(Map<String, Integer> cart) {
        StringBuilder cartString = new StringBuilder();
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            cartString.append(entry.getKey()).append(":".concat(entry.getValue().toString())).append(";");
        }
        sharedPreferences.edit().putString(KEY_CART_ITEMS, cartString.toString()).apply();
    }

    public void clearCart() {
        sharedPreferences.edit().remove(KEY_CART_ITEMS).apply();
    }
}
