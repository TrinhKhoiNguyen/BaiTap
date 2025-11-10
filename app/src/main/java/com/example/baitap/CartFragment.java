package com.example.baitap;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CartFragment extends Fragment implements CartAdapter.OnItemRemovedListener {

    private RecyclerView rvCartItems;
    private TextView tvTotalPrice;
    private CartAdapter adapter;
    private CartManager cartManager;
    private List<CartItem> cartItems = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cart, container, false);

        rvCartItems = view.findViewById(R.id.rv_cart_items);
        tvTotalPrice = view.findViewById(R.id.tv_total_price);
        Button btnCheckout = view.findViewById(R.id.btn_checkout);

        cartManager = new CartManager(getContext());

        rvCartItems.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new CartAdapter(getContext(), cartItems, this);
        rvCartItems.setAdapter(adapter);

        btnCheckout.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), CheckoutActivity.class);
            startActivity(intent);
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadCartItems();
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
