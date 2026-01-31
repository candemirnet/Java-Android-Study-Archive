package com.example.atil_retrofit_kripto_para.view;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.atil_retrofit_kripto_para.R;
import com.example.atil_retrofit_kripto_para.adapter.RecyclerViewAdapter;
import com.example.atil_retrofit_kripto_para.model.CryptoData;
import com.example.atil_retrofit_kripto_para.model.CryptoResponse;
import com.example.atil_retrofit_kripto_para.service.CryptoAPI;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.ArrayList;
import java.util.List;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    ArrayList<CryptoData> cryptoDatas;
    private String BASE_URL = "https://pro-api.coinmarketcap.com/v1/";

    Retrofit retrofit;

    RecyclerView recyclerView;
    RecyclerViewAdapter adapter;
    CompositeDisposable compositeDisposable;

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


        // https://pro-api.coinmarketcap.com/v1/cryptocurrency/listings/latest


        //?CMC_PRO_API_KEY=

        //https://pro-api.coinmarketcap.com/v1/cryptocurrency/listings/latest?CMC_PRO_API_KEY=


        //RecyclerView

        recyclerView = findViewById(R.id.recyclerView);



        //Retrofit % JSON
        Gson gson = new GsonBuilder().setLenient().create();

        retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();


        loadData();



        
    }

    private void loadData(){

        final CryptoAPI cryptoAPI = retrofit.create(CryptoAPI.class);

        cryptoAPI.getData().enqueue(new Callback<CryptoResponse>() {
            @Override
            public void onResponse(Call<CryptoResponse> call, Response<CryptoResponse> response) {

                if(response.isSuccessful() && response.body() != null){
                    List<CryptoData> responsList = response.body().getData();
                    cryptoDatas = new ArrayList<>(responsList);

                    //RecyclerView

                    recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this));
                    adapter = new RecyclerViewAdapter(cryptoDatas);
                    recyclerView.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<CryptoResponse> call, Throwable t) {
                Log.e("API", "İstek başarısız: " + t.getMessage());
            }
        });
        
    }





}