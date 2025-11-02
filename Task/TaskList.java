package Task;

import java.util.List;

public class TaskList {
    public List<Task> taskList;
    public void addTask(Task task) {
        taskList.add(task);
    }
    public void removeTask(Task task) {
        taskList.remove(task);
    }
    public List<Task> getTaskList() {
        return taskList;
    }
}