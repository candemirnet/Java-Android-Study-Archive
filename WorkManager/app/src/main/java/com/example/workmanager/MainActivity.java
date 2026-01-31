package com.example.workmanager;

import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.work.Constraints;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;

import com.example.workmanager.databinding.ActivityMainBinding;

import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.btnYap.setOnClickListener(v ->{

            /*
            Constraints calismaKosulu = new Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.CONNECTED)
                    .build(); // Internet baglanti kosulu

            WorkRequest istek = new OneTimeWorkRequest.Builder
                    (MyWorker.class)
                    .setInitialDelay(10, TimeUnit.SECONDS)
                    .setConstraints(calismaKosulu)
                    .build();
             */


            WorkRequest tekrarliIstek = new PeriodicWorkRequest.Builder(MyWorker.class, 15, TimeUnit.MINUTES).build();

            WorkManager.getInstance(this).enqueue(tekrarliIstek);

            WorkManager.getInstance(this).getWorkInfoByIdLiveData(tekrarliIstek.getId())
                    .observe(this,workInfo ->{

                        String durum = workInfo.getState().name();
                        Log.e("Arka Plan Islem Durumu", durum);

                    });

        });
    }
}