package com.bilalcandemir.movieapp;

import static android.content.ContentValues.TAG;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bilalcandemir.movieapp.api.ApiClient;
import com.bilalcandemir.movieapp.model.Movie;
import com.bilalcandemir.movieapp.model.MovieDetail;
import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieDetailActivity extends AppCompatActivity {


    private ShapeableImageView imageViewPoster;
    private TextView textViewTitle, textViewRating, textViewYear, textViewDuration;
    private TextView textViewCategory, textViewDescription;
    private TextView textViewDirector, textViewDirectorBirth, textViewDirectorBio;
    private Long movieId;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_movie_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if(getSupportActionBar() != null){
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Film Detayi");
        }

        initViews();
        getMovieIdFromIntent();
        if(movieId != null){
            loadMovieDetail(movieId);
        }else{
            Toast.makeText(this, "Film ID bulunamadı!", Toast.LENGTH_SHORT).show();
            finish();
        }

    }

    private void initViews(){
        imageViewPoster = findViewById(R.id.imageViewDetailPoster);
        textViewTitle = findViewById(R.id.textViewDetailTitle);
        textViewRating = findViewById(R.id.textViewDetailRating);
        textViewYear = findViewById(R.id.textViewDetailYear);
        textViewDuration = findViewById(R.id.textViewDetailDuration);
        textViewCategory = findViewById(R.id.textViewDetailCategory);
        textViewDescription = findViewById(R.id.textViewDetailDescription);
        textViewDirector = findViewById(R.id.textViewDetailDirector);
        textViewDirectorBirth = findViewById(R.id.textViewDetailDirectorBirth);
        textViewDirectorBio = findViewById(R.id.textViewDetailDirectorBio);
    }

    private void getMovieIdFromIntent(){
        movieId = getIntent().getLongExtra("movieId", -1);
        if(movieId == -1){
            movieId = null;
        }
    }

    private void loadMovieDetail(Long movieId){
        Call<MovieDetail> call = ApiClient.getInstance().getApiService().getMovieDetail(movieId);
        call.enqueue(new Callback<MovieDetail>() {
            @Override
            public void onResponse(Call<MovieDetail> call, Response<MovieDetail> response) {
                if(response.isSuccessful()){

                    MovieDetail movieDetail = response.body();
                    if(movieDetail != null){
                        displayMovieDetail(movieDetail);
                    }

                }else{
                    Toast.makeText(MovieDetailActivity.this, "Film detayı yüklenemedi!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<MovieDetail> call, Throwable t) {
                Toast.makeText(MovieDetailActivity.this, "Bağlantı hatası!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayMovieDetail(MovieDetail movie){
        // Başlık
        textViewTitle.setText(movie.getTitle());

        // Rating
        if(movie.getRating() != null){
            textViewRating.setText("★ " + movie.getRating().toString());
        } else {
            textViewRating.setText("★ N/A");
        }

        // Yıl
        if(movie.getReleaseDate() != null && movie.getReleaseDate().length() >= 4){
            textViewYear.setText(movie.getReleaseDate().substring(0, 4));
        } else {
            textViewYear.setText("N/A");
        }

        // Süre
        if(movie.getDuration() != null){
            textViewDuration.setText(movie.getDuration() + " dk");
        } else {
            textViewDuration.setText("N/A");
        }

        // Kategori
        if(movie.getCategoryName() != null){
            textViewCategory.setText(movie.getCategoryName());
        } else {
            textViewCategory.setText("Kategori Yok");
        }

        // Açıklama
        if(movie.getDescription() != null && !movie.getDescription().isEmpty()){
            textViewDescription.setText(movie.getDescription());
        } else {
            textViewDescription.setText("Açıklama mevcut değil.");
        }

        // Yönetmen
        if(movie.getDirectorName() != null){
            textViewDirector.setText(movie.getDirectorName());
        } else {
            textViewDirector.setText("Yönetmen Bilinmiyor");
        }

        // Yönetmen Doğum Tarihi
        if(movie.getDirectorBirthDate() != null){
            textViewDirectorBirth.setText("Doğum Tarihi: " + movie.getDirectorBirthDate());
        } else {
            textViewDirectorBirth.setText("Doğum Tarihi: Bilinmiyor");
        }

        // Yönetmen Biyografi
        if(movie.getDirectorBiography() != null && !movie.getDirectorBiography().isEmpty()){
            textViewDirectorBio.setText(movie.getDirectorBiography());
        } else {
            textViewDirectorBio.setText("Yönetmen biyografisi mevcut değil.");
        }

        // Poster
        Glide.with(this)
                .load(movie.getPosterUrl())
                .error(R.drawable.ic_launcher_foreground)
                .into(imageViewPoster);

        Log.d(TAG, "Film detayı gösterildi: " + movie.getTitle());
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Geri butonu tıklandığında
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}