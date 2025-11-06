package com.example.baitap;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class ProductListActivity extends AppCompatActivity {

    private ArrayList<Product> allProducts; // This will be a placeholder for all available products

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        TextView tvCategoryTitle = findViewById(R.id.tv_category_title);
        RecyclerView rvProductList = findViewById(R.id.rv_product_list);

        String categoryName = getIntent().getStringExtra("CATEGORY_NAME");
        tvCategoryTitle.setText(categoryName);

        // In a real app, you would get this list from a database or a repository
        // For now, we recreate it here.
        createAllProducts();

        ArrayList<Product> filteredProducts = (ArrayList<Product>) allProducts.stream()
                .filter(p -> p.getCategory().equals(categoryName))
                .collect(Collectors.toList());

        rvProductList.setLayoutManager(new LinearLayoutManager(this));
        // We can reuse the ProductAdapter here
        ProductAdapter adapter = new ProductAdapter(this, filteredProducts);
        rvProductList.setAdapter(adapter);
    }

    // This is a temporary method to have a source of products.
    private void createAllProducts() {
        allProducts = new ArrayList<>();
        allProducts.add(new Product("Áo thun cổ tròn", "Mô tả cho áo thun trắng", R.drawable.ao_thun_xanh, 25.00, "M", "Xanh da trời", "Áo thun"));
        allProducts.add(new Product("Áo thun đen in hình", "Mô tả cho áo thun đen", R.drawable.ao_thun_hinh, 30.00, "L", "Đen", "Áo thun"));
        allProducts.add(new Product("Váy hoa nhí", "Mô tả cho váy hoa", R.drawable.vay_hoa_nhi, 50.00, "S", "Vàng", "Váy nữ"));
        allProducts.add(new Product("Váy dạ hội", "Mô tả cho váy dạ hội", R.drawable.vay_da_hoi, 150.00, "M", "Đen", "Váy nữ"));
        allProducts.add(new Product("Quần Jean rách gối", "Mô tả cho quần jean rách", R.drawable.quan_jean_rach_goi, 60.00, "32", "Xám nhạt", "Quần Jean"));
        allProducts.add(new Product("Quần Jean ống rộng", "Mô tả cho quần jean ống rộng", R.drawable.quan_jean_ong_rong, 75.00, "30", "Xanh nhat", "Quần Jean"));
        allProducts.add(new Product("Áo New Pocket Oversize Shirt", "TheBlueTshirt - Make It Life", R.drawable.ao_so_mi_xanh, 899.00, "30", "Xanh", "Áo sơ mi"));
    }
}
