package com.example.youtube_imageview;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private ImageView imgTest;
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


        imgTest = findViewById(R.id.imageViewTest);

        // background rengini degistirdik
        imgTest.setBackgroundColor(Color.BLACK);

        // setBackgroundResource ile arka plan resmini kodlarla resim ekledik
        imgTest.setBackgroundResource(R.drawable.jerrylogo);

        // setImageBitmap kuillanarak arkaplan resmini degistirdik
        // kullanilacak resim bitmap turune cevrilir
        Bitmap bitmap = BitmapFactory.decodeResource(getApplicationContext().getResources(), R.drawable.tomlogo);
        imgTest.setImageBitmap(bitmap);// cevrildikten sonra degistirme kodunun icine atilir!

        


    }
}