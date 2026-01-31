package com.example.kasimadalan_navigationcomponent;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;


public class OyunEkraniFragment extends Fragment {

    private Button buttonBitir;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View tasarim = inflater.inflate(R.layout.fragment_oyun_ekrani, container, false);

        buttonBitir = tasarim.findViewById(R.id.buttonBitir);
        //Veri transferi tanimlandiktan sonra olusan otomatik sinifta gonderilerin verileri yakalama islemi
        OyunEkraniFragmentArgs bundle = OyunEkraniFragmentArgs.fromBundle(getArguments());
        //Gelen verileri degiskenlere atama islemleri
        String gelenAd = bundle.getAd();
        int gelenYas = bundle.getYas();
        float gelenBoy = bundle.getBoy();
        boolean gelenBekarMi = bundle.getBekarMi();
        Kisiler gelenkisi = bundle.getNesne();

        Log.e("Gelen Ad", gelenAd);
        Log.e("Gelen boy", String.valueOf(gelenBoy));
        Log.e("Gelen yas", String.valueOf(gelenYas));
        Log.e("Gelen Bekar mi", String.valueOf(gelenBekarMi));
        Log.e("Gelen Kisi No", String.valueOf(gelenkisi.getKisi_no()));
        Log.e("Gelen Kisi Adi", String.valueOf(gelenkisi.getKisi_ad()));


        buttonBitir.setOnClickListener(view ->{



            Navigation.findNavController(view).navigate(R.id.action_oyunEkraniFragment_to_sonucEkraniFragment);


        });

        return tasarim;
    }
}