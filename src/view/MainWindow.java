
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainWindow extends JFrame {

    private JTable taskTable;
    private DefaultTableModel tableModel;

    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton completeButton;
    private JButton statisticsButton;

    private JTextField searchField;
    private JComboBox<String> filterBox;

    public MainWindow() {
        setTitle("Simple Task Manager");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createMenuBar();
        createMainPanel();
        createKeyboardShortcuts();

        updateSelectionButtons();
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");

        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Simple Task Manager\nVersion 1.0",
                "About",
                JOptionPane.INFORMATION_MESSAGE
            )
        );

        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void createMainPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel titleLabel = new JLabel("My Daily Tasks");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(titleLabel, BorderLayout.NORTH);

        searchField = new JTextField(20);

        filterBox = new JComboBox<>(
            new String[]{"All", "Pending", "Completed"}
        );

        JPanel searchPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(new JLabel("Status:"));
        searchPanel.add(filterBox);

        topPanel.add(searchPanel, BorderLayout.SOUTH);

        String[] columns = {
            "ID", "Title", "Priority", "Due Date", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        taskTable = new JTable(tableModel);

        taskTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        taskTable.setRowHeight(28);

        taskTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                updateSelectionButtons();
            }
        });

        JScrollPane scrollPane = new JScrollPane(taskTable);

        addButton = new JButton("Add Task");
        editButton = new JButton("Edit Task");
        deleteButton = new JButton("Delete Task");
        completeButton = new JButton("Mark Complete");
        statisticsButton = new JButton("Statistics");

        JPanel toolbar = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );

        toolbar.add(new JLabel("Quick Actions:"));

        JButton toolbarAdd = new JButton("Add");
        JButton toolbarEdit = new JButton("Edit");
        JButton toolbarDelete = new JButton("Delete");
        JButton toolbarComplete = new JButton("Complete");
        JButton toolbarStatistics = new JButton("Statistics");

        toolbarAdd.addActionListener(e -> addButton.doClick());
        toolbarEdit.addActionListener(e -> editButton.doClick());
        toolbarDelete.addActionListener(e -> deleteButton.doClick());
        toolbarComplete.addActionListener(e -> completeButton.doClick());
        toolbarStatistics.addActionListener(e -> statisticsButton.doClick());

        toolbar.add(toolbarAdd);
        toolbar.add(toolbarEdit);
        toolbar.add(toolbarDelete);
        toolbar.add(toolbarComplete);
        toolbar.add(toolbarStatistics);

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 10, 10)
        );

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(completeButton);
        buttonPanel.add(statisticsButton);

        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(toolbar, BorderLayout.NORTH);
        northPanel.add(topPanel, BorderLayout.SOUTH);

        mainPanel.add(northPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void updateSelectionButtons() {
        boolean taskSelected = taskTable != null
            && taskTable.getSelectedRow() != -1;

        editButton.setEnabled(taskSelected);
        deleteButton.setEnabled(taskSelected);
        completeButton.setEnabled(taskSelected);
    }

    private void createKeyboardShortcuts() {
        bindShortcut(
            KeyStroke.getKeyStroke("control N"),
            "addTask",
            () -> addButton.doClick()
        );

        bindShortcut(
            KeyStroke.getKeyStroke("control E"),
            "editTask",
            () -> editButton.doClick()
        );

        bindShortcut(
            KeyStroke.getKeyStroke("DELETE"),
            "deleteTask",
            () -> deleteButton.doClick()
        );

        bindShortcut(
            KeyStroke.getKeyStroke("control M"),
            "completeTask",
            () -> completeButton.doClick()
        );

        bindShortcut(
            KeyStroke.getKeyStroke("control I"),
            "statistics",
            () -> statisticsButton.doClick()
        );

        bindShortcut(
            KeyStroke.getKeyStroke("control F"),
            "search",
            () -> searchField.requestFocusInWindow()
        );
    }

    private void bindShortcut(
        KeyStroke keyStroke,
        String actionName,
        Runnable action
    ) {
        getRootPane().getInputMap(
            JComponent.WHEN_IN_FOCUSED_WINDOW
        ).put(keyStroke, actionName);

        getRootPane().getActionMap().put(
            actionName,
            new AbstractAction() {
                @Override
                public void actionPerformed(
                    java.awt.event.ActionEvent e
                ) {
                    action.run();
                }
            }
        );
    }

    public JTable getTaskTable() {
        return taskTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getEditButton() {
        return editButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public JButton getCompleteButton() {
        return completeButton;
    }

    public JButton getStatisticsButton() {
        return statisticsButton;
    }

    public JTextField getSearchField() {
        return searchField;
    }

    public JComboBox<String> getFilterBox() {
        return filterBox;
    }
}
