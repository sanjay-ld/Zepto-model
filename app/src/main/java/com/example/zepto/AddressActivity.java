package com.example.zepto;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddressActivity extends AppCompatActivity {
    private EditText etAddress;
    private TextView tvSavedAddress;
    private Button btnSave, btnDelete;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_address);

        etAddress = findViewById(R.id.etAddress);
        tvSavedAddress = findViewById(R.id.tvSavedAddress);
        btnSave = findViewById(R.id.btnSaveAddress);
        btnDelete = findViewById(R.id.btnDeleteAddress);

        sharedPreferences = getSharedPreferences("ZeptoPrefs", MODE_PRIVATE);
        loadAddress();

        btnSave.setOnClickListener(v -> {
            String address = etAddress.getText().toString().trim();
            if (!address.isEmpty()) {
                sharedPreferences.edit().putString("SAVED_ADDRESS", address).apply();
                loadAddress();
                Toast.makeText(this, "Address saved successfully", Toast.LENGTH_SHORT).show();
                etAddress.setText("");
            } else {
                Toast.makeText(this, "Please enter an address", Toast.LENGTH_SHORT).show();
            }
        });

        btnDelete.setOnClickListener(v -> {
            sharedPreferences.edit().remove("SAVED_ADDRESS").apply();
            loadAddress();
            Toast.makeText(this, "Address deleted", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadAddress() {
        String saved = sharedPreferences.getString("SAVED_ADDRESS", null);
        if (saved != null) {
            tvSavedAddress.setText("Saved Address:\n" + saved);
            btnDelete.setVisibility(View.VISIBLE);
        } else {
            tvSavedAddress.setText("No saved address found.");
            btnDelete.setVisibility(View.GONE);
        }
    }
}
