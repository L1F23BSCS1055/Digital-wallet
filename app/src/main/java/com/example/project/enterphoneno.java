package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class enterphoneno extends AppCompatActivity {

    EditText etPhone;
    MaterialButton btnNext;
    String network;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enterphoneno);

        network = getIntent().getStringExtra("network");

        etPhone = findViewById(R.id.etPhone);
        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> {
            String phone = etPhone.getText().toString().trim();

            if (phone.length() != 11) {
                Toast.makeText(this, "Invalid number", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent i = new Intent(this, EnterTopUpAmounr.class);
            i.putExtra("network", network);
            i.putExtra("phone", phone);
            startActivity(i);
        });
    }
}

