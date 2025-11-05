package Task;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    Scanner sc = new Scanner(System.in);

    public void main(){
        while(true) {
            runMainMenu();
        }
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
        TaskList taskList = new TaskList();
        int low = 0; int medium = 0; int high = 0; int urgent = 0;
        for(Task task : taskList.getTaskList()){
            TaskPriority taskPriority = task.getPriority();
            switch (taskPriority) {
                case High:
                    high++;
                    continue;
                case Medium:
                    medium++;
                    continue;
                case Low:
                    low++;
                    continue;
                case Urgent:
                    urgent++;
            }
        }
        int completedTasks = 0; int pendingTasks = 0; int inProgressTasks = 0;
        for(Task task : taskList.getTaskList()){
            TaskStatus taskStatus = task.getStatus();
            switch (taskStatus) {
                case Completed:
                    completedTasks++;
                    continue;
                case Pending:
                    pendingTasks++;
                    continue;
                case InProgress:
                    inProgressTasks++;
            }
        }
        System.out.println("Total tasks: " + taskList.getTaskList().size());
        System.out.println("Completed tasks: " + completedTasks + "(" + (completedTasks / taskList.getTaskList().size() * 100) + "%)");
        System.out.println("Pending tasks: " + pendingTasks);
        System.out.println("Tasks by priority: ");
        System.out.println("Urgent: " + urgent);
        System.out.println("High: " + high);
        System.out.println("Medium: " + medium);
        System.out.println("Low: " + low);
        System.out.println();
        System.out.println("Upcoming deadlines: ");
        for(Task task : taskList.getTaskList()){
            if(checkUpDeadlines(task).charAt(0) == 'Y'){
                System.out.println(task.getTitle() + " In " + checkUpDeadlines(task).charAt(1) + " Days.");
            }
        }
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
                    System.out.println("Shutting down, Bye till next time!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice ; Try again");
                    break;
            }
        }
    }
    public Task runAddTask(){
        System.out.println("Enter Task type:");
        System.out.println("1.Simple Task");
        System.out.println("2.Recurring Task");
        System.out.println("3.Project Task");
        System.out.println("4.Back to Menu");
        int taskType = sc.nextInt();
        switch(taskType) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                return null;
            default:
                System.out.println("Invalid choice , Back to Menu");
                return null;
        }
        System.out.println("Enter Task title:");
        String title = sc.next();
        System.out.println("Enter Task description:");
        String description = sc.nextLine();
        TaskPriority taskPriority;
        System.out.println("Enter Task priority: (Low: L, Medium: M, High: H, Urgent: U)");
        char priority = Character.toLowerCase(sc.next().charAt(0));
        while(true) {
            if(priority == 'u') {
                taskPriority = TaskPriority.Urgent;
                break;
            }
            else if(priority == 'h') {
                taskPriority = TaskPriority.High;
                break;
            }
            else if(priority == 'm') {
                taskPriority = TaskPriority.Medium;
                break;
            }
            else if(priority == 'l') {
                taskPriority = TaskPriority.Low;
                break;
            }
            System.out.println("Invalid task priority; (Low: L, Medium: M, High: H, Urgent: U)");
        }
        int[] dueDate = new int[3];
        LocalDate CreatedAt = LocalDate.now();
        System.out.println("Enter Due year:");
        while(true) {
            int dueYear = sc.nextInt();
            if (dueYear >= CreatedAt.getYear()) {
                dueDate[0] = dueYear;
                break;
            }
            System.out.println("Invalid due year; Try again");
        }
        System.out.println("Enter Due month:");
        while(true) {
            int dueMonth = sc.nextInt();
            if (dueMonth >= 0 && dueMonth <= 12) {
                if(dueDate[0] == CreatedAt.getYear() && dueMonth < CreatedAt.getMonthValue()) {
                    System.out.println("Invalid due month; Try again");
                    continue;
                }
                dueDate[1] = dueMonth;
                break;
            }
            System.out.println("Invalid due month; Try again");
        }
        System.out.println("Enter Due date:");
        while(true) {
            int temp_dueDate = sc.nextInt();
            if(temp_dueDate >= 0 && temp_dueDate <= 30) {
                if(dueDate[1] == CreatedAt.getMonthValue() && temp_dueDate < CreatedAt.getDayOfMonth()) {
                    System.out.println("Invalid due date; Try again");
                    continue;
                }
                dueDate[2] = temp_dueDate;
                break;
            }
            System.out.println("Invalid due date; Try again");
        }
        switch(taskType) {
            case 1:
                return addSimpleTask(title, description, taskPriority, dueDate, CreatedAt);
            case 2:
                return addRecurringTask(title, description, taskPriority, dueDate, CreatedAt);
            case 3:
                return addProjectTask(title, description, taskPriority, dueDate, CreatedAt);
        }
        runManageTasks();
        return null;
    }
    public void runEditTask(){
        printHeader("Edit Task");
        System.out.println("Enter number of which task to edit:");
        TaskList taskList = new TaskList();
        int counter = 1;
        for(Task t : taskList.getTaskList()){
            System.out.println(counter + ". " + t.getTitle());
        }
        while(true) {
            int taskId = sc.nextInt();
            if (taskId >= 1 && taskId <= taskList.getTaskList().size()) {
                editTask(taskList.getTaskList().get(taskId));
                break;
            }
            System.out.println("Invalid task id; 1 <= ID <= " + taskList.getTaskList().size());
        }
        runManageTasks();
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
    public Task addSimpleTask(String title, String description, TaskPriority priority, int[] dueDate, LocalDate CreatedAt){
        SimpleTask simpleTask = new SimpleTask(title, description, priority, dueDate, CreatedAt);
        TaskList taskList = new TaskList();
        taskList.addTask(simpleTask);
        System.out.println("Task " + simpleTask.getTitle() + " was added successfully");
        return simpleTask;
    }
    public Task addRecurringTask(String title, String description, TaskPriority priority, int[] dueDate, LocalDate CreatedAt){
        RecurringTask recurringTask = new RecurringTask(title, description, priority, dueDate, CreatedAt);
        TaskList taskList = new TaskList();
        taskList.addTask(recurringTask);
        System.out.println("Task " + recurringTask.getTitle() + " was added successfully");
        return recurringTask;
    }
    public Task addProjectTask(String title, String description,TaskPriority priority, int[] dueDate, LocalDate CreatedAt){
        ProjectTask projectTask = new ProjectTask(title, description,priority, dueDate, CreatedAt);
        while(true){
            System.out.println("Do you want to add Tasks to " + projectTask.getTitle() + " Project? [Y/N]");
            char choice = Character.toLowerCase(sc.next().charAt(0));
            if(choice == 'y'){
                Task task = runAddTask();
                if(task == null){
                    break;
                }
                projectTask.addSubTasks(task);
                continue;
            }
            else if(choice == 'n'){
                break;
            }
            System.out.println("Invalid choice ; Try again");
        }
        System.out.println("Task " + projectTask.getTitle() + " was added successfully");
        return projectTask;
    }
    public void editTask(Task task){
        if(task.getTaskType().equals("ProjectTask")){
            editProjectTask((ProjectTask) task);
        }
        else editTaskSR(task);
    }
    public void editProjectTask(ProjectTask task){
        System.out.println("Enter Task number which you want to edit (0 for " + task.getTitle() + ")");
        task.displayDetails();
        while(true) {
            int taskId = sc.nextInt();
            if(taskId >= 0 && taskId <= task.getSubTasks().size()){
                if(taskId == 0){
                    editTaskSR(task);
                    break;
                }
                else {
                    if(task.getSubTasks().get(taskId - 1).getTaskType().equals("ProjectTask")){
                        editProjectTask(task);
                        break;
                    }
                    else {
                        editTaskSR(task);
                        break;
                    }
                }
            }
            System.out.println("Invalid task id; 0 <= ID <= " + task.getSubTasks().size());
        }
    }
    public void editTaskSR(Task task){
        System.out.println("Enter Task title:");
        String title = sc.next();
        System.out.println("Enter Task description:");
        String description = sc.nextLine();
        TaskPriority taskPriority;
        System.out.println("Enter Task priority: (Low: L, Medium: M, High: H, Urgent: U)");
        char priority = Character.toLowerCase(sc.next().charAt(0));
        while(true) {
            if(priority == 'u') {
                taskPriority = TaskPriority.Urgent;
                break;
            }
            else if(priority == 'h') {
                taskPriority = TaskPriority.High;
                break;
            }
            else if(priority == 'm') {
                taskPriority = TaskPriority.Medium;
                break;
            }
            else if(priority == 'l') {
                taskPriority = TaskPriority.Low;
                break;
            }
            System.out.println("Invalid task priority; (Low: L, Medium: M, High: H, Urgent: U)");
        }
        int[] dueDate = new int[3];
        LocalDate CreatedAt = LocalDate.now();
        System.out.println("Enter Due year:");
        while(true) {
            int dueYear = sc.nextInt();
            if (dueYear >= CreatedAt.getYear()) {
                dueDate[0] = dueYear;
                break;
            }
            System.out.println("Invalid due year; Try again");
        }
        System.out.println("Enter Due month:");
        while(true) {
            int dueMonth = sc.nextInt();
            if (dueMonth >= 0 && dueMonth <= 12) {
                if(dueDate[0] == CreatedAt.getYear() && dueMonth < CreatedAt.getMonthValue()) {
                    System.out.println("Invalid due month; Try again");
                    continue;
                }
                dueDate[1] = dueMonth;
                break;
            }
            System.out.println("Invalid due month; Try again");
        }
        System.out.println("Enter Due date:");
        while(true) {
            int temp_dueDate = sc.nextInt();
            if(temp_dueDate >= 0 && temp_dueDate <= 30) {
                if(dueDate[1] == CreatedAt.getMonthValue() && temp_dueDate < CreatedAt.getDayOfMonth()) {
                    System.out.println("Invalid due date; Try again");
                    continue;
                }
                dueDate[2] = temp_dueDate;
                break;
            }
            System.out.println("Invalid due date; Try again");
        }
        task.setTitle(title);
        task.setDescription(description);
        task.setDueDate(dueDate);
        task.setPriority(taskPriority);
    }
    public String checkUpDeadlines(Task task){
        int[] dueDate = task.getDueDate();
        LocalDate now = LocalDate.now();
        if(dueDate[0] == now.getYear()) {
            if(dueDate[1] == now.getMonthValue()) {
                if(dueDate[2] - now.getDayOfMonth() <= 7) {
                    if(dueDate[2] - now.getDayOfMonth() <= 0) {
                        return "DeadLineAlreadyPassed";
                    }
                    else {
                        return "Y" + (dueDate[2] - now.getDayOfMonth());
                    }
                }
            }
        }
        return null;
    }
}
