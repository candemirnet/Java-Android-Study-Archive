package com.example.uyarimesaji_storingdata;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editText;
    TextView textView;
    SharedPreferences sharedPreferences;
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
        editText = findViewById(R.id.editTextText);
        textView = findViewById(R.id.textView);
        sharedPreferences = this.getSharedPreferences("com.example.uyarimesaji_storingdata", Context.MODE_PRIVATE);
        int storedData = sharedPreferences.getInt("storedData",0);
        if(storedData==0){
            textView.setText("Your Age: ");
        }else{
            textView.setText("Your Age: " + storedData);
        }
    }

    public void save(View view){
        AlertDialog.Builder alert = new AlertDialog.Builder(MainActivity.this);
        alert.setTitle("Save");
        alert.setMessage("Are You Sure?");
        alert.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if(!editText.getText().toString().matches("")) {
                    int userAge = Integer.parseInt(editText.getText().toString());
                    sharedPreferences.edit().putInt("storedData", userAge).apply();
                    textView.setText("Your Age: " + userAge);
                }
                Toast.makeText(MainActivity.this, "Saved", Toast.LENGTH_LONG).show();
            }
        });
        alert.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(MainActivity.this, "Not Saved", Toast.LENGTH_LONG).show();
            }
        });
        alert.show();
    }

    public void delete(View view){
        AlertDialog.Builder alert = new AlertDialog.Builder(this);
        alert.setTitle("Save");
        alert.setMessage("Are you Sure?");
        alert.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                int storedData = sharedPreferences.getInt("storedData", 0);
                if(storedData!=0){
                    sharedPreferences.edit().remove("storedData").apply();
                    textView.setText("Your Age: ");
                    Toast.makeText(MainActivity.this, "Data is removed", Toast.LENGTH_LONG).show();
                }
            }
        });
        alert.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(MainActivity.this, "Transaction canceled", Toast.LENGTH_LONG).show();
            }
        });
        alert.show();

    }
}