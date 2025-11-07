package com.example;

import java.time.LocalDate;               
import java.time.format.DateTimeParseException;
import java.util.ArrayList;               
import java.util.List;
import java.util.Scanner;

enum Priority { LOW, MEDIUM, HIGH, URGENT }
enum Status { PENDING, IN_PROGRESS, COMPLETED }

abstract class Task {
    protected String title;        
    protected String description;  
    protected Priority priority;   
    protected LocalDate dueDate;   
    protected Status status;       

    
    public Task(String title, String description, Priority priority, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.status = Status.PENDING;
    }

    
    public String summary() {
        return String.format("%s [%s] - %s (Due: %s)",
                title, status, priority, dueDate == null ? "No due" : dueDate.toString());
    }

    
    public String details() {
        return "Title: " + title + "\nDesc: " + description + "\nPriority: " + priority +
                "\nStatus: " + status + "\nDue: " + (dueDate == null ? "N/A" : dueDate.toString());
    }

    
    public void markComplete() {
        this.status = Status.COMPLETED;
    }

    public String getTitle() { return title; }
    public Priority getPriority() { return priority; }
    public Status getStatus() { return status; }
    public LocalDate getDueDate() { return dueDate; }
}

class SimpleTask extends Task {
    public SimpleTask(String title, String description, Priority priority, LocalDate dueDate) {
        super(title, description, priority, dueDate);
    }
}

class Project {
    private String name;
    private String description;
    private List<Task> tasks;

    public Project(String name, String description) {
        this.name = name;
        this.description = description;
        this.tasks = new ArrayList<>();
    }

    public String getName() { return name; }
    public List<Task> getTasks() { return tasks; }
    public String getDescription() { return description; }

    
    public void addTask(Task t) { tasks.add(t); }

    
    public void removeTask(int index) {
        if (index >= 0 && index < tasks.size()) tasks.remove(index);
    }
}

public class answer {
    
    private static List<Project> projects = new ArrayList<>();  // همهٔ پروژه‌ها
    private static Scanner scanner = new Scanner(System.in);    // برای خواندن ورودی

    // متد اصلی
    public static void main(String[] args) {
        while (true) {
            showMainMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": manageProjects(); break;
                case "2": manageTasks(); break;
                case "3": showDashboard(); break;
                case "4": searchAndFilter(); break;
                case "0": System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice. Try again."); 
            }
        }
    }

    // منوی اصلی چاپ می‌شود
    private static void showMainMenu() {
        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("   TASK MANAGER PRO (Simple CLI)");
        System.out.println("╚════════════════════════════════╝");
        System.out.println("1. Manage Projects");
        System.out.println("2. Manage Tasks");
        System.out.println("3. View Dashboard");
        System.out.println("4. Search & Filter Tasks");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    // منوی مدیریت پروژه‌ها
    private static void manageProjects() {
        while (true) {
            System.out.println("\n--- Project Manager ---");
            System.out.println("1. Create New Project");
            System.out.println("2. View All Projects");
            System.out.println("3. Delete Project");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            String c = scanner.nextLine().trim();
            if (c.equals("1")) {
                System.out.print("Enter project name: ");
                String name = scanner.nextLine().trim();
                System.out.print("Enter project description: ");
                String desc = scanner.nextLine().trim();
                projects.add(new Project(name, desc));
                System.out.println("Project created.");
            } else if (c.equals("2")) {
                if (projects.isEmpty()) System.out.println("No projects.");
                for (int i = 0; i < projects.size(); i++) {
                    Project p = projects.get(i);
                    System.out.printf("%d. %s - %s (Tasks: %d)\n", i+1, p.getName(), p.getDescription(), p.getTasks().size());
                }
            } else if (c.equals("3")) {
                System.out.print("Enter project index to delete: ");
                int idx = readInt() - 1;
                if (idx >= 0 && idx < projects.size()) {
                    System.out.println("Deleted project: " + projects.get(idx).getName());
                    projects.remove(idx);
                } else System.out.println("Invalid index.");
            } else if (c.equals("0")) return;
            else System.out.println("Invalid choice.");
        }
    }

    // منوی مدیریت وظایف (اضافه، نمایش، حذف، تکمیل)
    private static void manageTasks() {
        if (projects.isEmpty()) {
            System.out.println("No projects yet. Create a project first.");
            return;
        }
        System.out.println("Select project:");
        for (int i = 0; i < projects.size(); i++) {
            System.out.printf("%d. %s\n", i+1, projects.get(i).getName());
        }
        int pIndex = readInt() - 1;
        if (pIndex < 0 || pIndex >= projects.size()) {
            System.out.println("Invalid project.");
            return;
        }
        Project project = projects.get(pIndex);

        while (true) {
            System.out.println("\n--- Task Manager for: " + project.getName() + " ---");
            System.out.println("1. Add New Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Mark Task Complete");
            System.out.println("4. Delete Task");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            String c = scanner.nextLine().trim();
            if (c.equals("1")) {
                System.out.print("Enter title: ");
                String title = scanner.nextLine().trim();
                System.out.print("Enter description: ");
                String desc = scanner.nextLine().trim();
                Priority pr = readPriority();
                LocalDate due = readDateOptional();
                Task t = new SimpleTask(title, desc, pr, due);
                project.addTask(t);
                System.out.println("Task added.");
            } else if (c.equals("2")) {
                List<Task> tasks = project.getTasks();
                if (tasks.isEmpty()) System.out.println("No tasks.");
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.printf("%d. %s\n", i+1, tasks.get(i).summary());
                }
            } else if (c.equals("3")) {
                System.out.print("Enter task index to mark complete: ");
                int idx = readInt() - 1;
                if (idx >= 0 && idx < project.getTasks().size()) {
                    project.getTasks().get(idx).markComplete();
                    System.out.println("Marked complete.");
                } else System.out.println("Invalid index.");
            } else if (c.equals("4")) {
                System.out.print("Enter task index to delete: ");
                int idx = readInt() - 1;
                if (idx >= 0 && idx < project.getTasks().size()) {
                    project.removeTask(idx);
                    System.out.println("Task removed.");
                } else System.out.println("Invalid index.");
            } else if (c.equals("0")) return;
            else System.out.println("Invalid choice.");
        }
    }

        private static void showDashboard() {
        int totalProjects = projects.size();
        int totalTasks = 0;
        int completed = 0;
        int pending = 0;
        int urgent = 0, high = 0, med = 0, low = 0;
        for (Project p : projects) {
            for (Task t : p.getTasks()) {
                totalTasks++;
                if (t.getStatus() == Status.COMPLETED) completed++;
                else pending++;
                switch (t.getPriority()) {
                    case URGENT: urgent++; break;
                    case HIGH: high++; break;
                    case MEDIUM: med++; break;
                    case LOW: low++; break;
                }
            }
        }
        System.out.println("\n--- DASHBOARD ---");
        System.out.println("Total Projects: " + totalProjects);
        System.out.println("Total Tasks: " + totalTasks);
        System.out.println("Completed: " + completed);
        System.out.println("Pending: " + pending);
        System.out.println("Priority - URGENT:" + urgent + " HIGH:" + high + " MEDIUM:" + med + " LOW:" + low);
    }

    
    private static void searchAndFilter() {
        System.out.println("\n--- Search & Filter ---");
        System.out.println("1. Filter by Priority");
        System.out.println("2. Find overdue tasks (due date before today)");
        System.out.println("0. Back");
        System.out.print("Choice: ");
        String c = scanner.nextLine().trim();
        if (c.equals("1")) {
            Priority p = readPriority();
            for (Project proj : projects) {
                for (Task t : proj.getTasks()) {
                    if (t.getPriority() == p) {
                        System.out.println("[" + proj.getName() + "] " + t.summary());
                    }
                }
            }
        } else if (c.equals("2")) {
            LocalDate today = LocalDate.now();
            for (Project proj : projects) {
                for (Task t : proj.getTasks()) {
                    if (t.getDueDate() != null && t.getDueDate().isBefore(today) && t.getStatus() != Status.COMPLETED) {
                        System.out.println("OVERDUE [" + proj.getName() + "] " + t.summary());
                    }
                }
            }
        } else if (c.equals("0")) return;
        else System.out.println("Invalid choice.");
    }

    
    private static Priority readPriority() {
        System.out.println("Select priority: 1.LOW 2.MEDIUM 3.HIGH 4.URGENT");
        while (true) {
            String s = scanner.nextLine().trim();
            switch (s) {
                case "1": return Priority.LOW;
                case "2": return Priority.MEDIUM;
                case "3": return Priority.HIGH;
                case "4": return Priority.URGENT;
                default: System.out.print("Invalid, choose 1-4: ");
            }
        }
    }

    
    private static int readInt() {
        while (true) {
            String s = scanner.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    
    private static LocalDate readDateOptional() {
        System.out.print("Enter due date (YYYY-MM-DD) or leave empty: ");
        String s = scanner.nextLine().trim();
        if (s.isEmpty()) return null;
        try {
            return LocalDate.parse(s);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Setting no due date.");
            return null;
        }
    }
}

