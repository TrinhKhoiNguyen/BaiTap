package com.example.baitap;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class HomeFragment extends Fragment {

    private ViewPager2 viewPagerBanner;
    private LinearLayout llDots;
    private BannerAdapter bannerAdapter;
    private List<Integer> bannerImages = new ArrayList<>();
    private Timer bannerTimer;
    private List<Product> allProducts;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        viewPagerBanner = view.findViewById(R.id.vp_banner);
        llDots = view.findViewById(R.id.ll_dots);

        allProducts = ProductRepository.getAllProducts();

        setupFlashSale(view);
        setupNewArrivalsRecyclerView(view);
        setupCircleCategoryRecyclerView(view);
        setupCategorySections(view);
        setupBanner();

        return view;
    }

    private void setupFlashSale(View view) {
        Product topDeal = allProducts.stream()
                .filter(p -> p.getOriginalPrice() > 0)
                .max(Comparator.comparingDouble(p -> (p.getOriginalPrice() - p.getPrice()) / p.getOriginalPrice()))
                .orElse(null);

        if (topDeal != null) {
            RecyclerView rvFlashSale = view.findViewById(R.id.rv_flash_sale);
            rvFlashSale.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
            ProductHorizontalAdapter adapter = new ProductHorizontalAdapter(getContext(),
                    Collections.singletonList(topDeal));
            rvFlashSale.setAdapter(adapter);

            TextView tvCountdown = view.findViewById(R.id.tv_countdown);
            new CountDownTimer(3600000, 1000) { // 1 hour countdown
                public void onTick(long millisUntilFinished) {
                    long hours = TimeUnit.MILLISECONDS.toHours(millisUntilFinished);
                    long minutes = TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished)
                            - TimeUnit.HOURS.toMinutes(hours);
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished) -
                            TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished));
                    tvCountdown.setText(String.format("Kết thúc trong: %02d:%02d:%02d", hours, minutes, seconds));
                }

                public void onFinish() {
                    tvCountdown.setText("Deal đã kết thúc!");
                }
            }.start();
        }
    }

    private void setupNewArrivalsRecyclerView(View view) {
        RecyclerView rvNewArrivals = view.findViewById(R.id.rv_new_arrivals);
        rvNewArrivals.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        List<Product> newArrivals = new ArrayList<>(allProducts);
        Collections.reverse(newArrivals);
        newArrivals = newArrivals.stream().limit(4).collect(Collectors.toList());
        ProductHorizontalAdapter newArrivalsAdapter = new ProductHorizontalAdapter(getContext(), newArrivals);
        rvNewArrivals.setAdapter(newArrivalsAdapter);
    }

    private void setupCircleCategoryRecyclerView(View view) {
        RecyclerView rvCircleCategories = view.findViewById(R.id.rv_circle_categories);
        rvCircleCategories
                .setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));

        Map<String, List<Product>> productsByCategory = allProducts.stream()
                .collect(Collectors.groupingBy(Product::getCategory));

        List<Category> categoryList = new ArrayList<>();
        for (Map.Entry<String, List<Product>> entry : productsByCategory.entrySet()) {
            int imageResId = entry.getValue().get(0).getImageResourceId();
            categoryList.add(new Category(entry.getKey(), imageResId, entry.getValue()));
        }

        CircleCategoryAdapter circleCategoryAdapter = new CircleCategoryAdapter(getContext(), categoryList,
                category -> {
                    // Khi click vào category circle, mở ProductListActivity
                    android.content.Intent intent = new android.content.Intent(getContext(), ProductListActivity.class);
                    intent.putExtra("CATEGORY_NAME", category);
                    startActivity(intent);
                });
        rvCircleCategories.setAdapter(circleCategoryAdapter);
    }

    private void setupCategorySections(View view) {
        RecyclerView rvCategorySections = view.findViewById(R.id.rv_category_sections);
        rvCategorySections.setLayoutManager(new LinearLayoutManager(getContext()));

        Map<String, List<Product>> productsByCategory = allProducts.stream()
                .collect(Collectors.groupingBy(Product::getCategory));

        List<Category> categoryList = new ArrayList<>();
        for (Map.Entry<String, List<Product>> entry : productsByCategory.entrySet()) {
            int imageResId = entry.getValue().get(0).getImageResourceId();
            categoryList.add(new Category(entry.getKey(), imageResId, entry.getValue()));
        }

        CategorySectionAdapter categorySectionAdapter = new CategorySectionAdapter(getContext(), categoryList);
        rvCategorySections.setAdapter(categorySectionAdapter);
    }

    private void setupBanner() {
        bannerImages.add(R.drawable.banner1);
        bannerImages.add(R.drawable.banner2);
        bannerImages.add(R.drawable.banner3);

        bannerAdapter = new BannerAdapter(bannerImages);
        viewPagerBanner.setAdapter(bannerAdapter);

        setupDots(0);
        viewPagerBanner.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                setupDots(position);
            }
        });

        final Handler handler = new Handler();
        final Runnable runnable = () -> {
            int currentItem = viewPagerBanner.getCurrentItem();
            if (currentItem == bannerImages.size() - 1) {
                viewPagerBanner.setCurrentItem(0);
            } else {
                viewPagerBanner.setCurrentItem(currentItem + 1);
            }
        };

        bannerTimer = new Timer();
        bannerTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                handler.post(runnable);
            }
        }, 3000, 3000);
    }

    private void setupDots(int currentPosition) {
        if (getContext() == null)
            return;
        llDots.removeAllViews();
        for (int i = 0; i < bannerImages.size(); i++) {
            ImageView dot = new ImageView(getContext());
            if (i == currentPosition) {
                dot.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.baseline_favorite_24));
            } else {
                dot.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.baseline_favorite_border_24));
            }
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(8, 0, 8, 0);
            llDots.addView(dot, params);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (bannerTimer != null) {
            bannerTimer.cancel();
        }
    }
}
