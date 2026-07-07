package com.printxpress.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.database.DatabaseHelper;
import com.printxpress.databinding.ActivityProductDetailsBinding;
import com.printxpress.models.CartItem;
import com.printxpress.models.Product;
import com.printxpress.utils.SessionManager;

public class ProductDetailsActivity extends AppCompatActivity {
    private ActivityProductDetailsBinding binding;
    private DatabaseHelper dbHelper;
    private SessionManager session;
    private Product product;
    
    private static final int PICK_IMAGE_REQUEST = 1;
    private String selectedArtworkUri = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProductDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);
        session = new SessionManager(this);

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> finish());

        int productId = getIntent().getIntExtra("productId", -1);
        if (productId != -1) {
            product = dbHelper.getProductById(productId);
            if (product != null) {
                displayProductDetails();
            }
        }

        binding.btnUploadArtwork.setOnClickListener(v -> openImagePicker());
        binding.btnAddToCart.setOnClickListener(v -> addToCart());
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            selectedArtworkUri = data.getData().toString();
            binding.tvArtworkPath.setText("Artwork Selected");
        }
    }

    private void displayProductDetails() {
        binding.tvProductName.setText(product.getName());
        binding.tvProductPrice.setText("Rs. " + String.format("%.2f", product.getPrice()));
        binding.tvProductDesc.setText(product.getDescription() + "\nMaterial: " + product.getMaterial() + "\nSize: " + product.getSize());
        binding.ivProductImage.setImageResource(product.getImageResId());
    }

    private void addToCart() {
        String qtyStr = binding.etQuantity.getText().toString();
        if (qtyStr.isEmpty()) {
            Toast.makeText(this, "Please enter quantity", Toast.LENGTH_SHORT).show();
            return;
        }
        int qty = Integer.parseInt(qtyStr);
        if (qty <= 0) {
            Toast.makeText(this, "Quantity must be greater than zero", Toast.LENGTH_SHORT).show();
            return;
        }

        String customText = binding.etCustomText.getText().toString();
        String instructions = binding.etInstructions.getText().toString();

        CartItem item = new CartItem(0, session.getUserId(), product.getId(), qty, customText, instructions, selectedArtworkUri);
        dbHelper.addToCart(item);

        Toast.makeText(this, "Added to Cart successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
