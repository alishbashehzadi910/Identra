package com.example.identra_sdk;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class ReviewInfoActivity extends AppCompatActivity {

    // Original scanned CNIC data for comparison
    private static final String SCANNED_NAME = "Ayesha Khan";
    private static final String SCANNED_CNIC = "61101-1234567-8";
    private static final String SCANNED_DOB = "14 March 1997";
    private static final String SCANNED_EXPIRY = "22 October 2031";

    private boolean isEditing = false;

    private EditText etFullName, etCnicNumber, etDob, etExpiryDate;
    private TextView errFullName, errCnicNumber, errDob, errExpiryDate, tvBanner, tvEditBtnLabel;
    private ImageView tickFullName, tickCnicNumber, tickDob, tickExpiryDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_review_info);

        ImageButton btnBack = findViewById(R.id.btnBackReview);
        LinearLayout btnEditInfo = findViewById(R.id.btnEditInfo);
        AppCompatButton btnConfirm = findViewById(R.id.btnConfirmContinue);

        etFullName = findViewById(R.id.etFullName);
        etCnicNumber = findViewById(R.id.etCnicNumber);
        etDob = findViewById(R.id.etDob);
        etExpiryDate = findViewById(R.id.etExpiryDate);

        errFullName = findViewById(R.id.errFullName);
        errCnicNumber = findViewById(R.id.errCnicNumber);
        errDob = findViewById(R.id.errDob);
        errExpiryDate = findViewById(R.id.errExpiryDate);
        tvBanner = findViewById(R.id.tvInvalidCredentialsBanner);
        tvEditBtnLabel = findViewById(R.id.tvEditBtnLabel);

        tickFullName = findViewById(R.id.tickFullName);
        tickCnicNumber = findViewById(R.id.tickCnicNumber);
        tickDob = findViewById(R.id.tickDob);
        tickExpiryDate = findViewById(R.id.tickExpiryDate);

        btnBack.setOnClickListener(v -> finish());

        // Toggle between "Edit Information" and "Validate & Save"
        btnEditInfo.setOnClickListener(v -> {
            if (!isEditing) {
                isEditing = true;
                setFieldsEditable(true);
                tvEditBtnLabel.setText("Validate & Save");
                etFullName.requestFocus();
            } else {
                if (validateAgainstScannedCnic()) {
                    isEditing = false;
                    setFieldsEditable(false);
                    tvEditBtnLabel.setText("Edit Information");
                    Toast.makeText(this, "Details verified!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Validate on Confirm & Continue
        btnConfirm.setOnClickListener(v -> {
            if (validateAgainstScannedCnic()) {
                isEditing = false;
                setFieldsEditable(false);
                tvEditBtnLabel.setText("Edit Information");
                Toast.makeText(this, "Information Confirmed! Moving to Selfie...", Toast.LENGTH_SHORT).show();
                // Next step: Intent to SelfieCaptureActivity
            }
        });
    }

    private void setFieldsEditable(boolean editable) {
        etFullName.setEnabled(editable);
        etCnicNumber.setEnabled(editable);
        etDob.setEnabled(editable);
        etExpiryDate.setEnabled(editable);
    }

    private boolean validateAgainstScannedCnic() {
        boolean nameOk = etFullName.getText().toString().trim().equalsIgnoreCase(SCANNED_NAME);
        boolean cnicOk = etCnicNumber.getText().toString().trim().equals(SCANNED_CNIC);
        boolean dobOk = etDob.getText().toString().trim().equalsIgnoreCase(SCANNED_DOB);
        boolean expiryOk = etExpiryDate.getText().toString().trim().equalsIgnoreCase(SCANNED_EXPIRY);

        updateFieldStatus(etFullName, errFullName, tickFullName, nameOk);
        updateFieldStatus(etCnicNumber, errCnicNumber, tickCnicNumber, cnicOk);
        updateFieldStatus(etDob, errDob, tickDob, dobOk);
        updateFieldStatus(etExpiryDate, errExpiryDate, tickExpiryDate, expiryOk);

        boolean allValid = nameOk && cnicOk && dobOk && expiryOk;
        tvBanner.setVisibility(allValid ? View.GONE : View.VISIBLE);
        if (!allValid) {
            Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
        }
        return allValid;
    }

    private void updateFieldStatus(EditText field, TextView errorText, ImageView checkIcon, boolean isValid) {
        if (isValid) {
            field.setTextColor(Color.parseColor("#10275B"));
            errorText.setVisibility(View.GONE);
            checkIcon.setVisibility(View.VISIBLE);
        } else {
            field.setTextColor(Color.parseColor("#DC2626"));
            errorText.setVisibility(View.VISIBLE);
            checkIcon.setVisibility(View.INVISIBLE);
        }
    }
}