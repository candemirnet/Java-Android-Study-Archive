package com.example.recyclerviewtask;

public class Tasks {
    private String name;
    private boolean isCompleted;

    public Tasks(String name, boolean isCompleted){
        this.isCompleted = isCompleted;
        this.name = name;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }
}
