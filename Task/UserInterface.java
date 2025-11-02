package Task;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    Scanner sc = new Scanner(System.in);

    public void main(){

    }
    public void runManageTasks(){
        printHeader("ManageTasks");
        System.out.println("1.Add Task");
        System.out.println("2.Edit Tasks");
        System.out.println("3.View Tasks by Priority");
        System.out.println("4.Back to Main Menu");
        int choice = sc.nextInt();
        boolean endMenu = false;
        while (!endMenu) {
            switch (choice) {
                case 1:
                    runAddTask();
                    endMenu = true;
                    break;
                case 2:
                    runEditTask();
                    endMenu = true;
                    break;
                case 3:
                    runViewTasksBP();
                    endMenu = true;
                    break;
                case 4:
                    runMainMenu();
                    endMenu = true;
                    break;
                default:
                    System.out.println("Invalid choice ; Try again");
                    break;
            }
        }
    }
    public void runViewDashboard(){

    }
    public void runSearchFilter(){

    }
    public void printHeader(String header){
        System.out.println("------------------------------");
        System.out.print("-");
        for(int i = 0; i < 29 - header.length(); i++){
            if(i == (28 - header.length()) / 2){
                System.out.print(header);
            }
            else System.out.print(" ");
        }
        System.out.println("-");
        System.out.println("------------------------------");
    }
    public void runMainMenu(){
        printHeader("TaskManagerPRO");
        System.out.println("1.Manage Tasks");
        System.out.println("2.View Dashboard");
        System.out.println("3.Search/Filter Tasks");
        System.out.println("4.Exit");
        int choice = sc.nextInt();
        boolean endMenu = false;
        while (!endMenu) {
            switch (choice) {
                case 1:
                    runManageTasks();
                    endMenu = true;
                    break;
                case 2:
                    runViewDashboard();
                    endMenu = true;
                    break;
                case 3:
                    runSearchFilter();
                    endMenu = true;
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice ; Try again");
                    break;
            }
        }
    }
    public void runAddTask(){
        System.out.println("Enter Task type:");
        System.out.println("1.Simple Task");
        System.out.println("2.Recurring Task");
        System.out.println("3.Project Task");
        System.out.println("4.Back to Menu");
        int taskType = sc.nextInt();
        while (true) {
        }

    }
    public void runEditTask(){

    }
    public void runViewTasksBP(){
        printHeader("Tasks by Priority");
        TaskList taskList = new TaskList();
        List<Task> list = taskList.getTaskList();
        for(Task t : list){
            if(t.getPriority() == TaskPriority.Urgent){
                t.displayDetails();
                list.remove(t);
            }
        }
        for(Task t : list){
            if(t.getPriority() == TaskPriority.High){
                t.displayDetails();
                list.remove(t);
            }
        }
        for(Task t : list){
            if(t.getPriority() == TaskPriority.Medium){
                t.displayDetails();
                list.remove(t);
            }
        }
        for(Task t : list){
            if(t.getPriority() == TaskPriority.Low){
                t.displayDetails();
                list.remove(t);
            }
        }
        System.out.println();
        System.out.println("Enter 0 to Go back");
        while(true) {
            int choice = sc.nextInt();
            if(choice == 0){
                break;
            }
            System.out.println("Invalid choice ; Enter 0 to Go back");
        }
        runManageTasks();
    }
}
