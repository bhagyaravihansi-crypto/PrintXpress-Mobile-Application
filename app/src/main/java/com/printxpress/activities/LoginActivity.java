package com.printxpress.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.database.DatabaseHelper;
import com.printxpress.databinding.ActivityLoginBinding;
import com.printxpress.models.User;
import com.printxpress.utils.SessionManager;
import com.printxpress.utils.ValidationUtils;

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding binding;
    private DatabaseHelper dbHelper;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);
        session = new SessionManager(this);

        binding.btnLogin.setOnClickListener(v -> loginUser());
        
        binding.tvRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            finish();
        });
    }

    private void loginUser() {
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        if (email.isEmpty()) {
            binding.layoutEmail.setError("Email cannot be empty");
            return;
        } else if (!ValidationUtils.isValidEmail(email) && !ValidationUtils.isValidPhone(email)) {
            binding.layoutEmail.setError("Enter a valid email or phone number");
            return;
        } else {
            binding.layoutEmail.setErrorEnabled(false);
        }

        if (password.isEmpty()) {
            binding.layoutPassword.setError("Enter your password");
            return;
        } else {
            binding.layoutPassword.setErrorEnabled(false);
        }

        User user = dbHelper.loginUser(email, password);
        if (user != null) {
            session.createLoginSession(user.getId(), user.getFullName());
            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
        } else {
            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
        }
    }
}
