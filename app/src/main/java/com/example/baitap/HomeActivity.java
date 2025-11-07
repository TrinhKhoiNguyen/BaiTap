package com.example.baitap;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageButton;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        ImageButton btnProfile = findViewById(R.id.btn_profile);
        RecyclerView rvCategories = findViewById(R.id.rv_categories);
        RecyclerView rvFeaturedProducts = findViewById(R.id.rv_featured_products);

        setupProfileButton(btnProfile);
        setupCategories(rvCategories);
        setupFeaturedProducts(rvFeaturedProducts);
    }

    private void setupProfileButton(ImageButton btnProfile) {
        btnProfile.setOnClickListener(v -> {
            SharedPreferences authPrefs = getSharedPreferences(MainActivity.AUTH_PREFS, MODE_PRIVATE);
            String loggedInEmail = authPrefs.getString(MainActivity.LOGGED_IN_USER_EMAIL, null);

            if (loggedInEmail != null) {
                Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
                intent.putExtra("USER_EMAIL", loggedInEmail);
                startActivity(intent);
            } else {
                showAuthMenu(btnProfile);
            }
        });
    }

    private void showAuthMenu(ImageButton anchor) {
        PopupMenu popup = new PopupMenu(this, anchor);
        popup.getMenuInflater().inflate(R.menu.profile_menu, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.action_login) {
                startActivity(new Intent(HomeActivity.this, MainActivity.class));
                return true;
            } else if (itemId == R.id.action_register) {
                startActivity(new Intent(HomeActivity.this, RegisterActivity.class));
                return true;
            }
            return false;
        });

        popup.show();
    }

    private void setupCategories(RecyclerView rvCategories) {
        rvCategories.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        
        List<Category> categoryList = new ArrayList<>();
        categoryList.add(new Category("Áo thun", "", R.drawable.ao_thun));
        categoryList.add(new Category("Váy nữ", "", R.drawable.vay_nu));
        categoryList.add(new Category("Quần Jean", "", R.drawable.quan_jean));

        CircleCategoryAdapter adapter = new CircleCategoryAdapter(this, categoryList);
        rvCategories.setAdapter(adapter);
    }

    private void setupFeaturedProducts(RecyclerView rvFeaturedProducts) {
        rvFeaturedProducts.setLayoutManager(new GridLayoutManager(this, 2));
        rvFeaturedProducts.setNestedScrollingEnabled(false);

        // Use all products from the repository
        List<Product> allProducts = ProductRepository.getAllProducts();

        ProductGridAdapter adapter = new ProductGridAdapter(this, allProducts);
        rvFeaturedProducts.setAdapter(adapter);
    }
}
