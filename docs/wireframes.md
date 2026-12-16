
# Wireframes and Navigation Map

## 1. Main Window

```text
+--------------------------------------------------+
| Simple Task Manager                              |
+--------------------------------------------------+
| File    Tasks    Statistics    Help              |
+--------------------------------------------------+
| My Tasks                         [Add Task]       |
|                                                  |
| Search: [________________]  Filter: [All v]      |
|                                                  |
| Task Title          Priority      Status         |
| ------------------------------------------------ |
| Java Homework       High          Pending        |
| Study for Exam      Medium        Completed      |
| Buy Groceries       Low           Pending        |
|                                                  |
| [Edit]  [Delete]  [Mark Completed]               |
+--------------------------------------------------+
| Total: 3 Tasks                  2 Pending        |
+--------------------------------------------------+
```

## 2. Add / Edit Task Window

```text
+--------------------------------------+
| Add / Edit Task                      |
+--------------------------------------+
| Task Title:                          |
| [____________________________]       |
|                                      |
| Description:                         |
| [____________________________]       |
| [____________________________]       |
|                                      |
| Priority:                            |
| [Medium v]                           |
|                                      |
| Due Date:                            |
| [DD/MM/YYYY]                         |
|                                      |
|       [Cancel]       [Save Task]     |
+--------------------------------------+
```

## 3. Statistics Window

```text
+--------------------------------------+
| Task Statistics                      |
+--------------------------------------+
|                                      |
| Total Tasks:       10                |
| Completed:          6                |
| Pending:            4                |
| High Priority:      2                |
|                                      |
| Completion Progress:                 |
| [############--------] 60%           |
|                                      |
|          [Back to Main]              |
+--------------------------------------+
```

## 4. Navigation Map

```text
              +------------------+
              |    Main Window   |
              +------------------+
                 /            \
                /              \
               v                v
    +----------------+  +----------------+
    | Add / Edit Task|  |  Statistics    |
    +----------------+  +----------------+
             |                  |
             +--------+---------+
                      |
                      v
              +------------------+
              |    Main Window   |
              +------------------+
```

## 5. Navigation Description

- Main Window: The main screen where users view, search, filter and manage tasks.
- Add / Edit Task: Allows users to create new tasks or modify existing tasks.
- Statistics: Displays the total number of tasks, completed tasks and pending tasks.
- Users can return to the Main Window from the other windows.
