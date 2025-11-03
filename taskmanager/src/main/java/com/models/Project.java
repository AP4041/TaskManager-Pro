package com.models;

import com.models.Task.Task;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private int id;
    private String name;
    private String description;
    private final List<Task> tasks = new ArrayList<>();
    public Project(int id , String name , String description){
        this.id = id;
        this.name = name;
        this.description= description;
    }
    public int getId(){
        return id;
    }
    public void setName( String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setDescription(String description){
        this.description=description;
    }
    public String getDescription(){
        return description;
    }
    public List<Task> getTasks(){
        return tasks;
    }

    public void addTask( Task task){
        tasks.add(task);
    }
    public void removeTask(Task task){
        tasks.remove(task);
    }
    public double completionRate(){
        if(tasks.isEmpty())
            return 0.0;
        long completed = tasks.stream().filter(t -> t.getStatus() == TaskStatus.COMPLETED).count();
        
        return ((double)completed/tasks.size())*100.0;
    }
    public void displayInfo(){
        System.out.printf("🎯  %s%n",name);
        System.out.printf("📝 Description: %s%n",description);
        System.out.printf("✅ Tasks: %d | 📊 Completion: %.2f%%%n",tasks.size(),completionRate());
       }





    
}