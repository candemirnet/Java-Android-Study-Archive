package com.example.youtuberecylerview;

import java.util.ArrayList;

public class Hayvanlar {

    private String hayvanIsmi;
    private int hayvanYas, hayvanResim;

    public Hayvanlar(){

    }

    public Hayvanlar(String hayvanIsmi, int hayvanYas, int hayvanResim){
        this.hayvanIsmi = hayvanIsmi;
        this.hayvanYas = hayvanYas;
        this.hayvanResim = hayvanResim;
    }


    public String getHayvanIsmi() {
        return hayvanIsmi;
    }

    public void setHayvanIsmi(String hayvanIsmi) {
        this.hayvanIsmi = hayvanIsmi;
    }

    public int getHayvanResim() {
        return hayvanResim;
    }

    public void setHayvanResim(int hayvanResim) {
        this.hayvanResim = hayvanResim;
    }

    public int getHayvanYas() {
        return hayvanYas;
    }

    public void setHayvanYas(int hayvanYas) {
        this.hayvanYas = hayvanYas;
    }


    static public ArrayList<Hayvanlar> getData(){
        ArrayList<Hayvanlar> hayvanlarList= new ArrayList<Hayvanlar>();

        String[] hayvanlar = {"At", "Tavsan", "Kopek", "Kurt"};
        int[] yas= {8,12,3,7};
        int[] images ={R.drawable.at,R.drawable.tavsan, R.drawable.kopek, R.drawable.kurt};

        for(int i = 0; i<hayvanlar.length; i++ ){
            Hayvanlar hayvan = new Hayvanlar();
            hayvan.setHayvanIsmi(hayvanlar[i]);
            hayvan.setHayvanYas(yas[i]);
            hayvan.setHayvanResim(images[i]);

            hayvanlarList.add(hayvan);
        }

        return hayvanlarList;
    }
}
