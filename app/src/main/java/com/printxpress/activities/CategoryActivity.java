package com.printxpress.activities;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;

import com.printxpress.adapters.ProductAdapter;
import com.printxpress.database.DatabaseHelper;
import com.printxpress.databinding.ActivityCategoryBinding;
import com.printxpress.models.Product;

import java.util.List;

public class CategoryActivity extends AppCompatActivity {
    private ActivityCategoryBinding binding;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCategoryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);
        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        binding.toolbar.setNavigationOnClickListener(v -> finish());

        String searchQuery = getIntent().getStringExtra("searchQuery");
        
        if (searchQuery != null && !searchQuery.isEmpty()) {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Search: " + searchQuery);
            }
            loadSearchResults(searchQuery);
        } else {
            int categoryId = getIntent().getIntExtra("categoryId", -1);
            String categoryName = getIntent().getStringExtra("categoryName");
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(categoryName != null ? categoryName : "Category");
            }
            loadProducts(categoryId);
        }
    }

    private void loadSearchResults(String query) {
        List<Product> products = dbHelper.searchProducts(query);
        if (products.isEmpty()) {
            binding.tvEmptyProducts.setText("No products found matching '" + query + "'.");
            binding.tvEmptyProducts.setVisibility(View.VISIBLE);
            binding.rvProducts.setVisibility(View.GONE);
        } else {
            binding.tvEmptyProducts.setVisibility(View.GONE);
            binding.rvProducts.setVisibility(View.VISIBLE);
            binding.rvProducts.setLayoutManager(new GridLayoutManager(this, 2));
            ProductAdapter adapter = new ProductAdapter(products, this);
            binding.rvProducts.setAdapter(adapter);
        }
    }

    private void loadProducts(int categoryId) {
        List<Product> products = dbHelper.getProductsByCategory(categoryId);
        if (products.isEmpty()) {
            binding.tvEmptyProducts.setVisibility(View.VISIBLE);
            binding.rvProducts.setVisibility(View.GONE);
        } else {
            binding.tvEmptyProducts.setVisibility(View.GONE);
            binding.rvProducts.setVisibility(View.VISIBLE);
            binding.rvProducts.setLayoutManager(new GridLayoutManager(this, 2));
            ProductAdapter adapter = new ProductAdapter(products, this);
            binding.rvProducts.setAdapter(adapter);
        }
    }
}
