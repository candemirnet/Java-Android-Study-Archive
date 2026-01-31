package com.example.sharedpreferences;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button buttonSave, loginEkrani;
    private TextView txtSayac;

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
        buttonSave = findViewById(R.id.buttonKaydet);
        txtSayac = findViewById(R.id.sayac);
        loginEkrani = findViewById(R.id.buttonLogin);
        SharedPreferences sh = getSharedPreferences("Bilgi", MODE_PRIVATE);
        SharedPreferences.Editor editor = sh.edit();

        SharedPreferences sayac = getSharedPreferences("Sayac", MODE_PRIVATE);
        SharedPreferences.Editor editSayac = sayac.edit();

        int sayacSayisi = sayac.getInt("sayac", 0);
        editSayac.putInt("sayac", ++sayacSayisi);
        editSayac.commit();
        txtSayac.setText("Sayac: " + String.valueOf(sayacSayisi));
        buttonSave.setOnClickListener(view ->{
            Intent intentToSecondActivity = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intentToSecondActivity);
            editor.putString("Isim", "Bilal Can");
            editor.putInt("Yas", 25);
            editor.commit();

        });

        loginEkrani.setOnClickListener(view ->{

            Intent intentToLogin = new Intent(MainActivity.this, LoginEkraniExample.class);
            startActivity(intentToLogin);

        });



    }
}