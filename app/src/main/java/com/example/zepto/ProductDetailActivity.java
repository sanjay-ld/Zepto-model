package com.example.zepto;

import android.graphics.Paint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        ImageView imgProduct = findViewById(R.id.detail_product_image);
        TextView tvName = findViewById(R.id.detail_product_name);
        TextView tvQuantity = findViewById(R.id.detail_product_quantity);
        TextView tvPrice = findViewById(R.id.detail_product_price);
        TextView tvMrp = findViewById(R.id.detail_product_mrp);
        Button btnAddToCart = findViewById(R.id.detail_btn_add_to_cart);

        String name = getIntent().getStringExtra("PRODUCT_NAME");
        int imageResId = getIntent().getIntExtra("PRODUCT_IMAGE", 0);
        String price = getIntent().getStringExtra("PRODUCT_PRICE");
        String mrp = getIntent().getStringExtra("PRODUCT_MRP");
        String quantity = getIntent().getStringExtra("PRODUCT_QUANTITY");

        if (name != null) {
            tvName.setText(name);
            imgProduct.setImageResource(imageResId);
            tvPrice.setText(price);
            tvMrp.setText(mrp);
            tvMrp.setPaintFlags(tvMrp.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            tvQuantity.setText(quantity);
        }

        btnAddToCart.setOnClickListener(v -> {
            Product product = new Product(name, imageResId, price, mrp, quantity);
            CartManager.getInstance().addToCart(product);
            Toast.makeText(this, "Added to cart", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
