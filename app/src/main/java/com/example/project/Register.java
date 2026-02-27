package com.example.project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.concurrent.TimeUnit;

public class Register extends AppCompatActivity {

    EditText etPhone;
    MaterialButton btnRegister;

    FirebaseAuth mAuth;
    FirebaseFirestore db;

    String verificationId;
    String fullPhone;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etPhone = findViewById(R.id.etPhone);
        btnRegister = findViewById(R.id.btnRegister);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        btnRegister.setOnClickListener(v -> {

            String phone = etPhone.getText().toString().trim();

            if (phone.length() != 10) {
                Toast.makeText(this,
                        "Enter valid 10-digit number",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            fullPhone = "+92" + phone;

            // ✅ CHECK IF PHONE ALREADY EXISTS
            checkPhoneExists(fullPhone);
        });
    }

    // ================= CHECK FIRESTORE =================
    private void checkPhoneExists(String phone) {

        db.collection("users")
                .whereEqualTo("phone", phone)
                .get()
                .addOnSuccessListener(query -> {

                    if (!query.isEmpty()) {
                        // ❌ ALREADY REGISTERED
                        Toast.makeText(this,
                                "Number already registered. Please login.",
                                Toast.LENGTH_LONG).show();

                        // Go back to login
                        Intent intent = new Intent(
                                Register.this,
                                MainActivity.class
                        );
                        intent.setFlags(
                                Intent.FLAG_ACTIVITY_NEW_TASK |
                                        Intent.FLAG_ACTIVITY_CLEAR_TASK
                        );
                        startActivity(intent);
                        finish();
                    } else {
                        // ✅ NEW USER → SEND OTP
                        sendOtp(phone);
                    }
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this,
                                "Error checking number",
                                Toast.LENGTH_SHORT).show()
                );
    }

    // ================= SEND OTP =================
    private void sendOtp(String phoneNumber) {

        PhoneAuthOptions options =
                PhoneAuthOptions.newBuilder(mAuth)
                        .setPhoneNumber(phoneNumber)
                        .setTimeout(60L, TimeUnit.SECONDS)
                        .setActivity(this)
                        .setCallbacks(callbacks)
                        .build();

        PhoneAuthProvider.verifyPhoneNumber(options);
    }

    // ================= OTP CALLBACK =================
    PhoneAuthProvider.OnVerificationStateChangedCallbacks callbacks =
            new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                @Override
                public void onVerificationCompleted(
                        PhoneAuthCredential credential) {}

                @Override
                public void onVerificationFailed(
                        FirebaseException e) {

                    Toast.makeText(Register.this,
                            "OTP Failed: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                }

                @Override
                public void onCodeSent(
                        String id,
                        PhoneAuthProvider.ForceResendingToken token) {

                    verificationId = id;

                    Intent intent =
                            new Intent(Register.this, otp.class);
                    intent.putExtra(
                            "verificationId", verificationId);
                    intent.putExtra(
                            "phoneNumber", fullPhone);

                    startActivity(intent);
                }
            };
}
