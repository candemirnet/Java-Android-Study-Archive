package com.bilalcandemir.kisileruygulamasi.viewModel;

import android.util.Log;

import androidx.lifecycle.ViewModel;

import com.bilalcandemir.kisileruygulamasi.data.repo.KisilerDaoRepository;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class KisiKayitViewModel extends ViewModel {

    private KisilerDaoRepository repository;

    @Inject
    public KisiKayitViewModel(KisilerDaoRepository repository){
        this.repository = repository;
    }

    public void kayit(String kisi_ad, String kisi_tel){
        repository.kisiKayit(kisi_ad, kisi_tel);
    }
}
