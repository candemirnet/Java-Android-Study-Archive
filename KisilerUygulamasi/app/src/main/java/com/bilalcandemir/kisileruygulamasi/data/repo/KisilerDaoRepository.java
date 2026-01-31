package com.bilalcandemir.kisileruygulamasi.data.repo;

import android.util.Log;
import android.widget.Toast;

import androidx.lifecycle.MutableLiveData;

import com.bilalcandemir.kisileruygulamasi.data.entity.Kisiler;
import com.bilalcandemir.kisileruygulamasi.room.KisilerDao;

import org.reactivestreams.Subscription;

import java.util.ArrayList;
import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.CompletableObserver;
import io.reactivex.rxjava3.core.FlowableSubscriber;
import io.reactivex.rxjava3.core.SingleObserver;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class KisilerDaoRepository {

    private MutableLiveData<List<Kisiler>> kisilerListesi;
    private KisilerDao dao;

    public KisilerDaoRepository(KisilerDao dao) {
        this.dao = dao;
        kisilerListesi = new MutableLiveData<>();
    }

    public void kisiKayit(String kisi_ad, String kisi_tel){


        if(!kisi_ad.isEmpty() || !kisi_tel.isEmpty()){
            Kisiler k = new Kisiler(0, kisi_ad, kisi_tel);
            dao.kisiEkle(k)
                    .subscribeOn(Schedulers.io())
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribe(new CompletableObserver() {
                @Override
                public void onSubscribe(@NonNull Disposable d) {

                }

                @Override
                public void onComplete() {

                }

                @Override
                public void onError(@NonNull Throwable e) {

                }
            });
        }


    }

    public void kisiGuncelle(int id, String kisiAd, String kisiTel){

        if(!kisiAd.isEmpty() || !kisiTel.isEmpty()){
            Kisiler k = new Kisiler(id, kisiAd, kisiTel);
            dao.kisiGuncelle(k)
                    .subscribeOn(Schedulers.io())
                    .observeOn(AndroidSchedulers.mainThread())
                    .subscribe(new CompletableObserver() {
                        @Override
                        public void onSubscribe(@NonNull Disposable d) {

                        }

                        @Override
                        public void onComplete() {

                        }

                        @Override
                        public void onError(@NonNull Throwable e) {

                        }
                    });
        }


    }

    public void ara(String kelime){
        dao.kisiAra(kelime).subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new SingleObserver<List<Kisiler>>() {
                    @Override
                    public void onSubscribe(@NonNull Disposable d) {

                    }

                    @Override
                    public void onSuccess(@NonNull List<Kisiler> kisilerList) {
                        kisilerListesi.setValue(kisilerList);
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {

                    }
                });
    }

    public void kisiSil(int kisi_id){
        Kisiler silinenKisi = new Kisiler(kisi_id, "", "");
        dao.kisiSil(silinenKisi).subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new CompletableObserver() {
                    @Override
                    public void onSubscribe(@NonNull Disposable d) {

                    }

                    @Override
                    public void onComplete() {
                        tumKisileriAl();
                    }

                    @Override
                    public void onError(@NonNull Throwable e) {

                    }
                });
    }

    public void tumKisileriAl(){
        dao.tumKisileriGetir().subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread()).subscribe(new FlowableSubscriber<List<Kisiler>>() {
                    @Override
                    public void onSubscribe(@NonNull Subscription s) {
                        s.request(Long.MAX_VALUE);
                    }

                    @Override
                    public void onNext(List<Kisiler> kisilerList) {
                        kisilerListesi.setValue(kisilerList);
                    }

                    @Override
                    public void onError(Throwable t) {

                    }

                    @Override
                    public void onComplete() {

                    }
                });


    }

    public MutableLiveData<List<Kisiler>> kisileriGetir(){
        return kisilerListesi;
    }
}
