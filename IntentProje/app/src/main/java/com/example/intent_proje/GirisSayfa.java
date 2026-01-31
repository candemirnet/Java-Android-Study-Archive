package com.example.intent_proje;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GirisSayfa extends AppCompatActivity {
    private EditText editKullaniciAdi, editSifre;
    private String kullaniciAdi, kullaniciSifre, dKAdi, dKsifre, kullaniciTel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_giris_sayfa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        editKullaniciAdi = findViewById(R.id.editTxtKullaniciAdi);
        editSifre = findViewById(R.id.editTxtSifre);


        Intent gelenIntent = getIntent();
        dKAdi = gelenIntent.getStringExtra("kullaniciAdi");
        dKsifre = gelenIntent.getStringExtra("kullaniciSifre");
        kullaniciTel = gelenIntent.getStringExtra("kullaniciTel");

    }

    public void btnGirisYap(View v){
        kullaniciAdi = editKullaniciAdi.getText().toString();
        kullaniciSifre = editSifre.getText().toString();
        if(kullaniciAdi.equals(dKAdi)){
            if(kullaniciSifre.equals(dKsifre)){
                Intent intent2 = new Intent(GirisSayfa.this, KullaniciBilgi.class);
                intent2.putExtra("kullaniciAdi", dKAdi);
                intent2.putExtra("sifre", dKsifre);
                intent2.putExtra("telNo", kullaniciTel);
                startActivity(intent2);
            }else{
                Toast.makeText(GirisSayfa.this, "Sifre Yanlis", Toast.LENGTH_SHORT).show();
            }
        }else{
            Toast.makeText(GirisSayfa.this, "Kullanici Adi Yanlis", Toast.LENGTH_SHORT).show();
        }
    }
}