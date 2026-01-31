package com.example.youtube_listview;


import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    private ListView mListView;
    private ArrayAdapter<String> adapter;
    private String [] sehierler = {"Ankara", "Adana", "Istanbul", "Izmir", "Bursa", "Bolu",
                                   "Gaziantep", "Aydin", "Van", "Mersin", "Kahramanmaras", "Batman",
                                    "Mardin", "Diyarbakir"};
    private Intent detailsIntent;
    private String[] sehirAciklama = {"Ankara basken", "Adana belali sehir", "Istanbul cok kalabalik", "Izmir bok kokuyor"};

    private int[] sehirlerResmi = {R.drawable.ankara, R.drawable.adana, R.drawable.istanbul,R.drawable.izmir};

    static public Sehir sehir;

    private Bitmap secilenSehir;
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


        mListView = findViewById(R.id.main_activity_listView);
        adapter = new ArrayAdapter<>(getApplicationContext(),android.R.layout.simple_list_item_1, sehierler);
        mListView.setAdapter(adapter);

        mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                detailsIntent = new Intent(MainActivity.this,DetailsActivity.class);
                secilenSehir = BitmapFactory.decodeResource(getApplicationContext().getResources(), sehirlerResmi[i]);
                sehir = new Sehir(sehirAciklama[i],secilenSehir, sehierler[i]);
                startActivity(detailsIntent);
            }
        });

    }
}