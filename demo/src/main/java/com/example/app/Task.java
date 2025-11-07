package com.example.app;

public class Task {
    String status = "Pending";
    String title;
    String type;     
    String priority;

    public Task(String title, String type, String priority) {
        this.title = title;
        this.type = type;
        this.priority = priority;
    }
}
