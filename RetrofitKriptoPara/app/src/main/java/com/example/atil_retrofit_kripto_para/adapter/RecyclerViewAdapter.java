package com.example.atil_retrofit_kripto_para.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.atil_retrofit_kripto_para.R;
import com.example.atil_retrofit_kripto_para.model.CryptoData;

import java.util.ArrayList;

public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewAdapter.RecyclerViewHolder> {

    private ArrayList<CryptoData> cryptoData;

    private String[] colors ={"#a3ff00","#ff00aa","#b4a7d6","#a4c2f4","#8ee5ee","#cd950c","#f5f5f5", "#f47932"};

    public RecyclerViewAdapter(ArrayList<CryptoData> cryptoData){
        this.cryptoData = cryptoData;
    }
    @NonNull
    @Override
    public RecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.row_layout, parent, false);
        return new RecyclerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerViewHolder holder, int position) {
        holder.bind(cryptoData.get(position), colors, position);

    }

    @Override
    public int getItemCount() {
        return cryptoData.size();
    }

    public class RecyclerViewHolder extends RecyclerView.ViewHolder{

        TextView textName;
        TextView textPrice;
        public RecyclerViewHolder(View itemView){
            super(itemView);

        }

        public void bind(CryptoData cryptoData, String[] colors, Integer position) {

            itemView.setBackgroundColor(Color.parseColor(colors[position % 8]));
            textName = itemView.findViewById(R.id.textName);
            textPrice = itemView.findViewById(R.id.textPrice);
            textName.setText(cryptoData.getSymbol());
            textPrice.setText(String.valueOf(cryptoData.getQuote().getUsd().getPrice()));
        }

    }
}
