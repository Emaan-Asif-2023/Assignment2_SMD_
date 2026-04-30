package com.example.assignmnet21;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class SignupActivity extends AppCompatActivity {

    private static final String PREF_FILE        = "cinefast_session_pref_v3";
    private static final String KEY_IS_LOGGED_IN  = "is_logged_in";
    private static final int    MIN_PASSWORD_LEN  = 8;

    private EditText etName, etEmail, etPassword, etConfirmPassword;
    private Button   btnSignup;

    private FirebaseAuth      mAuth;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        mAuth     = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference();

        etName            = findViewById(R.id.etName);
        etEmail           = findViewById(R.id.etEmail);
        etPassword        = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnSignup         = findViewById(R.id.btnSignup);

        btnSignup.setOnClickListener(v -> attemptSignup());
    }

    private void attemptSignup() {
        String name            = etName.getText().toString().trim();
        String email           = etEmail.getText().toString().trim();
        String password        = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            etName.setError("Name is required");
            etName.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Email is required");
            etEmail.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Password is required");
            etPassword.requestFocus();
            return;
        }
        if (password.length() < MIN_PASSWORD_LEN) {
            etPassword.setError("Password must be at least 8 characters");
            etPassword.requestFocus();
            return;
        }
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Passwords do not match");
            etConfirmPassword.requestFocus();
            return;
        }

        btnSignup.setEnabled(false);

        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser user = mAuth.getCurrentUser();
                        if (user != null) {
                            // ── Store user data in Realtime Database ─────────
                            saveUserToDatabase(user.getUid(), name, email);
                        }
                    } else {
                        btnSignup.setEnabled(true);
                        String errorMsg = (task.getException() != null)
                                ? task.getException().getMessage()
                                : "Registration failed";
                        Toast.makeText(SignupActivity.this,
                                "Sign up failed: " + errorMsg,
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
    private void saveUserToDatabase(String uid, String name, String email) {
        Map<String, Object> userMap = new HashMap<>();
        userMap.put("name",  name);
        userMap.put("email", email);

        mDatabase.child("users").child(uid).setValue(userMap)
                .addOnCompleteListener(dbTask -> {
                    btnSignup.setEnabled(true);

                    if (dbTask.isSuccessful()) {
                        saveSession();
                        Toast.makeText(SignupActivity.this,
                                "Account created successfully!",
                                Toast.LENGTH_SHORT).show();
                        goToMain();
                    } else {
                        Toast.makeText(SignupActivity.this,
                                "Failed to save user data. Please try again.",
                                Toast.LENGTH_LONG).show();
                    }
                });
    }


    private void saveSession() {
        SharedPreferences prefs = getSharedPreferences(PREF_FILE, MODE_PRIVATE);
        prefs.edit().putBoolean(KEY_IS_LOGGED_IN, true).apply();
    }

    private void goToMain() {
        Intent intent = new Intent(SignupActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}