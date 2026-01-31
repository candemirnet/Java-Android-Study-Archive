package com.bilalcandemir.animasyon;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private AppCompatButton makeAnimateButton;
    private Animation animasyonAlpha, animasyonScale, animasyonRotate, animasyonTranslate, animasyonTranslateEkran, animasyonDownToUp;
    private AppCompatButton animatedButtonAlpha, animatedButtonScale, animatedButtonRotate, animatedButtonTranslate, animatedButtonTranslateEkran;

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


        makeAnimateButton = findViewById(R.id.makeAnimateButton);
        animatedButtonAlpha = findViewById(R.id.animatedButtonAlpha);
        animatedButtonScale = findViewById(R.id.animatedButtonScale);
        animatedButtonRotate = findViewById(R.id.animatedButtonRotate);
        animatedButtonTranslate = findViewById(R.id.animatedButtonTranslate);
        animatedButtonTranslateEkran = findViewById(R.id.animatedButtonTranslateEkranBoyutu);

        animasyonDownToUp = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.downtoup);
        makeAnimateButton.setAnimation(animasyonDownToUp);

        makeAnimateButton.setOnClickListener(v ->{

            animasyonAlpha = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.alphaanim);
            animatedButtonAlpha.startAnimation(animasyonAlpha);

            animasyonScale = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.scaleanim);
            animatedButtonScale.startAnimation(animasyonScale);

            animasyonRotate = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.rotateanim);
            animatedButtonRotate.startAnimation(animasyonRotate);

            animasyonTranslate = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.translateanim);
            animatedButtonTranslate.startAnimation(animasyonTranslate);

            animasyonTranslateEkran = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.translateanim_ekran);
            animatedButtonTranslateEkran.startAnimation(animasyonTranslateEkran);

        });

    }
}