package com.bilalcandemir.cinerate.network;

public interface NetworkCallback<T> {

    void onSuccess(T data);
    void onError(String errorMessage);
    void onLoading(boolean isLoading);
}
