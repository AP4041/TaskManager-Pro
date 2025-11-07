package Task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProjectTask extends Task {
    public ProjectTask(String title, String description, TaskPriority priority, int[] dueDate, LocalDate createdAt) {
        super(title, description, priority, dueDate, createdAt);
    }
    private List<Task> subTasks = new ArrayList<>();
    @Override
    public void displayDetails() {
        System.out.println("Project Task → " + title);
        System.out.println("Description → " + description);
        System.out.println("Priority → " + priority);
        System.out.println("DeadLine → " + dueDate[1] + "-" + dueDate[2] + "-" + dueDate[3]);
        System.out.println("Created at → " + createdAt);
        System.out.println("TaskList:");
        int counter = 1;
        for (Task task : subTasks) {
            System.out.print(counter + ". ");
            task.displayDetails();
            System.out.println();
        }
    }
    public String getTaskType() {
        return "ProjectTask";
    }

    public List<Task> getSubTasks() {
        return subTasks;
    }

    public void addSubTasks(Task subTask) {
        subTasks.add(subTask);
    }
}

