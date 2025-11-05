package Task;

import java.time.LocalDate;

public class RecurringTask extends Task {
    public RecurringTask(String title, String description, TaskPriority priority, int[] dueDate, LocalDate CreatedAt) {
        super(title, description, priority, dueDate, CreatedAt);
    }

    @Override
    public void displayDetails() {
        System.out.println("Recurring Task → " + title);
        System.out.println("Description → " + description);
        System.out.println("Priority → " + priority);
        System.out.println("DeadLine → " + dueDate[1] + "-" + dueDate[2] + "-" + dueDate[3]);
        System.out.println("Created at → " + createdAt);
    }
    public String getTaskType() {
        return "RecurringTask";
    }
}
