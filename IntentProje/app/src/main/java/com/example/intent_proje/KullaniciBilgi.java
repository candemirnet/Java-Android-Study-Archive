package com.example.intent_proje;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class KullaniciBilgi extends AppCompatActivity {
    private TextView kulAd, kulSifre, kulTel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_kullanici_bilgi);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        kulAd = findViewById(R.id.txtKullaniciAdi);
        kulSifre = findViewById(R.id.txtSifre);
        kulTel = findViewById(R.id.txtTel);

        Intent bilgiIntent = getIntent();

        kulAd.setText("Kullanici Adi: " + bilgiIntent.getStringExtra("kullaniciAdi"));
        kulSifre.setText("Kullanici Sifre: " + bilgiIntent.getStringExtra("sifre"));
        kulTel.setText("Kullanici Tel: " + bilgiIntent.getStringExtra("telNo"));
    }
}