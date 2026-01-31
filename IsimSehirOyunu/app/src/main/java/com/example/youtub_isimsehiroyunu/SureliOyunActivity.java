package com.example.youtub_isimsehiroyunu;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class SureliOyunActivity extends AppCompatActivity {
    private String[] iller = {
            "Ankara","Adana","Adıyaman","Afyonkarahisar","Ağrı",
            "Aksaray", "Amasya", "Antalya", "Ardahan", "Artvin",
            "Aydın", "Balıkesir", "Bartın", "Batman", "Bayburt",
            "Bilecik", "Bingöl", "Bitlis", "Bolu","Burdur","Bursa",
            "Çanakkale", "Çankırı", "Çorum", "Denizli", "Diyarbakır",
            "Düzce", "Edirne","Elazığ", "Erzincan", "Erzurum", "Eskişehir",
            "Gaziantep","Giresun","Gümüşhane", "Hakkâri", "Hatay", "Iğdır",
            "Isparta", "İstanbul", "İzmir", "Kahramanmaraş", "Karabük","Karaman",
            "Kars", "Kastamonu", "Kayseri", "Kırıkkale", "Kırklareli", "Kırşehir",
            "Kilis", "Kocaeli", "Konya", "Kütahya", "Malatya", "Manisa","Mardin",
            "Mersin", "Muğla", "Muş", "Nevşehir", "Niğde", "Ordu", "Osmaniye", "Rize",
            "Sakarya", "Samsun", "Siirt", "Sinop", "Sivas", "Şanlıurfa", "Şırnak",
            "Tekirdağ", "Tokat", "Trabzon", "Tunceli", "Uşak","Van", "Yalova",
            "Yozgat", "Zonguldak"

    };
    private TextView txtBilgi,txtILHarf, txtToplamPuan, txtSure;
    private EditText editTextTahmin;
    private Random rndIl, rndHarf;
    private int rndIlNumber, rndNumberHarf, toplamSure = 180000;
    private String gelenIl, ilBoyutu, editTxtGelenTahmin;
    private ArrayList<Character> ilHarfleri;
    private int baslangicHarfSayisi;
    private float maximumPuan= 100.0f, azaltilacakPuan, toplamPuan=0, bolumToplamPuan;
    private Button btnHarfAlSureli, btnTahminSureli, btnTekrarOynat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sureli_oyun);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextTahmin = findViewById(R.id.editTxtTahminSureli);
        txtBilgi = findViewById(R.id.txtBilgiSureli);
        txtILHarf = findViewById(R.id.txtiLHarfSureli);
        txtToplamPuan= (TextView) findViewById(R.id.txtToplamPuanSureli);
        txtSure = findViewById(R.id.txtSure);
        btnTahminSureli = findViewById(R.id.btnTahminSureli);
        btnHarfAlSureli = findViewById(R.id.btnHarfAlSureli);
        btnTekrarOynat = findViewById(R.id.btnTekrarOynat);
        btnTekrarOynat.setVisibility(View.INVISIBLE);
        new CountDownTimer(toplamSure, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                txtSure.setText((millisUntilFinished / 60000) + " : " + ((millisUntilFinished % 60000) / 1000));

            }

            @Override
            public void onFinish() {
                txtSure.setText("0:00");
                btnTahminSureli.setEnabled(false);
                btnHarfAlSureli.setEnabled(false);
                editTextTahmin.setEnabled(false);
                btnTekrarOynat.setVisibility(View.VISIBLE);
                Toast.makeText(getApplicationContext(), "Oyun Bitti Tekrar oynamak icin butona basiniz", Toast.LENGTH_SHORT).show();
            }
        }.start();

        rndHarf = new Random();

        randomDegerleriBelirle();


    }

    public void btnHarfAlSureli(View v){
        if(ilHarfleri.size()>0){

            randomHarfAl();
            toplamPuan-=azaltilacakPuan;
            Toast.makeText(getApplicationContext(), "Kalan Puan: " + toplamPuan, Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(getApplicationContext(), "Harf Bitti", Toast.LENGTH_SHORT).show();
        }
    }

    public void btnTahminEtSureli(View v){
        editTxtGelenTahmin = editTextTahmin.getText().toString().toLowerCase();

        if(!TextUtils.isEmpty(editTxtGelenTahmin)){
            if(editTxtGelenTahmin.equals(gelenIl.toLowerCase())){
                System.out.println("Dogru Tahminde Bulundunuz");
                txtILHarf.setText(gelenIl);
                bolumToplamPuan+= toplamPuan;
                Toast.makeText(getApplicationContext(), "Tebrikler Dogru Tahmin", Toast.LENGTH_SHORT).show();
                txtToplamPuan.setText("Toplam Bolum Puani: " + bolumToplamPuan);

                randomDegerleriBelirle();
                editTextTahmin.setText("");

                System.out.println("Toplam Bolum Puani =" + bolumToplamPuan);
            }else{
                Toast.makeText(getApplicationContext(), "Yanlis Tahmin", Toast.LENGTH_SHORT).show();
            }
        }else {
            Toast.makeText(getApplicationContext(), "Tahmin Degeri Bos Olamaz!", Toast.LENGTH_SHORT).show();;
        }
    }

    public void btnTekrarOyna(View view){
        Intent intentTekrar = new Intent(this, SureliOyunActivity.class);
        finish();
        startActivity(intentTekrar);
    }

    public void randomDegerleriBelirle(){
        ilBoyutu = "";
        rndIl = new Random();
        rndIlNumber = rndIl.nextInt(iller.length)+ 1;

        gelenIl = iller[rndIlNumber];
        System.out.println(gelenIl);
        txtBilgi.setText(gelenIl.length() + " Harfli Ilimiz");

        if(gelenIl.length()>=5 && gelenIl.length()<=7){
            baslangicHarfSayisi =1;
        } else if (gelenIl.length()>=8 && gelenIl.length() <10) {
            baslangicHarfSayisi =2;
        }else if(gelenIl.length()>=10){
            baslangicHarfSayisi = 3;
        }else{
            baslangicHarfSayisi= 0;
        }

        for(int i = 0; i < gelenIl.length(); i++ ){
            if(i < gelenIl.length() -1 ){
                ilBoyutu += "_ ";
            }else{
                ilBoyutu += "_";
            }

        }
        txtILHarf.setText(ilBoyutu);

        ilHarfleri = new ArrayList<>();

        for(char c: gelenIl.toCharArray()){
            ilHarfleri.add(c);
        }

        for(int c =0; c<baslangicHarfSayisi; c++){
            randomHarfAl();
        }

        azaltilacakPuan = maximumPuan / ilHarfleri.size();
        toplamPuan = maximumPuan;
    }

    private  void randomHarfAl() {
        if (ilHarfleri.size() > 0) {

            rndNumberHarf = rndHarf.nextInt(ilHarfleri.size());
            String[] txtHarfler = txtILHarf.getText().toString().split(" ");
            char[] gelenIlHarfler = gelenIl.toCharArray();

            for (int i = 0; i < gelenIl.length(); i++) {
                if (txtHarfler[i].equals("_") && gelenIlHarfler[i] == ilHarfleri.get(rndNumberHarf)) {
                    txtHarfler[i] = String.valueOf(ilHarfleri.get(rndNumberHarf));
                    ilBoyutu = "";

                    for (int j = 0; j < gelenIl.length(); j++) {
                        if (j == i) {
                            ilBoyutu += txtHarfler[j] + " ";
                        } else if (j < gelenIl.length() - 1) {
                            ilBoyutu += txtHarfler[j] + " ";
                        } else {
                            ilBoyutu += txtHarfler[j];
                        }
                    }
                    break;
                }
            }
            txtILHarf.setText(ilBoyutu);
            ilHarfleri.remove(rndNumberHarf);
        }
    }
}