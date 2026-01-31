package com.bilalcandemir.kisileruygulamasi.ui.fragment;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.bilalcandemir.kisileruygulamasi.R;
import com.bilalcandemir.kisileruygulamasi.databinding.FragmentKisiKayitBinding;
import com.bilalcandemir.kisileruygulamasi.viewModel.KisiKayitViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class KisiKayitFragment extends Fragment {


    private FragmentKisiKayitBinding tasarim;
    private KisiKayitViewModel viewModel;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        tasarim = DataBindingUtil.inflate(inflater,R.layout.fragment_kisi_kayit, container, false);
        tasarim.setKisiKayitFragment(this);
        tasarim.setKisiKayitToolbarBaslik("Kisi Kayit");

        tasarim.setButtonText("Kisi Kayit");


        return tasarim.getRoot();
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this).get(KisiKayitViewModel.class);
    }

    public void buttonKaydet(String kisiAd, String kisiTel){

        viewModel.kayit(kisiAd, kisiTel);

    }
}