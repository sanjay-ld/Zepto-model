package com.example.zepto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        LinearLayout layoutOrders = findViewById(R.id.layoutOrders);
        LinearLayout layoutAddress = findViewById(R.id.layoutAddress);

        layoutOrders.setOnClickListener(v -> {
            startActivity(new Intent(SettingsActivity.this, OrdersActivity.class));
        });

        layoutAddress.setOnClickListener(v -> {
            startActivity(new Intent(SettingsActivity.this, AddressActivity.class));
        });
    }
}
