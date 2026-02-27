package com.example.project;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class EnterTopUpAmounr extends AppCompatActivity {

    EditText etAmount;
    MaterialButton btnPay;

    FirebaseFirestore db;
    double currentBalance;
    String phone, network;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enter_top_up_amounr);

        phone = getIntent().getStringExtra("phone");
        network = getIntent().getStringExtra("network");

        etAmount = findViewById(R.id.etAmount);
        btnPay = findViewById(R.id.btnPay);

        db = FirebaseFirestore.getInstance();

        btnPay.setOnClickListener(v -> processTopUp());
    }

    private void processTopUp() {

        double amount = Double.parseDouble(etAmount.getText().toString());
        String uid = FirebaseAuth.getInstance().getUid();

        DocumentReference userRef = db.collection("users").document(uid);

        db.runTransaction(t -> {

                    DocumentSnapshot snap = t.get(userRef);
                    double balance = snap.getDouble("balance");

                    if (balance < amount)
                        throw new RuntimeException("Insufficient balance");

                    t.update(userRef, "balance", balance - amount);

                    // 🔔 Message
                    t.set(userRef.collection("messages").document(),
                            new MessageModel(
                                    "Mobile Top Up",
                                    "Rs. " + amount + " top up on " + phone + " (" + network + ")",
                                    System.currentTimeMillis()
                            ));

                    // 📜 Transaction
                    t.set(userRef.collection("transactions").document(),
                            new TransactionModel(
                                    "topup",
                                    amount,
                                    network + " - " + phone,
                                    System.currentTimeMillis()
                            ));

                    return null;
                })
                .addOnSuccessListener(v ->
                        Toast.makeText(this, "Top Up Successful", Toast.LENGTH_LONG).show()
                )
                .addOnFailureListener(e ->
                        Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show()
                );
    }
}

