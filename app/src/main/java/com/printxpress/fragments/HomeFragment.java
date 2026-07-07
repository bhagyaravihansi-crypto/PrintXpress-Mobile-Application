package com.printxpress.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.printxpress.database.DatabaseHelper;
import com.printxpress.databinding.FragmentHomeBinding;
import com.printxpress.models.Category;
import com.printxpress.models.Product;
import com.printxpress.activities.CustomDesignRequestActivity;
import android.content.Intent;
import com.printxpress.adapters.CategoryAdapter;
import com.printxpress.adapters.ProductAdapter;

import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private DatabaseHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        dbHelper = new DatabaseHelper(requireContext());

        setupCategories();
        setupFeaturedProducts();
        
        binding.etSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH ||
                (event != null && event.getKeyCode() == android.view.KeyEvent.KEYCODE_ENTER && event.getAction() == android.view.KeyEvent.ACTION_DOWN)) {
                String query = binding.etSearch.getText().toString().trim();
                if (!query.isEmpty()) {
                    Intent intent = new Intent(requireContext(), com.printxpress.activities.CategoryActivity.class);
                    intent.putExtra("searchQuery", query);
                    startActivity(intent);
                }
                return true;
            }
            return false;
        });
    }

    private void setupCategories() {
        List<Category> categories = dbHelper.getAllCategories();
        CategoryAdapter adapter = new CategoryAdapter(categories, requireContext());
        binding.rvCategories.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        binding.rvCategories.setAdapter(adapter);
    }

    private void setupFeaturedProducts() {
        List<Product> products = dbHelper.getFeaturedProducts();
        binding.rvFeaturedProducts.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        ProductAdapter productAdapter = new ProductAdapter(products, requireContext());
        binding.rvFeaturedProducts.setAdapter(productAdapter);

        binding.btnCustomDesign.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), CustomDesignRequestActivity.class));
        });
    }
}
