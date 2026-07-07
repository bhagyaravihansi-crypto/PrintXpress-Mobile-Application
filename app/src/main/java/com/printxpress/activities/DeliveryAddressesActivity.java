package com.printxpress.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.printxpress.R;
import com.printxpress.adapters.AddressAdapter;
import com.printxpress.database.DatabaseHelper;
import com.printxpress.models.Address;
import com.printxpress.utils.SessionManager;

import java.util.List;

public class DeliveryAddressesActivity extends AppCompatActivity {
    
    private RecyclerView rvAddresses;
    private TextView tvNoAddresses;
    private DatabaseHelper dbHelper;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delivery_addresses);
        
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
        
        rvAddresses = findViewById(R.id.rvAddresses);
        tvNoAddresses = findViewById(R.id.tvNoAddresses);
        
        dbHelper = new DatabaseHelper(this);
        session = new SessionManager(this);
        
        rvAddresses.setLayoutManager(new LinearLayoutManager(this));
        
        loadAddresses();
    }
    
    private void loadAddresses() {
        List<Address> addresses = dbHelper.getAddresses(session.getUserId());
        if (addresses != null && !addresses.isEmpty()) {
            AddressAdapter adapter = new AddressAdapter(addresses);
            rvAddresses.setAdapter(adapter);
            rvAddresses.setVisibility(View.VISIBLE);
            tvNoAddresses.setVisibility(View.GONE);
        } else {
            rvAddresses.setVisibility(View.GONE);
            tvNoAddresses.setVisibility(View.VISIBLE);
        }
    }
}
