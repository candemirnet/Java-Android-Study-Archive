package com.example.youtube_string_methodlar;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        String isim = "Mustafa Salih";


        //Lenght
        System.out.println(isim.length());// uzunluk

        //Concat
        System.out.println(isim.concat(" Pornocu")); // Icinde yazilani stgring degerde yazani birlestirir!

        // Matches
        boolean b = isim.matches("Salih");// Equals gibi calisir, esitligi kontrol eder!
        System.out.println(b);

        // Contains
        boolean b1 = isim.contains("Salih"); // icine yazdigin Ifadeleri arar
        System.out.println(b1);

        // indexOf

        int a = isim.indexOf("t");
        System.out.println(a);

        // replace
        String ism = isim.replace("a", "e"); // harfi degistirir
        System.out.println(ism);

    }
}