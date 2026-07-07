package com.printxpress.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;
import android.widget.Toast;
import com.printxpress.database.DatabaseHelper;

import com.printxpress.databinding.ItemOrderBinding;
import com.printxpress.models.Order;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.ViewHolder> {
    private List<Order> orders;
    private Context context;

    public OrderAdapter(List<Order> orders, Context context) {
        this.orders = orders;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemOrderBinding binding = ItemOrderBinding.inflate(LayoutInflater.from(context), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Order order = orders.get(position);
        holder.binding.tvOrderId.setText("Order #" + order.getId());
        holder.binding.tvOrderDate.setText("Date: " + order.getOrderDate());
        holder.binding.tvOrderTotal.setText("Total: Rs. " + String.format("%.2f", order.getTotalPrice()));
        holder.binding.tvOrderStatus.setText(order.getStatus());
        
        if (order.getStatus().equals("Pending") || order.getStatus().equals("Processing")) {
            holder.binding.layoutOrderActions.setVisibility(View.VISIBLE);
        } else {
            holder.binding.layoutOrderActions.setVisibility(View.GONE);
        }

        holder.binding.btnCancelOrder.setOnClickListener(v -> {
            DatabaseHelper dbHelper = new DatabaseHelper(context);
            dbHelper.updateOrderStatus(order.getId(), "Cancelled");
            dbHelper.addNotification(order.getUserId(), "Order Cancelled", "Your order #" + order.getId() + " has been cancelled.");
            order.setStatus("Cancelled");
            notifyItemChanged(position);
            Toast.makeText(context, "Order Cancelled", Toast.LENGTH_SHORT).show();
        });

        holder.binding.btnRescheduleOrder.setOnClickListener(v -> {
            DatabaseHelper dbHelper = new DatabaseHelper(context);
            dbHelper.updateOrderStatus(order.getId(), "Rescheduled");
            dbHelper.addNotification(order.getUserId(), "Order Rescheduled", "Your order #" + order.getId() + " has been rescheduled.");
            order.setStatus("Rescheduled");
            notifyItemChanged(position);
            Toast.makeText(context, "Order Rescheduled", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ItemOrderBinding binding;
        public ViewHolder(ItemOrderBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
