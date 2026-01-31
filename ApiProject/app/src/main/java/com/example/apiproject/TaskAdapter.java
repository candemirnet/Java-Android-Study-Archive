package com.example.apiproject;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.apiproject.entities.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskVH>{


    private final List<Task> tasks = new ArrayList<>();
    private final OnItemClickListener listener;
    public TaskAdapter( OnItemClickListener listener){

        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskVH holder, int position) {

        Task t = tasks.get(position);
        holder.tvTitle.setText(t.getTitle());
        holder.tvDescription.setText(t.getDescription());
        holder.itemView.setOnClickListener( v -> listener.onClick(t));

    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    public void setTasks(List<Task> newTasks) {
        tasks.clear();
        tasks.addAll(newTasks);
        notifyDataSetChanged();
    }

    public class TaskVH extends RecyclerView.ViewHolder{

        TextView tvTitle, tvDescription;
        public TaskVH(View itemView){
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
        }

    }

    public interface OnItemClickListener { void onClick(Task task); }
}
