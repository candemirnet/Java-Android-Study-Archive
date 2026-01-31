package com.bilalcandemir.cinerate.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import androidx.recyclerview.widget.RecyclerView;

import com.bilalcandemir.cinerate.R;
import com.bilalcandemir.cinerate.model.Movie;
import com.bumptech.glide.Glide;


import java.util.List;

public class MovieHorizontalAdapter extends RecyclerView.Adapter<MovieHorizontalAdapter.MovieViewHolder> {

    private List<Movie> movies;
    private OnMovieClickListener onMovieClickListener;

    public interface OnMovieClickListener {
        void onMovieClick(Movie movie);
    }

    public MovieHorizontalAdapter(List<Movie> movies, OnMovieClickListener listener) {
        this.movies = movies;
        this.onMovieClickListener = listener;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie_horizontal, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movies.get(position);
        holder.bind(movie);
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    public void updateMovies(List<Movie> newMovies) {
        this.movies = newMovies;
        notifyDataSetChanged();
    }

    class MovieViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivMoviePoster;
        private TextView tvMovieTitle;
        private TextView tvMovieRating;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            ivMoviePoster = itemView.findViewById(R.id.ivMoviePoster);
            tvMovieTitle = itemView.findViewById(R.id.tvMovieTitle);
            tvMovieRating = itemView.findViewById(R.id.tvMovieRating);

            itemView.setOnClickListener(v -> {
                if (onMovieClickListener != null) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        onMovieClickListener.onMovieClick(movies.get(position));
                    }
                }
            });
        }

        public void bind(Movie movie) {
            tvMovieTitle.setText(movie.getTitle());
            tvMovieRating.setText(movie.getFormattedRating());

            // Placeholder image set et (Faz 4'te Glide ile değiştirilecek)
            ivMoviePoster.setImageResource(R.drawable.placeholder_movie);

            // Poster URL varsa burada Glide ile yüklenecek (Faz 4)
             if (movie.getPosterUrl() != null && !movie.getPosterUrl().isEmpty()) {
                 Glide.with(itemView.getContext())
                    .load(movie.getPosterUrl())
                    .placeholder(R.drawable.placeholder_movie)
                    .error(R.drawable.placeholder_movie)
                    .into(ivMoviePoster);
             }else{
                 ivMoviePoster.setImageResource(R.drawable.placeholder_movie);
             }
        }
    }
}