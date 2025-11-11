package com.example.baitap;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class WishlistActivity extends AppCompatActivity {

    private WishlistManager wishlistManager;
    private RecyclerView rvWishlist;
    private TextView tvEmptyWishlist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wishlist);

        wishlistManager = new WishlistManager(this);
        rvWishlist = findViewById(R.id.rv_wishlist);
        tvEmptyWishlist = findViewById(R.id.tv_empty_wishlist);

        rvWishlist.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadWishlist();
    }

    private void loadWishlist() {
        Set<String> wishlistIds = wishlistManager.getWishlistIds();
        List<Product> allProducts = ProductRepository.getAllProducts();

        if (wishlistIds.isEmpty()) {
            rvWishlist.setVisibility(View.GONE);
            tvEmptyWishlist.setVisibility(View.VISIBLE);
        } else {
            rvWishlist.setVisibility(View.VISIBLE);
            tvEmptyWishlist.setVisibility(View.GONE);

            // Correctly filter by product ID
            List<Product> wishlistProducts = allProducts.stream()
                    .filter(p -> wishlistIds.contains(String.valueOf(p.getId())))
                    .collect(Collectors.toList());

            ProductAdapter adapter = new ProductAdapter(this, wishlistProducts);
            rvWishlist.setAdapter(adapter);
        }
    }
}
