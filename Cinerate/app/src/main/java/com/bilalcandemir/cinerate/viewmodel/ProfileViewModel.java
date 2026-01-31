package com.bilalcandemir.cinerate.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.bilalcandemir.cinerate.model.User;
import com.bilalcandemir.cinerate.network.ApiService;
import com.bilalcandemir.cinerate.network.NetworkCallback;
import com.bilalcandemir.cinerate.network.NetworkClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileViewModel extends ViewModel {

    private ApiService apiService;
    private MutableLiveData<List<User>> users = new MutableLiveData<>();
    private MutableLiveData<User> selectedUser = new MutableLiveData<>();
    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public ProfileViewModel() {
        apiService = NetworkClient.getInstance().getApiService();
        loadUsers();
    }

    public LiveData<List<User>> getUsers() {
        return users;
    }

    public LiveData<User> getSelectedUser() {
        return selectedUser;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void loadUsers() {
        isLoading.setValue(true);
        
        Call<List<User>> call = apiService.getUsers();
        call.enqueue(new Callback<List<User>>() {
            @Override
            public void onResponse(Call<List<User>> call, Response<List<User>> response) {
                isLoading.setValue(false);
                
                if (response.isSuccessful() && response.body() != null) {
                    List<User> userList = response.body();
                    users.setValue(userList);
                } else {
                    errorMessage.setValue("Failed to load users");
                }
            }

            @Override
            public void onFailure(Call<List<User>> call, Throwable t) {
                isLoading.setValue(false);
                errorMessage.setValue("Network error: " + t.getMessage());
            }
        });
    }

    public void selectUser(User user) {
        selectedUser.setValue(user);
    }

    public void selectUserById(Long userId) {
        if (users.getValue() != null) {
            for (User user : users.getValue()) {
                if (user.getId().equals(userId)) {
                    selectedUser.setValue(user);
                    break;
                }
            }
        }
    }
} 