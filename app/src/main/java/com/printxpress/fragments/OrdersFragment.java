package com.printxpress.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.printxpress.database.DatabaseHelper;
import com.printxpress.databinding.FragmentOrdersBinding;
import com.printxpress.models.Order;
import com.printxpress.utils.SessionManager;
import com.printxpress.adapters.OrderAdapter;

import java.util.List;

public class OrdersFragment extends Fragment {

    private FragmentOrdersBinding binding;
    private DatabaseHelper dbHelper;
    private SessionManager session;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentOrdersBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        dbHelper = new DatabaseHelper(requireContext());
        session = new SessionManager(requireContext());

        loadOrders();
    }

    private void loadOrders() {
        List<Order> orders = dbHelper.getOrdersByUser(session.getUserId());
        if (orders.isEmpty()) {
            binding.tvEmptyOrders.setVisibility(View.VISIBLE);
            binding.rvOrders.setVisibility(View.GONE);
        } else {
            binding.tvEmptyOrders.setVisibility(View.GONE);
            binding.rvOrders.setVisibility(View.VISIBLE);
            binding.rvOrders.setLayoutManager(new LinearLayoutManager(requireContext()));
            OrderAdapter adapter = new OrderAdapter(orders, requireContext());
            binding.rvOrders.setAdapter(adapter);
        }
    }
}
