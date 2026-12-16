
package controller;

import data.TaskStorage;
import model.Task;
import view.MainWindow;
import view.TaskDialog;
import view.StatisticsDialog;

import javax.swing.*;
import java.util.List;

public class TaskController {

    private TaskManager manager;
    private TaskStorage storage;
    private MainWindow window;

    public TaskController() {
        manager = new TaskManager();
        storage = new TaskStorage();
        window = new MainWindow();

        manager.loadTasks(storage.loadTasks());

        connectButtons();
        refreshTable();

        window.setVisible(true);
    }

    private void connectButtons() {
        window.getAddButton().addActionListener(e -> addTask());

        window.getEditButton().addActionListener(e -> editTask());

        window.getDeleteButton().addActionListener(e -> deleteTask());

        window.getCompleteButton().addActionListener(e -> toggleTaskStatus());

        window.getStatisticsButton().addActionListener(e -> showStatistics());

        window.getSearchField().getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {
                public void insertUpdate(javax.swing.event.DocumentEvent e) {
                    refreshTable();
                }

                public void removeUpdate(javax.swing.event.DocumentEvent e) {
                    refreshTable();
                }

                public void changedUpdate(javax.swing.event.DocumentEvent e) {
                    refreshTable();
                }
            }
        );

        window.getFilterBox().addActionListener(e -> refreshTable());
    }

    private void addTask() {
        TaskDialog dialog = new TaskDialog(window, null);
        dialog.setVisible(true);

        if (dialog.isSaved()) {
            manager.addTask(
                dialog.getTaskTitle(),
                dialog.getTaskDescription(),
                dialog.getTaskPriority(),
                dialog.getTaskDueDate()
            );

            saveAndRefresh();
        }
    }

    private void editTask() {
        Task selectedTask = getSelectedTask();

        if (selectedTask == null) {
            showSelectionMessage();
            return;
        }

        TaskDialog dialog = new TaskDialog(window, selectedTask);
        dialog.setVisible(true);

        if (dialog.isSaved()) {
            manager.updateTask(
                selectedTask.getId(),
                dialog.getTaskTitle(),
                dialog.getTaskDescription(),
                dialog.getTaskPriority(),
                dialog.getTaskDueDate()
            );

            saveAndRefresh();
        }
    }

    private void deleteTask() {
        Task selectedTask = getSelectedTask();

        if (selectedTask == null) {
            showSelectionMessage();
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            window,
            "Are you sure you want to delete this task?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            manager.deleteTask(selectedTask.getId());
            saveAndRefresh();
        }
    }

    private void toggleTaskStatus() {
        Task selectedTask = getSelectedTask();

        if (selectedTask == null) {
            showSelectionMessage();
            return;
        }

        manager.toggleTaskStatus(selectedTask.getId());
        saveAndRefresh();
    }

    private void showStatistics() {
        StatisticsDialog dialog = new StatisticsDialog(
            window,
            manager.getAllTasks()
        );

        dialog.setVisible(true);
    }

    private Task getSelectedTask() {
        int selectedRow = window.getTaskTable().getSelectedRow();

        if (selectedRow == -1) {
            return null;
        }

        int taskId = (int) window.getTableModel()
            .getValueAt(selectedRow, 0);

        for (Task task : manager.getAllTasks()) {
            if (task.getId() == taskId) {
                return task;
            }
        }

        return null;
    }

    private void showSelectionMessage() {
        JOptionPane.showMessageDialog(
            window,
            "Please select a task first.",
            "No Task Selected",
            JOptionPane.WARNING_MESSAGE
        );
    }

    private void saveAndRefresh() {
        storage.saveTasks(manager.getAllTasks());
        refreshTable();
    }

    private void refreshTable() {
        String keyword = window.getSearchField().getText().trim().toLowerCase();
        String status = (String) window.getFilterBox().getSelectedItem();

        List<Task> tasks = manager.filterTasks(status);

        window.getTableModel().setRowCount(0);

        for (Task task : tasks) {
            if (task.getTitle().toLowerCase().contains(keyword)) {
                String taskStatus = task.isCompleted()
                    ? "Completed"
                    : "Pending";

                window.getTableModel().addRow(new Object[]{
                    task.getId(),
                    task.getTitle(),
                    task.getPriority(),
                    task.getDueDate(),
                    taskStatus
                });
            }
        }
    }
}
