package com.example.youtube_listview;

import android.graphics.Bitmap;

public class Sehir {
    private String aciklama, isim;
    private Bitmap Resim;

    public Sehir(String aciklama, Bitmap resim, String isim) {
        this.aciklama = aciklama;
        Resim = resim;
        this.isim = isim;
    }

    public Bitmap getResim() {
        return Resim;
    }

    public void setResim(Bitmap resim) {
        Resim = resim;
    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }
}
