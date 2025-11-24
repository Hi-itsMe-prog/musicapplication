package com.example.musicapplication.authentication;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.musicapplication.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class ProfileActivity extends AppCompatActivity {
    private ImageButton backButton;
    private Button btnLogout;
    private TextView tvUserName, tvUserEmail;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
        sessionManager = new SessionManager(this);

        findViews();
        setupClickListeners();
        loadProfileData();
    }

    private void findViews() {
        backButton = findViewById(R.id.backButton);
        btnLogout = findViewById(R.id.btnLogout);
        tvUserName = findViewById(R.id.tvUserName);
        tvUserEmail = findViewById(R.id.tvUserEmail);
    }

    private void setupClickListeners() {
        backButton.setOnClickListener(v -> finish());
        btnLogout.setOnClickListener(v -> logoutUser());
    }



    private void goToAuthActivity() {
        Intent intent = new Intent(this, AuthActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void loadProfileData() {
        String userId = sessionManager.getUserId();
        if (userId != null) {
            db.collection("users").document(userId).get()
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful() && task.getResult() != null && task.getResult().exists()) {
                            User user = task.getResult().toObject(User.class);
                            if (user != null) {
                                updateUIWithUserData(user);
                                return;
                            }
                        }
                        showDefaultData();
                    });
        } else {
            showDefaultData();
        }
    }

    private void updateUIWithUserData(User user) {
        if (tvUserName != null) {
            tvUserName.setText(user.getUsername() != null ? user.getUsername() : "Пользователь");
        }
        if (tvUserEmail != null) {
            tvUserEmail.setText(user.getEmail() != null ? user.getEmail() : "email@example.com");
        }
    }

    private void showDefaultData() {
        String userEmail = sessionManager.getUserEmail();
        String userName = "Пользователь";

        if (userEmail != null && userEmail.contains("@")) {
            userName = userEmail.split("@")[0];
        }

        if (tvUserName != null) {
            tvUserName.setText(userName);
        }
        if (tvUserEmail != null && userEmail != null) {
            tvUserEmail.setText(userEmail);
        }
    }

    private void logoutUser() {
        new AlertDialog.Builder(this)
                .setTitle("Выход из аккаунта")
                .setMessage("Вы уверены, что хотите выйти?")
                .setPositiveButton("Выйти", (dialog, which) -> {
                    mAuth.signOut();
                    sessionManager.logoutUser();
                    goToAuthActivity();
                })
                .setNegativeButton("Отмена", null)
                .show();
    }
}