package com.example.baitap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class WishlistFragment extends Fragment {

    private WishlistManager wishlistManager;
    private RecyclerView rvWishlist;
    private TextView tvEmptyWishlist;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_wishlist, container, false);

        wishlistManager = new WishlistManager(getContext());
        rvWishlist = view.findViewById(R.id.rv_wishlist);
        tvEmptyWishlist = view.findViewById(R.id.tv_empty_wishlist);

        rvWishlist.setLayoutManager(new LinearLayoutManager(getContext()));

        return view;
    }

    @Override
    public void onResume() {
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

            List<Product> wishlistProducts = allProducts.stream()
                    .filter(p -> wishlistIds.contains(String.valueOf(p.getId())))
                    .collect(Collectors.toList());

            ProductAdapter adapter = new ProductAdapter(getContext(), wishlistProducts);
            rvWishlist.setAdapter(adapter);
        }
    }
}
