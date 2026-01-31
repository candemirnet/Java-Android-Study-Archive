package com.example.youtubesqllitekullanimi;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        try {
            database = this.openOrCreateDatabase("Okul", MODE_PRIVATE, null);
            database.execSQL("CREATE TABLE IF NOT EXISTS Ogrenciler (ad VARCHAR, soyad VARCHAR, ogrenciNo INT)");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sqliteBtnClick(View view) {
        if (view.getId() == R.id.btnEkle) {
            try {
                database.execSQL("INSERT INTO Ogrenciler(ad,soyad,ogrenciNo) VALUES ('Ayse', 'Ilkin', 100)");
                getData();
                Toast.makeText(getApplicationContext(), "Kayit Basariyla Kaydedildi!", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (view.getId() == R.id.btnGuncelle) {

            try {
                database.execSQL("UPDATE Ogrenciler SET ogrenci_no =717 WHERE ad='Mehmet' AND soyad ='Cengiz'");
                getData();
                Toast.makeText(getApplicationContext(), "kayit Guncellendi", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (view.getId() == R.id.btnSil) {
            try {
                database.execSQL("DELETE FROM Ogrenciler WHERE soyad = 'Kara'");
                getData();
                Toast.makeText(getApplicationContext(), "Kayit Silindi", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            try {
                database.execSQL("DROP TABLE Ogrenciler");
                getData();
                Toast.makeText(getApplicationContext(), "Tablo Silindi", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void getData() {
        Cursor cursor = database.rawQuery("SELECT * FROM Ogrenciler", null);
        int adIndex = cursor.getColumnIndex("ad");
        int soyadIndex = cursor.getColumnIndex("soyad");
        int ogrenciNoIndex = cursor.getColumnIndex("ogrenciNo");

        while (cursor.moveToNext()) {
            System.out.println("Ad: " + cursor.getString(adIndex) + " Soyad: " + cursor.getString(soyadIndex) + " Ogrenci No: " + cursor.getInt(ogrenciNoIndex));
        }

        cursor.close();
    }
}