package com.bilalcandemir.circularprogressindcator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextView progressText;
    private CircularProgressIndicator circularProgressIndicator;
    private TextInputEditText progressEditText;
    private AppCompatButton sayfaEkleButton, intentButon;
    private int maxNumberofPage = 300;
    private int readedPage = 0;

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

        initUI();

        sayfaEkleButton.setOnClickListener(v -> {

            int n = Integer.parseInt(progressEditText.getText().toString());
            if( n > maxNumberofPage){

                Toast.makeText(MainActivity.this, "Girdiginiz sayfa sayisi, kitabin sayfa sayisindan buyuk!", Toast.LENGTH_SHORT).show();
                return;
            }



            if(!progressEditText.getText().toString().isEmpty()){

                readedPage += n;
                if(readedPage <= maxNumberofPage){
                    Toast.makeText(MainActivity.this, "Kalan Sayfa: " + (maxNumberofPage - readedPage), Toast.LENGTH_SHORT).show();
                    updateProgress();
                }else{
                    Toast.makeText(MainActivity.this, "Kitabi Bitirmis gorunuyorsunuz, tebrikler!", Toast.LENGTH_SHORT).show();
                }
            }else{
                Toast.makeText(MainActivity.this, "Alanlari Doldur!", Toast.LENGTH_SHORT).show();
            }
        });
        intentButon.setOnClickListener(v ->{

            Intent intent = new Intent(MainActivity.this, TabLayoutExampleActivity.class);
            startActivity(intent);
            Toast.makeText(MainActivity.this, "Basildi", Toast.LENGTH_SHORT).show();

        });
    }

    private void initUI(){

        progressText =findViewById(R.id.proressText);
        circularProgressIndicator = findViewById(R.id.bookProgress);
        progressEditText = findViewById(R.id.et_progress);
        sayfaEkleButton = findViewById(R.id.btnAddPage);
        circularProgressIndicator.setMax(maxNumberofPage);
        intentButon = findViewById(R.id.btnGoToTabLayout);
    }

    private void updateProgress(){

        circularProgressIndicator.setProgress(readedPage, true);
        int percent = (readedPage * 100 ) / maxNumberofPage;
        progressText.setText(percent + "%");

    }
}