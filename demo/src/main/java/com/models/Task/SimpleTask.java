package com.models.Task;

import java.time.LocalDateTime;
import com.models.TaskPriority;

public class SimpleTask extends Task {

    public SimpleTask(int id, String title, String description,String projectName, TaskPriority priority, LocalDateTime dueDate){
        super(id, title, description,projectName, priority, dueDate);
    }
    
    @Override
    public String getType() {
        return "simpletask";
    }
    @Override
    public void displayInfo() {
        super.displayInfo(); 
    }
}
