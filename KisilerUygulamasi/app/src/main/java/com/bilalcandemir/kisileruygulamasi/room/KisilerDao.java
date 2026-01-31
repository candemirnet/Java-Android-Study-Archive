package com.bilalcandemir.kisileruygulamasi.room;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.bilalcandemir.kisileruygulamasi.data.entity.Kisiler;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Single;

@Dao
public interface KisilerDao {

    @Query("SELECT * FROM kisilerdb")
    Flowable<List<Kisiler>> tumKisileriGetir();

    @Query("SELECT * FROM kisilerdb WHERE kisi_ad like '%' || :aramaKelime ||'%'")
    Single<List<Kisiler>> kisiAra(String aramaKelime);

    @Delete
    Completable kisiSil(Kisiler kisi);

    @Insert
    Completable kisiEkle(Kisiler kisi);

    @Update
    Completable kisiGuncelle(Kisiler kisi);



}
