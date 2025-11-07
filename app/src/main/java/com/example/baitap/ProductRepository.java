package com.example.baitap;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    private static List<Product> allProducts;

    public static List<Product> getAllProducts() {
        if (allProducts == null) {
            allProducts = new ArrayList<>();
            // This is the single source of truth for all products, now with unique IDs
            allProducts.add(new Product(1L, "Áo thun trắng cao cấp", "Vải cotton 4 chiều", R.drawable.ao_thun, 350000, "L", "Trắng", "Áo thun"));
            allProducts.add(new Product(2L, "Quần Jean ống suông", "Thiết kế hiện đại", R.drawable.quan_jean, 799000, "31", "Xanh", "Quần Jean"));
            allProducts.add(new Product(3L, "Váy hoa cúc", "Dịu dàng, nữ tính", R.drawable.vay_nu, 550000, "M", "Vàng", "Váy nữ"));
            allProducts.add(new Product(4L, "Áo thun đen basic", "Dễ dàng phối đồ", R.drawable.ao_thun, 299000, "M", "Đen", "Áo thun"));
            allProducts.add(new Product(5L, "Quần Jean baggy", "Phong cách đường phố", R.drawable.quan_jean, 650000, "30", "Xanh nhạt", "Quần Jean"));
            allProducts.add(new Product(6L, "Váy bodycon quyến rũ", "Tôn dáng, dự tiệc", R.drawable.vay_nu, 890000, "S", "Đỏ", "Váy nữ"));
            allProducts.add(new Product(7L, "Áo sơ mi trắng", "Lịch lãm, công sở", R.drawable.ao_thun, 450000, "L", "Trắng", "Áo sơ mi"));
            allProducts.add(new Product(8L, "Váy hoa nhí", "Trẻ trung, năng động", R.drawable.vay_nu, 320000, "S", "Đen", "Chân váy"));
        }
        return allProducts;
    }
}
