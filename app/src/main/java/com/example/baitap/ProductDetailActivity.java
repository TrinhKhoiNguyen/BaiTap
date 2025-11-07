package com.example.baitap;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.DecimalFormat;

public class ProductDetailActivity extends AppCompatActivity {

    private WishlistManager wishlistManager;
    private Product currentProduct;
    private ImageButton btnWishlist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        wishlistManager = new WishlistManager(this);

        ImageView productDetailImage = findViewById(R.id.product_detail_image);
        TextView productDetailName = findViewById(R.id.product_detail_name);
        TextView productDetailPrice = findViewById(R.id.product_detail_price);
        TextView productDetailDescription = findViewById(R.id.product_detail_description);
        TextView productDetailSize = findViewById(R.id.product_detail_size);
        TextView productDetailColor = findViewById(R.id.product_detail_color);
        Button btnAddToCart = findViewById(R.id.btn_add_to_cart);
        Button btnBuyNow = findViewById(R.id.btn_buy_now);
        btnWishlist = findViewById(R.id.btn_wishlist);

        currentProduct = (Product) getIntent().getSerializableExtra("product");

        if (currentProduct != null) {
            productDetailImage.setImageResource(currentProduct.getImageResourceId());
            productDetailName.setText(currentProduct.getName());

            DecimalFormat formatter = new DecimalFormat("###,###,###");
            String formattedPrice = formatter.format(currentProduct.getPrice()) + " VND";
            productDetailPrice.setText(formattedPrice);

            productDetailDescription.setText(currentProduct.getDescription());
            productDetailSize.setText(currentProduct.getSize());
            productDetailColor.setText(currentProduct.getColor());

            updateWishlistButtonState();
        }

        btnWishlist.setOnClickListener(v -> {
            if (currentProduct != null) {
                toggleWishlist();
            }
        });

        btnAddToCart.setOnClickListener(v -> {
            Toast.makeText(this, "Đã thêm vào giỏ hàng", Toast.LENGTH_SHORT).show();
        });

        btnBuyNow.setOnClickListener(v -> {
            Intent intent = new Intent(this, CheckoutActivity.class);
            startActivity(intent);
        });
    }

    private void toggleWishlist() {
        if (wishlistManager.isProductInWishlist(currentProduct)) {
            wishlistManager.removeFromWishlist(currentProduct);
            Toast.makeText(this, "Đã xóa khỏi danh sách yêu thích", Toast.LENGTH_SHORT).show();
        } else {
            wishlistManager.addToWishlist(currentProduct);
            Toast.makeText(this, "Đã thêm vào danh sách yêu thích", Toast.LENGTH_SHORT).show();
        }
        updateWishlistButtonState();
    }

    private void updateWishlistButtonState() {
        if (wishlistManager.isProductInWishlist(currentProduct)) {
            btnWishlist.setImageResource(R.drawable.baseline_favorite_24);
        } else {
            btnWishlist.setImageResource(R.drawable.baseline_favorite_border_24);
        }
    }
}
