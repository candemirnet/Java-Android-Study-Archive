package com.bilalcandemir.movieapp;

import static android.content.ContentValues.TAG;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SearchView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bilalcandemir.movieapp.adapter.MovieAdapter;
import com.bilalcandemir.movieapp.api.ApiClient;
import com.bilalcandemir.movieapp.model.Category;
import com.bilalcandemir.movieapp.model.Movie;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MovieAdapter adapter;
    private Spinner spinner;

    private List<Category> categoryList;
    private ArrayAdapter<String> spinnerAdapter;
    private SearchView searchViewMovies;
    private String currentSearchQuery = "";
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
        initViews();
        setupRecyclerView();
        setupSpinner();
        setupSearchView();
        loadCategories();
        loadMovies();
    }

    private void initViews(){

        recyclerView = findViewById(R.id.recyclerViewMovies);
        spinner = findViewById(R.id.spinnerCategories);
        searchViewMovies = findViewById(R.id.searchViewMovies);
        categoryList = new ArrayList<>();
    }

    private void setupRecyclerView(){
        adapter = new MovieAdapter(this, movie -> {
            Intent intent = new Intent(MainActivity.this, MovieDetailActivity.class);
            intent.putExtra("movieId", movie.getId());
            startActivity(intent);
        });


        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void setupSearchView(){

        searchViewMovies.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {

                if(!TextUtils.isEmpty(query)){
                    currentSearchQuery = query;
                    searchMovies(query);
                    spinner.setSelection(0);
                }
                return true;
            }

            @Override
            public boolean onQueryTextChange(String s) {
                if(TextUtils.isEmpty(s)){
                    currentSearchQuery = "";
                    loadMovies();
                    return true;
                }
                return false;
            }
        });

        searchViewMovies.setOnCloseListener(new SearchView.OnCloseListener() {
            @Override
            public boolean onClose() {
                currentSearchQuery ="";
                loadMovies();
                return false;
            }
        });

    }

    private void searchMovies(String query){
        Call<List<Movie>> call = ApiClient.getInstance().getApiService().searchMovies(query);
        call.enqueue(new Callback<List<Movie>>() {
            @Override
            public void onResponse(Call<List<Movie>> call, Response<List<Movie>> response) {
                if(response.isSuccessful()){
                    List<Movie> movies = response.body();
                    if(movies != null){

                        adapter.setMovies(movies);
                        if(movies.isEmpty()){
                            Toast.makeText(MainActivity.this, "'" + query + "' için sonuç bulunamadı", Toast.LENGTH_SHORT).show();
                        }

                    }else{
                        Toast.makeText(MainActivity.this, "Arama başarısız!", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<List<Movie>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Bağlantı hatası", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupSpinner(){
        List<String> categoryNames = new ArrayList<>();
        categoryNames.add("Tumu");

        spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categoryNames);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(spinnerAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long l) {
                filterMovieByCategory(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private void loadCategories(){
        Call<List<Category>> call = ApiClient.getInstance().getApiService().getCategories();
        call.enqueue(new Callback<List<Category>>() {
            @Override
            public void onResponse(Call<List<Category>> call, Response<List<Category>> response) {
                if (response.isSuccessful()){
                    List<Category> list = response.body();
                    if(list != null){
                        categoryList.clear();
                        categoryList.addAll(list);

                        for(Category c : list){

                            spinnerAdapter.add(c.getName());

                        }
                        spinnerAdapter.notifyDataSetChanged();
                    }
                }else{
                    Toast.makeText(MainActivity.this, "Kategoriler Yüklenemedi!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Category>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Bağlantı hatası", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void filterMovieByCategory(int position){
        if(position == 0){
            loadMovies();
        }else{
            Category selectedCategory = categoryList.get(position - 1);
            loadMoviesByCategory(selectedCategory.getId());
        }
    }

    private void loadMoviesByCategory(Long categoryId){

        Call<List<Movie>> call = ApiClient.getInstance().getApiService().getMovieWithCategory(categoryId);

        call.enqueue(new Callback<List<Movie>>() {
            @Override
            public void onResponse(Call<List<Movie>> call, Response<List<Movie>> response) {
                if(response.isSuccessful()){
                    List<Movie> movies = response.body();

                    if(movies != null){
                        adapter.setMovies(movies);
                    }
                }else{
                    Toast.makeText(MainActivity.this, "Kategori filmleri yuklenemedi!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Movie>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Bağlantı hatası", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void loadMovies(){

        Log.d(TAG, "Film Listesi Yukleniyor");

        Call<List<Movie>> call = ApiClient.getInstance().getApiService().getMovies();

        call.enqueue(new Callback<List<Movie>>() {
            @Override
            public void onResponse(Call<List<Movie>> call, Response<List<Movie>> response) {

                if(response.isSuccessful()){
                    List<Movie> movies = response.body();
                    if(movies != null){
                        adapter.setMovies(movies);
                    }
                }else{
                    Toast.makeText(MainActivity.this, "Filmler Yuklenemdi!", Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<List<Movie>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Bağlantı hatası", Toast.LENGTH_SHORT).show();
            }
        });

    }
}