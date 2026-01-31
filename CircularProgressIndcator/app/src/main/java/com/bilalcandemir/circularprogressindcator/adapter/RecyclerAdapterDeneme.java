package com.bilalcandemir.circularprogressindcator.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import com.bilalcandemir.circularprogressindcator.R;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;

public class RecyclerAdapterDeneme extends RecyclerView.Adapter<RecyclerAdapterDeneme.ViewHolderRec>{

    private ArrayList<Integer> number;
    private onClickCustom onClickCustom;
    public RecyclerAdapterDeneme(ArrayList<Integer> number, onClickCustom onClickCustom){
        this.number = number;
        this.onClickCustom = onClickCustom;
    }

    private interface onClickCustom{
        void customOnClick(Integer i);
    }
    @NonNull
    @Override
    public ViewHolderRec onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.rec_test, parent, false);
        return new ViewHolderRec(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderRec holder, int position) {
        Integer n = number.get(position);

    }

    @Override
    public int getItemCount() {
        return 0;
    }

    public class ViewHolderRec extends RecyclerView.ViewHolder{

        private TextInputEditText et_name, et_lastname;
        private AppCompatButton button;
        public ViewHolderRec(@Nullable View view){
            super(view);
            et_name = view.findViewById(R.id.et_ad);
            et_lastname =  view.findViewById(R.id.et_soyad);
            button = view.findViewById(R.id.kayitolbutton);

        }

        private void bind(Integer n){

            et_name.setText(n.toString());

            itemView.setOnClickListener(v ->{

                if(onClickCustom != null){
                    onClickCustom.customOnClick(n);
                }
                
            });

        }

    }
}
