package com.example.project;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class GiftActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gift);

        MaterialButton btnSendGift = findViewById(R.id.btnSendGift);

        btnSendGift.setOnClickListener(v -> {
            Intent i = new Intent(this, SendMoney.class);
            i.putExtra("isGift", true); // 🎁 FLAG
            startActivity(i);
        });
    }
}
