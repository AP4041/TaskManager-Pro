package Task;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    Scanner sc = new Scanner(System.in);
    private TaskList taskList = new TaskList();

    public void main() {
        while (true) {
            runMainMenu();
        }
    }

    public void runManageTasks() {
        printHeader("ManageTasks");
        System.out.println("1.Add Task");
        System.out.println("2.Edit Tasks");
        System.out.println("3.View Tasks by Priority");
        System.out.println("4.Back to Main Menu");
        int choice = safeNextInt();

        switch (choice) {
            case 1 -> runAddTask();
            case 2 -> runEditTask();
            case 3 -> runViewTasksBP();
            case 4 -> { return; }
            default -> System.out.println("Invalid choice ; Try again");
        }
    }

    public void runViewDashboard() {
        if (taskList.getTaskList().isEmpty()) {
            System.out.println("No tasks yet!");
            return;
        }

        int low = 0, medium = 0, high = 0, urgent = 0;
        int completedTasks = 0, pendingTasks = 0, inProgressTasks = 0;

        for (Task task : taskList.getTaskList()) {
            switch (task.getPriority()) {
                case High -> high++;
                case Medium -> medium++;
                case Low -> low++;
                case Urgent -> urgent++;
            }
            switch (task.getStatus()) {
                case Completed -> completedTasks++;
                case Pending -> pendingTasks++;
                case InProgress -> inProgressTasks++;
            }
        }

        System.out.println("Total tasks: " + taskList.getTaskList().size());
        System.out.println("Completed tasks: " + completedTasks);
        System.out.println("Pending tasks: " + pendingTasks);
        System.out.println("Urgent: " + urgent + " High: " + high +
                " Medium: " + medium + " Low: " + low);

        System.out.println("\nUpcoming deadlines:");
        for (Task task : taskList.getTaskList()) {
            String chk = checkUpDeadlines(task);
            if (chk != null && chk.startsWith("Y")) {
                System.out.println(task.getTitle() + " in " + chk.substring(1) + " days.");
            }
        }
    }

    public void runSearchFilter() {
        if (taskList.getTaskList().isEmpty()) {
            System.out.println("No tasks to search!");
            return;
        }

        printHeader("Search/Filter Tasks");
        System.out.println("1. Filter by Priority");
        System.out.println("2. Filter by Status");
        System.out.println("3. Overdue Tasks");
        System.out.println("4. Upcoming Tasks");
        System.out.println("5. Back");

        int choice = safeNextInt();
        sc.nextLine();

        List<Task> result = null;

        switch (choice) {
            case 1 -> {
                System.out.println("Choose priority (L/M/H/U):");
                String token = sc.nextLine().trim();
                if (token.isEmpty()) { System.out.println("Invalid input."); return; }
                char cp = Character.toLowerCase(token.charAt(0));

                TaskPriority p;
                if (cp == 'u') p = TaskPriority.Urgent;
                else if (cp == 'h') p = TaskPriority.High;
                else if (cp == 'm') p = TaskPriority.Medium;
                else if (cp == 'l') p = TaskPriority.Low;
                else { System.out.println("Invalid priority choice."); return; }

                result = taskList.filterByPriority(p);
            }
            case 2 -> {
                System.out.println("Choose status:");
                System.out.println("1. Completed");
                System.out.println("2. Pending");
                System.out.println("3. In Progress");
                int s = safeNextInt();
                TaskStatus st;
                if (s == 1) st = TaskStatus.Completed;
                else if (s == 2) st = TaskStatus.Pending;
                else if (s == 3) st = TaskStatus.InProgress;
                else { System.out.println("Invalid status choice."); return; }

                result = taskList.filterByStatus(st);
            }
            case 3 -> result = taskList.getOverdueTasks();
            case 4 -> result = taskList.getUpcomingTasks();
            case 5 -> { return; }
            default -> {
                System.out.println("Invalid choice!");
                return;
            }
        }

        if (result == null || result.isEmpty()) {
            System.out.println("No matching tasks found!");
        } else {
            System.out.println("\nFiltered Tasks:");
            for (Task t : result) {
                t.displayDetails();
            }
        }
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

    public void runMainMenu() {
        printHeader("TaskManagerPRO");
        System.out.println("1.Manage Tasks");
        System.out.println("2.View Dashboard");
        System.out.println("3.Search/Filter Tasks");
        System.out.println("4.Exit");

        int choice = safeNextInt();

        switch (choice) {
            case 1 -> runManageTasks();
            case 2 -> runViewDashboard();
            case 3 -> runSearchFilter();
            case 4 -> {
                System.out.println("Bye!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice!");
        }
    }

    public Task runAddTask() {
        System.out.println("Enter Task type:");
        System.out.println("1.Simple Task");
        System.out.println("2.Recurring Task");
        System.out.println("3.Project Task");
        System.out.println("4.Back");
        int type = safeNextInt();
        sc.nextLine();

        if (type == 4) return null;

        System.out.println("Enter title:");
        String title = sc.nextLine();
        System.out.println("Enter description:");
        String description = sc.nextLine();

        TaskPriority tp;
        while(true) {
            System.out.println("Enter priority (L/M/H/U):");
            String prToken = sc.nextLine().trim();
            char p = prToken.isEmpty() ? 'l' : Character.toLowerCase(prToken.charAt(0));
            if(p == 'l' || p == 'm' || p == 'h' || p == 'u') {
                if (p == 'u') tp = TaskPriority.Urgent;
                else if (p == 'h') tp = TaskPriority.High;
                else if (p == 'm') tp = TaskPriority.Medium;
                else tp = TaskPriority.Low;
                break;
            }
            else {
                System.out.println("Invalid priority choice.");
            }
        }
        int[] dueDate = inputDate();
        LocalDate now = LocalDate.now();

        Task t = null;
        switch (type) {
            case 1 -> t = new SimpleTask(title, description, tp, dueDate, now);
            case 2 -> t = new RecurringTask(title, description, tp, dueDate, now);
            case 3 -> t = new ProjectTask(title, description, tp, dueDate, now);
        }

        if (t != null) {
            taskList.addTask(t);
            System.out.println("Task added!");
        }

        return t;
    }

    public void runEditTask() {
        if (taskList.getTaskList().isEmpty()) {
            System.out.println("No tasks to edit!");
            return;
        }

        printHeader("Edit Task");
        for (int i = 0; i < taskList.getTaskList().size(); i++)
            System.out.println((i + 1) + ". " + taskList.getTaskList().get(i).getTitle());

        int index = safeNextInt() - 1;
        if (index < 0 || index >= taskList.getTaskList().size()) {
            System.out.println("Invalid index!");
            return;
        }

        Task t = taskList.getTaskList().get(index);

        while (true) {
            System.out.println("\n1.Edit Title");
            System.out.println("2.Edit Description");
            System.out.println("3.Edit Priority");
            System.out.println("4.Edit Due Date");
            System.out.println("5.Mark Complete ✅");
            System.out.println("6.Delete Task 🗑");
            System.out.println("7.Back");
            System.out.print("Choose: ");

            int ch = safeNextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> {
                    System.out.print("New title: ");
                    t.setTitle(sc.nextLine());
                }
                case 2 -> {
                    System.out.print("New description: ");
                    t.setDescription(sc.nextLine());
                }
                case 3 -> {
                    System.out.print("Priority (L/M/H/U): ");
                    String tmp = sc.nextLine().trim();
                    char pp = tmp.isEmpty() ? 'l' : Character.toLowerCase(tmp.charAt(0));
                    if (pp == 'u') t.setPriority(TaskPriority.Urgent);
                    else if (pp == 'h') t.setPriority(TaskPriority.High);
                    else if (pp == 'm') t.setPriority(TaskPriority.Medium);
                    else t.setPriority(TaskPriority.Low);
                }
                case 4 -> t.setDueDate(inputDate(LocalDate.now()));
                case 5 -> {
                    t.markAsCompleted();
                    System.out.println("✅ Marked as Completed!");
                }
                case 6 -> {
                    taskList.removeTask(t);
                    System.out.println("🗑 Task deleted!");
                    return;
                }
                case 7 -> { return; }
                default -> System.out.println("Invalid!");
            }
        }
    }

    public void runViewTasksBP() {
        printHeader("Tasks by Priority");
        if (taskList.getTaskList().isEmpty()) {
            System.out.println("No tasks!");
            return;
        }

        taskList.getTaskList().stream()
                .sorted((a, b) -> a.getPriority().compareTo(b.getPriority()))
                .forEach(Task::displayDetails);
    }

    private int[] inputDate(LocalDate minDate) {
        int year, month, day;
        while (true) {
            System.out.print("Enter due year (YYYY): ");
            if (!sc.hasNextInt()) { System.out.println("Invalid number. Try again."); sc.next(); continue; }
            year = sc.nextInt();
            if (year < minDate.getYear()) {
                System.out.println("Year cannot be before " + minDate.getYear() + ". Try again.");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Enter due month (1-12): ");
            if (!sc.hasNextInt()) { System.out.println("Invalid number. Try again."); sc.next(); continue; }
            month = sc.nextInt();
            if (month < 1 || month > 12) {
                System.out.println("Month must be between 1 and 12. Try again.");
                continue;
            }
            if (year == minDate.getYear() && month < minDate.getMonthValue()) {
                System.out.println("Month cannot be before current month (" + minDate.getMonthValue() + "). Try again.");
                continue;
            }
            break;
        }

        int maxDay;
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                maxDay = 31; break;
            case 4: case 6: case 9: case 11:
                maxDay = 30; break;
            case 2:
                boolean leap = ( (year % 4 == 0) && (year % 100 != 0) ) || (year % 400 == 0);
                maxDay = leap ? 29 : 28;
                break;
            default:
                maxDay = 31;
        }

        while (true) {
            System.out.print("Enter due day (1-" + maxDay + "): ");
            if (!sc.hasNextInt()) { System.out.println("Invalid number. Try again."); sc.next(); continue; }
            day = sc.nextInt();
            if (day < 1 || day > maxDay) {
                System.out.println("Day must be between 1 and " + maxDay + ". Try again");
                continue;
            }
            if (year == minDate.getYear() && month == minDate.getMonthValue() && day < minDate.getDayOfMonth()) {
                System.out.println("Day cannot be before today (" + minDate.getDayOfMonth() + "). Try again.");
                continue;
            }
            break;
        }

        sc.nextLine();
        return new int[]{year, month, day};
    }

    private int[] inputDate() {
        return inputDate(LocalDate.now());
    }

    public String checkUpDeadlines(Task task) {
        int[] d = task.getDueDate();
        LocalDate now = LocalDate.now();
        LocalDate due;
        try {
            due = LocalDate.of(d[0], d[1], d[2]);
        } catch (Exception ex) {
            return null;
        }

        long diff = ChronoUnit.DAYS.between(now, due);
        if (diff > 0 && diff <= 7) {
            return "Y" + diff;
        } else if (diff <= 0) {
            return "DeadLineAlreadyPassed";
        }
        return null;
    }

    private int safeNextInt() {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input; please enter a number.");
            sc.next();
        }
        return sc.nextInt();
    }
}
