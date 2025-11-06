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

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        ImageButton btnProfile = findViewById(R.id.btn_profile);
        ImageButton btnCart = findViewById(R.id.btn_cart);
        RecyclerView rvCategories = findViewById(R.id.rv_categories);
        RecyclerView rvFeaturedProducts = findViewById(R.id.rv_featured_products);

        setupProfileButton(btnProfile);
        setupCartButton(btnCart);
        setupCategories(rvCategories);
        setupFeaturedProducts(rvFeaturedProducts);
    }

    private void setupProfileButton(ImageButton btnProfile) {
        btnProfile.setOnClickListener(v -> {
            SharedPreferences authPrefs = getSharedPreferences(MainActivity.AUTH_PREFS, MODE_PRIVATE);
            String loggedInEmail = authPrefs.getString(MainActivity.LOGGED_IN_USER_EMAIL, null);

            if (loggedInEmail != null) {
                // User is logged in, go to Profile
                Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
                intent.putExtra("USER_EMAIL", loggedInEmail);
                startActivity(intent);
            } else {
                // User is not logged in, show popup menu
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

    private void setupCartButton(ImageButton btnCart) {
        SharedPreferences authPrefs = getSharedPreferences(MainActivity.AUTH_PREFS, MODE_PRIVATE);
        String loggedInEmail = authPrefs.getString(MainActivity.LOGGED_IN_USER_EMAIL, null);

        if (loggedInEmail == null) {
            btnCart.setVisibility(android.view.View.GONE);
        } else {
            btnCart.setVisibility(android.view.View.VISIBLE);
            btnCart.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, CartActivity.class)));
        }
    }

    private void setupCategories(RecyclerView rvCategories) {
        rvCategories.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        
        List<Category> categoryList = new ArrayList<>();
        categoryList.add(new Category("Áo thun", "", R.drawable.ao_thun));
        categoryList.add(new Category("Váy nữ", "", R.drawable.vay_nu));
        categoryList.add(new Category("Quần Jean", "", R.drawable.quan_jean));
        categoryList.add(new Category("Áo sơ mi", "", R.drawable.ao_so_mi));

        CircleCategoryAdapter adapter = new CircleCategoryAdapter(this, categoryList);
        rvCategories.setAdapter(adapter);
    }

    private void setupFeaturedProducts(RecyclerView rvFeaturedProducts) {
        rvFeaturedProducts.setLayoutManager(new GridLayoutManager(this, 2));
        rvFeaturedProducts.setNestedScrollingEnabled(false);

        List<Product> productList = new ArrayList<>();
        productList.add(new Product("Áo thun trắng cao cấp", "Vải cotton 4 chiều", R.drawable.ao_thun, 350000, "L", "Trắng", "Áo thun"));
        productList.add(new Product("Quần Jean ống suông", "Thiết kế hiện đại", R.drawable.quan_jean, 799000, "31", "Xanh", "Quần Jean"));
        productList.add(new Product("Váy hoa cúc", "Dịu dàng, nữ tính", R.drawable.vay_nu, 550000, "M", "Vàng", "Váy nữ"));
        productList.add(new Product("Áo thun đen basic", "Dễ dàng phối đồ", R.drawable.ao_thun, 299000, "M", "Đen", "Áo thun"));
        productList.add(new Product("Quần Jean baggy", "Phong cách đường phố", R.drawable.quan_jean, 650000, "30", "Xanh nhạt", "Quần Jean"));
        productList.add(new Product("Váy bodycon quyến rũ", "Tôn dáng, dự tiệc", R.drawable.vay_nu, 890000, "S", "Đỏ", "Váy nữ"));

        ProductGridAdapter adapter = new ProductGridAdapter(this, productList);
        rvFeaturedProducts.setAdapter(adapter);
    }
}
