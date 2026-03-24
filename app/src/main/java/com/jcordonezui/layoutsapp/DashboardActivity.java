package com.jcordonezui.layoutsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
    }

    Button btnProfile = findViewById(R.id.btnProfile);
    btnProfile.setOnClickListener(view -> {
        Intent intent = new Intent(this, ProfileActivity.class);
        startActivity(intent);
    });
}

