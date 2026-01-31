package com.example.spinner;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Spinner spinner;
    private Button button;

    private ArrayList<String> ulkeler = new ArrayList<>();
    private ArrayAdapter<String> veriAdapter;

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

        button = findViewById(R.id.buttonGoster);
        spinner = findViewById(R.id.spinner);

        ulkeler.add("Turkiye");
        ulkeler.add("Amerika");
        ulkeler.add("Almanya");
        ulkeler.add("Fransa");
        ulkeler.add("Kanada");
        ulkeler.add("Japonya");
        ulkeler.add("Portekiz");


        veriAdapter = new ArrayAdapter<String>(MainActivity.this
                ,android.R.layout.simple_list_item_1, android.R.id.text1, ulkeler);

        spinner.setAdapter(veriAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                Toast.makeText(MainActivity.this, "Bu veri kumesindeki " + (i + 1) + ". veri sudur: " + ulkeler.get(i), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        button.setOnClickListener(view ->{

            String ulkeIsim =  ulkeler.get(spinner.getSelectedItemPosition());
            Toast.makeText(MainActivity.this, "Ulke: " + ulkeIsim, Toast.LENGTH_SHORT).show();

        });

    }
}