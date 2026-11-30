package com.example.identra_sdk;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ScanBackActivity extends AppCompatActivity {

    private boolean isFlashOn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Window window = getWindow();
        window.setStatusBarColor(Color.WHITE);

        setContentView(R.layout.activity_scan_back);

        ImageButton btnBack = findViewById(R.id.btnBackPage);
        ImageButton btnCapture = findViewById(R.id.btnCaptureBack);
        LinearLayout btnFlash = findViewById(R.id.btnFlashBack);
        LinearLayout btnGallery = findViewById(R.id.btnGalleryBack);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnFlash.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isFlashOn = !isFlashOn;
                Toast.makeText(ScanBackActivity.this, isFlashOn ? "Flashlight ON" : "Flashlight OFF", Toast.LENGTH_SHORT).show();
            }
        });

        btnGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ScanBackActivity.this, ReviewInfoActivity.class));
            }
        });

        btnCapture.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ScanBackActivity.this, ReviewInfoActivity.class));
            }
        });
    }
}
