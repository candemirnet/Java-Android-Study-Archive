package com.example.intent_proje;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText kullaniciAdi, kullaniciSifre, kullaniciTel;
    private String kAdi, kSifre, kTel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        kullaniciAdi = findViewById(R.id.editTextKullanici);
        kullaniciSifre = findViewById(R.id.editTextSifre);
        kullaniciTel = findViewById(R.id.editTextTel);


    }

    public void btnKayitOl(View v){
        kAdi = kullaniciAdi.getText().toString();
        kSifre = kullaniciSifre.getText().toString();
        kTel = kullaniciTel.getText().toString();
        if(!TextUtils.isEmpty(kAdi)){
            if(!TextUtils.isEmpty(kSifre)){
                if(!TextUtils.isEmpty(kTel)){
                    Intent intent = new Intent(MainActivity.this, GirisSayfa.class);
                    intent.putExtra("kullaniciAdi", kAdi);
                    intent.putExtra("kullaniciSifre", kSifre);
                    intent.putExtra("kullaniciTel", kTel);
                    Toast.makeText(MainActivity.this, "Basariyla Kayit Olundu", Toast.LENGTH_SHORT).show();
                    startActivity(intent);

                }else{
                    Toast.makeText(MainActivity.this, "Kullanici Tel Bos Olamaz!", Toast.LENGTH_SHORT).show();
                }
            }else{
                Toast.makeText(MainActivity.this, "Sifre Bos Olamaz!", Toast.LENGTH_SHORT).show();
            }

        }else{
            Toast.makeText(MainActivity.this, "Kullanici Adi Bos Olamaz!", Toast.LENGTH_SHORT).show();
        }
    }
}