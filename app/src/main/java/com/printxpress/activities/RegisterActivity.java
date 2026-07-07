package com.printxpress.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.database.DatabaseHelper;
import com.printxpress.databinding.ActivityRegisterBinding;
import com.printxpress.models.User;
import com.printxpress.utils.ValidationUtils;

public class RegisterActivity extends AppCompatActivity {
    private ActivityRegisterBinding binding;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);

        binding.btnRegister.setOnClickListener(v -> registerUser());
        
        binding.tvLogin.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void registerUser() {
        String name = binding.etName.getText().toString().trim();
        String email = binding.etEmail.getText().toString().trim();
        String phone = binding.etPhone.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();
        String confirmPassword = binding.etConfirmPassword.getText().toString().trim();

        if (name.isEmpty()) {
            binding.layoutName.setError("Full name is required");
            return;
        } else {
            binding.layoutName.setErrorEnabled(false);
        }

        if (email.isEmpty()) {
            binding.layoutEmail.setError("Email cannot be empty");
            return;
        } else if (!ValidationUtils.isValidEmail(email)) {
            binding.layoutEmail.setError("Enter a valid email address");
            return;
        } else {
            binding.layoutEmail.setErrorEnabled(false);
        }

        if (!ValidationUtils.isValidPhone(phone)) {
            binding.layoutPhone.setError("Enter a valid phone number");
            return;
        } else {
            binding.layoutPhone.setErrorEnabled(false);
        }

        if (!ValidationUtils.isValidPassword(password)) {
            binding.layoutPassword.setError("Password must contain at least six characters.");
            return;
        } else {
            binding.layoutPassword.setErrorEnabled(false);
        }

        if (!password.equals(confirmPassword)) {
            binding.layoutConfirmPassword.setError("Passwords do not match");
            return;
        } else {
            binding.layoutConfirmPassword.setErrorEnabled(false);
        }

        if (dbHelper.checkEmailExists(email)) {
            Toast.makeText(this, "Email already exists!", Toast.LENGTH_SHORT).show();
            return;
        }

        User user = new User(0, name, email, phone, password);
        long result = dbHelper.registerUser(user);

        if (result != -1) {
            Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        } else {
            Toast.makeText(this, "Registration Failed", Toast.LENGTH_SHORT).show();
        }
    }
}
