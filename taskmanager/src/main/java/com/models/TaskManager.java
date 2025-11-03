package com.models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import com.models.Task.Task;
import com.models.Task.SimpleTask;
import com.models.Task.RecurringTask;
import com.models.Task.ProjectTask;
import java.util.concurrent.atomic.AtomicInteger;

public class TaskManager {

    private final List<Project> projects = new ArrayList<>();
    private final List<Task> tasks = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private final AtomicInteger taskIdGen = new AtomicInteger(1);
    private int projectId = 1;

    public void start(){
        while (true){
            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║                TASK MANAGER Pro              ║");
            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.println(" 1. 📁 Manage Projects ");
            System.out.println(" 2. ✅ Manage Tasks ");
            System.out.println(" 3. 📊 View Dashboard ");
            System.out.println(" 4. 🔍 Search & Filter Tasks ");
            System.out.println(" 0. 🚪 Exit");
            System.out.println("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    manageProjects();
                    break;
                case 2:
                    tasksManager();
                    break;
                case 3:
                    viewDashboard();
                    break;
                case 4:
                    SearchFilter();
                    break;
                case 0:
                    System.out.println("Exiting menu ... GoodBye 👋!");
                    return;
                
                default:
                    System.out.println("⚠️Invalid Choice! Plaese Try Again:");
                    break;
            }
        }
    }
    private void manageProjects(){
        while (true){
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║               PROJECT MANAGER                ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println("1. ➕ Create New Project");
        System.out.println("2. 👁️ View All Projects");
        System.out.println("3. 📝 Edit Project");
        System.out.println("4. 🗑️ Delete Project");
        System.out.println("5. 📋 View Project Details");
        System.out.println("0. ↩️ Back to Main Menu");
        System.out.println("Enter your choice: ");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                createProject();
                break;
            case 2:
                viewProjects();
                break;
            case 3:
                editProject();
                break;
            case 4:
                deleteProject();
                break;
            case 5:
                viewProjectDetails();
                break;
            case 0:
                start();
                break;
            default:
                System.out.println("⚠️ Invalid Choice! Try Again.");
                break;
            }
        }
    }
    private void tasksManager(){
        while(true){
            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║                TASK MANAGER                  ║");
            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.println("1. ➕ Add New Task ");
            System.out.println("2. 👁️ View All Tasks");
            System.out.println("3. ✏️ Edit Task");
            System.out.println("4. ✅ Mark Task as Complete");
            System.out.println("5. 🗑️ Delete Task");
            System.out.println("6. 📅 View Tasks by Priority");
            System.out.println("0. ↩️ Back to Main Menu");
            System.out.println("Enter Your Choice:");
            int choice =scanner.nextInt();
            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    vewAlltask();
                    break;
                case 3:
                    editTask();
                    break;
                case 4:
                    markTaskComplete();
                    break;
                case 5:
                    deleteTask();  
                    break; 
                case 6:
                    viewTaskbyPrio();
                    break;
                case 0:
                    start();
                    break;
                default:
                System.out.println("⚠️Invalid choice! Please Try Again.");   
            }
        }
    }
    
    private void addTask(){
    if(projects.isEmpty()){
        System.out.println("❌ No projects available. Create a project first!");
        return;
    }

    System.out.println("Select project:");
    for(int i = 0; i < projects.size(); i++){
        System.out.printf("%d. %s%n", i + 1, projects.get(i).getName());
    }
    scanner.nextLine();
    int projectChoice = Integer.parseInt(scanner.nextLine()) - 1;
    if(projectChoice < 0 || projectChoice >= projects.size()){
        System.out.println("⚠️ Invalid  choice!");
        return;
    }
    Project selectedProject = projects.get(projectChoice);

    System.out.print("Enter task title: ");
    String title = scanner.nextLine();
    System.out.print("Enter task description: ");
    scanner.nextLine();
    String description = scanner.nextLine();

    System.out.println("Select task type:");
    System.out.println("1. Simple Task");
    System.out.println("2. Recurring Task");
    System.out.println("3. Project Task");
    int typeChoice = Integer.parseInt(scanner.nextLine());

    System.out.println("Select priority:");
    System.out.println("1. 🔵 LOW");
    System.out.println("2. 🟢 MEDIUM");
    System.out.println("3. 🟡 HIGH");
    System.out.println("4. 🔴 URGENT");
    int priorityChoice = Integer.parseInt(scanner.nextLine());

    TaskPriority priority;
    switch(priorityChoice){
        case 1:
            priority = TaskPriority.LOW;
            break;
        case 2:
            priority = TaskPriority.MEDIUM;
            break;
        case 3:
            priority = TaskPriority.HIGH;
            break;
        case 4:
            priority = TaskPriority.URGENT;
            break;
        default:
            priority = TaskPriority.MEDIUM;
    }

    System.out.print("🗓️ Enter due date (yyyy/MM/dd): ");
    LocalDateTime dueDate;
    try {
        String dateInput = scanner.nextLine();
        dueDate = LocalDate.parse(dateInput, DateTimeFormatter.ofPattern("yyyy/MM/dd")).atStartOfDay();
    } catch (Exception e) {
        System.out.println("⚠️ Invalid date format! Use yyyy/MM/dd");
        return;
    }

    int taskId = taskIdGen.getAndIncrement();
    Task newTask;
    if(typeChoice == 1) 
       newTask = new SimpleTask(taskId, title, description, selectedProject.getName(), priority, dueDate);
    else if(typeChoice == 2) 
        newTask = new RecurringTask(taskId, title, description, selectedProject.getName(), priority, dueDate);
    else
        newTask = new ProjectTask(taskId, title, description, selectedProject.getName(), priority, dueDate);

    selectedProject.addTask(newTask);
    tasks.add(newTask);
    System.out.printf("✅ Task '%s' added successfully!%n", title);
}

    private void vewAlltask(){
        if(tasks.isEmpty()){
            System.out.println("❌ No Task Available");
        }
        for(Task task : tasks){
            task.displayInfo();
        }

    }
    private void editTask(){
        if(tasks.isEmpty()){
        System.out.println("❌ No tasks available to edit!");
        return;
    }
    System.out.println("📋 Select a task to edit:");
    for(int i = 0 ; i<tasks.size() ; i++){
        System.out.printf( "project: ",i + 1, tasks.get(i).getTitle(), tasks.get(i).getTitle());
    }
    System.out.print("Enter task number: ");
    int choice = scanner.nextInt();
    scanner.nextLine(); 

    if(choice < 1 || choice > tasks.size()){
        System.out.println("⚠️ Invalid choice!");
        return;
    }

    Task task = tasks.get(choice - 1);

    System.out.println("Editing Task: " + task.getTitle());
    System.out.print("Enter new title: ");
    String newTitle = scanner.nextLine();
    if(!newTitle.isEmpty()){
     task.setTitle(newTitle);
    }
    System.out.print("Enter new description: ");

    String newDesc = scanner.nextLine();
    if (!newDesc.isEmpty()) task.setDescription(newDesc);

    System.out.println("Select new priority:");
    System.out.println("1. 🔵 LOW");
    System.out.println("2. 🟢 MEDIUM");
    System.out.println("3. 🟡 HIGH");
    System.out.println("4. 🔴 URGENT");
    System.out.print("Choice: ");
    int Choice = scanner.nextInt();
    scanner.nextLine();

    if(Choice >= 1 && Choice <= 4){
        switch (Choice){
            case 1 : 
                task.setPriority(TaskPriority.LOW);
                break;
            case 2 :
                task.setPriority(TaskPriority.MEDIUM);
                break;
            case 3 :
                task.setPriority(TaskPriority.HIGH);
                break;
            case 4 :
                task.setPriority(TaskPriority.URGENT);
                break;
        }
    }

    System.out.print("🗓️Enter new due date (yyyy/MM/dd) or leave empty to keep: ");
    String newDateStr = scanner.nextLine();
    if(!newDateStr.isEmpty()){
        try {
            LocalDateTime newDate = LocalDate.parse(newDateStr, DateTimeFormatter.ofPattern("yyyy/MM/dd")).atStartOfDay();
            task.setDueDate(newDate);
        } catch (Exception e){
            System.out.println("⚠️Invalid date format! Skipping date update.");
        }
    }
    System.out.println("✅ Task updated successfully!");

    }
    private void markTaskComplete(){

        if(projects.isEmpty()) {
            System.out.println("❌ No projects available!");
            return;
        }

        System.out.println("Select a project:");
        for(int i = 0; i < projects.size(); i++){
            System.out.printf("%d. %s%n", i + 1, projects.get(i).getName());
        }
        int projectChoice = scanner.nextInt();
        scanner.nextLine(); 

        if(projectChoice < 1 || projectChoice >projects.size()){
            System.out.println(" Invalid project choice!");
            return;
        }
        Project selectedProject = projects.get(projectChoice - 1);
        List<Task> taskList = selectedProject.getTasks();
        if(taskList.isEmpty()) {
            System.out.println("❌ No Tasks Found In This Project!");
            return;
        }
    
        System.out.println("Select a task to mark as completed:");
        for(int i = 0; i < taskList.size(); i++){
            Task t = taskList.get(i);
             System.out.printf("%d. %s [%s]%n", i + 1, t.getTitle(), t.getStatus());
        }
       int taskChoice = scanner.nextInt();
       scanner.nextLine();

       if(taskChoice < 1 || taskChoice > taskList.size()){
          System.out.println("⚠️ Invalid task choice!");
          return;
        }

        Task selectedTask = taskList.get(taskChoice - 1);
        if(selectedTask.getStatus() == TaskStatus.COMPLETED){
           System.out.println("✅ Task is marked as completed!");
           return;
        }
        selectedTask.setStatus(TaskStatus.COMPLETED);
        System.out.printf( "✅ Task '%s' marked as COMPLETED successfully!%n", selectedTask.getTitle());
    }

    private void deleteTask(){

        if(projects.isEmpty()){
           System.out.println("❌ No Projects Available.");
           return;
        }
        System.out.println("Select a project:");
        for(int i = 0; i < projects.size(); i++){
            System.out.println((i + 1) + ". " + projects.get(i).getName());
        }

        int projectChoice = scanner.nextInt();
        scanner.nextLine();
        Project selectedProject = projects.get(projectChoice - 1);
        List<Task> tasks = selectedProject.getTasks();

        if(tasks.isEmpty()){
           System.out.println("❌ No Tasks In This Project.");
           return;
        }
        System.out.println("Select a task to delete:");
        for(int i = 0; i < tasks.size(); i++){
           System.out.println((i + 1) + ". " + tasks.get(i).getTitle());
        }
        int taskChoice = scanner.nextInt();
        scanner.nextLine();
        Task removed = tasks.remove(taskChoice - 1);
        this.tasks.remove(removed);
        System.out.println("🗑️ Task '" + removed.getTitle() + "''  deleted successfully!");
    }

    private void viewTaskbyPrio(){
        if(projects.isEmpty()){
            System.out.println("❌ No Projects Found!");
        }
        System.out.println("Enter A Priority: ");
        System.out.println("1. 🔵 LOW");
        System.out.println("2. 🟢 MEDIUM");
        System.out.println("3. 🟡 HIGH");
        System.out.println("4. 🔴 URGENT");
        int choice = scanner.nextInt();
        TaskPriority selected = null;
        switch(choice){
            case 1:
            selected = TaskPriority.LOW;
            break;
            case 2:
            selected = TaskPriority.MEDIUM;
            break;
            case 3:
            selected = TaskPriority.HIGH;
            break;
            case 4:
            selected = TaskPriority.URGENT;
            break;
            default:
             selected =null;
        }
        if(selected == null){
            System.out.println("⚠️ Invalid Choice! Try Again.");
            return;
        }

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.printf("║          %s PRIORITY TASKS                ║%n",selected.name());
        System.out.println("╚══════════════════════════════════════════════╝");
        int count = 0;
        for(Project project:projects){
            for(Task task:project.getTasks()){
                if(task.getPriority() == selected){

                    count++;
                    System.out.printf(" %d. %s %s%n",count, selected.getLabel(), task.getTitle());
                    System.out.printf("  📅 Due: %s | 🎯 %s%n",task.getDueDate(), project.getName());
                }
            }
        }
        if (count == 0){
            System.out.println("📭 No Tasks Found With This Priority.");
        }
    }

    private void viewDashboard(){
        List<Task> upcomingTasks = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();

        int totalProject = projects.size() , totalTasks = 0;
        int completed =0 , pending =0;
        int urgent = 0, high = 0 , medium = 0 , low = 0;

        for(Project project:projects){
            for(Task task:tasks){
                totalTasks++;
                if(task.getStatus() == TaskStatus.COMPLETED)
                   completed++;
                else
                   pending++;
                if (task.getPriority() == TaskPriority.URGENT) 
                   urgent++;
                else if (task.getPriority() == TaskPriority.HIGH)
                   high++;
                else if (task.getPriority() == TaskPriority.MEDIUM)
                   medium++;
                else if (task.getPriority() == TaskPriority.LOW)
                   low++; 
                if (task.getDueDate() != null && task.getStatus() != TaskStatus.COMPLETED && task.getDueDate().isAfter(now) && task.getDueDate().isBefore(now.plusDays(3))){
                    upcomingTasks.add(task);  
                }   
            }

        }

        double completionRate = (totalTasks == 0) ? 0 : ((double) completed / totalTasks) * 100;

        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.println("│                 DASHBOARD                     │");
        System.out.println("└───────────────────────────────────────────────┘");
        if(projects.isEmpty()){
            System.out.println("❌ No Projects Found!");
            return;
        }
        System.out.println("📊 Total Projects: "+ totalProject);
        System.out.println("📋 Total Tasks: " + totalTasks);
        System.out.println("✅ Completed: " + completed + " (" + completionRate+ "%)");
        System.out.println("⏳ Pending: " + pending);
        System.out.println("⚡ Priority Breakdown:");
        System.out.println("   • 🔴 URGENT: " + urgent +" tasks");
        System.out.println("   • 🟡 HIGH: "+ high + " tasks");
        System.out.println("   • 🟢 MEDIUM: " + medium + "tasks");
        System.out.println("   • 🔵 LOW: " + low + "tasks");
        System.out.println("📅 Upcoming Deadlines:");
        if (upcomingTasks.isEmpty()){
            System.out.println(" No upcoming tasks in next 3 days.");
        }
        else{
            for(Task task : upcomingTasks){
            long daysLeft = java.time.Duration.between(now, task.getDueDate()).toDays();
            System.out.printf("   • In %d days: %s ", daysLeft, task.getTitle());
            }
        }
        System.out.println();
    }

    private void SearchFilter(){
    if (projects.isEmpty()) {
        System.out.println("⚠️ No projects to search!");
        return;
    }

    System.out.print("Enter keyword or status (PENDING, IN_PROGRESS, COMPLETED): ");
    String keyword = scanner.nextLine().toLowerCase();

    boolean found = false;
    for (Project project:projects){
        for (Task task:project.getTasks()){
            if (task.getTitle().toLowerCase().contains(keyword) || task.getDescription().toLowerCase().contains(keyword) || task.getStatus().name().equalsIgnoreCase(keyword)){
                task.displayInfo();
                found = true;
            }
        }
    }
    if (!found)
      System.out.println("❌ No matching tasks found.");
    }

    private void createProject(){

        scanner.nextLine();
        System.out.println("Enter project name:");
        String name = scanner.nextLine();

        System.out.println("Enter project description:");
        String description = scanner.nextLine();

        Project project = new Project(projectId++, name, description);
        projects.add(project);

        System.out.println("✅ Project '" + name + "' Created Successfully!");
    }
   
    private void viewProjects(){
        if (projects.isEmpty()) {
            System.out.println("❌ No Projects Available.");
            return;
        }
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.println("│                 YOUR PROJECTS                 │");
        System.out.println("└───────────────────────────────────────────────┘");
        for (Project p : projects){
            p.displayInfo();
            System.out.println();
        }
    }

    private void editProject(){
        if(projects.isEmpty()){
          System.out.println("❌ No projects available to edit.");
          return;
        }
        viewProjects();
        System.out.println("Enter project ID to edit:");
        int id = scanner.nextInt();
        Project project = findProjectById(id);
        if(project == null){
           System.out.println("❌ Project not found!");
          return;
        }
        System.out.println("Enter new name:");
        String newName = scanner.nextLine();
        if(!newName.isEmpty()) 
           project.setName(newName);
        System.out.print("Enter new description (or press Enter to keep current):");
        String newDesc = scanner.nextLine();
        if(!newDesc.isEmpty())
           project.setDescription(newDesc);
        System.out.println("✅ Project updated successfully!");
    }
   
    private Project findProjectById(int id){
        for(Project p : projects){
            if(p.getId() == id)
             return p;
        }
        return null;
    }
    private void deleteProject(){
        if(projects.isEmpty()){
            System.out.println("❌ No projects to delete!");
            return;
        }
        viewProjects();
        System.out.print("Enter project ID to delete:");
        int id = scanner.nextInt();
        Project project = findProjectById(id);
        if(project == null){
            System.out.println("❌ Project not found!");
            return;
        }
        projects.remove(project);
        System.out.println("🗑️ Project '" + project.getName() + "' deleted successfully!");
    }

    private void viewProjectDetails(){
        if(projects.isEmpty()){
            System.out.println("❌ There is no project!");
            return;
        }
        for(Project project : projects){
            project.displayInfo();
        }

    }
}

