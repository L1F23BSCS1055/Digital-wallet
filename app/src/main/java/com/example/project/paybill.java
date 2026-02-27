package com.example.project;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class paybill extends AppCompatActivity {

    TextView tvMerchant, tvAmount;
    EditText etConsumer;
    MaterialButton btnPay;

    int billAmount;
    String merchant;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_paybill);

        tvMerchant = findViewById(R.id.tvMerchant);
        tvAmount = findViewById(R.id.tvAmount);
        etConsumer = findViewById(R.id.etConsumer);
        btnPay = findViewById(R.id.btnPay);

        merchant = getIntent().getStringExtra("merchant");
        billAmount = getIntent().getIntExtra("amount", 0);

        tvMerchant.setText(merchant);
        tvAmount.setText("Rs. " + billAmount);

        db = FirebaseFirestore.getInstance();

        btnPay.setOnClickListener(v -> payBill());
    }

    private void payBill() {

        String consumer = etConsumer.getText().toString().trim();
        if (consumer.isEmpty()) {
            Toast.makeText(this, "Enter consumer number", Toast.LENGTH_SHORT).show();
            return;
        }

        String uid = FirebaseAuth.getInstance().getUid();
        if (uid == null) return;

        var userRef = db.collection("users").document(uid);

        db.runTransaction(t -> {

            double bal = t.get(userRef).getDouble("balance");
            if (bal < billAmount)
                throw new RuntimeException("Insufficient balance");

            t.update(userRef, "balance", bal - billAmount);

            long time = System.currentTimeMillis();

            t.set(userRef.collection("transactions").document(),
                    new TransactionModel("bill", billAmount, merchant, time));

            t.set(userRef.collection("messages").document(),
                    new MessageModel(
                            merchant,
                            "Bill paid Rs. " + billAmount,
                            time,
                            0
                    ));

            return null;
        }).addOnSuccessListener(unused -> {
            Toast.makeText(this, "Bill paid successfully", Toast.LENGTH_LONG).show();
            finish();
        }).addOnFailureListener(e ->
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show());
    }
}
