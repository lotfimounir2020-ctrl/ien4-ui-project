
package view;

import model.Task;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StatisticsDialog extends JDialog {

    public StatisticsDialog(JFrame parent, List<Task> tasks) {
        super(parent, "Task Statistics", true);

        setSize(400, 300);
        setLocationRelativeTo(parent);
        setResizable(false);

        int total = tasks.size();
        int completed = 0;

        for (Task task : tasks) {
            if (task.isCompleted()) {
                completed++;
            }
        }

        int pending = total - completed;

        double percentage = total == 0
                ? 0
                : (completed * 100.0) / total;

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("Your Task Statistics", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel totalLabel = new JLabel("Total Tasks: " + total);
        JLabel completedLabel = new JLabel("Completed: " + completed);
        JLabel pendingLabel = new JLabel("Pending: " + pending);

        JLabel percentageLabel = new JLabel(
                String.format("Completion Rate: %.1f%%", percentage)
        );

        panel.add(title);
        panel.add(totalLabel);
        panel.add(completedLabel);
        panel.add(pendingLabel);
        panel.add(percentageLabel);

        add(panel);
    }
}
