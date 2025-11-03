package com.models.Task;
import com.models.TaskPriority;
import java.time.LocalDateTime;;
public class RecurringTask  extends Task {
    public RecurringTask(int id, String title, String description,String projectName, TaskPriority priority, LocalDateTime dueDate){
        super(id, title, description,projectName, priority, dueDate);
    }
    @Override
    public String getType() {
        return "requrringtask";
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
    }

}