package Task;

import java.time.LocalDate;

public class SimpleTask extends Task {
    public SimpleTask(String title, String description, TaskPriority priority, int[] dueDate, LocalDate CreatedAt) {
        super(title, description, priority, dueDate, CreatedAt);
    }

    @Override
    public void displayDetails() {
        System.out.println("Simple Task → " + title);
        System.out.println("Description → " + description);
        System.out.println("Priority → " + priority);
        System.out.println("DeadLine → " + dueDate[1] + "-" + dueDate[2] + "-" + dueDate[3]);
        System.out.println("Created at → " + createdAt);
    }
    public String getTaskType() {
        return "SimpleTask";
    }
}
