package com.example.youtube_intent;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText kullaniciAdi, sifre;
    private TextView txtSonuc;
    private String kKullaniciAdi, kSifre, dogruKAdi = "Bilal Can", dogruKSifre = "1234M";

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
        kullaniciAdi = findViewById(R.id.editTxtKullaniciAdi);
        sifre = findViewById(R.id.editTxtSifre);
        txtSonuc = findViewById(R.id.textViewSonuc);
    }

    public void btnGirisYap(View v) {
        kKullaniciAdi = kullaniciAdi.getText().toString();
        kSifre = sifre.getText().toString();

        if (!TextUtils.isEmpty(kKullaniciAdi)) {
            if (!TextUtils.isEmpty(kSifre)) {
                if (kKullaniciAdi.equals(dogruKAdi)) {
                    if (kSifre.equals(dogruKSifre)) {
                        // Gecis Yapilacak Yer

                        Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                        intent.putExtra("kullaniciAdi", kKullaniciAdi);
                        startActivity(intent);
                    } else {
                        txtSonuc.setText("Sifre Yanlis");
                    }
                } else {
                    txtSonuc.setText("Kullanici Adi Yanlis!");
                }
            } else {
                txtSonuc.setText("Sifrenizi Bos Giremezsiniz!");
            }
        } else {
            txtSonuc.setText("Kullanici Adinizi Bos Giremezsiniz");
        }
    }
}