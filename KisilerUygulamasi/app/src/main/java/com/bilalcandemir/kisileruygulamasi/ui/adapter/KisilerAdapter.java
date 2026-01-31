package com.bilalcandemir.kisileruygulamasi.ui.adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;

import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.bilalcandemir.kisileruygulamasi.R;
import com.bilalcandemir.kisileruygulamasi.data.entity.Kisiler;
import com.bilalcandemir.kisileruygulamasi.databinding.CardTasarimBinding;

import com.bilalcandemir.kisileruygulamasi.ui.fragment.AnasayfaFragmentDirections;
import com.bilalcandemir.kisileruygulamasi.viewModel.AnasayfaViewModel;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

public class KisilerAdapter extends RecyclerView.Adapter<KisilerAdapter.KisilerViewHolder>{


    private Context context;
    private List<Kisiler> kisilerList;
    private AnasayfaViewModel anasayfaViewModel;

    public KisilerAdapter(Context context, List<Kisiler> kisilerList, AnasayfaViewModel anasayfaViewModel) {
        this.context = context;
        this.kisilerList = kisilerList;
        this.anasayfaViewModel = anasayfaViewModel;
    }

    @NonNull
    @Override
    public KisilerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(context);
        CardTasarimBinding tasarim = DataBindingUtil.inflate(layoutInflater, R.layout.card_tasarim, parent, false);
        return new KisilerViewHolder(tasarim);
    }

    @Override
    public void onBindViewHolder(@NonNull KisilerViewHolder holder, int position) {
        Kisiler kisi = kisilerList.get(position);

        CardTasarimBinding t = holder.tasarim;

        t.setKisiNesnesi(kisi);

        t.imageViewSil.setOnClickListener(view -> {
            Snackbar.make(view, kisi.getKisi_ad() + " silinsin mi?", Snackbar.LENGTH_SHORT)
                    .setAction("Evet", v1 ->{
                        anasayfaViewModel.kisiSil(kisi.getKisi_id());
                    }).show();
        });

        t.satirCard.setOnClickListener(view ->{

            NavDirections ac =
                    AnasayfaFragmentDirections.kisiDetayGecis(kisi);
            Navigation.findNavController(view).navigate(ac);

        });
    }

    @Override
    public int getItemCount() {
        return kisilerList.size();
    }



    public class KisilerViewHolder extends RecyclerView.ViewHolder{

        private CardTasarimBinding tasarim;
        public KisilerViewHolder(CardTasarimBinding tasarim){
            super(tasarim.getRoot());
            this.tasarim = tasarim;
        }

    }
}
