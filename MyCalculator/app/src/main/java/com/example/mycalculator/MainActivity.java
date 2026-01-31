package com.example.mycalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText number1;
    EditText number2;
    TextView sonuc;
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

        number1=findViewById(R.id.editText1);
        number2=findViewById(R.id.editText2);
        sonuc = findViewById(R.id.textView);


    }


    public void toplama(View view){

        if(number1.getText().toString().matches("")|| number2.getText().toString().matches("")){
            sonuc.setText("Sayi Giriniz!");
        }else{
            int sayi1 = Integer.parseInt(number1.getText().toString());
            int sayi2 = Integer.parseInt(number2.getText().toString());
            int islem = sayi1 + sayi2;
            sonuc.setText("Sonuc: " + islem);
        }
    }
    public void cikarma(View view){

        if(number1.getText().toString().matches("") || number2.getText().toString().matches("")){
            sonuc.setText("Sayi Giriniz!");
        }else{
            int sayi1 = Integer.parseInt(number1.getText().toString());
            int sayi2 = Integer.parseInt(number2.getText().toString());
            int islem = sayi1 - sayi2;
            sonuc.setText("Sonuc: " + islem);
        }
    }
    public void carpma(View view){

        if(number1.getText().toString().matches("") || number2.getText().toString().matches("")){
            sonuc.setText("Sayi Giriniz!");
        }else{
            int sayi1 = Integer.parseInt(number1.getText().toString());
            int sayi2 = Integer.parseInt(number2.getText().toString());
            int islem = sayi1*sayi2;
            sonuc.setText("Sonuc: " + islem);
        }
    }
    public void bolme(View view){

        if(number1.getText().toString().matches("") || number2.getText().toString().matches("")){
            sonuc.setText("Sayi Giriniz!");
        }else{
            int sayi1 = Integer.parseInt(number1.getText().toString());
            int sayi2 = Integer.parseInt(number2.getText().toString());
            if(sayi2==0){
                sonuc.setText("Sayi 0`a bolunmez!");
            }else{
                int islem = sayi1/sayi2;
                sonuc.setText("Sonuc: " + islem);
            }
        }
    }
}