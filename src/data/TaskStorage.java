
package data;

import model.Task;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskStorage {
    private static final String FILE_PATH = "data/tasks.csv";

    public void saveTasks(List<Task> tasks) {
        File file = new File(FILE_PATH);
        file.getParentFile().mkdirs();

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            for (Task task : tasks) {
                writer.println(
                    task.getId() + "," +
                    escape(task.getTitle()) + "," +
                    escape(task.getDescription()) + "," +
                    escape(task.getPriority()) + "," +
                    task.getDueDate() + "," +
                    task.isCompleted()
                );
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    public List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return tasks;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                List<String> parts = parseLine(line);

                if (parts.size() == 6) {
                    Task task = new Task(
                        Integer.parseInt(parts.get(0)),
                        parts.get(1),
                        parts.get(2),
                        parts.get(3),
                        LocalDate.parse(parts.get(4))
                    );

                    task.setCompleted(
                        Boolean.parseBoolean(parts.get(5))
                    );

                    tasks.add(task);
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }

        return tasks;
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\")
                    .replace(",", "\\,")
                    .replace("\n", "\\n");
    }

    private List<String> parseLine(String line) {
        List<String> parts = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean escaped = false;

        for (char c : line.toCharArray()) {
            if (escaped) {
                current.append('\\').append(c);
                escaped = false;
            } else if (c == '\\') {
                escaped = true;
            } else if (c == ',') {
                parts.add(unescape(current.toString()));
                current.setLength(0);
            } else {
                current.append(c);
            }
        }

        if (escaped) {
            current.append('\\');
        }

        parts.add(unescape(current.toString()));
        return parts;
    }

    private String unescape(String value) {
        StringBuilder result = new StringBuilder();
        boolean escaped = false;

        for (char c : value.toCharArray()) {
            if (escaped) {
                if (c == 'n') {
                    result.append('\n');
                } else {
                    result.append(c);
                }
                escaped = false;
            } else if (c == '\\') {
                escaped = true;
            } else {
                result.append(c);
            }
        }

        if (escaped) {
            result.append('\\');
        }

        return result.toString();
    }
}
