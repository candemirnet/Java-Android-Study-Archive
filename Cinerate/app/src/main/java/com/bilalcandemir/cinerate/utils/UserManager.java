package com.bilalcandemir.cinerate.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class UserManager {
    
    private static final String PREF_NAME = "user_preferences";
    private static final String KEY_SELECTED_USER_ID = "selected_user_id";
    private static final String KEY_SELECTED_USER_NAME = "selected_user_name";
    
    private static UserManager instance;
    private SharedPreferences sharedPreferences;
    
    private UserManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
    
    public static synchronized UserManager getInstance(Context context) {
        if (instance == null) {
            instance = new UserManager(context.getApplicationContext());
        }
        return instance;
    }
    
    public void saveSelectedUser(Long userId, String userName) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putLong(KEY_SELECTED_USER_ID, userId);
        editor.putString(KEY_SELECTED_USER_NAME, userName);
        editor.apply();
    }
    
    public Long getSelectedUserId() {
        return sharedPreferences.getLong(KEY_SELECTED_USER_ID, -1);
    }
    
    public String getSelectedUserName() {
        return sharedPreferences.getString(KEY_SELECTED_USER_NAME, "");
    }
    
    public boolean hasSelectedUser() {
        return getSelectedUserId() != -1;
    }
    
    public void clearSelectedUser() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove(KEY_SELECTED_USER_ID);
        editor.remove(KEY_SELECTED_USER_NAME);
        editor.apply();
    }
} 