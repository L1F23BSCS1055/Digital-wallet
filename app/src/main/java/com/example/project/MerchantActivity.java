package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MerchantActivity extends AppCompatActivity {

    LinearLayout btnOptcl, btnLesco, btnSngpl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_merchant);

        // ===== FIND INCLUDED CONTAINERS =====
        btnOptcl = findViewById(R.id.btnOptcl);
        btnLesco = findViewById(R.id.btnLesco);
        btnSngpl = findViewById(R.id.btnSngpl);

        // ===== SET UI + CLICK =====
        setupMerchant(
                btnOptcl,
                R.drawable.ic_optcl,
                "OPTCL",
                2500
        );

        setupMerchant(
                btnLesco,
                R.drawable.ic_lesco,
                "LESCO",
                1800
        );

        setupMerchant(
                btnSngpl,
                R.drawable.ic_snglp,
                "Sui Northern Gas",
                3200
        );
    }

    // ================= HELPER =================
    private void setupMerchant(
            LinearLayout btn,
            int logoRes,
            String name,
            int amount) {

        ImageView ivLogo = btn.findViewById(R.id.ivLogo);
        TextView tvName = btn.findViewById(R.id.tvMerchantName);

        ivLogo.setImageResource(logoRes);
        tvName.setText(name);

        btn.setOnClickListener(v -> {
            Intent i = new Intent(this, paybill.class);
            i.putExtra("merchant", name);
            i.putExtra("amount", amount);
            startActivity(i);
        });
    }
}
