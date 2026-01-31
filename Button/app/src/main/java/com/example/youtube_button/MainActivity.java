package com.example.youtube_button;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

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
        // Cogu ozelliği textviev ile aynıdır.
        // Button içeriği değiştirme
        Button button1 = findViewById(R.id.button);
        TextView textView = findViewById(R.id.txtView);
        button1.setText("Deneme");

        //Renk değiştirme

        button1.setTextColor(Color.BLUE);
        button1.setBackgroundColor(Color.BLACK);

        //İçeriğine Ulaşma
        System.out.println(button1.getText().toString());

        //Görünürlük
        button1.setVisibility(View.VISIBLE);
        // button1.setVisibility(View.INVISIBLE); GORUNMEZ YAPAR


        // Yazı boyutu
        button1.setTextSize(30);

        //Butona tıkladığında ne yapılacağını kodladığımız yer
        //       set.OnClickListener
        // Ayrica textView icinde eklenebilir
        // Ustune tiklanabilen herseye eklenebilir!!!!!!!!!!!!!!
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                textView.setText(String.valueOf(15 + 2));// İnteger degeri String bir ifadeye dönüştüdük!

            }
        });

        // Basılı tutulduğunda ne yapılacaksa kodlagımız yer
        // set.OnLongClickListener

        button1.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                textView.setBackgroundColor(Color.CYAN);
                return true;
            }
        });

        // Button enabled Özelliğini Değiştirme

        //button1.setEnabled(false); Tiklanmiyor
        button1.setEnabled(true);



    }

    // Onclick Metodunu farkli kullanimi

    public void btnClick(View v){
        // Yapilacak kodlar buraya yazilir
    }
}