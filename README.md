# Task Organizer & To-Do List System

![Java](https://img.shields.io/badge/Java-22-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Apache-Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![OOP](https://img.shields.io/badge/Programming-OOP-blue?style=flat-square)
![CLI](https://img.shields.io/badge/Interface-CLI-green?style=flat-square)

## Overview

Task Organizer & To-Do List System is a Java-based
academic project designed to help users organize,
manage, and track their daily tasks.

The application allows users to create tasks, assign
priorities and categories, manage deadlines, update
task information, and track completion status.

The project demonstrates object-oriented programming,
data structures, sorting algorithms, filtering,
exception handling, and file persistence.

## Features

- Task creation and registration.
- Task descriptions and priorities.
- Category-based task organization.
- Due date and creation date recording.
- Estimated task duration.
- Task tags and assignee information.
- Task completion tracking.
- Category-based filtering.
- Ascending priority sorting.
- Task information modification.
- Task deletion.
- Automatic loading of saved tasks on startup.
- Saving tasks before exiting.
- Basic numerical input validation.

## Technologies Used

- Java 22
- Apache Maven
- IntelliJ IDEA
- Object-Oriented Programming
- Java Arrays
- Java I/O
- Command-Line Interface

## Project Structure

```text
ToDoList/
└── ToDoList/
    ├── pom.xml
    ├── tasks.txt
    └── src/
        └── main/
            └── java/
                └── org/
                    └── list/
                        ├── Main.java
                        ├── Task.java
                        └── TaskOrganizer.java
```

## Class Responsibilities

| Class | Responsibility |
|---|---|
| Main.java | Manages the application menu, user interaction, and task input. |
| Task.java | Represents task properties, status, category, deadlines, and assignee information. |
| TaskOrganizer.java | Handles task storage, filtering, sorting, modification, deletion, and file persistence. |

## Task Attributes

Each task contains ten attributes:

| Attribute | Description |
|---|---|
| Name | Task title |
| Description | Detailed task information |
| Priority | Numerical priority |
| Status | PENDING or DONE |
| Category | Task classification |
| Due Date | Expected completion date |
| Creation Date | Task creation date |
| Estimated Time | Estimated duration in hours |
| Tags | Task-related keywords |
| Assigned To | Person responsible for the task |

## Task Status

New tasks are created with the PENDING status.

Users can mark tasks as DONE after completing them.

    PENDING --> DONE

## Data Structures

The application uses a two-dimensional String array
with 100 rows and 10 columns to store task information.

    tasks[100][10]

Each row represents a task, and each column
represents one of its attributes.

## Sorting and Filtering

### Priority Sorting

Tasks are sorted in ascending numerical priority order
using nested loops and row swapping.

The sorting algorithm has quadratic time complexity.

    Time Complexity: O(n²)

### Category Filtering

Users can filter tasks by category using
case-insensitive string comparison.

    Time Complexity: O(n)

## Application Menu

```text
=== TASK ORGANIZER ===

1. Add task
2. Show all tasks
3. Mark task as DONE
4. Filter by category
5. Sort by priority
6. Edit task
7. Delete task
8. Save & Exit
```

## How It Works

1. The application loads previously saved tasks.
2. The user creates a task with its required attributes.
3. The new task is assigned PENDING status.
4. Tasks can be displayed, filtered, or sorted.
5. The user can edit supported task fields.
6. Completed tasks can be marked as DONE.
7. Unnecessary tasks can be deleted.
8. Task information is saved before exiting.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 22
- Apache Maven

### Installation

1. Download the repository using Code > Download ZIP.
2. Extract the downloaded archive.
3. Open the inner ToDoList directory containing pom.xml.
4. Compile the project:

```bash
mvn compile
```

5. Run the application:

```bash
java -cp target/classes org.list.Main
```

Alternatively, open the Maven project in IntelliJ IDEA
and run the main method in Main.java.

## File Persistence

The application stores task information in tasks.txt
using a comma-separated text format.

Existing tasks are loaded when the application starts.

Task information is saved when the user selects
the Save & Exit option.

## Concepts Demonstrated

- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Two-Dimensional Arrays
- Sorting Algorithms
- Linear Search and Filtering
- Data Management
- Conditional Statements and Loops
- Exception Handling
- File Reading and Writing

## Future Improvements

- Graphical user interface.
- Database integration.
- Automated unit testing.
- Dynamic task storage using ArrayList.
- Improved input validation.
- Date and deadline validation using LocalDate.
- Overdue task notifications.
- Additional task editing options.
- Improved file serialization.
- Multi-user support and authentication.
## Portfolio

**Ada Dudumi**

MSc Student in Information Security

Faculty of Economics, University of Tirana

[GitHub Profile](https://github.com/adadudumi25-art)
