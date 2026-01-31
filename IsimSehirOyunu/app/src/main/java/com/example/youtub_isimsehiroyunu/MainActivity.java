package com.example.youtub_isimsehiroyunu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Intent intent;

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

    public void btnAnasayfaAyar(View v){
        //Aktivite Sayfalar Arasi Gecis(INTENT)

        if(v.getId() == R.id.btnNormalOyun){
            aktiviteGec("NormalOyun");
        }else if(v.getId() == R.id.btnSureliOyun){
            aktiviteGec("SureliOyun");
        }else{
            cikisYap();
        }


    }

    private void aktiviteGec(String aktiviteIsim){
        if(aktiviteIsim.equals("NormalOyun")){
            intent = new Intent(this, NormalOyunActivity.class);
        }else{
            intent = new Intent(this, SureliOyunActivity.class);
        }

        startActivity(intent);
    }

    private void cikisYap(){
        moveTaskToBack(true);
        android.os.Process.killProcess(android.os.Process.myPid());
        System.exit(0);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        cikisYap();
    }
}