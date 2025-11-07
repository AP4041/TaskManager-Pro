package Task;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Task {
    protected String title;
    protected String description;
    protected TaskPriority priority;
    protected TaskStatus status;
    protected int[] dueDate = new int[3];
    protected LocalDate createdAt;

    public Task(String title, String description, TaskPriority priority, int[] dueDate, LocalDate createdAt) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.status = TaskStatus.Pending;
        this.createdAt = LocalDate.now();
        this.status = TaskStatus.Pending;
    }

    public abstract void displayDetails();
    public abstract String getTaskType();

    public void markAsCompleted() {
        this.status = TaskStatus.Completed;
    }

    public void markAsInProgress() {
        this.status = TaskStatus.InProgress;
    }

    public TaskStatus getStatus() { return status; }
    public TaskPriority getPriority() { return priority; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int[] getDueDate() { return dueDate; }
    public String getCreatedAt() { return createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")); }
    public void setDueDate(int[] dueDate) { this.dueDate = dueDate; }
    public void setPriority(TaskPriority priority) { this.priority = priority; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setStatus(TaskStatus status) { this.status = status; }
}
