package com.example.baitap;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.text.DecimalFormat;
import java.util.List;
import java.util.stream.Collectors;

public class ProductDetailActivity extends AppCompatActivity {

    private WishlistManager wishlistManager;
    private CartManager cartManager;
    private Product currentProduct;
    private ImageButton btnWishlist;
    private TextView tvQuantity;
    private ChipGroup chipGroupSize, chipGroupColor;
    private int quantity = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        wishlistManager = new WishlistManager(this);
        cartManager = new CartManager(this);
        currentProduct = (Product) getIntent().getSerializableExtra("product");

        ImageView productDetailImage = findViewById(R.id.product_detail_image);
        TextView productDetailName = findViewById(R.id.product_detail_name);
        TextView productDetailDescription = findViewById(R.id.product_detail_description);
        chipGroupSize = findViewById(R.id.chip_group_size);
        chipGroupColor = findViewById(R.id.chip_group_color);
        Button btnAddToCart = findViewById(R.id.btn_add_to_cart);
        Button btnBuyNow = findViewById(R.id.btn_buy_now);
        btnWishlist = findViewById(R.id.btn_wishlist);
        tvQuantity = findViewById(R.id.tv_quantity);
        ImageButton btnDecreaseQuantity = findViewById(R.id.btn_decrease_quantity);
        ImageButton btnIncreaseQuantity = findViewById(R.id.btn_increase_quantity);

        if (currentProduct != null) {
            productDetailImage.setImageResource(currentProduct.getImageResourceId());
            productDetailName.setText(currentProduct.getName());
            productDetailDescription.setText(currentProduct.getDescription());

            updatePrice(currentProduct.getPrice());
            updateWishlistButtonState();
            setupVariants();
        }

        btnWishlist.setOnClickListener(v -> toggleWishlist());
        btnAddToCart.setOnClickListener(v -> addToCart());
        btnBuyNow.setOnClickListener(v -> startActivity(new Intent(this, CheckoutActivity.class)));

        btnDecreaseQuantity.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                tvQuantity.setText(String.valueOf(quantity));
            }
        });

        btnIncreaseQuantity.setOnClickListener(v -> {
            quantity++;
            tvQuantity.setText(String.valueOf(quantity));
        });
    }

    private void setupVariants() {
        List<Product> allProducts = ProductRepository.getAllProducts();
        String productName = currentProduct.getName();

        List<String> availableSizes = allProducts.stream()
                .filter(p -> p.getName().equals(productName))
                .map(Product::getSize)
                .distinct()
                .collect(Collectors.toList());

        List<String> availableColors = allProducts.stream()
                .filter(p -> p.getName().equals(productName))
                .map(Product::getColor)
                .distinct()
                .collect(Collectors.toList());

        populateChipGroup(chipGroupSize, availableSizes, currentProduct.getSize());
        populateChipGroup(chipGroupColor, availableColors, currentProduct.getColor());

        chipGroupSize.setOnCheckedChangeListener((group, checkedId) -> updateProductVariant());
        chipGroupColor.setOnCheckedChangeListener((group, checkedId) -> updateProductVariant());
    }

    private void populateChipGroup(ChipGroup chipGroup, List<String> items, String currentItem) {
        // Don't remove existing chips from XML, just update their state
        if (chipGroup.getChildCount() > 0) {
            // If chips already exist in XML, just update checked state
            for (int i = 0; i < chipGroup.getChildCount(); i++) {
                Chip chip = (Chip) chipGroup.getChildAt(i);
                String chipText = chip.getText().toString();
                chip.setChecked(chipText.equals(currentItem));
            }
        } else {
            // Add chips programmatically if not in XML
            for (String item : items) {
                Chip chip = new Chip(this);
                chip.setText(item);
                chip.setCheckable(true);
                chip.setChecked(item.equals(currentItem));
                chipGroup.addView(chip);
            }
        }
    }

    private void updateProductVariant() {
        String selectedSize = getSelectedChipText(chipGroupSize);
        String selectedColor = getSelectedChipText(chipGroupColor);

        if (selectedSize == null || selectedColor == null)
            return;

        List<Product> allProducts = ProductRepository.getAllProducts();
        Product variant = allProducts.stream()
                .filter(p -> p.getName().equals(currentProduct.getName()) && p.getSize().equals(selectedSize)
                        && p.getColor().equals(selectedColor))
                .findFirst()
                .orElse(null);

        if (variant != null) {
            currentProduct = variant;
            updatePrice(currentProduct.getPrice());
            updateWishlistButtonState();
        }
    }

    private String getSelectedChipText(ChipGroup chipGroup) {
        int checkedId = chipGroup.getCheckedChipId();
        if (checkedId == -1)
            return null;
        Chip checkedChip = findViewById(checkedId);
        return checkedChip.getText().toString();
    }

    private void updatePrice(double price) {
        DecimalFormat formatter = new DecimalFormat("###,###,###");
        String formattedPrice = formatter.format(price) + " VND";
        ((TextView) findViewById(R.id.product_detail_price)).setText(formattedPrice);
    }

    private void toggleWishlist() {
        if (currentProduct == null)
            return;
        if (wishlistManager.isProductInWishlist(currentProduct)) {
            wishlistManager.removeFromWishlist(currentProduct);
            Toast.makeText(this, "Đã xóa khỏi danh sách yêu thích", Toast.LENGTH_SHORT).show();
        } else {
            wishlistManager.addToWishlist(currentProduct);
            Toast.makeText(this, "Đã thêm vào danh sách yêu thích", Toast.LENGTH_SHORT).show();
        }
        updateWishlistButtonState();
    }

    private void addToCart() {
        if (currentProduct == null)
            return;
        String size = getSelectedChipText(chipGroupSize);
        String color = getSelectedChipText(chipGroupColor);

        if (size == null || color == null) {
            Toast.makeText(this, "Vui lòng chọn size và màu", Toast.LENGTH_SHORT).show();
            return;
        }
        cartManager.addToCart(currentProduct, quantity);
        Toast.makeText(this, "Đã thêm " + quantity + " sản phẩm vào giỏ hàng", Toast.LENGTH_SHORT).show();
    }

    private void updateWishlistButtonState() {
        if (currentProduct == null)
            return;
        if (wishlistManager.isProductInWishlist(currentProduct)) {
            btnWishlist.setImageResource(R.drawable.baseline_favorite_24);
        } else {
            btnWishlist.setImageResource(R.drawable.baseline_favorite_border_24);
        }
    }
}
