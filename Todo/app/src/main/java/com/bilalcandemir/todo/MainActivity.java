package com.bilalcandemir.todo;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bilalcandemir.todo.adapter.TodoAdapter;
import com.bilalcandemir.todo.api.ApiClient;
import com.bilalcandemir.todo.api.ApiService;
import com.bilalcandemir.todo.model.Todo;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TodoAdapter todoAdapter;

    private List<Todo> todoList;
    private ApiService apiService;
    private FloatingActionButton fab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        fab = findViewById(R.id.fab);
        apiService = ApiClient.getInstance().getApiService();

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        todoAdapter = new TodoAdapter(this::showTodoDialog);

        recyclerView.setAdapter(todoAdapter);

        fab.setOnClickListener( v-> showTodoDialog(null));

        loadData();

    }

    @Override
    protected void onResume(){
        super.onResume();
        loadData();
    }

    public void loadData(){
        Call<List<Todo>> call = apiService.getAllTodos();

        call.enqueue(new Callback<List<Todo>>() {
            @Override
            public void onResponse(Call<List<Todo>> call, Response<List<Todo>> response) {
                if(response.isSuccessful() && response.body() != null){

                     todoAdapter.setTodos(response.body());
                     todoAdapter.notifyDataSetChanged();

                }else{
                    Log.d("loadData", "Network Error");
                }
            }

            @Override
            public void onFailure(Call<List<Todo>> call, Throwable t) {
                Log.d("loadData onFailure", "Network Error");
            }
        });

    }

    private void showTodoDialog(@Nullable Todo existingTodo){

        boolean isEdit = existingTodo != null;

        View view = LayoutInflater.from(this).inflate(R.layout.alert_dialog, null);
        TextInputEditText et_title = view.findViewById(R.id.et_TodoTitle);
        TextInputEditText et_content = view.findViewById(R.id.et_TodoContent);

        if(isEdit){
            et_title.setText(existingTodo.getTitle());
            et_content.setText(existingTodo.getContent());
        }
        new MaterialAlertDialogBuilder(this)
                .setTitle(isEdit ? "Edit Task" : "Add New Task")
                .setView(view)
                .setNegativeButton("Iptal", null)
                .setPositiveButton(isEdit ? "Update" : "Add", (dialog, which) ->{
                    String title = et_title.getText().toString().trim();
                    String content = et_content.getText().toString().trim();
                    if(title.isEmpty()){
                        Toast.makeText(this,"Title cannot be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if(content.isEmpty()){
                        Toast.makeText(this, "Content connot be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if(isEdit){
                        existingTodo.setTitle(title);
                        existingTodo.setContent(content);
                        apiService.updateTodo(existingTodo.getId(), existingTodo).enqueue(getDefaultCallback("Todo was updated"));
                    }else{
                        Todo todo = new Todo();
                        todo.setTitle(title);
                        todo.setContent(content);
                        apiService.addTodo(todo).enqueue(getDefaultCallback("New todo was added"));
                    }

        }).show();

    }

    private Callback<Todo> getDefaultCallback(String succesMes){
        return new Callback<Todo>() {
            @Override
            public void onResponse(Call<Todo> call, Response<Todo> response) {

                if(response.isSuccessful()){
                    Toast.makeText(MainActivity.this, succesMes, Toast.LENGTH_SHORT).show();
                    loadData();
                }else{
                    Toast.makeText(MainActivity.this, "Something went wrong!", Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<Todo> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error", Toast.LENGTH_SHORT).show();
            }
        };
    }
}