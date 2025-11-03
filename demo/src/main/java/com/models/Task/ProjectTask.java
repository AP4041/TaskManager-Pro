package com.models.Task;

import java.time.LocalDateTime;
import com.models.TaskPriority;

public class ProjectTask extends Task {
    public ProjectTask(int id, String title, String description,String projectName, TaskPriority priority, LocalDateTime dueDate){
        super(id, title, description,projectName, priority, dueDate);
    }
    @Override
    public String getType() {
        return "projecttask";
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
    }
   


        
        


        

   
    
}
