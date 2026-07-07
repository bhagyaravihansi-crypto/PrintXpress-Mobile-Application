package com.printxpress.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.database.DatabaseHelper;
import com.printxpress.databinding.ActivityCheckoutBinding;
import com.printxpress.utils.SessionManager;

public class CheckoutActivity extends AppCompatActivity {
    private ActivityCheckoutBinding binding;
    private DatabaseHelper dbHelper;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCheckoutBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);
        session = new SessionManager(this);

        setSupportActionBar(binding.toolbar);
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> finish());

        binding.rgDeliveryType.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == binding.rbPickup.getId()) {
                binding.layoutAddress.setVisibility(android.view.View.GONE);
            } else {
                binding.layoutAddress.setVisibility(android.view.View.VISIBLE);
            }
        });

        binding.btnConfirmOrder.setOnClickListener(v -> confirmOrder());
    }

    private void confirmOrder() {
        String deliveryType = binding.rbPickup.isChecked() ? "Pickup" : "Delivery";
        String address = "";

        if (deliveryType.equals("Delivery")) {
            address = binding.etAddress.getText().toString().trim();
            if (address.isEmpty()) {
                binding.layoutAddress.setError("Please enter delivery address");
                return;
            }
            dbHelper.addAddress(session.getUserId(), address);
        }

        dbHelper.placeOrder(session.getUserId(), address, deliveryType);
        
        Toast.makeText(this, "Order Confirmed!", Toast.LENGTH_LONG).show();
        
        Intent intent = new Intent(CheckoutActivity.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
