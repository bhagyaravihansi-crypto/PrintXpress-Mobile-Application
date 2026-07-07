package com.printxpress.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.databinding.ActivityDesignGuidelinesBinding;

public class DesignGuidelinesActivity extends AppCompatActivity {
    private ActivityDesignGuidelinesBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDesignGuidelinesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> finish());
    }
}
