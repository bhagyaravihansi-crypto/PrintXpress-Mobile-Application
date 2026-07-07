package com.printxpress.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.printxpress.adapters.CartAdapter;
import com.printxpress.database.DatabaseHelper;
import com.printxpress.databinding.ActivityCartBinding;
import com.printxpress.models.CartItem;
import com.printxpress.utils.SessionManager;

import java.util.List;

public class CartActivity extends AppCompatActivity {
    private ActivityCartBinding binding;
    private DatabaseHelper dbHelper;
    private SessionManager session;
    private List<CartItem> cartItems;
    private CartAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCartBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);
        session = new SessionManager(this);

        setSupportActionBar(binding.toolbar);
        if(getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> finish());

        loadCart();

        binding.btnCheckout.setOnClickListener(v -> {
            if (cartItems != null && !cartItems.isEmpty()) {
                startActivity(new Intent(CartActivity.this, CheckoutActivity.class));
            }
        });
    }

    private void loadCart() {
        cartItems = dbHelper.getCartItems(session.getUserId());
        if (cartItems.isEmpty()) {
            binding.tvEmptyCart.setVisibility(View.VISIBLE);
            binding.rvCart.setVisibility(View.GONE);
            binding.bottomLayout.setVisibility(View.GONE);
        } else {
            binding.tvEmptyCart.setVisibility(View.GONE);
            binding.rvCart.setVisibility(View.VISIBLE);
            binding.bottomLayout.setVisibility(View.VISIBLE);
            
            binding.rvCart.setLayoutManager(new LinearLayoutManager(this));
            adapter = new CartAdapter(cartItems, this);
            binding.rvCart.setAdapter(adapter);
            calculateTotal();
        }
    }

    public void removeItem(int cartId, int position) {
        dbHelper.removeCartItem(cartId);
        cartItems.remove(position);
        adapter.notifyItemRemoved(position);
        calculateTotal();
        if (cartItems.isEmpty()) {
            loadCart();
        }
    }

    private void calculateTotal() {
        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getQuantity() * item.getProduct().getPrice();
        }
        binding.tvCartTotal.setText("Rs. " + String.format("%.2f", total));
    }
}
