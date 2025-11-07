package com.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

// Enum برای اولویت‌ها
class TaskPriority {
    public static final String LOW = "LOW";
    public static final String MEDIUM = "MEDIUM";
    public static final String HIGH = "HIGH";
    public static final String URGENT = "URGENT";
}

// Enum برای وضعیت‌ها
class TaskStatus {
    public static final String PENDING = "PENDING";
    public static final String IN_PROGRESS = "IN_PROGRESS";
    public static final String COMPLETED = "COMPLETED";
}

// کلاس تسک
class Task {
    private String id;
    private String title;
    private String description;
    private String taskType;
    private String priority;
    private String status;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private String projectId;

    public Task(String title, String description, String taskType, String priority, 
                LocalDateTime dueDate, String projectId) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.taskType = taskType;
        this.priority = priority;
        this.status = TaskStatus.PENDING;
        this.dueDate = dueDate;
        this.createdAt = LocalDateTime.now();
        this.projectId = projectId;
    }

    // Getter methods
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getTaskType() { return taskType; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public LocalDateTime getDueDate() { return dueDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getProjectId() { return projectId; }

    // Setter methods
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setPriority(String priority) { this.priority = priority; }
    public void setStatus(String status) { this.status = status; }
    public void setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; }

    public void markComplete() {
        this.status = TaskStatus.COMPLETED;
    }

    public boolean isOverdue() {
        return LocalDateTime.now().isAfter(dueDate) && !status.equals(TaskStatus.COMPLETED);
    }
}

// کلاس پروژه
class Project {
    private String id;
    private String name;
    private String description;
    private LocalDateTime createdAt;
    private List<String> taskIds;

    public Project(String name, String description) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.description = description;
        this.createdAt = LocalDateTime.now();
        this.taskIds = new ArrayList<>();
    }

    // Getter methods
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public List<String> getTaskIds() { return taskIds; }

    // Setter methods
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }

    public void addTask(String taskId) {
        taskIds.add(taskId);
    }

    public void removeTask(String taskId) {
        taskIds.remove(taskId);
    }

    public int getTaskCount() {
        return taskIds.size();
    }
}

// کلاس اصلی مدیریت
class TaskManager {
    private Map<String, Project> projects;
    private Map<String, Task> tasks;
    private Scanner scanner;

    public TaskManager() {
        this.projects = new HashMap<>();
        this.tasks = new HashMap<>();
        this.scanner = new Scanner(System.in);
       // initializeSampleData();
    }

    /*private void initializeSampleData() {
        // ایجاد پروژه‌های نمونه
        Project uniProject = new Project("University Assignments", "All university tasks");
        Project personalProject = new Project("Personal Projects", "Personal coding projects");
        
        projects.put(uniProject.getId(), uniProject);
        projects.put(personalProject.getId(), personalProject);

        // ایجاد تسک‌های نمونه
        LocalDateTime dueDate1 = LocalDateTime.now().plusDays(5);
        LocalDateTime dueDate2 = LocalDateTime.now().plusDays(3);
        
        Task task1 = new Task("Complete Math Homework", "Solve calculus problems", 
                             "Simple Task", TaskPriority.HIGH, dueDate1, uniProject.getId());
        Task task2 = new Task("Java Project", "Finish Task Manager", 
                             "Project Task", TaskPriority.URGENT, dueDate2, personalProject.getId());
        
        tasks.put(task1.getId(), task1);
        tasks.put(task2.getId(), task2);
        
        uniProject.addTask(task1.getId());
        personalProject.addTask(task2.getId());
        اینجا خودش دو تا تسک اضافه میکرد که برای تست بود همین صرفا
    } */
    

    public void displayMainMenu() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════════╗");
            System.out.println("║              TASK MANAGER PRO                ║");
            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.println(" 1.Manage Projects");
            System.out.println(" 2.Manage Tasks");
            System.out.println(" 3.View Dashboard");
            System.out.println(" 4.Search & Filter Tasks");
            System.out.println(" 0.Exit");
            System.out.print("\nEnter your choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    manageProjects();
                    break;
                case 2:
                    manageTasks();
                    break;
                case 3:
                    showDashboard();
                    break;
                case 4:
                    searchAndFilter();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void manageProjects() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════════╗");
            System.out.println("║               PROJECT MANAGER                ║");
            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.println(" 1.Create New Project");
            System.out.println(" 2.View All Projects");
            System.out.println(" 3.Edit Project");
            System.out.println(" 4.Delete Project");
            System.out.println(" 5.View Project Details");
            System.out.println(" 0.Back to Main Menu");
            System.out.print("\nEnter your choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    createProject();
                    break;
                case 2:
                    viewAllProjects();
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
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void createProject() {
        System.out.print("Enter project name: ");
        String name = scanner.nextLine();
        System.out.print("Enter project description: ");
        String description = scanner.nextLine();

        Project project = new Project(name, description);
        projects.put(project.getId(), project);
        System.out.println("Project '" + name + "' created successfully!");
    }

    private void viewAllProjects() {
        if (projects.isEmpty()) {
            System.out.println("No projects found!");
            return;
        }

        System.out.println("\n┌───────────────────────────────────────────────┐");
        System.out.println("│                 YOUR PROJECTS                 │");
        System.out.println("└───────────────────────────────────────────────┘");
        
        for (Project project : projects.values()) {
            int completedTasks = getCompletedTaskCountForProject(project.getId());
            int totalTasks = project.getTaskCount();
            int completionRate = totalTasks > 0 ? (completedTasks * 100) / totalTasks : 0;
            
            System.out.println(""+ project.getName());
            System.out.println(" Description: " + project.getDescription());
            System.out.println("Tasks: " + totalTasks + " |  Completion: " + completionRate + "%");
            System.out.println();
        }
    }

    private int getCompletedTaskCountForProject(String projectId) {
        int count = 0;
        for (String taskId : projects.get(projectId).getTaskIds()) {
            Task task = tasks.get(taskId);
            if (task != null && task.getStatus().equals(TaskStatus.COMPLETED)) {
                count++;
            }
        }
        return count;
    }

    private void manageTasks() {
        while (true) {
            System.out.println("\n╔══════════════════════════════════════════════╗");
            System.out.println("║                TASK MANAGER                  ║");
            System.out.println("╚══════════════════════════════════════════════╝");
            System.out.println(" 1.Add New Task");
            System.out.println(" 2.View All Tasks");
            System.out.println(" 3.Edit Task");
            System.out.println(" 4.Mark Task as Complete");
            System.out.println(" 5.Delete Task");
            System.out.println(" 6.View Tasks by Priority");
            System.out.println(" 0.Back to Main Menu");
            System.out.print("\nEnter your choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    addNewTask();
                    break;
                case 2:
                    viewAllTasks();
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
                    viewTasksByPriority();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void addNewTask() {
        if (projects.isEmpty()) {
            System.out.println("Please create a project first!");
            return;
        }

        System.out.println("\nSelect project:");
        List<Project> projectList = new ArrayList<>(projects.values());
        for (int i = 0; i < projectList.size(); i++) {
            System.out.println(" " + (i + 1) + ". " + projectList.get(i).getName());
        }

        int projectChoice = getIntInput() - 1;
        if (projectChoice < 0 || projectChoice >= projectList.size()) {
            System.out.println("Invalid project selection!");
            return;
        }

        Project selectedProject = projectList.get(projectChoice);

        System.out.print("Enter task title: ");
        String title = scanner.nextLine();
        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.println("\nSelect task type:");
        System.out.println(" 1. Simple Task");
        System.out.println(" 2. Recurring Task");
        System.out.println(" 3. Project Task");
        System.out.print("Choice: ");
        int typeChoice = getIntInput();
        String taskType = getTaskTypeFromChoice(typeChoice);

        System.out.println("\nSelect priority:");
        System.out.println(" 1.LOW");
        System.out.println(" 2.MEDIUM");
        System.out.println(" 3.HIGH");
        System.out.println(" 4.URGENT");
        System.out.print("Choice: ");
        int priorityChoice = getIntInput();
        String priority = getPriorityFromChoice(priorityChoice);

        System.out.print("Enter due date (YYYY-MM-DD): ");
        String dateInput = scanner.nextLine();
        LocalDateTime dueDate = LocalDateTime.parse(dateInput + "T18:00");

        Task task = new Task(title, description, taskType, priority, dueDate, selectedProject.getId());
        tasks.put(task.getId(), task);
        selectedProject.addTask(task.getId());

        System.out.println("Task '" + title + "' added successfully!");
    }

    private String getTaskTypeFromChoice(int choice) {
        switch (choice) {
            case 1: return "Simple Task";
            case 2: return "Recurring Task";
            case 3: return "Project Task";
            default: return "Simple Task";
        }
    }

    private String getPriorityFromChoice(int choice) {
        switch (choice) {
            case 1: return TaskPriority.LOW;
            case 2: return TaskPriority.MEDIUM;
            case 3: return TaskPriority.HIGH;
            case 4: return TaskPriority.URGENT;
            default: return TaskPriority.MEDIUM;
        }
    }

    private void viewAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println(" No tasks found!");
            return;
        }

        System.out.println("\n┌───────────────────────────────────────────────┐");
        System.out.println("│                  ALL TASKS                    │");
        System.out.println("└───────────────────────────────────────────────┘");

        for (Task task : tasks.values()) {
            Project project = projects.get(task.getProjectId());
            String projectName = project != null ? project.getName() : "No Project";
            
            System.out.println("  " + task.getTitle());
            System.out.println("  " + task.getDescription());
            System.out.println("  " + task.getPriority() + " | " + task.getStatus());
            System.out.println(" Due: " + formatDateTime(task.getDueDate()));
            System.out.println(" Project: " + projectName);
            System.out.println();
        }
    }

    private void showDashboard() {
        System.out.println("\n┌───────────────────────────────────────────────┐");
        System.out.println("│                 DASHBOARD                     │");
        System.out.println("└───────────────────────────────────────────────┘");

        int totalProjects = projects.size();
        int totalTasks = tasks.size();
        int completedTasks = getCompletedTaskCount();
        int completionRate = totalTasks > 0 ? (completedTasks * 100) / totalTasks : 0;

        System.out.println("Total Projects: " + totalProjects);
        System.out.println("Total Tasks: " + totalTasks);
        System.out.println("Completed: " + completedTasks + " (" + completionRate + "%)");
        System.out.println("Pending: " + (totalTasks - completedTasks));
        
        System.out.println("Priority Breakdown:");
        showPriorityBreakdown();
        
        System.out.println("Upcoming Deadlines:");
        showUpcomingDeadlines();
    }

    private int getCompletedTaskCount() {
        int count = 0;
        for (Task task : tasks.values()) {
            if (task.getStatus().equals(TaskStatus.COMPLETED)) {
                count++;
            }
        }
        return count;
    }

    private void showPriorityBreakdown() {
        Map<String, Integer> priorityCount = new HashMap<>();
        priorityCount.put(TaskPriority.URGENT, 0);
        priorityCount.put(TaskPriority.HIGH, 0);
        priorityCount.put(TaskPriority.MEDIUM, 0);
        priorityCount.put(TaskPriority.LOW, 0);

        for (Task task : tasks.values()) {
            priorityCount.put(task.getPriority(), priorityCount.get(task.getPriority()) + 1);
        }

        for (Map.Entry<String, Integer> entry : priorityCount.entrySet()) {
            System.out.println("   • " + entry.getKey() + ": " + entry.getValue() + " tasks");
        }
    }

    private void showUpcomingDeadlines() {
        List<Task> upcomingTasks = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime oneWeekLater = now.plusWeeks(1);

        for (Task task : tasks.values()) {
            if (!task.getStatus().equals(TaskStatus.COMPLETED) && 
                task.getDueDate().isAfter(now) && 
                task.getDueDate().isBefore(oneWeekLater)) {
                upcomingTasks.add(task);
            }
        }

        upcomingTasks.sort(Comparator.comparing(Task::getDueDate));

        for (int i = 0; i < Math.min(3, upcomingTasks.size()); i++) {
            Task task = upcomingTasks.get(i);
            long daysUntil = java.time.temporal.ChronoUnit.DAYS.between(now, task.getDueDate());
            String timeText = daysUntil == 0 ? "Today" : 
                            daysUntil == 1 ? "Tomorrow" : 
                            "In " + daysUntil + " days";
            
            System.out.println("   • " + timeText + ": " + task.getTitle());
        }
    }

    private void searchAndFilter() {
        System.out.println("\n Search & Filter Options:");
        System.out.println(" 1. Filter by Priority");
        System.out.println(" 2. Filter by Status");
        System.out.println(" 3. Search by Title");
        System.out.println(" 0. Back");
        System.out.print("Choice: ");

        int choice = getIntInput();
        switch (choice) {
            case 1:
                filterByPriority();
                break;
            case 2:
                filterByStatus();
                break;
            case 3:
                searchByTitle();
                break;
            case 0:
                return;
            default:
                System.out.println("Invalid choice!");
        }
    }

    private void filterByPriority() {
        System.out.println("\nSelect priority to filter:");
        System.out.println(" 1.LOW");
        System.out.println(" 2.MEDIUM");
        System.out.println(" 3.HIGH");
        System.out.println(" 4.URGENT");
        System.out.print("Choice: ");
        
        int choice = getIntInput();
        String priority = getPriorityFromChoice(choice);
        
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║              " + priority + " TASKS           ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        boolean found = false;
        for (Task task : tasks.values()) {
            if (task.getPriority().equals(priority)) {
                Project project = projects.get(task.getProjectId());
                String projectName = project != null ? project.getName() : "No Project";
                
                System.out.println(" " + (found ? "  " : "1.") + " " + task.getStatus() + " " + task.getTitle());
                System.out.println("Due: " + formatDateTime(task.getDueDate()) + " | " + projectName);
                System.out.println();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No tasks found with " + priority + " priority!");
        }
    }


    private void markTaskComplete() {
        List<Task> incompleteTasks = new ArrayList<>();
        for (Task task : tasks.values()) {
            if (!task.getStatus().equals(TaskStatus.COMPLETED)) {
                incompleteTasks.add(task);
            }
        }

        if (incompleteTasks.isEmpty()) {
            System.out.println(" All tasks are already completed!");
            return;
        }

        System.out.println("\nSelect task to mark complete:");
        for (int i = 0; i < incompleteTasks.size(); i++) {
            System.out.println(" " + (i + 1) + ". " + incompleteTasks.get(i).getTitle() + " [" + 
                             incompleteTasks.get(i).getStatus() + "]");
        }

        int choice = getIntInput() - 1;
        if (choice >= 0 && choice < incompleteTasks.size()) {
            Task task = incompleteTasks.get(choice);
            task.markComplete();
            System.out.println("Task '" + task.getTitle() + "' marked as COMPLETED!");
        } else {
            System.out.println("Invalid choice!");
        }
    }

    private void viewTasksByPriority() {
        String[] priorities = {TaskPriority.URGENT, TaskPriority.HIGH, TaskPriority.MEDIUM, TaskPriority.LOW};
        
        for (String priority : priorities) {
            System.out.println("\n╔══════════════════════════════════════════════╗");
            System.out.println("║              " + priority + " TASKS           ║");
            System.out.println("╚══════════════════════════════════════════════╝");
            
            boolean found = false;
            for (Task task : tasks.values()) {
                if (task.getPriority().equals(priority)) {
                    System.out.println("  " + task.getTitle());
                    System.out.println("  " + formatDateTime(task.getDueDate()));
                    System.out.println("  " + task.getDescription());
                    System.out.println();
                    found = true;
                }
            }
            
            if (!found) {
                System.out.println("No " + priority + " priority tasks!");
            }
        }
    }

    private int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private String formatDateTime(LocalDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return dateTime.format(formatter);
    }

    private void editProject() { /*وقت نکردم */ }
    private void deleteProject() { /* وقت نکردم */ }
    private void viewProjectDetails() { /* وقت نکردم */ }
    private void editTask() {
    if (tasks.isEmpty()) {
        System.out.println(" No tasks found!");
        return;
    }

    System.out.println("\nSelect task to edit:");
    List<Task> taskList = new ArrayList<>(tasks.values());
    
    for (int i = 0; i < taskList.size(); i++) {
        Task task = taskList.get(i);
        System.out.println(" " + (i + 1) + ". " + task.getTitle() + " [" + task.getStatus() + "]");
    }

    System.out.print("Enter task number to edit: ");
    int choice = getIntInput() - 1;
    
    if (choice < 0 || choice >= taskList.size()) {
        System.out.println("Invalid selection!");
        return;
    }

    Task task = taskList.get(choice);
    
    System.out.println("\n┌───────────────────────────────────────────────┐");
    System.out.println("│               EDITING TASK                   │");
    System.out.println("└───────────────────────────────────────────────┘");
    
    // ویرایش عنوان
    System.out.print("Enter new title (current: " + task.getTitle() + "): ");
    String newTitle = scanner.nextLine();
    if (!newTitle.trim().isEmpty()) {
        task.setTitle(newTitle);
    }

    // ویرایش توضیحات
    System.out.print("Enter new description (current: " + task.getDescription() + "): ");
    String newDescription = scanner.nextLine();
    if (!newDescription.trim().isEmpty()) {
        task.setDescription(newDescription);
    }

    System.out.println(" Task updated successfully!");
}
private void deleteTask() {
    if (tasks.isEmpty()) {
        System.out.println(" No tasks found!");
        return;
    }

    System.out.println("\nSelect task to delete:");
    List<Task> taskList = new ArrayList<>(tasks.values());
    
    for (int i = 0; i < taskList.size(); i++) {
        Task task = taskList.get(i);
        Project project = projects.get(task.getProjectId());
        String projectName = (project != null) ? project.getName() : "No Project";
        
        System.out.println(" " + (i + 1) + ". " + task.getTitle() + 
                         " [" + task.getStatus() + "] - " + projectName);
    }

    System.out.print("Enter task number to delete (0 to cancel): ");
    int choice = getIntInput();
    
    if (choice == 0) {
        System.out.println(" Deletion cancelled.");
        return;
    }
    
    if (choice < 1 || choice > taskList.size()) {
        System.out.println(" Invalid selection!");
        return;
    }

    Task taskToDelete = taskList.get(choice - 1);
    
    // تایید حذف
    System.out.print("Are you sure you want to delete '" + taskToDelete.getTitle() + "'? (y/n): ");
    String confirm = scanner.nextLine();

    if (confirm.equalsIgnoreCase("y")) {
        // حذف از پروژه مربوطه
        String projectId = taskToDelete.getProjectId();
        Project project = projects.get(projectId);
        if (project != null) {
            project.removeTask(taskToDelete.getId());
            System.out.println("✅ Removed from project: " + project.getName());
        }
        
        // حذف از لیست اصلی
        tasks.remove(taskToDelete.getId());
        System.out.println(" Task '" + taskToDelete.getTitle() + "' deleted successfully!");
    } else {
        System.out.println(" Deletion cancelled.");
    }
}
    private void filterByStatus() { /* بازم وقت نکردم */ }
    private void searchByTitle() { /* وقت نشد */ }
}

// کلاس اصلی برای اجرای برنامه
public class TaskManagerPro {
    public static void main(String[] args) {
        System.out.println("Starting Task Manager Pro:)");
        TaskManager manager = new TaskManager();
        manager.displayMainMenu();
    }
}