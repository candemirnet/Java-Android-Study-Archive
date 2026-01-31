package com.example.youtube_arraylist;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class ListelerVeMap extends AppCompatActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ArrayList<String> listeler;
        listeler = new ArrayList<>();
        String abc = "Seni siken";
        listeler.add("Ali");
        listeler.add("Veli");
        listeler.add("KirkDokuzElli");
        listeler.add(abc);

        // listeAdi.get metodu dizilerde oldugu gibi index degeri girilen kayidi getirir!
        System.out.println(listeler.get(0));
        System.out.println(listeler.get(3));

        // listeAdi.size metodu  listenin uzunlugunu getirir!
        System.out.println(listeler.size());


        ArrayList<Integer> sayilar;
        sayilar = new ArrayList<>();

        sayilar.add(1);
        sayilar.add(2);
        sayilar.add(3);
        sayilar.add(4);
        // listeAdi.addAll(Arrays.asList((eklenecekDizi)) metodu hazir bir dizideki elemanlari ArrayListe eklemeye yarar!
        Integer[] sayilarim = {10,2,24,12,56,77};
        sayilar.addAll(Arrays.asList(sayilarim));

        System.out.println(sayilar.get(5));
        System.out.println("+++++++++++++++++++++++++++++++");
        System.out.println("+++++++++++++++++++++++++++++++");
        System.out.println("+++++++++++++++++++++++++++++++");

        // Listelerle For Dongusu!

        for(int i = 0; i < sayilar.size(); i++){
            System.out.println(sayilar.get(i));
        }

        System.out.println("+++++++++++++++++++++++++++++++");
        System.out.println("+++++++++++++++++++++++++++++++");
        System.out.println("+++++++++++++++++++++++++++++++");

        //While dongusu ile
        int s = 0;
        while(s < sayilar.size()){
            System.out.println(sayilar.get(s));
            s++;
        }
        System.out.println("+++++++++++++++++++++++++++++++");
        System.out.println("+++++++++++++++++++++++++++++++");
        System.out.println("+++++++++++++++++++++++++++++++");

        //For  Each dongusu
        for(int integer: sayilar){
            System.out.println(integer);
        }
        System.out.println("+++++++++++++++++++++++++++++++");
        System.out.println("+++++++++++++++++++++++++++++++");
        System.out.println("+++++++++++++++++++++++++++++++");
        // YENI

        ArrayList<String> kullanicilar;
        kullanicilar = new ArrayList<>();
        kullanicilar.add("Kullanici1");
        kullanicilar.add("Kullanici2");
        kullanicilar.add("Kullanici3");
        kullanicilar.add("Kullanici4");
        kullanicilar.add("Kullanici5");
        //ListeAdi.contains metodu Listede bu eleman var mi yok mu onu kontrol eder boolean bir degiskene atanmalidir.
        boolean result = kullanicilar.contains("Kullanici1");
        if(result){
            System.out.println("Kullanici Mevcut");
        }else{
            System.out.println("Kullanici Mevcut degil!");
        }
        // ListeAdi.indexOf metodu Listede aranan elamanin index degerini getirir.
        int r =kullanicilar.indexOf("Kullanici1");
        System.out.println(r);

        // STACK

        Stack<Integer> notlar = new Stack<>();

        notlar.push(90);
        notlar.push(80);
        notlar.push(70);
        notlar.push(60);
        notlar.add(50);
        int i = 0;
        for(Integer stack : notlar){
            System.out.println( (i + 1) + ". Index:  "  +  stack);
            i+=1;
        }
        notlar.pop(); // Son elamani silmeye yarar!
        System.out.println("==========================");
        for(Integer stack : notlar){
            System.out.println( (i + 1) + ". Index:  "  +  stack);
            i+=1;
        }


        ///// HASHMAP
        System.out.println("Hash Map Basliyor");
        // Hashmap Key ve Value Degerlerini alir
        HashMap<Integer,String> meyveler = new HashMap<>();

        meyveler.put(1,"Muz");
        meyveler.put(2,"Kiraz");
        meyveler.put(3,"Elma");
        meyveler.put(4,"Erik");

        System.out.println(meyveler.get(1));// get metodu key degerini ister


        for(Map.Entry meyve: meyveler.entrySet()){
            System.out.println(meyve.getKey() + " = " + meyve.getValue());
        }

        boolean b = meyveler.containsKey(2);// Arama metodu
        System.out.println(b);



        


    }
}
