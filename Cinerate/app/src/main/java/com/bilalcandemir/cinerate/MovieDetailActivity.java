package com.bilalcandemir.cinerate;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bilalcandemir.cinerate.adapter.CommentAdapter;
import com.bilalcandemir.cinerate.dialog.CommentDialogFragment;
import com.bilalcandemir.cinerate.dialog.RatingDialogFragment;
import com.bilalcandemir.cinerate.model.Comment;
import com.bilalcandemir.cinerate.model.Movie;
import com.bilalcandemir.cinerate.utils.UserManager;
import com.bilalcandemir.cinerate.viewmodel.MovieDetailViewModel;
import com.bumptech.glide.Glide;

public class MovieDetailActivity extends AppCompatActivity {

    private MovieDetailViewModel viewModel;
    private UserManager userManager;
    
    private ImageView ivMoviePoster;
    private TextView tvMovieTitle;
    private TextView tvMovieDescription;
    private TextView tvMovieReleaseDate;
    private RatingBar rbMovieRating;
    private TextView tvAverageRating;
    private Button btnRateMovie;
    private Button btnAddComment;
    private RecyclerView rvComments;
    
    private CommentAdapter commentAdapter;
    private Long movieId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_movie_detail);

        // Initialize ViewModel and UserManager
        viewModel = new ViewModelProvider(this).get(MovieDetailViewModel.class);
        userManager = UserManager.getInstance(this);
        
        // Get movie ID from intent or navigation arguments
        movieId = getIntent().getLongExtra("movieId", -1);
        if (movieId == -1) {
            // Try to get from navigation arguments
            Bundle args = getIntent().getExtras();
            if (args != null) {
                movieId = args.getLong("movieId", -1);
            }
        }
        
        if (movieId == -1) {
            Toast.makeText(this, "Movie ID not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        
        initViews();
        setupRecyclerView();
        setupObservers();
        setupClickListeners();
        
        // Load movie details
        viewModel.loadMovieDetails(movieId);
    }
    
    private void initViews() {
        ivMoviePoster = findViewById(R.id.iv_movie_poster);
        tvMovieTitle = findViewById(R.id.tv_movie_title);
        tvMovieDescription = findViewById(R.id.tv_movie_description);
        tvMovieReleaseDate = findViewById(R.id.tv_movie_release_date);
        rbMovieRating = findViewById(R.id.rb_movie_rating);
        tvAverageRating = findViewById(R.id.tv_average_rating);
        btnRateMovie = findViewById(R.id.btn_rate_movie);
        btnAddComment = findViewById(R.id.btn_add_comment);
        rvComments = findViewById(R.id.rv_comments);
        
        // Setup back button
        findViewById(R.id.iv_back).setOnClickListener(v -> finish());
    }
    
    private void setupRecyclerView() {
        commentAdapter = new CommentAdapter();
        rvComments.setLayoutManager(new LinearLayoutManager(this));
        rvComments.setAdapter(commentAdapter);
    }
    
    private void setupObservers() {
        // Observe movie details
        viewModel.getMovie().observe(this, movie -> {
            if (movie != null) {
                displayMovieDetails(movie);
            }
        });
        
        // Observe comments
        viewModel.getComments().observe(this, comments -> {
            if (comments != null) {
                commentAdapter.updateComments(comments);
            }
        });
        
        // Observe loading state
        viewModel.getIsLoading().observe(this, isLoading -> {
            // TODO: Show/hide loading indicator
        });
        
        // Observe error messages
        viewModel.getErrorMessage().observe(this, errorMessage -> {
            if (errorMessage != null && !errorMessage.isEmpty()) {
                Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
        
        // Observe rating success
        viewModel.getRatingSuccess().observe(this, success -> {
            if (success != null && success) {
                Toast.makeText(this, "Rating submitted successfully!", Toast.LENGTH_SHORT).show();
            }
        });
        
        // Observe comment success
        viewModel.getCommentSuccess().observe(this, success -> {
            if (success != null && success) {
                Toast.makeText(this, "Comment added successfully!", Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    private void setupClickListeners() {
        btnRateMovie.setOnClickListener(v -> showRatingDialog());
        btnAddComment.setOnClickListener(v -> showCommentDialog());
    }
    
    private void displayMovieDetails(Movie movie) {
        tvMovieTitle.setText(movie.getTitle());
        tvMovieDescription.setText(movie.getSummary());
        
        if (movie.getReleaseDate() != null) {
            tvMovieReleaseDate.setText("Release Date: " + movie.getReleaseDate().toString());
        }
        
        if (movie.getAverageRating() != null) {
            rbMovieRating.setRating(movie.getAverageRating().floatValue());
            tvAverageRating.setText(String.format("%.1f", movie.getAverageRating()));
        }
        
        // Load movie poster with Glide
        if (movie.getPosterUrl() != null && !movie.getPosterUrl().isEmpty()) {
            Glide.with(this)
                    .load(movie.getPosterUrl())
                    .placeholder(R.drawable.placeholder_movie)
                    .error(R.drawable.placeholder_movie)
                    .into(ivMoviePoster);
        }
    }
    
    private void showRatingDialog() {
        if (!userManager.hasSelectedUser()) {
            Toast.makeText(this, "Please select a user profile first", Toast.LENGTH_SHORT).show();
            return;
        }
        
        Movie movie = viewModel.getMovie().getValue();
        if (movie != null) {
            RatingDialogFragment dialog = RatingDialogFragment.newInstance(
                    movie.getTitle(), movieId, userManager.getSelectedUserId());
            dialog.setOnRatingSubmitListener((movieId, userId, rating) -> {
                viewModel.rateMovie(movieId, userId, rating);
            });
            dialog.show(getSupportFragmentManager(), "rating_dialog");
        }
    }
    
    private void showCommentDialog() {
        if (!userManager.hasSelectedUser()) {
            Toast.makeText(this, "Please select a user profile first", Toast.LENGTH_SHORT).show();
            return;
        }
        
        Movie movie = viewModel.getMovie().getValue();
        if (movie != null) {
            CommentDialogFragment dialog = CommentDialogFragment.newInstance(
                    movie.getTitle(), movieId, userManager.getSelectedUserId());
            dialog.setOnCommentSubmitListener((movieId, userId, comment) -> {
                viewModel.addComment(movieId, userId, comment);
            });
            dialog.show(getSupportFragmentManager(), "comment_dialog");
        }
    }
}