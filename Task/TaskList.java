package Task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskList {
    private final List<Task> taskList = new ArrayList<Task>();
    public void addTask(Task task) {
        taskList.add(task);
    }
    public void removeTask(Task task) {
        taskList.remove(task);
    }
    public List<Task> getTaskList() {
        return taskList;
    }

    public List<Task> filterByPriority(TaskPriority priority) {
        return taskList.stream()
                .filter(t -> t.getPriority() == priority)
                .toList();
    }

    public List<Task> filterByStatus(TaskStatus status) {
        return taskList.stream()
                .filter(t -> t.getStatus() == status)
                .toList();
    }

    public List<Task> getOverdueTasks() {
        LocalDate now = LocalDate.now();
        return taskList.stream()
                .filter(t -> {
                    int[] d = t.getDueDate();
                    return LocalDate.of(d[0], d[1], d[2]).isBefore(now);
                })
                .toList();
    }

    public List<Task> getUpcomingTasks() {
        LocalDate now = LocalDate.now();
        return taskList.stream()
                .filter(t -> {
                    int[] d = t.getDueDate();
                    return !LocalDate.of(d[0], d[1], d[2]).isBefore(now);
                })
                .toList();
    }

}