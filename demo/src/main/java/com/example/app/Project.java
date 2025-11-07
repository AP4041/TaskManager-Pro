package com.example.app;

public class Project {
    String name;
    String description;

    Task[] tasks = new Task[100];
    int taskCount = 0;

    public Project (String name, String description){
        this.name = name;
        this.description = description;
    }
    public void showInfo() {
        System.out.println("name :" + name);
        System.out.println("description :" + description);
    }
    public int getCompelection() {
        if(taskCount == 0)
            return 0;
            
            int done = 0;

            for(int i = 0; i <= taskCount; i++){
                if(tasks[i].status.equals("Completed")){
                    done++ ;
                }
            }

            return (done * 100)/ taskCount;
        
    }
}
