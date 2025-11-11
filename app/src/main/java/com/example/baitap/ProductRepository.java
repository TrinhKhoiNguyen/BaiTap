package com.example.baitap;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    private static List<Product> allProducts;

    public static List<Product> getAllProducts() {
        if (allProducts == null) {
            allProducts = new ArrayList<>();
            // Add originalPrice to each product
            allProducts.add(new Product(1L, "Áo thun trắng cao cấp", "Vải cotton 4 chiều", R.drawable.ao_thun, 350000, 450000, "L", "Trắng", "Áo thun"));
            allProducts.add(new Product(2L, "Quần Jean ống suông", "Thiết kế hiện đại", R.drawable.quan_jean_ong_suong, 799000, 950000, "31", "Xanh", "Quần Jean"));
            allProducts.add(new Product(3L, "Váy hoa cúc", "Dịu dàng, nữ tính", R.drawable.vay_hoa_cuc, 550000, 650000, "M", "Vàng", "Váy nữ"));
            allProducts.add(new Product(4L, "Áo thun đen basic", "Dễ dàng phối đồ", R.drawable.ao_thun_den_basic, 299000, 399000, "M", "Đen", "Áo thun"));
            allProducts.add(new Product(5L, "Quần Jean baggy", "Phong cách đường phố", R.drawable.quan_jean, 650000, 750000, "30", "Xanh nhạt", "Quần Jean"));
            allProducts.add(new Product(6L, "Váy bodycon quyến rũ", "Tôn dáng, dự tiệc", R.drawable.vay_nu, 890000, 1100000, "S", "Đỏ", "Váy nữ"));
            allProducts.add(new Product(7L, "Áo sơ mi", "Lịch lãm, công sở", R.drawable.ao_so_mi_xanh, 450000, 550000, "L", "Trắng", "Áo sơ mi"));
            allProducts.add(new Product(8L, "Váy hoa nhí", "Trẻ trung, năng động", R.drawable.vay_hoa_nhi, 320000, 420000, "S", "Đen", "Chân váy"));

            // Add more products
            allProducts.add(new Product(9L, "Áo Polo Nữ", "Kiểu dáng thể thao", R.drawable.ao_thun, 420000, 500000, "M", "Hồng", "Áo thun"));
            allProducts.add(new Product(10L, "Quần Short Jean", "Năng động, cá tính", R.drawable.quan_jean, 450000, 550000, "28", "Xanh đậm", "Quần Jean"));
            allProducts.add(new Product(11L, "Váy Maxi Voan", "Thướt tha, đi biển", R.drawable.vay_nu, 680000, 800000, "L", "Hoa", "Váy nữ"));
            allProducts.add(new Product(12L, "Áo thun in hình", "Họa tiết độc đáo", R.drawable.ao_thun, 380000, 480000, "L", "Xám", "Áo thun"));
            allProducts.add(new Product(13L, "Quần Jean Rách Gối", "Bụi bặm, phá cách", R.drawable.quan_jean, 850000, 1000000, "32", "Đen", "Quần Jean"));
            allProducts.add(new Product(14L, "Chân váy midi", "Thanh lịch, công sở", R.drawable.vay_nu, 490000, 600000, "M", "Be", "Chân váy"));
            allProducts.add(new Product(15L, "Áo sơ mi lụa", "Sang trọng, mềm mại", R.drawable.ao_thun, 550000, 650000, "S", "Trắng ngà", "Áo sơ mi"));
        }
        return allProducts;
    }
}
