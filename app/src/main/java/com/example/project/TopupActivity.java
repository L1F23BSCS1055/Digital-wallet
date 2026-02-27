package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class TopupActivity extends AppCompatActivity {

    LinearLayout btnZong, btnJazz, btnUfone, btnTelenor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_topup);

        btnZong = findViewById(R.id.btnZong);
        btnJazz = findViewById(R.id.btnJazz);
        btnUfone = findViewById(R.id.btnUfone);
        btnTelenor = findViewById(R.id.btnTelenor);

        setup(btnZong, "Zong", R.drawable.ic_zong);
        setup(btnJazz, "Jazz", R.drawable.ic_jazz);
        setup(btnUfone, "Ufone", R.drawable.ic_ufone);
        setup(btnTelenor, "Telenor", R.drawable.ic_telenor);
    }

    private void setup(LinearLayout btn, String network, int logo) {

        ImageView ivLogo = btn.findViewById(R.id.ivLogo);
        TextView tvName = btn.findViewById(R.id.tvMerchantName);

        ivLogo.setImageResource(logo);
        tvName.setText(network);

        btn.setOnClickListener(v -> {
            Intent i = new Intent(this, enterphoneno.class);
            i.putExtra("network", network);
            startActivity(i);
        });
    }
}

