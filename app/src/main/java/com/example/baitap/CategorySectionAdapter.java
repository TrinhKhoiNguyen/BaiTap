package com.example.baitap;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class CategorySectionAdapter extends RecyclerView.Adapter<CategorySectionAdapter.CategorySectionViewHolder> {

    private Context context;
    private List<Category> categories;

    public CategorySectionAdapter(Context context, List<Category> categories) {
        this.context = context;
        this.categories = categories;
    }

    @NonNull
    @Override
    public CategorySectionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_category_section, parent, false);
        return new CategorySectionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategorySectionViewHolder holder, int position) {
        Category category = categories.get(position);

        holder.tvCategoryName.setText(category.getName());

        // Lấy tối đa 2 sản phẩm đầu tiên
        List<Product> products = category.getProducts();
        List<Product> limitedProducts = products.subList(0, Math.min(2, products.size()));

        // Setup RecyclerView cho sản phẩm - dùng ProductGridAdapter với horizontal
        // layout
        ProductGridAdapter adapter = new ProductGridAdapter(context, limitedProducts, true);
        holder.rvProducts.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
        holder.rvProducts.setAdapter(adapter);

        // Click "Xem tất cả" để mở ProductListActivity với category filter
        holder.btnViewAll.setOnClickListener(v -> {
            Intent intent = new Intent(context, ProductListActivity.class);
            intent.putExtra("CATEGORY_NAME", category.getName());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    static class CategorySectionViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategoryName;
        MaterialButton btnViewAll;
        RecyclerView rvProducts;

        public CategorySectionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategoryName = itemView.findViewById(R.id.tv_category_name);
            btnViewAll = itemView.findViewById(R.id.btn_view_all);
            rvProducts = itemView.findViewById(R.id.rv_category_products);
        }
    }
}
