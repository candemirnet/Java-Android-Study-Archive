package com.example.youtuberecylerview;

import android.content.Context;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;


public class HayvanlarAdapter extends RecyclerView.Adapter<HayvanlarAdapter.HayvanlarHolder> {

    private ArrayList<Hayvanlar> hayvanlarList;
    private Context context;
    private OnItemClickListener listener;

    public HayvanlarAdapter(ArrayList<Hayvanlar> hayvanlarList, Context context) {
        this.hayvanlarList = hayvanlarList;
        this.context = context;
    }

    @NonNull
    @Override
    public HayvanlarHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.hayvanlar_recyclerview, parent, false);
        return new HayvanlarHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull HayvanlarHolder holder, int position) {
         Hayvanlar hayvanlar= hayvanlarList.get(position);
         holder.setData(hayvanlar);
    }

    @Override
    public int getItemCount() {
        return hayvanlarList.size();
    }

    class HayvanlarHolder extends RecyclerView.ViewHolder{

        TextView hayvanIsmi, hayvanYas;
        ImageView hayvanResim;
        public HayvanlarHolder(@NonNull View itemView) {
            super(itemView);
            hayvanIsmi = itemView.findViewById(R.id.hayvanlar_item_textViewHayvanIsim);
            hayvanYas = itemView.findViewById(R.id.hayvanlar_item_textViewHayvanYas);
            hayvanResim = itemView.findViewById(R.id.imageView);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int position = getAdapterPosition();

                    if(listener != null & position!= RecyclerView.NO_POSITION){
                        listener.onItemClick(hayvanlarList.get(position), position);
                    }
                }
            });
        }

        public void setData(Hayvanlar hayvanlar){
            this.hayvanIsmi.setText(hayvanlar.getHayvanIsmi());
            this.hayvanYas.setText(String.valueOf(hayvanlar.getHayvanYas()));
            this.hayvanResim.setBackgroundResource(hayvanlar.getHayvanResim());
        }

    }

    public interface OnItemClickListener{
        void onItemClick(Hayvanlar hayvanlar, int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener){
        this.listener = listener;
    }

}
