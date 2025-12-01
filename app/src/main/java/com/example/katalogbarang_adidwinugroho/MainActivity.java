package com.example.katalogbarang_adidwinugroho;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProductAdapter productAdapter;
    private List<Product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Inisialisasi daftar produk
        productList = new ArrayList<>();
        productList.add(new Product("Kopi Gayo Premium", "Biji kopi arabika dari dataran tinggi Gayo, Aceh. Rasa kaya dan aroma khas.",
                R.drawable.product1));
        productList.add(new Product("Teh Melati Asli", "Daun teh pilihan dengan aroma melati alami. Menyegarkan dan menenangkan.",
                R.drawable.product2));
        productList.add(new Product("Minyak Kelapa Murni", "Minyak VCO (Virgin Coconut Oil) cold-pressed. Baik untuk kesehatan dan kecantikan.",
                R.drawable.product3));
        // Tambahkan produk lain sesuai kebutuhan

        productAdapter = new ProductAdapter(productList, this);
        recyclerView.setAdapter(productAdapter);
    }
}