package com.example.youtube_edittext;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        // Textview ile benzer ozellikleri vardir
        // Birkac farkli ozelligi vardir
        EditText editText = findViewById(R.id.editTextText);
        TextView textView = findViewById(R.id.textView);
        Button button = findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = editText.getText().toString();
                if(!TextUtils.isEmpty(message)){
                    textView.setText(editText.getText().toString());
                }else{
                    textView.setText("Girdiginiz ifade bos yarraaaaaaaaaaam");
                }


            }
        });


        // setText kullanimi
        editText.setText("Deneme Mesaji");

        // getText kullanimi
        System.out.println(editText.getText().toString());
        textView.setText(editText.getText().toString());

        // Hint icerik ve renk degistirme
        editText.setHint("DENEME!");
        editText.setHintTextColor(Color.GREEN);




    }
}