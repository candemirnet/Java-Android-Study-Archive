package com.example.detaileddesignrecyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.RecyclerViewHolder>{


    private ArrayList<Movie> movies;
    private Context context;
    public RecyclerAdapter(Context context, ArrayList<Movie> movies){

        this.context = context;
        this.movies = movies;
    }
    @NonNull
    @Override
    public RecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recyclerviewdesign_cardview, parent, false);
        return new RecyclerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerViewHolder holder, int position) {

        holder.filmName.setText(movies.get(position).getFilmName());
        holder.filmPrice.setText(movies.get(position).getFilmPrice() + "TL");
        holder.filmImage.setImageResource(movies.get(position).getImg());

        holder.addToCartButton.setOnClickListener(view ->{

            Toast.makeText(context, movies.get(position).getFilmName() + " added the cart", Toast.LENGTH_SHORT).show();

        });

        holder.popupImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popupMenu = new PopupMenu(context, v);
                MenuInflater inflater = popupMenu.getMenuInflater();
                inflater.inflate(R.menu.popupmenu, popupMenu.getMenu());
                popupMenu.show();
            }
        });

    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    public class RecyclerViewHolder extends RecyclerView.ViewHolder{

        ImageView filmImage, popupImage;
        TextView filmName, filmPrice;
        MaterialButton addToCartButton;
        public RecyclerViewHolder(View view){
            super(view);
            this.filmImage = view.findViewById(R.id.filmImage);
            this.popupImage = view.findViewById(R.id.popupMenuButton);
            this.filmName = view.findViewById(R.id.textView_filmName);
            this.filmPrice = view.findViewById(R.id.textView_price);
            addToCartButton = view.findViewById(R.id.addCartButton);
        }

    }
}
