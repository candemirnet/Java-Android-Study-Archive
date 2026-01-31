package com.bilalcandemir.kisileruygulamasi.viewModel;

import android.util.Log;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.bilalcandemir.kisileruygulamasi.data.entity.Kisiler;
import com.bilalcandemir.kisileruygulamasi.data.repo.KisilerDaoRepository;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class AnasayfaViewModel extends ViewModel {


    private KisilerDaoRepository repository;
    public MutableLiveData<List<Kisiler>> kisilerListesi = new MutableLiveData<>();

    @Inject
    public AnasayfaViewModel(KisilerDaoRepository repository){
        this.repository = repository;
        kisileriGetir();
        kisilerListesi = repository.kisileriGetir();
    }



    public void ara(String kelime){
        repository.ara(kelime);
    }

    public void kisiSil(int kisi_id){
        repository.kisiSil(kisi_id);
    }

    public void kisileriGetir(){
        repository.tumKisileriAl();
    }
}
