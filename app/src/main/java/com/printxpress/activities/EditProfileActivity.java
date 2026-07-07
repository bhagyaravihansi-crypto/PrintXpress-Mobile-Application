package com.printxpress.activities;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.printxpress.R;
import com.printxpress.database.DatabaseHelper;
import com.printxpress.models.User;
import com.printxpress.utils.SessionManager;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.button.MaterialButton;

public class EditProfileActivity extends AppCompatActivity {
    
    private TextInputEditText etName, etPhone;
    private TextInputLayout layoutName, layoutPhone;
    private MaterialButton btnSave;
    private DatabaseHelper dbHelper;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);
        
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
        
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        layoutName = findViewById(R.id.layoutName);
        layoutPhone = findViewById(R.id.layoutPhone);
        btnSave = findViewById(R.id.btnSave);
        
        dbHelper = new DatabaseHelper(this);
        session = new SessionManager(this);
        
        loadUserData();
        
        btnSave.setOnClickListener(v -> saveProfile());
    }
    
    private void loadUserData() {
        User user = dbHelper.getUserById(session.getUserId());
        if (user != null) {
            etName.setText(user.getFullName());
            etPhone.setText(user.getPhone());
        }
    }
    
    private void saveProfile() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        
        boolean isValid = true;
        if (name.isEmpty()) {
            layoutName.setError("Name is required");
            isValid = false;
        } else {
            layoutName.setError(null);
        }
        
        if (phone.isEmpty()) {
            layoutPhone.setError("Phone number is required");
            isValid = false;
        } else {
            layoutPhone.setError(null);
        }
        
        if (isValid) {
            dbHelper.updateUserProfile(session.getUserId(), name, phone);
            session.updateFullName(name);
            Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}
