package org.example;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner input = new Scanner(System.in);

        boolean exit = false;

        while(!exit) {
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║              TASK MANAGER PRO        ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.println("1. Manage Projects");
            System.out.println("2. Manage Tasks");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            String choice = input.nextLine();

            switch(choice) {
                case "1":
                    manageProjects(manager, input);
                    break;
                case "2":
                    manageTasks(manager, input);
                    break;
                case "0":
                    exit = true;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again!");
            }
        }
        input.close();
    }

    private static void manageProjects(TaskManager manager, Scanner input) {
        boolean back = false;
        while(!back) {
            System.out.println("\nProject Menu:");
            System.out.println("1. Add Project");
            System.out.println("2. Remove Project");
            System.out.println("3. Show All Projects");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            String choice = input.nextLine();

            switch(choice) {
                case "1":
                    manager.addProject();
                    break;
                case "2":
                    manager.removeproject();
                    break;
                case "3":
                    manager.showallprojects();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void manageTasks(TaskManager manager, Scanner input) {
        if(manager == null) return;
        boolean back = false;
        while(!back) {
            System.out.println("\nTask Menu:");
            System.out.println("1. Add Task to Project");
            System.out.println("2. Show Tasks in Project");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            String choice = input.nextLine();

            switch(choice) {
                case "1":
                    System.out.print("Enter project name: ");
                    String pname = input.nextLine();
                    Project p = manager.findproject(pname);
                    if(p == null) {
                        System.out.println("Project not found!");
                        break;
                    }
                    System.out.print("Task title: ");
                    String title = input.nextLine();
                    System.out.print("Task description: ");
                    String desc = input.nextLine();
                    System.out.print("Due date (YYYY-MM-DD): ");
                    LocalDate due = LocalDate.parse(input.nextLine());
                    System.out.println("Priority (LOW, MEDIUM, HIGH, URGENT): ");
                    TaskPriority prio = TaskPriority.valueOf(input.nextLine().toUpperCase());
                    // نمونه اضافه کردن SimpleTask
                    SimpleTask task = new SimpleTask(title, desc, due, prio);
                    p.addTask(task);
                    break;
                case "2":
                    System.out.print("Enter project name: ");
                    String pname2 = input.nextLine();
                    Project p2 = manager.findproject(pname2);
                    if(p2 != null) {
                        p2.showallTask();
                    } else {
                        System.out.println("Project not found!");
                    }
                    break;

                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}