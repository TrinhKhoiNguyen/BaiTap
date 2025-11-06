package com.example.baitap;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.DecimalFormat;

public class ProductDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        ImageView productDetailImage = findViewById(R.id.product_detail_image);
        TextView productDetailName = findViewById(R.id.product_detail_name);
        TextView productDetailPrice = findViewById(R.id.product_detail_price);
        TextView productDetailDescription = findViewById(R.id.product_detail_description);
        TextView productDetailSize = findViewById(R.id.product_detail_size);
        TextView productDetailColor = findViewById(R.id.product_detail_color);
        Button btnAddToCart = findViewById(R.id.btn_add_to_cart);

        Product product = (Product) getIntent().getSerializableExtra("product");

        if (product != null) {
            productDetailImage.setImageResource(product.getImageResourceId());
            productDetailName.setText(product.getName());
            
            // Format the price to VND currency format
            DecimalFormat formatter = new DecimalFormat("###,###,###");
            String formattedPrice = formatter.format(product.getPrice()) + " VND";
            productDetailPrice.setText(formattedPrice);

            productDetailDescription.setText(product.getDescription());
            productDetailSize.setText(product.getSize());
            productDetailColor.setText(product.getColor());
        }

        btnAddToCart.setOnClickListener(v -> {
            // Handle add to cart logic here
            Toast.makeText(this, "Đã thêm vào giỏ hàng", Toast.LENGTH_SHORT).show();
        });
    }
}
