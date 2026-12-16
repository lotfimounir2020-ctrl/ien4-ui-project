
package view;

import model.Task;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class TaskDialog extends JDialog {

    private JTextField titleField;
    private JTextArea descriptionArea;
    private JComboBox<String> priorityBox;
    private JTextField dueDateField;

    private JLabel titleErrorLabel;
    private JLabel dateErrorLabel;

    private boolean saved = false;

    public TaskDialog(JFrame parent, Task task) {
        super(parent, task == null ? "Add Task" : "Edit Task", true);

        setSize(450, 470);
        setLocationRelativeTo(parent);
        setResizable(false);

        createForm(task);
    }

    private void createForm(Task task) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        titleField = new JTextField(20);
        descriptionArea = new JTextArea(4, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        priorityBox = new JComboBox<>(
            new String[]{"Low", "Medium", "High"}
        );

        dueDateField = new JTextField("2026-12-31");

        titleErrorLabel = createErrorLabel();
        dateErrorLabel = createErrorLabel();

        addField(panel, gbc, 0, "Title:", titleField);

        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(titleErrorLabel, gbc);

        addField(panel, gbc, 2, "Description:",
            new JScrollPane(descriptionArea));

        addField(panel, gbc, 3, "Priority:", priorityBox);

        addField(panel, gbc, 4, "Due Date (YYYY-MM-DD):",
            dueDateField);

        gbc.gridx = 1;
        gbc.gridy = 5;
        panel.add(dateErrorLabel, gbc);

        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        saveButton.addActionListener(e -> saveTask());
        cancelButton.addActionListener(e -> dispose());

        titleField.addActionListener(e -> saveTask());

        if (task != null) {
            titleField.setText(task.getTitle());
            descriptionArea.setText(task.getDescription());
            priorityBox.setSelectedItem(task.getPriority());
            dueDateField.setText(task.getDueDate().toString());
        }

        add(panel);
    }

    private JLabel createErrorLabel() {
        JLabel label = new JLabel(" ");
        label.setForeground(Color.RED);
        label.setFont(label.getFont().deriveFont(11f));
        return label;
    }

    private void addField(JPanel panel, GridBagConstraints gbc,
                          int row, String label, JComponent field) {
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panel.add(field, gbc);
    }

    private void saveTask() {
        titleErrorLabel.setText(" ");
        dateErrorLabel.setText(" ");

        titleField.setBorder(UIManager.getBorder("TextField.border"));
        dueDateField.setBorder(UIManager.getBorder("TextField.border"));

        String title = titleField.getText().trim();

        if (title.isEmpty()) {
            titleErrorLabel.setText("Title is required.");
            titleField.setBorder(BorderFactory.createLineBorder(Color.RED));
            titleField.requestFocus();
            return;
        }

        try {
            LocalDate.parse(dueDateField.getText().trim());
        } catch (DateTimeParseException e) {
            dateErrorLabel.setText("Use date format YYYY-MM-DD.");
            dueDateField.setBorder(
                BorderFactory.createLineBorder(Color.RED)
            );
            dueDateField.requestFocus();
            return;
        }

        saved = true;
        dispose();
    }

    public boolean isSaved() {
        return saved;
    }

    public String getTaskTitle() {
        return titleField.getText().trim();
    }

    public String getTaskDescription() {
        return descriptionArea.getText().trim();
    }

    public String getTaskPriority() {
        return (String) priorityBox.getSelectedItem();
    }

    public LocalDate getTaskDueDate() {
        return LocalDate.parse(dueDateField.getText().trim());
    }
}
