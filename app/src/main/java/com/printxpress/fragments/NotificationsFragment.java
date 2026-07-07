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
import com.printxpress.databinding.FragmentNotificationsBinding;
import com.printxpress.models.Notification;
import com.printxpress.utils.SessionManager;
import com.printxpress.adapters.NotificationAdapter;

import java.util.List;

public class NotificationsFragment extends Fragment {

    private FragmentNotificationsBinding binding;
    private DatabaseHelper dbHelper;
    private SessionManager session;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentNotificationsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        dbHelper = new DatabaseHelper(requireContext());
        session = new SessionManager(requireContext());

        loadNotifications();
    }

    private void loadNotifications() {
        List<Notification> notifications = dbHelper.getNotifications(session.getUserId());
        if (notifications.isEmpty()) {
            binding.tvEmptyNotifications.setVisibility(View.VISIBLE);
            binding.rvNotifications.setVisibility(View.GONE);
        } else {
            binding.tvEmptyNotifications.setVisibility(View.GONE);
            binding.rvNotifications.setVisibility(View.VISIBLE);
            binding.rvNotifications.setLayoutManager(new LinearLayoutManager(requireContext()));
            NotificationAdapter adapter = new NotificationAdapter(notifications, requireContext());
            binding.rvNotifications.setAdapter(adapter);
        }
    }
}
