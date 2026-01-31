package com.bilalcandemir.todo.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.bilalcandemir.todo.R;
import com.bilalcandemir.todo.model.Todo;

import java.util.ArrayList;
import java.util.List;

public class TodoAdapter extends RecyclerView.Adapter<TodoAdapter.TodoViewHolder>{

    private List<Todo> todos;
    private onTodoClickListener onTodoClickListener;

    public TodoAdapter(onTodoClickListener onTodoClickListener){
        todos = new ArrayList<>();
        this.onTodoClickListener = onTodoClickListener;
    }

    @NonNull
    @Override
    public TodoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_todo, parent, false);
        return new TodoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TodoViewHolder holder, int position) {
            Todo todo = todos.get(position);
            holder.bind(todo);
    }

    @Override
    public int getItemCount() {
        return todos.size();
    }

    public interface onTodoClickListener{
        void onTodoClick(Todo todo);
    }

    public void setTodos(List<Todo> newTodos){
        todos.clear();
        todos.addAll(newTodos);
        notifyDataSetChanged();
    }

    public class TodoViewHolder extends RecyclerView.ViewHolder{

        TextView tv_title, tv_content;
        public TodoViewHolder(@Nullable View itemView){
            super(itemView);
            tv_title = itemView.findViewById(R.id.tv_title);
            tv_content = itemView.findViewById(R.id.tv_content);
        }

        public void bind(Todo todo){
            tv_title.setText(todo.getTitle());
            tv_content.setText(todo.getContent());

            itemView.setOnClickListener(v ->{

                if(onTodoClickListener != null){

                    onTodoClickListener.onTodoClick(todo);

                }

            });

        }

    }
}
