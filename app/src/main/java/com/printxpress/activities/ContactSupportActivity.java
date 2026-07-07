package com.printxpress.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.databinding.ActivityContactSupportBinding;

public class ContactSupportActivity extends AppCompatActivity {
    private ActivityContactSupportBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityContactSupportBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> finish());
    }
}
