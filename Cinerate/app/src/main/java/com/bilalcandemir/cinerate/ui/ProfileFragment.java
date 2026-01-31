package com.bilalcandemir.cinerate.ui;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.bilalcandemir.cinerate.R;
import com.bilalcandemir.cinerate.model.User;
import com.bilalcandemir.cinerate.utils.UserManager;
import com.bilalcandemir.cinerate.viewmodel.ProfileViewModel;

import java.util.List;

public class ProfileFragment extends Fragment {

    private ProfileViewModel viewModel;
    private UserManager userManager;
    
    private Spinner spinnerUsers;
    private TextView tvSelectedUser;
    private TextView tvNoUserSelected;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_profile, container, false);
        
        // Initialize ViewModel and UserManager
        viewModel = new ViewModelProvider(this).get(ProfileViewModel.class);
        userManager = UserManager.getInstance(requireContext());
        
        initViews(root);
        setupObservers();
        setupSpinner();
        
        return root;
    }
    
    private void initViews(View root) {
        spinnerUsers = root.findViewById(R.id.spinner_users);
        tvSelectedUser = root.findViewById(R.id.tv_selected_user);
        tvNoUserSelected = root.findViewById(R.id.tv_no_user_selected);
    }
    
    private void setupObservers() {
        // Observe users list
        viewModel.getUsers().observe(getViewLifecycleOwner(), users -> {
            if (users != null && !users.isEmpty()) {
                setupUserSpinner(users);
            }
        });
        
        // Observe selected user
        viewModel.getSelectedUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                displaySelectedUser(user);
            }
        });
        
        // Observe loading state
        viewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            // TODO: Show/hide loading indicator
        });
        
        // Observe error messages
        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), errorMessage -> {
            if (errorMessage != null && !errorMessage.isEmpty()) {
                Toast.makeText(getContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    private void setupUserSpinner(List<User> users) {
        ArrayAdapter<User> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                users
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerUsers.setAdapter(adapter);
        
        // Set current selected user if exists
        Long currentUserId = userManager.getSelectedUserId();
        if (currentUserId != -1) {
            for (int i = 0; i < users.size(); i++) {
                if (users.get(i).getId().equals(currentUserId)) {
                    spinnerUsers.setSelection(i);
                    viewModel.selectUser(users.get(i));
                    break;
                }
            }
        }
    }
    
    private void setupSpinner() {
        spinnerUsers.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                User selectedUser = (User) parent.getItemAtPosition(position);
                viewModel.selectUser(selectedUser);
                
                // Save selected user to SharedPreferences
                userManager.saveSelectedUser(selectedUser.getId(), selectedUser.getUsername());
                
                Toast.makeText(getContext(), 
                        "Profile changed to: " + selectedUser.getUsername(), 
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });
    }
    
    private void displaySelectedUser(User user) {
        tvSelectedUser.setVisibility(View.VISIBLE);
        tvNoUserSelected.setVisibility(View.GONE);
        tvSelectedUser.setText("Current Profile: " + user.getUsername());
    }
}