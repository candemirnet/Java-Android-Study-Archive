package com.bilalcandemir.kisileruygulamasi.di;

import android.content.Context;

import com.bilalcandemir.kisileruygulamasi.data.repo.KisilerDaoRepository;
import com.bilalcandemir.kisileruygulamasi.room.KisilerDao;
import com.bilalcandemir.kisileruygulamasi.room.Veritabani;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public class AppModule {

    @Provides
    @Singleton
    public KisilerDaoRepository provideKisilerDaoRepository(KisilerDao dao){
        return new KisilerDaoRepository(dao);
    }

    @Provides
    @Singleton
    public KisilerDao provideKisilerDao(@ApplicationContext Context context){
        Veritabani vt = Veritabani.databaseConnect(context);

        return vt.getKisilerDao();
    }
}
