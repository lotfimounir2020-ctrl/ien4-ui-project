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

### Compile the application

Open a terminal in the project directory and run:

```powershell
mkdir out
javac -d out Main.java src\model\Task.java src\controller\Task