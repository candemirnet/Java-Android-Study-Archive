package com.bilalcandemir.kisileruygulamasi.viewModel;

import android.util.Log;

import androidx.lifecycle.ViewModel;

import com.bilalcandemir.kisileruygulamasi.data.repo.KisilerDaoRepository;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class KisiDetayViewModel extends ViewModel {

    private KisilerDaoRepository repository ;
    @Inject
    public KisiDetayViewModel(KisilerDaoRepository repository){
        this.repository = repository;
    }

    public void guncelle(int id, String kisiAd, String kisiTel){

        repository.kisiGuncelle(id, kisiAd,kisiTel);

    }
}
