package com.example.baitap;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class ProductGridAdapter extends RecyclerView.Adapter<ProductGridAdapter.ViewHolder> {

    private Context context;
    private List<Product> productList;
    private boolean isHorizontalLayout = false;

    public ProductGridAdapter(Context context, List<Product> productList) {
        this.context = context;
        this.productList = new ArrayList<>(productList);
    }

    public ProductGridAdapter(Context context, List<Product> productList, boolean isHorizontalLayout) {
        this.context = context;
        this.productList = new ArrayList<>(productList);
        this.isHorizontalLayout = isHorizontalLayout;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product_grid, parent, false);

        // Set width cố định và margin đều khi dùng horizontal layout
        if (isHorizontalLayout) {
            // Width: Màn hình / 2.2 để vừa hiển thị 2 card + hint card thứ 3
            int screenWidth = context.getResources().getDisplayMetrics().widthPixels;
            int width = (int) (screenWidth / 2.2);
            int margin = (int) (8 * context.getResources().getDisplayMetrics().density);

            RecyclerView.LayoutParams params = new RecyclerView.LayoutParams(width,
                    ViewGroup.LayoutParams.WRAP_CONTENT);
            params.setMargins(margin, 0, margin, 0); // Margin trái phải đều nhau
            view.setLayoutParams(params);
        }

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.productName.setText(product.getName());
        holder.productImage.setImageResource(product.getImageResourceId());

        DecimalFormat formatter = new DecimalFormat("###,###,###");

        String formattedPrice = formatter.format(product.getPrice()) + " VND";
        holder.productPrice.setText(formattedPrice);

        if (product.getOriginalPrice() > 0) {
            String formattedOriginalPrice = formatter.format(product.getOriginalPrice()) + " VND";
            holder.originalPrice.setText(formattedOriginalPrice);
            holder.originalPrice.setPaintFlags(holder.originalPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            holder.originalPrice.setTextColor(Color.GRAY);
            holder.originalPrice.setVisibility(View.VISIBLE);

            // Calculate and display discount percentage
            int discount = (int) (((product.getOriginalPrice() - product.getPrice()) / product.getOriginalPrice())
                    * 100);
            holder.discountPercentage.setText("-" + discount + "%");
            holder.discountPercentage.setVisibility(View.VISIBLE);
        } else {
            holder.originalPrice.setVisibility(View.GONE);
            holder.discountPercentage.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ProductDetailActivity.class);
            intent.putExtra("product", product);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public void updateList(List<Product> newList) {
        productList.clear();
        productList.addAll(newList);
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName, productPrice, originalPrice, discountPercentage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.product_image);
            productName = itemView.findViewById(R.id.product_name);
            productPrice = itemView.findViewById(R.id.product_price);
            originalPrice = itemView.findViewById(R.id.original_price);
            discountPercentage = itemView.findViewById(R.id.tv_discount_percentage);
        }
    }
}
