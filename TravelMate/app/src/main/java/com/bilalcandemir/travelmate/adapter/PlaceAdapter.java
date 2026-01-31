package com.bilalcandemir.travelmate.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.bilalcandemir.travelmate.R;
import com.bilalcandemir.travelmate.entites.Place;
import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;

import java.util.List;

public class PlaceAdapter extends RecyclerView.Adapter<PlaceAdapter.PlaceViewHolder>{

    private List<Place> list;
    private onClickPlace onClick;

    public PlaceAdapter(List<Place> list, onClickPlace onClick){
        this.list = list;
        this.onClick = onClick;
    }
    public interface onClickPlace {

        void onClickedPlace(Place place);

    };

    @NonNull
    @Override
    public PlaceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_view, parent, false);
        return new PlaceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaceViewHolder holder, int position) {
        Place place = list.get(position);
        holder.blind(place);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class PlaceViewHolder extends RecyclerView.ViewHolder{

        ShapeableImageView img;
        TextView tv_title, tv_location;
        public PlaceViewHolder(@Nullable View itemView){
            super(itemView);
            img = itemView.findViewById(R.id.imagePlace);
            tv_title = itemView.findViewById(R.id.tv_title);
            tv_location = itemView.findViewById(R.id.tv_location);


        }

        public void blind(Place place){

            tv_title.setText(place.getName());
            tv_location.setText(place.getLocation());

            itemView.setOnClickListener(v ->{

                if(onClick != null){
                    onClick.onClickedPlace(place);
                }

            });

            Glide.with(itemView)
                    .load(place.getImageUrl())
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(img);

        }

    }

}
