package com.printxpress.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.printxpress.activities.CartActivity;
import com.printxpress.databinding.ItemCartBinding;
import com.printxpress.models.CartItem;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {
    private List<CartItem> cartItems;
    private Context context;

    public CartAdapter(List<CartItem> cartItems, Context context) {
        this.cartItems = cartItems;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCartBinding binding = ItemCartBinding.inflate(LayoutInflater.from(context), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CartItem item = cartItems.get(position);
        
        holder.binding.tvCartProductName.setText(item.getProduct().getName());
        holder.binding.tvCartPrice.setText("Rs. " + String.format("%.2f", item.getProduct().getPrice()));
        holder.binding.tvCartQty.setText("Qty: " + item.getQuantity());
        holder.binding.ivCartImage.setImageResource(item.getProduct().getImageResId());
        
        holder.binding.ivRemove.setOnClickListener(v -> {
            if(context instanceof CartActivity) {
                ((CartActivity) context).removeItem(item.getId(), position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ItemCartBinding binding;
        public ViewHolder(ItemCartBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
