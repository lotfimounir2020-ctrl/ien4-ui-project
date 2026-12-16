
package controller;

import model.Task;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks;
    private int nextId;

    public TaskManager() {
        tasks = new ArrayList<>();
        nextId = 1;
    }

    public void addTask(String title, String description,
                        String priority, LocalDate dueDate) {
        Task task = new Task(
            nextId, title, description, priority, dueDate
        );

        tasks.add(task);
        nextId++;
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    public void loadTasks(List<Task> loadedTasks) {
        tasks.clear();
        tasks.addAll(loadedTasks);

        nextId = 1;

        for (Task task : tasks) {
            if (task.getId() >= nextId) {
                nextId = task.getId() + 1;
            }
        }
    }

    public boolean updateTask(int id, String title,
                              String description, String priority,
                              LocalDate dueDate) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setTitle(title);
                task.setDescription(description);
                task.setPriority(priority);
                task.setDueDate(dueDate);
                return true;
            }
        }

        return false;
    }

    public boolean deleteTask(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }

    public boolean toggleTaskStatus(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(!task.isCompleted());
                return true;
            }
        }

        return false;
    }

    public List<Task> searchTasks(String keyword) {
        List<Task> results = new ArrayList<>();

        for (Task task : tasks) {
            if (task.getTitle().toLowerCase()
                    .contains(keyword.toLowerCase())) {
                results.add(task);
            }
        }

        return results;
    }

    public List<Task> filterTasks(String status) {
        List<Task> results = new ArrayList<>();

        for (Task task : tasks) {
            if (status.equals("All")
                    || (status.equals("Completed") && task.isCompleted())
                    || (status.equals("Pending") && !task.isCompleted())) {
                results.add(task);
            }
        }

        return results;
    }
}
