# Simple Task Manager

## 1. Project Overview

Simple Task Manager is a desktop application developed using Java Swing.

The application helps users organize their daily tasks. Users can create, view, edit, delete, search, and filter tasks. They can also track task completion and view basic statistics.

Task information is stored locally in a CSV file.

## 2. Technologies Used

- Java 25
- Java Swing
- CSV file storage
- Git and GitHub
- Visual Studio Code

## 3. Main Features

- Add new tasks.
- Edit existing tasks.
- Delete tasks with confirmation.
- Mark tasks as completed or pending.
- Search tasks by title.
- Filter tasks by completion status.
- Set task priorities: Low, Medium, High.
- Set task due dates.
- View task statistics.
- Automatically save and load tasks using a CSV file.
- Use keyboard shortcuts and toolbar actions.
- Automatically disable Edit, Delete, and Mark Complete buttons when no task is selected.
- Validate task titles and due dates with clear error messages.

## 4. Application Structure

The project follows a simple MVC-style architecture.

```text
ien4-ui-project/
│
├── data/
│   └── tasks.csv
│
├── docs/
│   ├── requirements.md
│   ├── wireframes.md
│   ├── usability-testing.md
│   ├── ien4-ui-wireframes.drawio
│   ├── main-window.png
│   ├── add-edit-task.png
│   ├── statistics.png
│   └── navigation-map.png
│
├── src/
│   ├── model/
│   │   └── Task.java
│   │
│   ├── view/
│   │   ├── MainWindow.java
│   │   ├── TaskDialog.java
│   │   └── StatisticsDialog.java
│   │
│   ├── controller/
│   │   ├── TaskController.java
│   │   └── TaskManager.java
│   │
│   └── data/
│       └── TaskStorage.java
│
├── Main.java
├── .gitignore
└── README.md
```

### Architecture Responsibilities

- **Model:** Represents task information.
- **View:** Displays the graphical interface and dialogs.
- **Controller:** Handles user actions and connects the interface with the application logic.
- **Data:** Handles saving and loading tasks from the CSV file.

## 5. How to Run the Application

### Requirements

- Java JDK 17 or newer.
- Windows, Linux, or macOS.

### Compile the Application

Open a terminal in the project directory and run:

**Windows PowerShell:**

```powershell
mkdir out
javac -d out Main.java src\model\Task.java src\controller\TaskManager.java src\controller\TaskController.java src\data\TaskStorage.java src\view\MainWindow.java src\view\TaskDialog.java src\view\StatisticsDialog.java
```

### Run the Application

```powershell
java -cp out Main
```

The application window will open. Tasks will be saved automatically in `data/tasks.csv`.

## 6. Keyboard Shortcuts

| Shortcut | Action |
|---|---|
| Ctrl + N | Add a new task |
| Ctrl + E | Edit selected task |
| Delete | Delete selected task |
| Ctrl + M | Mark task as completed or pending |
| Ctrl + I | Open statistics |
| Ctrl + F | Focus the search field |

## 7. User Stories

1. As a user, I want to add tasks so that I can organize my work.
2. As a user, I want to edit tasks so that I can update their information.
3. As a user, I want to delete tasks that I no longer need.
4. As a user, I want to mark tasks as completed so that I can track my progress.
5. As a user, I want to search for tasks by title.
6. As a user, I want to filter tasks by their completion status.
7. As a user, I want to assign priorities to tasks.
8. As a user, I want to set due dates for tasks.
9. As a user, I want to view statistics about my tasks.
10. As a user, I want my tasks to remain saved after closing the application.

## 8. Testing

The application was tested manually.

The following functions were checked:

- Adding tasks.
- Editing existing tasks.
- Deleting tasks.
- Changing task completion status.
- Searching and filtering tasks.
- Viewing task statistics.
- Saving and loading tasks from the CSV file.
- Validating empty titles and incorrect date formats.
- Using toolbar buttons.
- Using keyboard shortcuts.
- Disabling task actions when no task is selected.

The tested functions worked as expected.

## 9. Usability Evaluation

A simulated usability evaluation was documented using three hypothetical user profiles with different levels of computer experience.

The evaluation identified potential usability issues related to task selection, interface guidance, and keyboard shortcut visibility.

One improvement was implemented: Edit, Delete, and Mark Complete buttons are now disabled when no task is selected.

**Note:** The evaluation was simulated. No real external user testing was conducted.

See `docs/usability-testing.md` for the evaluation details.

## 10. Known Limitations

- Tasks are stored locally in a CSV file.
- The application does not support multiple user accounts.
- The application is designed for basic personal task management.

## 11. Project Repository

GitHub Repository:

https://github.com/lotfimounir2020-ctrl/ien4-ui-project

## 12. Project Demonstration

A video demonstration of the application will be added here after recording.