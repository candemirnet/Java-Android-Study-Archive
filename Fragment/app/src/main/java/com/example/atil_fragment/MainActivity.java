package com.example.atil_fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    FirstFragment firstFragment;
    FragmentManager manager;
    SecondFragment secondFragment;
    Button fragment3Button;

    ThirdFragment thirdFragment;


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

        manager = getSupportFragmentManager();
        fragment3Button = findViewById(R.id.fragment3Button);
        buttonListener();


    }

    public void goToFirst(View view){
        firstFragment = new FirstFragment();
        FragmentTransaction transaction;
        transaction = manager.beginTransaction();
        transaction.replace(R.id.frameLayout, firstFragment)
                .commit();
    }

    public void goToSecond(View view){
        FragmentTransaction transaction;
        transaction = manager.beginTransaction();
        secondFragment = new SecondFragment();
        transaction.replace(R.id.frameLayout, secondFragment)
                .commit();

    }

    public void buttonListener(){

        fragment3Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                FragmentTransaction transaction = manager.beginTransaction();
                thirdFragment = new ThirdFragment();
                transaction.replace(R.id.frameLayout, thirdFragment)
                        .commit();
            }
        });

    }


}