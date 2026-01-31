package com.example.youtubebenimkitaplistem;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddBookActivity extends AppCompatActivity {

    private EditText editTextKitapIsmi, editTextKitapYazar, editTextKitapOzet;
    private ImageView imgKitapResim;
    private String kitapIsmi, kitapYazar, kitapOzet;
    private int imgIzinAlmaKodu = 0, imgIzinVerildiKodu = 1 ;

    private void init(){
        editTextKitapIsmi = findViewById(R.id.add_book_activity_editTextBookName);
        editTextKitapOzet = findViewById(R.id.add_book_activity_editTextBookSummary);
        editTextKitapYazar = findViewById(R.id.add_book_activity_editTextBookAuthor);
        imgKitapResim = findViewById(R.id.add_book_activity_imageViewBookImage);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();

    }


    public void kitapKaydet(View v){
        kitapIsmi = editTextKitapIsmi.getText().toString();
        kitapYazar = editTextKitapYazar.getText().toString();
        kitapOzet = editTextKitapOzet.getText().toString();

        if(!TextUtils.isEmpty(kitapIsmi)){
            if(!TextUtils.isEmpty(kitapYazar)){
                if(!TextUtils.isEmpty(kitapOzet)){
                    // Kaydet


                }else{
                    showToast("Kitap Ozeti Bos Olamaz!");
                }
            }else{
                showToast("Kitap Yazari Bos Olamaz!");
            }
        }else{
            showToast("Kitap Ismi Bos Olamaz!");
        }
    }

    public void showToast(String message){
        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
    }

    public void resimSec(View v){
        if(ContextCompat.checkSelfPermission(this,Manifest.permission.READ_EXTARNAL_STORAGE) != PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.READ_EXTARNAL_STORAGE}, imgIzinAlmaKodu);
        }else{
            Intent resimiAl = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(resimiAl, imgIzinVerildiKodu);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults, int deviceId) {
        if(requestCode == imgIzinAlmaKodu){
            if(grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                Intent resimiAl = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                startActivityForResult(resimiAl, imgIzinVerildiKodu);
            }
        }

        super.onRequestPermissionsResult(requestCode, permissions, grantResults, deviceId);
    }
}