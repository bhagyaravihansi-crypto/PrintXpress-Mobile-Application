package com.printxpress.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.printxpress.activities.DesignGuidelinesActivity;
import com.printxpress.activities.FAQActivity;
import com.printxpress.activities.LoginActivity;
import com.printxpress.activities.ContactSupportActivity;
import com.printxpress.databinding.FragmentProfileBinding;
import com.printxpress.utils.SessionManager;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private SessionManager session;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        session = new SessionManager(requireContext());
        String fullName = session.getFullName();
        binding.tvUserName.setText(fullName);
        binding.ivAvatar.setImageBitmap(getTextAvatar(fullName));

        binding.btnEditProfile.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), com.printxpress.activities.EditProfileActivity.class));
        });

        binding.btnDeliveryAddresses.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), com.printxpress.activities.DeliveryAddressesActivity.class));
        });

        binding.btnOrderHistory.setOnClickListener(v -> {
            android.widget.Toast.makeText(requireContext(), "Please use the Orders tab", android.widget.Toast.LENGTH_SHORT).show();
        });

        binding.btnFAQ.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), FAQActivity.class));
        });

        binding.btnDesignGuidelines.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), DesignGuidelinesActivity.class));
        });

        binding.btnContactSupport.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), ContactSupportActivity.class));
        });

        binding.btnLogout.setOnClickListener(v -> {
            session.logoutUser();
            startActivity(new Intent(requireContext(), LoginActivity.class));
            requireActivity().finish();
        });
    }

    private android.graphics.Bitmap getTextAvatar(String name) {
        String letter = name != null && !name.trim().isEmpty() ? name.trim().substring(0, 1).toUpperCase() : "U";
        int size = 200;
        android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(size, size, android.graphics.Bitmap.Config.ARGB_8888);
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
        
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setColor(android.graphics.Color.parseColor("#4CAF50")); // Primary color or green
        paint.setAntiAlias(true);
        canvas.drawCircle(size / 2f, size / 2f, size / 2f, paint);
        
        paint.setColor(android.graphics.Color.WHITE);
        paint.setTextSize(size / 2f);
        paint.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        
        android.graphics.Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float baseline = (size - fontMetrics.bottom - fontMetrics.top) / 2f;
        canvas.drawText(letter, size / 2f, baseline, paint);
        
        return bitmap;
    }
}
