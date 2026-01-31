package com.example.sharedpreferences;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Display;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    private TextView yas, isim;
    private Button guncelle, sil;
    SharedPreferences.Editor editor;
    int yasData;
    String nameData;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        yas = findViewById(R.id.TextViewYas);
        isim = findViewById(R.id.TextViewAd);
        guncelle = findViewById(R.id.buttonGuncelle);
        sil = findViewById(R.id.buttonSil);

        SharedPreferences getData = getSharedPreferences("Bilgi", MODE_PRIVATE);
        editor = getData.edit();

        nameData = getData.getString("Isim", "Null");
        yasData = getData.getInt("Yas", 0);

        yas.setText("Yas: " + yasData);
        isim.setText("Isim: " + nameData);

        guncelle.setOnClickListener(view ->{

            editor.putString("Isim", "Guncellenen Isim");
            editor.commit();
            nameData = getData.getString("Isim", "null");
            isim.setText("Isim: " + nameData);

        });

        sil.setOnClickListener(view ->{

            editor.remove("Yas");
            editor.commit();

            yasData = getData.getInt("yas", 0);
            yas.setText("Yas: " + yasData);
        });



    }
}