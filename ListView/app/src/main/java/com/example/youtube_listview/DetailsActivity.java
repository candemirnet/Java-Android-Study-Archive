package com.example.youtube_listview;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailsActivity extends AppCompatActivity {
    private TextView sehirIsmi, sehirAciklama;
    private ImageView sehirResmi;
    private Bitmap secilenSehir;
    private String sAciklama, sIsim;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sehirIsmi = findViewById(R.id.details_activity_textViewSehirIsmi);
        sehirAciklama = findViewById(R.id.details_activity_textViewDetail);
        sehirResmi = findViewById(R.id.details_activity_imageViewSehirResmi);


        sIsim = MainActivity.sehir.getIsim();
        sAciklama = MainActivity.sehir.getAciklama();
        secilenSehir = MainActivity.sehir.getResim();

        if(!TextUtils.isEmpty(sIsim) & !TextUtils.isEmpty(sAciklama)){
            sehirIsmi.setText(sIsim);
            sehirAciklama.setText(sAciklama);
            sehirResmi.setImageBitmap(secilenSehir);
        }
    }
}