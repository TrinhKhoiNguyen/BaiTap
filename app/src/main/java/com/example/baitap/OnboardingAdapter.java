package com.example.baitap;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class OnboardingAdapter extends RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder> {

    private Context context;
    private int[] images;
    private String[] slogans;

    public OnboardingAdapter(Context context, int[] images, String[] slogans) {
        this.context = context;
        this.images = images;
        this.slogans = slogans;
    }

    @NonNull
    @Override
    public OnboardingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.onboarding_slide, parent, false);
        return new OnboardingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OnboardingViewHolder holder, int position) {
        holder.imageView.setImageResource(images[position]);
        holder.slogan.setText(slogans[position]);
    }

    @Override
    public int getItemCount() {
        return slogans.length;
    }

    public static class OnboardingViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView slogan;

        public OnboardingViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.iv_onboarding_image);
            slogan = itemView.findViewById(R.id.tv_onboarding_slogan);
        }
    }
}
