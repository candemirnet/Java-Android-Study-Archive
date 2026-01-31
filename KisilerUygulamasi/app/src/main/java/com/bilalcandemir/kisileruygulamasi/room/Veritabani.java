package com.bilalcandemir.kisileruygulamasi.room;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.bilalcandemir.kisileruygulamasi.data.entity.Kisiler;

@Database(entities = {Kisiler.class}, version = 1)
public abstract class Veritabani extends RoomDatabase {

    public abstract KisilerDao getKisilerDao();
    private static Veritabani INSTANCE;

    public static Veritabani databaseConnect(Context context){

        synchronized (Veritabani.class){
            if(INSTANCE == null){
                INSTANCE = Room.databaseBuilder(context.getApplicationContext(), Veritabani.class , "kisiler.sqlite")
                        .createFromAsset("kisiler.sqlite").build();
            }
        }



        return INSTANCE;

    }



}
