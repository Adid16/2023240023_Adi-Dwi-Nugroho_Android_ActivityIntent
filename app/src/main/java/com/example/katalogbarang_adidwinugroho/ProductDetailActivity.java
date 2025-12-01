package com.example.katalogbarang_adidwinugroho;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        TextView productName = findViewById(R.id.product_name);
        TextView productDescription = findViewById(R.id.product_description);
        ImageView productImage = findViewById(R.id.product_image);

        Intent intent = getIntent();
        productName.setText(intent.getStringExtra("name"));
        productDescription.setText(intent.getStringExtra("description"));
        productImage.setImageResource(intent.getIntExtra("imageResource", 0));
    }


}