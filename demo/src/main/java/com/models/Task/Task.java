package com.models.Task;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.models.TaskPriority;
import com.models.TaskStatus;

public abstract class Task {
    protected int id;
    protected String title;
    protected String description;
    protected TaskPriority priority;
    protected TaskStatus status;
    protected LocalDateTime dueDate;
    protected LocalDateTime createdAt;
    protected String projectName;
    
    public Task(int id, String title, String description,String projectName, TaskPriority priority, LocalDateTime dueDate){
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.status = TaskStatus.PENDING; 
        this.projectName = projectName;
        this.createdAt = LocalDateTime.now();

    }
   
    public abstract String getType();

    public int getId(){
        return id;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public String getTitle(){
        return title;
    }
    public void setDescription(String description){
        this.description=description;
    }
    public String getDescription(){
        return description;
    }
    public void  setPriority(TaskPriority priority){
        this.priority = priority;
    }
    public TaskPriority getPriority (){
        return priority;
    }
    public void TaskStatus( TaskStatus status){
        this.status = status;
    }
    public TaskStatus getStatus(){
        return status;
    }
    public void setStatus(TaskStatus status){
        this.status = status;
    }
    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
    public void setDueDate(LocalDateTime dueDate){
        this.dueDate = dueDate;
    }
    public LocalDateTime getDueDate(){
        return dueDate;
    }
    public  void displayInfo(){
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.println("│                 TASK DETAILS                  │");
        System.out.println("└───────────────────────────────────────────────┘");
        System.out.printf("📋 Title: %s%n",title);
        System.out.printf("📝 Description: %s%n",description);
        System.out.printf("🏷️ Type: %s%n",getType());
        System.out.printf("⚡ Priority: %s     🔴Status: %s%n", priority.getLabel(),status.getLabel() );
        System.out.printf("📅 Due Date: %s%n",dueDate);
        System.out.printf("📁 Project: %s%n",projectName);
        System.out.printf("🕐 Created: %s%n",createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd  HH:mm")));
    }

}

