package com.lunova.app.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.lunova.app.databinding.ItemFurnitureBinding;
import com.lunova.app.models.FurnitureItem;

import java.util.List;

public class FurnitureAdapter extends RecyclerView.Adapter<FurnitureAdapter.FurnitureViewHolder> {

    private List<FurnitureItem> items;
    private Context context;

    public FurnitureAdapter(Context context, List<FurnitureItem> items) {
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public FurnitureViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFurnitureBinding binding = ItemFurnitureBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new FurnitureViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull FurnitureViewHolder holder, int position) {
        FurnitureItem item = items.get(position);
        holder.binding.tvProductName.setText(item.getName());
        holder.binding.tvProductPrice.setText(String.format("$%.2f", item.getPrice()));

        if (item.getImageUrl() != null && !item.getImageUrl().isEmpty()) {
            Glide.with(context).load(item.getImageUrl()).into(holder.binding.ivProduct);
        }
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    static class FurnitureViewHolder extends RecyclerView.ViewHolder {
        ItemFurnitureBinding binding;

        public FurnitureViewHolder(ItemFurnitureBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
