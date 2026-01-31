package com.example.detaileddesignrecyclerview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerAdapter recyclerAdapter;
    private RecyclerView recyclerView;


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

        recyclerView = findViewById(R.id.recyclerView);

        StaggeredGridLayoutManager layoutManager = new StaggeredGridLayoutManager(2,StaggeredGridLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);


        Movie django = new Movie("Django", "14.80", R.drawable.django);
        Movie inception = new Movie("Inception", "14.80", R.drawable.inception);
        Movie interstaller = new Movie("Interstaller", "14.80", R.drawable.interstaller);
        Movie pianist = new Movie("The Pianist", "14.80", R.drawable.pianist);
        Movie anadoluda = new Movie("Bir Zamanlar Anadoluda", "14.80", R.drawable.anadoluda);

        ArrayList<Movie> movies = new ArrayList<>();
        movies.add(django);
        movies.add(inception);
        movies.add(interstaller);
        movies.add(pianist);
        movies.add(anadoluda);
        movies.add(django);
        movies.add(inception);
        movies.add(interstaller);
        movies.add(pianist);
        movies.add(anadoluda);
        movies.add(django);
        movies.add(inception);
        movies.add(interstaller);
        movies.add(pianist);
        movies.add(anadoluda);
        RecyclerAdapter adapter = new RecyclerAdapter(this,movies);
        recyclerView.setAdapter(adapter);
    }
}