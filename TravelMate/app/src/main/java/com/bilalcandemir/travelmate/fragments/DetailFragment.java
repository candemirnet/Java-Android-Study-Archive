package com.bilalcandemir.travelmate.fragments;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.bilalcandemir.travelmate.R;
import com.bilalcandemir.travelmate.api.ApiClient;
import com.bilalcandemir.travelmate.api.ApiService;
import com.bilalcandemir.travelmate.entites.Place;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class DetailFragment extends Fragment {

    private ShapeableImageView headerImage;
    private TextView placeDescription;
    private CircularProgressIndicator progressIndicator;
    private CollapsingToolbarLayout collapsingToolbar;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        headerImage = view.findViewById(R.id.headerImage);
        placeDescription = view.findViewById(R.id.placeDescription);
        progressIndicator = view.findViewById(R.id.progressIndicator);
        collapsingToolbar = view.findViewById(R.id.collapsingToolbar);

        Toolbar toolbar = view.findViewById(R.id.toolbar);
        ((AppCompatActivity) getActivity()).setSupportActionBar(toolbar);

        ApiService apiService = ApiClient.getInstance().getApiService();

        progressIndicator.setVisibility(View.VISIBLE);

        apiService.getAllPlaces().enqueue(new Callback<List<Place>>() {
            @Override
            public void onResponse(Call<List<Place>> call, Response<List<Place>> response) {
                progressIndicator.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                    Place place = (Place) getArguments().getSerializable("place");

                    if(place != null){
                        placeDescription.setText(place.getDescription());
                        collapsingToolbar.setTitle(place.getName());

                        Glide.with(getContext())
                                .load(place.getImageUrl())
                                .placeholder(R.drawable.ic_launcher_foreground)
                                .into(headerImage);
                    }
                }
            }

            @Override
            public void onFailure(Call<List<Place>> call, Throwable t) {
                progressIndicator.setVisibility(View.GONE);
                placeDescription.setText("Veri yüklenemedi: " + t.getMessage());
            }
        });

        return view;
    }
}