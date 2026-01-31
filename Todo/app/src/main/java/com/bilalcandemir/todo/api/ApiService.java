package com.bilalcandemir.todo.api;

import com.bilalcandemir.todo.model.Todo;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiService {

    @GET("api/todos")
    Call<List<Todo>> getAllTodos();

    @GET("api/todos/{id}")
    Call<Todo> getTodoById(@Path("id") Long id);

    @DELETE("api/todos/{id}")
    Call<Todo> deleteTodo(@Path("id") Long id);

    @PUT("api/todos/{id}")
    Call<Todo> updateTodo(@Path("id") Long id, @Body Todo updatedTodo);

    @POST("api/todos")
    Call<Todo> addTodo(@Body Todo todo);
}
