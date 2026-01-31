package com.example.apiproject;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.apiproject.entities.Task;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private TaskAdapter adapter;
    private SwipeRefreshLayout swipe;
    private RecyclerView recyclerView;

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

        recyclerView = findViewById(R.id.rvTasks);
        swipe = findViewById(R.id.swipeRefresh);
        adapter = new TaskAdapter(this :: showTaskDialog);
        recyclerView.setAdapter(adapter);

        swipe.setOnRefreshListener(this::loadTasks);


        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> showTaskDialog(null));
        loadTasks();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTasks(); // Yeni görev eklenince listeyi tazeleyelim
    }

    private void showTaskDialog(@Nullable Task existingTask){
        boolean isEdit = existingTask != null;

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_task, null);
        TextInputEditText etTitle = view.findViewById(R.id.etDialogTitle);
        TextInputEditText etDescription = view.findViewById(R.id.etDialogDescription);

        if (isEdit) {
            etTitle.setText(existingTask.getTitle());
            etDescription.setText(existingTask.getDescription());
        }

        new MaterialAlertDialogBuilder(this)
                .setTitle(isEdit ? "Gorevi Duzenle" : "Yeni Gorev Ekle")
                .setView(view)
                .setNegativeButton("Iptal", null)
                .setPositiveButton(isEdit ? "Guncelle" : "Ekle", (dialog, which) ->{
                    String title = etTitle.getText().toString().trim();
                    String desc = etDescription.getText().toString().trim();
                    if (title.isEmpty()) {
                        Toast.makeText(this, "Başlık boş olamaz", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    TaskApi api = ApiClient.getRetrofit().create(TaskApi.class);

                    if(isEdit){
                        existingTask.setTitle(title);
                        existingTask.setDescription(desc);
                        api.updateTask(existingTask.getId(), existingTask).enqueue(getDefaultCallback("Gorev Guncellendi"));
                    }else{
                        Task newTask = new Task();
                        newTask.setTitle(title);
                        newTask.setDescription(desc);
                        api.createTask(newTask).enqueue(getDefaultCallback("Gorev Guncellendi"));
                    }
                })
                .show();

    }

    private Callback<Task> getDefaultCallback(String succesMes){
        return new Callback<Task>() {
            @Override
            public void onResponse(Call<Task> call, Response<Task> response) {

                if(response.isSuccessful()){
                    Toast.makeText(MainActivity.this, succesMes, Toast.LENGTH_SHORT).show();
                    loadTasks();
                }else{
                    Toast.makeText(MainActivity.this, "Islem Basarisiz!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Task> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Ağ hatası", Toast.LENGTH_SHORT).show();
            }
        };
    }

    private void loadTasks(){
        swipe.setRefreshing(true);
        TaskApi api = ApiClient.getRetrofit().create(TaskApi.class);
        api.getAllTasks().enqueue(new Callback<List<Task>>() {
            @Override
            public void onResponse(Call<List<Task>> call, Response<List<Task>> response) {
                swipe.setRefreshing(false);
                if(response.isSuccessful() && response.body() != null){
                    adapter.setTasks(response.body());
                    adapter.notifyDataSetChanged();
                }else{
                    Toast.makeText(MainActivity.this, "Liste alınamadı", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Task>> call, Throwable t) {
                swipe.setRefreshing(false);
                Toast.makeText(MainActivity.this, "Ağ hatası", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void openDetail(Task task) {
        // Detay ekranına geçiş kodu (ileride ekleyeceğiz)
    }
}