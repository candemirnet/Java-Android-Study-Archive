package com.example.kasimadalan_navigationcomponent;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;


public class AnasayfaFragment extends Fragment {
    private Button buttonBasla;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View tasarim = inflater.inflate(R.layout.fragment_anasayfa, container, false);
        buttonBasla = tasarim.findViewById(R.id.buttonBasla);

        buttonBasla.setOnClickListener(view -> {


            //Veri gonderme islemi
            //Veri gondermek icin veri gonderecegimiz sayfaya Arguments kisminda ne verisi gondereceksek eklenir
            //Bu ekleme islemi sonrasinda otomatik siniflar olusturulur
            //sinifIsmiDirections == gonderici sinifi otomatik olusturulur
            //aliciSinifIsmiArgs == alici sinif otomatik olusturulur ve boylelikle veri transferi yapabiliriz.
            Kisiler kisi = new Kisiler(1, "Mehmet");
            // Veri transferlerinde nesne de gonderilebilir. Gonderecegimiz nesne Seriable olmasina dikkat etmeliyiz.

            AnasayfaFragmentDirections.ActionAnasayfaFragmentToOyunEkraniFragment gecis = AnasayfaFragmentDirections.actionAnasayfaFragmentToOyunEkraniFragment(kisi);
            gecis.setAd("Can");
            gecis.setBoy(1.78f);
            gecis.setBekarMi(true);
            gecis.setYas(25);
            // Fragment icin butona basildiginda gecis islemi == veri transflerli

            Navigation.findNavController(view).navigate(gecis);

            /*
             Fragment icin butona basildiginda gecis islemi == Veri transfersiz

             Navigation.findNavController(view).navigate(R.id.action_anasayfaFragment_to_oyunEkraniFragment);

             */





        });

        return tasarim;
    }
}