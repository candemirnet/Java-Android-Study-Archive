package com.bilalcandemir.movieapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.bilalcandemir.movieapp.R;
import com.bilalcandemir.movieapp.model.Movie;
import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;

import java.util.ArrayList;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder>{


    private Context context;
    private List<Movie> movieList;
    private OnMovieClickListener listener;

    public MovieAdapter(Context context, OnMovieClickListener listener){

        this.context = context;
        movieList = new ArrayList<>();
        this.listener = listener;

    }

    public interface  OnMovieClickListener{

        void onClick(Movie movie);

    }

    public void setMovies(List<Movie> list){
        this.movieList = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);
        holder.bind(movie);
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }

    public class MovieViewHolder extends RecyclerView.ViewHolder{

        private ShapeableImageView posterImage;
        private TextView textViewTitle, textViewCategory, textViewReleaseDate, textViewRating;
        public MovieViewHolder(@NonNull View itemView){
            super(itemView);
            posterImage = itemView.findViewById(R.id.imageViewPoster);
            textViewTitle = itemView.findViewById(R.id.textViewTitle);
            textViewCategory = itemView.findViewById(R.id.textViewCategory);
            textViewReleaseDate = itemView.findViewById(R.id.textViewReleaseDate);
            textViewRating = itemView.findViewById(R.id.textViewRating);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(listener != null){
                        int position = getAdapterPosition();
                        if(position!= RecyclerView.NO_POSITION){
                            listener.onClick(movieList.get(position));
                        }
                    }
                }
            });
        }

        public void bind(Movie movie){

            textViewTitle.setText(movie.getTitle());
            textViewCategory.setText(movie.getCategoryName());

            if(movie.getReleaseDate() != null){
                String year = movie.getReleaseDate().substring(0,4);
                textViewReleaseDate.setText(year);
            }

            if(movie.getRating() != null){
                textViewRating.setText("★ " + movie.getRating().toString());
            }

            Glide.with(itemView)
                    .load(movie.getPosterUrl())
                    .error(R.drawable.ic_launcher_foreground)
                    .into(posterImage);

        }
    }


}
