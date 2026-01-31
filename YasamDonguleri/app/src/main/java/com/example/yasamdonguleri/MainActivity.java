package com.example.yasamdonguleri;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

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


    }

    @Override
    protected void onResume() {
        super.onResume();
        System.out.println("onResume Calisti");
    }

    @Override
    protected void onStart() {
        super.onStart();
        System.out.println("onStart Calisti");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        System.out.println("onDestroy Calisti");
    }

    @Override
    protected void onPause() {
        super.onPause();
        System.out.println("onPause calisti");
    }

    @Override
    protected void onStop() {
        super.onStop();
        System.out.println("onStop calisti");
    }

    public void ikinciAktivite(View v){
        Intent intent = new Intent(this, MainActivity2.class);
        startActivity(intent);
    }
}