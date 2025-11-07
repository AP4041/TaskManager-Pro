import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class TaskManagerPro {
    private static final Scanner IN = new Scanner(System.in);
    private static final TaskManager manager = new TaskManager();
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        seedSampleData();
        mainMenuLoop();
    }

    private static void seedSampleData() {
        Project uni = manager.createProject("University Assignments", "All university related tasks");
        Project personal = manager.createProject("Personal Projects", "Personal coding projects");

        manager.addTaskToProject(uni.getId(), new SimpleTask("Complete Math Homework", "Solve calculus problems (Ch. 5–8)",
                TaskPriority.HIGH, LocalDateTime.now().plusDays(1)));
        manager.addTaskToProject(uni.getId(), new SimpleTask("Prepare Java Presentation", "Slides and demo",
                TaskPriority.MEDIUM, LocalDateTime.now().plusDays(3)));
        manager.addTaskToProject(personal.getId(), new RecurringTask("Daily Stretch", "10-minute stretching",
                TaskPriority.LOW, LocalDateTime.now().plusDays(0).withHour(7).withMinute(0), Recurrence.DAILY));
    }

    private static void mainMenuLoop() {
        while (true) {
            clearScreen();
            printHeader("TASK MANAGER PRO");
            System.out.println(" 1. 📁 Manage Projects");
            System.out.println(" 2. ✅ Manage Tasks");
            System.out.println(" 3. 📊 View Dashboard");
            System.out.println(" 4. 🔍 Search & Filter Tasks");
            System.out.println(" 0. 🚪 Exit\n");
            System.out.print("Enter your choice: ");
            String choice = IN.nextLine().trim();
            switch (choice) {
                case "1": projectMenu(); break;
                case "2": taskMenu(); break;
                case "3": viewDashboard(); pause(); break;
                case "4": searchAndFilterMenu(); break;
                case "0": System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid choice"); pause();
            }
        }
    }

    private static void projectMenu() {
        while (true) {
            clearScreen();
            printHeader("PROJECT MANAGER");
            System.out.println(" 1. ➕ Create New Project");
            System.out.println(" 2. 👁️ View All Projects");
            System.out.println(" 3. 📝 Edit Project");
            System.out.println(" 4. 🗑️ Delete Project");
            System.out.println(" 5. 📋 View Project Details");
            System.out.println(" 0. ↩️ Back to Main Menu\n");
            System.out.print("Choice: ");
            String c = IN.nextLine().trim();
            switch (c) {
                case "1": createProjectFlow(); break;
                case "2": viewAllProjects(); pause(); break;
                case "3": editProjectFlow(); break;
                case "4": deleteProjectFlow(); break;
                case "5": viewProjectDetailsFlow(); break;
                case "0": return;
                default: System.out.println("Invalid choice"); pause();
            }
        }
    }

    private static void createProjectFlow() {
        System.out.print("Enter project name: ");
        String name = IN.nextLine().trim();
        System.out.print("Enter project description: ");
        String desc = IN.nextLine().trim();
        Project p = manager.createProject(name, desc);
        System.out.println("✅ Project '" + p.getName() + "' created successfully!");
        pause();
    }

    private static void viewAllProjects() {
        clearScreen();
        printHeader("YOUR PROJECTS");
        List<Project> ps = manager.getAllProjects();
        if (ps.isEmpty()) {
            System.out.println("(No projects yet)");
            return;
        }
        for (Project p : ps) {
            System.out.println(" 🎯 " + p.getName());
            System.out.println("   📝 Description: " + p.getDescription());
            System.out.println("   ✅ Tasks: " + p.getTasks().size() + " | 📊 Completion: " + p.completionPercentage() + "%\n");
        }
    }

    private static void editProjectFlow() {
        viewAllProjects();
        System.out.print("Enter project id to edit (or blank to cancel): ");
        String id = IN.nextLine().trim();
        if (id.isEmpty()) return;
        Project p = manager.getProject(id);
        if (p == null) { System.out.println("Project not found"); pause(); return; }
        System.out.print("New name (leave blank to keep '" + p.getName() + "'): ");
        String name = IN.nextLine().trim();
        System.out.print("New description (leave blank to keep): ");
        String desc = IN.nextLine().trim();
        if (!name.isEmpty()) p.setName(name);
        if (!desc.isEmpty()) p.setDescription(desc);
        System.out.println("✅ Project updated.");
        pause();
    }

    private static void deleteProjectFlow() {
        viewAllProjects();
        System.out.print("Enter project id to delete (or blank to cancel): ");
        String id = IN.nextLine().trim();
        if (id.isEmpty()) return;
        boolean ok = manager.deleteProject(id);
        System.out.println(ok ? "✅ Project deleted." : "Project not found.");
        pause();
    }

    private static void viewProjectDetailsFlow() {
        viewAllProjects();
        System.out.print("Enter project id to view details (or blank to cancel): ");
        String id = IN.nextLine().trim();
        if (id.isEmpty()) return;
        Project p = manager.getProject(id);
        if (p == null) { System.out.println("Project not found"); pause(); return; }
        clearScreen();
        printHeader("PROJECT DETAILS - " + p.getName());
        System.out.println("Description: " + p.getDescription());
        System.out.println("Tasks: " + p.getTasks().size() + " | Completion: " + p.completionPercentage() + "%\n");
        for (Task t : p.getTasks()) printTaskSummary(t);
        pause();
    }

    private static void taskMenu() {
        while (true) {
            clearScreen();
            printHeader("TASK MANAGER");
            System.out.println(" 1. ➕ Add New Task");
            System.out.println(" 2. 👁️ View All Tasks");
            System.out.println(" 3. ✏️ Edit Task");
            System.out.println(" 4. ✅ Mark Task as Complete");
            System.out.println(" 5. 🗑️ Delete Task");
            System.out.println(" 6. 📅 View Tasks by Priority");
            System.out.println(" 0. ↩️ Back to Main Menu\n");
            System.out.print("Choice: ");
            String c = IN.nextLine().trim();
            switch (c) {
                case "1": addTaskFlow(); break;
                case "2": viewAllTasks(); pause(); break;
                case "3": editTaskFlow(); break;
                case "4": markTaskCompleteFlow(); break;
                case "5": deleteTaskFlow(); break;
                case "6": viewByPriorityFlow(); pause(); break;
                case "0": return;
                default: System.out.println("Invalid choice"); pause();
            }
        }
    }

    private static void addTaskFlow() {
        List<Project> projects = manager.getAllProjects();
        if (projects.isEmpty()) {
            System.out.println("You must create a project first."); pause(); return;
        }
        System.out.println("Select project:");
        for (Project p : projects) System.out.println(" " + p.getId() + ": " + p.getName());
        System.out.print("Project id: ");
        String pid = IN.nextLine().trim();
        Project chosen = manager.getProject(pid);
        if (chosen == null) { System.out.println("Invalid project"); pause(); return; }

        System.out.print("Enter task title: ");
        String title = IN.nextLine().trim();
        System.out.print("Enter description: ");
        String desc = IN.nextLine().trim();

        System.out.println("Select task type:\n 1. Simple Task\n 2. Recurring Task\n 3. Project Task");
        String type = IN.nextLine().trim();

        System.out.println("Select priority:\n 1. LOW\n 2. MEDIUM\n 3. HIGH\n 4. URGENT");
        String pchoice = IN.nextLine().trim();
        TaskPriority priority = TaskPriority.fromChoice(pchoice);

        LocalDateTime due = null;
        System.out.print("Enter due date (YYYY-MM-DD HH:mm) or blank: ");
        String dueStr = IN.nextLine().trim();
        if (!dueStr.isEmpty()) {
            try { due = LocalDateTime.parse(dueStr, DATE_FMT); }
            catch (Exception e) { System.out.println("Invalid date format, ignoring due date."); }
        }

        Task task = null;
        if ("1".equals(type)) {
            task = new SimpleTask(title, desc, priority, due);
        } else if ("2".equals(type)) {
            System.out.println("Recurring options: 1. DAILY 2. WEEKLY 3. MONTHLY");
            String r = IN.nextLine().trim();
            Recurrence rec = Recurrence.fromChoice(r);
            task = new RecurringTask(title, desc, priority, due, rec);
        } else {
            task = new ProjectTask(title, desc, priority, due);
            // Allow adding subtasks? Keep simple for now.
        }
        manager.addTaskToProject(chosen.getId(), task);
        System.out.println("✅ Task '" + title + "' added successfully!");
        pause();
    }

    private static void viewAllTasks() {
        clearScreen();
        printHeader("ALL TASKS");
        List<Task> tasks = manager.getAllTasks();
        if (tasks.isEmpty()) { System.out.println("(No tasks)"); return; }
        for (Task t : tasks) printTaskDetails(t);
    }

    private static void editTaskFlow() {
        viewAllTasks();
        System.out.print("Enter task id to edit (or blank to cancel): ");
        String id = IN.nextLine().trim();
        if (id.isEmpty()) return;
        Task t = manager.getTask(id);
        if (t == null) { System.out.println("Task not found"); pause(); return; }
        System.out.print("New title (blank to keep '" + t.getTitle() + "'): ");
        String nt = IN.nextLine().trim(); if (!nt.isEmpty()) t.setTitle(nt);
        System.out.print("New description (blank to keep): ");
        String nd = IN.nextLine().trim(); if (!nd.isEmpty()) t.setDescription(nd);
        System.out.println("Priority: 1.LOW 2.MEDIUM 3.HIGH 4.URGENT (blank to keep)");
        String pchoice = IN.nextLine().trim(); if (!pchoice.isEmpty()) t.setPriority(TaskPriority.fromChoice(pchoice));
        System.out.print("New due date (YYYY-MM-DD HH:mm) or blank to keep/remove: ");
        String dueStr = IN.nextLine().trim();
        if (dueStr.isEmpty()) { /* keep existing */ }
        else if (dueStr.equalsIgnoreCase("remove")) t.setDueDate(null);
        else {
            try { t.setDueDate(LocalDateTime.parse(dueStr, DATE_FMT)); }
            catch (Exception e) { System.out.println("Invalid date format, ignoring."); }
        }
        System.out.println("✅ Task updated."); pause();
    }

    private static void markTaskCompleteFlow() {
        viewAllTasks();
        System.out.print("Enter task id to mark complete (or blank to cancel): ");
        String id = IN.nextLine().trim(); if (id.isEmpty()) return;
        Task t = manager.getTask(id);
        if (t == null) { System.out.println("Task not found"); pause(); return; }
        t.setStatus(TaskStatus.COMPLETED);
        System.out.println("🎉 Task '" + t.getTitle() + "' marked as COMPLETED!"); pause();
    }

    private static void deleteTaskFlow() {
        viewAllTasks();
        System.out.print("Enter task id to delete (or blank to cancel): ");
        String id = IN.nextLine().trim(); if (id.isEmpty()) return;
        boolean ok = manager.deleteTask(id);
        System.out.println(ok ? "✅ Task deleted." : "Task not found."); pause();
    }

    private static void viewByPriorityFlow() {
        System.out.println("Select priority: 1.LOW 2.MEDIUM 3.HIGH 4.URGENT");
        String p = IN.nextLine().trim();
        TaskPriority priority = TaskPriority.fromChoice(p);
        clearScreen(); printHeader(priority.name() + " PRIORITY TASKS");
        List<Task> tasks = manager.getTasksByPriority(priority);
        if (tasks.isEmpty()) System.out.println("(No tasks)");
        for (Task t : tasks) printTaskSummary(t);
    }

    private static void searchAndFilterMenu() {
        while (true) {
            clearScreen(); printHeader("SEARCH & FILTER");
            System.out.println("1. Filter by Priority");
            System.out.println("2. Filter by Status");
            System.out.println("3. Filter by Project");
            System.out.println("4. Search by Title/Description");
            System.out.println("5. View Overdue / Today / This Week");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            String c = IN.nextLine().trim();
            switch (c) {
                case "1": filterByPriority(); break;
                case "2": filterByStatus(); break;
                case "3": filterByProject(); break;
                case "4": searchByText(); break;
                case "5": viewTimeframes(); break;
                case "0": return;
                default: System.out.println("Invalid"); pause();
            }
        }
    }

    private static void filterByPriority() {
        System.out.println("Select priority: 1.LOW 2.MEDIUM 3.HIGH 4.URGENT");
        String p = IN.nextLine().trim(); TaskPriority pr = TaskPriority.fromChoice(p);
        List<Task> tasks = manager.getTasksByPriority(pr);
        clearScreen(); printHeader("FILTER - " + pr.name());
        for (Task t : tasks) printTaskDetails(t);
        pause();
    }

    private static void filterByStatus() {
        System.out.println("Select status: 1.PENDING 2.IN_PROGRESS 3.COMPLETED");
        String s = IN.nextLine().trim();
        TaskStatus st = TaskStatus.fromChoice(s);
        List<Task> tasks = manager.getTasksByStatus(st);
        clearScreen(); printHeader("FILTER - " + st.name());
        for (Task t : tasks) printTaskDetails(t);
        pause();
    }

    private static void filterByProject() {
        viewAllProjects(); System.out.print("Enter project id: ");
        String id = IN.nextLine().trim();
        Project p = manager.getProject(id); if (p==null) { System.out.println("Not found"); pause(); return; }
        clearScreen(); printHeader("PROJECT - " + p.getName());
        for (Task t : p.getTasks()) printTaskDetails(t);
        pause();
    }

    private static void searchByText() {
        System.out.print("Enter search text: "); String q = IN.nextLine().trim();
        List<Task> tasks = manager.search(q);
        clearScreen(); printHeader("SEARCH RESULTS for '" + q + "'");
        for (Task t : tasks) printTaskDetails(t);
        pause();
    }

    private static void viewTimeframes() {
        System.out.println("1. Overdue\n2. Today\n3. This Week"); String c = IN.nextLine().trim();
        LocalDate today = LocalDate.now();
        List<Task> results = new ArrayList<>();
        switch (c) {
            case "1": results = manager.getOverdueTasks(); break;
            case "2": results = manager.getTasksForDay(today); break;
            case "3": results = manager.getTasksForWeek(today); break;
            default: System.out.println("Invalid"); pause(); return;
        }
        clearScreen(); printHeader("TIMEFRAME VIEW");
        for (Task t : results) printTaskDetails(t);
        pause();
    }

    private static void viewDashboard() {
        clearScreen(); printHeader("DASHBOARD");
        System.out.println(" 📊 Total Projects: " + manager.getAllProjects().size());
        System.out.println(" 📋 Total Tasks: " + manager.getAllTasks().size());
        long completed = manager.getAllTasks().stream().filter(t -> t.getStatus()==TaskStatus.COMPLETED).count();
        System.out.println(" ✅ Completed: " + completed + " (" + (manager.getAllTasks().isEmpty()?0:(completed*100/manager.getAllTasks().size())) + "%)");
        long pending = manager.getAllTasks().stream().filter(t -> t.getStatus()==TaskStatus.PENDING).count();
        System.out.println(" ⏳ Pending: " + pending);
        System.out.println(" ⚡ Priority Breakdown:");
        for (TaskPriority p : TaskPriority.values()) System.out.println("   • " + p.name() + ": " + manager.getTasksByPriority(p).size() + " tasks");
        System.out.println(" 📅 Upcoming Deadlines:");
        manager.getTasksForDay(LocalDate.now().plusDays(1)).forEach(t -> System.out.println("   • Tomorrow: " + t.getTitle()));
        manager.getTasksForDay(LocalDate.now().plusDays(3)).forEach(t -> System.out.println("   • In 3 days: " + t.getTitle()));
    }

    private static void printHeader(String title) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println(String.format("║%s║", centerText(title, 46)));
        System.out.println("╚══════════════════════════════════════════════╝\n");
    }

    private static String centerText(String s, int width) {
        if (s.length() >= width) return " " + s.substring(0, width-2) + " ";
        int pad = (width - s.length())/2;
        return "" + " ".repeat(Math.max(0,pad)) + s + " ".repeat(Math.max(0,width - s.length() - pad));
    }

    private static void printTaskSummary(Task t) {
        System.out.println(" " + t.getId() + ". " + t.getTitle());
        System.out.println("    📅 Due: " + (t.getDueDate()==null?"-":t.getDueDate().format(DATE_FMT)) + " | 🎯 " + t.getProjectName());
    }

    private static void printTaskDetails(Task t) {
        System.out.println("┌───────────────────────────────────────────────┐");
        System.out.println("│                 TASK DETAILS                  │");
        System.out.println("└───────────────────────────────────────────────┘");
        System.out.println(" 📋 Title: " + t.getTitle());
        System.out.println(" 📝 Description: " + t.getDescription());
        System.out.println(" 🏷️ Type: " + t.getClass().getSimpleName());
        System.out.println(" ⚡ Priority: " + t.getPriority().name() + "      🔴 Status: " + t.getStatus().name());
        System.out.println(" 📅 Due Date: " + (t.getDueDate()==null?"-":t.getDueDate().format(DATE_FMT)));
        System.out.println(" 📁 Project: " + t.getProjectName());
        System.out.println(" 🕐 Created: " + t.getCreatedAt().format(DATE_FMT));
        System.out.println();
    }

    private static void pause() { System.out.println("\nPress Enter to continue..."); IN.nextLine(); }
    private static void clearScreen() { System.out.print("\033[H\033[2J"); System.out.flush(); }

}

enum TaskPriority { LOW, MEDIUM, HIGH, URGENT;
    static TaskPriority fromChoice(String c) {
        switch (c) {
            case "1": return LOW; case "2": return MEDIUM; case "3": return HIGH; case "4": return URGENT;
            default: return MEDIUM;
        }
    }
}

enum TaskStatus { PENDING, IN_PROGRESS, COMPLETED;
    static TaskStatus fromChoice(String c) {
        switch (c) { case "1": return PENDING; case "2": return IN_PROGRESS; case "3": return COMPLETED; default: return PENDING; }
    }
}

enum Recurrence { NONE, DAILY, WEEKLY, MONTHLY;
    static Recurrence fromChoice(String c) {
        switch (c) { case "1": return DAILY; case "2": return WEEKLY; case "3": return MONTHLY; default: return NONE; }
    }
}

abstract class Task {
    private final String id = UUID.randomUUID().toString().substring(0,6);
    private String title;
    private String description;
    private TaskPriority priority;
    private TaskStatus status = TaskStatus.PENDING;
    private LocalDateTime dueDate;
    private final LocalDateTime createdAt = LocalDateTime.now();
    private String projectId;

    Task(String title, String description, TaskPriority priority, LocalDateTime dueDate) {
        this.title = title; this.description = description; this.priority = priority; this.dueDate = dueDate;
    }

    String getId() { return id; }
    String getTitle() { return title; }
    void setTitle(String t) { title = t; }
    String getDescription() { return description; }
    void setDescription(String d) { description = d; }
    TaskPriority getPriority() { return priority; }
    void setPriority(TaskPriority p) { priority = p; }
    TaskStatus getStatus() { return status; }
    void setStatus(TaskStatus s) { status = s; }
    LocalDateTime getDueDate() { return dueDate; }
    void setDueDate(LocalDateTime d) { dueDate = d; }
    LocalDateTime getCreatedAt() { return createdAt; }
    void setProjectId(String pid) { projectId = pid; }
    String getProjectId() { return projectId; }
    String getProjectName() { return TaskManager.lookupProjectName(projectId); }
}

class SimpleTask extends Task { SimpleTask(String t, String d, TaskPriority p, LocalDateTime due) { super(t,d,p,due); } }

class RecurringTask extends Task {
    private Recurrence recurrence = Recurrence.DAILY;
    RecurringTask(String t, String d, TaskPriority p, LocalDateTime due, Recurrence r) { super(t,d,p,due); this.recurrence = r; }
    Recurrence getRecurrence() { return recurrence; }
}

class ProjectTask extends Task {
    private final List<Task> subTasks = new ArrayList<>();
    ProjectTask(String t, String d, TaskPriority p, LocalDateTime due) { super(t,d,p,due); }
    void addSubtask(Task t) { subTasks.add(t); }
    List<Task> getSubtasks() { return subTasks; }
}

class Project {
    private final String id = UUID.randomUUID().toString().substring(0,6);
    private String name;
    private String description;
    private final List<Task> tasks = new ArrayList<>();

    Project(String name, String description) { this.name = name; this.description = description; }
    String getId() { return id; }
    String getName() { return name; }
    void setName(String n) { name = n; }
    String getDescription() { return description; }
    void setDescription(String d) { description = d; }
    List<Task> getTasks() { return tasks; }
    void addTask(Task t) { tasks.add(t); }
    boolean removeTask(Task t) { return tasks.remove(t); }
    int completionPercentage() {
        if (tasks.isEmpty()) return 0;
        long done = tasks.stream().filter(tt -> tt.getStatus()==TaskStatus.COMPLETED).count();
        return (int)(done * 100 / tasks.size());
    }
}

class TaskManager {
    private final Map<String, Project> projects = new LinkedHashMap<>();
    private final Map<String, Task> tasks = new LinkedHashMap<>();
    private static TaskManager instanceForLookup;

    TaskManager() { instanceForLookup = this; }

    Project createProject(String name, String desc) {
        Project p = new Project(name, desc); projects.put(p.getId(), p); return p;
    }
    List<Project> getAllProjects() { return new ArrayList<>(projects.values()); }
    Project getProject(String id) { return projects.get(id); }
    boolean deleteProject(String id) {
        Project p = projects.remove(id);
        if (p==null) return false;
        for (Task t : new ArrayList<>(p.getTasks())) { tasks.remove(t.getId()); }
        return true;
    }

    void addTaskToProject(String projectId, Task t) {
        Project p = projects.get(projectId);
        if (p==null) throw new IllegalArgumentException("Project not found");
        p.addTask(t); t.setProjectId(projectId); tasks.put(t.getId(), t);
    }

    List<Task> getAllTasks() { return new ArrayList<>(tasks.values()); }
    Task getTask(String id) { return tasks.get(id); }
    boolean deleteTask(String id) {
        Task t = tasks.remove(id); if (t==null) return false;
        Project p = projects.get(t.getProjectId()); if (p!=null) p.removeTask(t);
        return true;
    }

    List<Task> getTasksByPriority(TaskPriority p) { List<Task> out=new ArrayList<>(); for (Task t: tasks.values()) if (t.getPriority()==p) out.add(t); return out; }
    List<Task> getTasksByStatus(TaskStatus s) { List<Task> out=new ArrayList<>(); for (Task t: tasks.values()) if (t.getStatus()==s) out.add(t); return out; }
    List<Task> search(String q) { q=q.toLowerCase(); List<Task> out=new ArrayList<>(); for (Task t: tasks.values()) if (t.getTitle().toLowerCase().contains(q)||t.getDescription().toLowerCase().contains(q)) out.add(t); return out; }

    List<Task> getOverdueTasks() {
        LocalDateTime now = LocalDateTime.now(); List<Task> out=new ArrayList<>();
        for (Task t: tasks.values()) if (t.getDueDate()!=null && t.getDueDate().isBefore(now) && t.getStatus()!=TaskStatus.COMPLETED) out.add(t);
        return out;
    }

    List<Task> getTasksForDay(LocalDate day) {
        List<Task> out=new ArrayList<>();
        for (Task t: tasks.values()) if (t.getDueDate()!=null && t.getDueDate().toLocalDate().isEqual(day)) out.add(t);
        return out;
    }

    List<Task> getTasksForWeek(LocalDate day) {
        LocalDate start = day.with(DayOfWeek.MONDAY);
        LocalDate end = start.plusDays(6);
        List<Task> out=new ArrayList<>();
        for (Task t: tasks.values()) if (t.getDueDate()!=null) {
            LocalDate d = t.getDueDate().toLocalDate(); if (!d.isBefore(start) && !d.isAfter(end)) out.add(t);
        }
        return out;
    }

    static String lookupProjectName(String pid) {
        if (pid==null) return "(none)";
        if (instanceForLookup==null) return "(unknown)";
        Project p = instanceForLookup.projects.get(pid); return p==null?"(unknown)":p.getName();
    }
}
