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

import java.util.ArrayList;
import java.util.List;

public class MovieSearchAdapter extends RecyclerView.Adapter<MovieSearchAdapter.MovieSearchViewHolder>{

    private List<Movie> movies;
    private OnMovieClickListener onMovieClickListener;

    public MovieSearchAdapter(List<Movie> movies, OnMovieClickListener onMovieClickListener){
        this.movies = movies;
        this.onMovieClickListener = onMovieClickListener;
    }

    @NonNull
    @Override
    public MovieSearchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie_search, parent, false);
        return new MovieSearchViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieSearchViewHolder holder, int position) {
        Movie movie = movies.get(position);
        holder.bind(movie);
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    public void updateMovies(List<Movie> newMovies) {
        this.movies = newMovies != null ? newMovies : new ArrayList<>();
        notifyDataSetChanged();
    }

    public interface OnMovieClickListener{
        void onMovieClick(Movie movie);
    }


    private ImageView ivMoviePoster;
    private TextView tvMovieTitle, tvMovieYear, tvMovieRating;
    public class MovieSearchViewHolder extends RecyclerView.ViewHolder{

        public MovieSearchViewHolder(View itemView){
            super(itemView);
            ivMoviePoster = itemView.findViewById(R.id.ivMoviePoster_search);
            tvMovieTitle = itemView.findViewById(R.id.tvMovieTitle_search);
            tvMovieYear = itemView.findViewById(R.id.tvMovieYear_search);
            tvMovieRating = itemView.findViewById(R.id.tvMovieRating_search);

            itemView.setOnClickListener(v ->{
                    if(onMovieClickListener != null){
                        int position = getAdapterPosition();
                        if(position!= RecyclerView.NO_POSITION){
                            onMovieClickListener.onMovieClick(movies.get(position));
                        }
                    }
            });
        }

        public void bind(Movie movie) {
            tvMovieTitle.setText(movie.getTitle());
            tvMovieYear.setText(movie.getReleaseYear());
            tvMovieRating.setText(movie.getFormattedRating());

            // Placeholder image (Faz 4'te Glide ile değiştirilecek)
            ivMoviePoster.setImageResource(R.drawable.placeholder_movie);

            if (movie.getPosterUrl() != null && !movie.getPosterUrl().isEmpty()) {
                Glide.with(itemView.getContext())
                        .load(movie.getPosterUrl())
                        .placeholder(R.drawable.placeholder_movie)
                        .error(R.drawable.placeholder_movie)
                        .into(ivMoviePoster);
            }else{
                ivMoviePoster.setImageResource(R.drawable.placeholder_movie);
            }

            // Rating color based on score
            double rating = movie.getAverageRating();
            if (rating >= 8.0) {
                tvMovieRating.setTextColor(itemView.getContext().getColor(R.color.rating_excellent));
            } else if (rating >= 6.0) {
                tvMovieRating.setTextColor(itemView.getContext().getColor(R.color.rating_good));
            } else if (rating >= 4.0) {
                tvMovieRating.setTextColor(itemView.getContext().getColor(R.color.rating_average));
            } else {
                tvMovieRating.setTextColor(itemView.getContext().getColor(R.color.rating_poor));
            }
        }

    }
}
