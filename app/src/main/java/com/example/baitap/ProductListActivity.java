package com.example.baitap;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.TextView;

import java.util.List;
import java.util.stream.Collectors;

public class ProductListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        TextView tvCategoryTitle = findViewById(R.id.tv_category_title);
        RecyclerView rvProductList = findViewById(R.id.rv_product_list);

        String categoryName = getIntent().getStringExtra("CATEGORY_NAME");
        tvCategoryTitle.setText(categoryName);

        // Get all products from the central repository
        List<Product> allProducts = ProductRepository.getAllProducts();

        // Filter products by the selected category
        List<Product> filteredProducts = allProducts.stream()
                .filter(p -> p.getCategory().equals(categoryName))
                .collect(Collectors.toList());

        rvProductList.setLayoutManager(new LinearLayoutManager(this));
        ProductAdapter adapter = new ProductAdapter(this, filteredProducts);
        rvProductList.setAdapter(adapter);
    }
}
