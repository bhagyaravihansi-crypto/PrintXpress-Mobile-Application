package com.printxpress.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.databinding.ActivityCustomDesignRequestBinding;

public class CustomDesignRequestActivity extends AppCompatActivity {
    private ActivityCustomDesignRequestBinding binding;
    private Uri selectedImageUri = null;

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    selectedImageUri = result.getData().getData();
                    if (selectedImageUri != null) {
                        binding.ivPreview.setImageURI(selectedImageUri);
                        binding.ivPreview.setVisibility(View.VISIBLE);
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCustomDesignRequestBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> finish());

        binding.btnUploadImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("image/*");
            imagePickerLauncher.launch(Intent.createChooser(intent, "Select Custom Design"));
        });

        binding.btnSubmitRequest.setOnClickListener(v -> {
            String type = binding.etDesignType.getText().toString().trim();
            String desc = binding.etDescription.getText().toString().trim();
            String contact = binding.etContact.getText().toString().trim();

            if (type.isEmpty() || desc.isEmpty() || contact.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedImageUri != null) {
                Toast.makeText(this, "Request submitted with image!", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Custom design request submitted successfully!", Toast.LENGTH_LONG).show();
            }
            finish();
        });
    }
}
