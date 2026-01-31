package com.bilalcandemir.travelmate.fragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;


import com.bilalcandemir.travelmate.R;

import com.bilalcandemir.travelmate.adapter.PlaceAdapter;
import com.bilalcandemir.travelmate.api.ApiClient;
import com.bilalcandemir.travelmate.api.ApiService;
import com.bilalcandemir.travelmate.entites.Place;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class HomeFragment extends Fragment {



    private RecyclerView recyclerView;
    private PlaceAdapter adapter;

    private List<Place> placeList = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        recyclerView = view.findViewById(R.id.recyclerViewPlaces);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new PlaceAdapter(placeList, place -> {
            Bundle bundle = new Bundle();
            bundle.putSerializable("place", place);
            NavController navController = Navigation.findNavController(requireView());
            navController.navigate(R.id.homefragment_to_detailfragment, bundle);

        });
        recyclerView.setAdapter(adapter);
        loadPlaces();
        return view;
    }

    private void loadPlaces(){

        ApiService apiService = ApiClient.getInstance().getApiService();
        apiService.getAllPlaces().enqueue(new Callback<List<Place>>() {
            @Override
            public void onResponse(Call<List<Place>> call, Response<List<Place>> response) {
                if(response.isSuccessful() && response.body() != null){
                    placeList.clear();
                    placeList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(Call<List<Place>> call, Throwable t) {
                Toast.makeText(getContext(), "Veriler alınamadı", Toast.LENGTH_SHORT).show();
            }
        });

    }
}