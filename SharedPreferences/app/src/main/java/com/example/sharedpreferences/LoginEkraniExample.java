package com.example.sharedpreferences;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputEditText;

public class LoginEkraniExample extends AppCompatActivity {

    private String userName, password;
    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;
    private TextInputEditText userNameEditText, passwordEditText;
    private MaterialButton button;
    

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_ekrani_example);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        userName = "Bilal06";
        password = "123456";

        userNameEditText = findViewById(R.id.userNameEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        button = findViewById(R.id.GirisYapButton);

        sharedPreferences = getSharedPreferences("bilgi", MODE_PRIVATE);
        editor = sharedPreferences.edit();

        button.setOnClickListener(view ->{

            String dataFromUserName = userNameEditText.getText().toString();
            String dataFromUserPassword = passwordEditText.getText().toString();

            if(dataFromUserName.equals(userName) && dataFromUserPassword.equals(password)){

                editor.putString("isim", userName);
                editor.commit();
                Intent intentToHomePage= new Intent(LoginEkraniExample.this, MainEkrani.class);
                startActivity(intentToHomePage);

            }else{
                Toast.makeText(LoginEkraniExample.this, "Yanlis Kullanici Adi veya Sifre", Toast.LENGTH_SHORT).show();
            }

        });



    }
}