package com.example.recyclerviewtask;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskHolder> {

    private Context context;
    private List<Tasks> taskList;

    public TaskAdapter(Context context, List<Tasks> taskList){
        this.context = context;
        this.taskList = taskList;
    }

    public static class TaskHolder extends RecyclerView.ViewHolder{
        CheckBox taskCheckBox;
        TextView taskName;

        public TaskHolder(View itemView){
            super(itemView);
            taskCheckBox = itemView.findViewById(R.id.checkbox);
            taskName = itemView.findViewById(R.id.textView);
        }
    }
    @NonNull
    @Override
    public TaskHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        return new TaskHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskHolder holder, int position) {
        Tasks task   = taskList.get(position);

        holder.taskName.setText(task.getName());
        holder.taskCheckBox.setChecked(task.isCompleted());

        holder.taskCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> task.setCompleted(isChecked));

        holder.itemView.setOnLongClickListener(v ->{
            taskList.remove(position);
            if(taskList.size()==0){
                Toast.makeText(context, "Butun Gorevler Silindi", Toast.LENGTH_SHORT).show();
            }
            notifyItemRemoved(position);
            return  true;
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }
}
